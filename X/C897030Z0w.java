package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.PoolBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheItemStatus;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IPreRenderCallback;
import com.bytedance.ies.bullet.service.base.IPreRenderService;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897030Z0w {
    public static final C897030Z0w LIZ = new C897030Z0w();

    public static Context LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof MutableContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return LIZ(baseContext);
        }
        return context;
    }

    public static void LIZIZ(C897030Z0w c897030Z0w, final Context context, String str, final String bid, int i) {
        if ((i & 4) != 0) {
            bid = "default_bid";
        }
        c897030Z0w.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (str != null) {
            try {
                final Uri uri = Uri.parse(str);
                System.currentTimeMillis();
                IPreRenderService iPreRenderService = (IPreRenderService) StandardServiceManager.INSTANCE.get(bid, IPreRenderService.class);
                if (iPreRenderService != null) {
                    Intrinsics.checkNotNull(uri);
                    final Function1 function1 = null;
                    iPreRenderService.preRender(uri, context, ImSdkSlowDbOpCostLimitSettings.DEFAULT, new IPreRenderCallback() { // from class: X.0Z0x
                        @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                        public final void onSuccess(String sessionId) {
                            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                            Function1<Boolean, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(Boolean.TRUE);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IPreRenderCallback
                        public final void onFailed(PoolResult result, String str2) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            Ensure.ensureNotReachHereWithLogType("SearchWebViewPrerender", new Throwable(str2), str2);
                            Function1<Boolean, Unit> function12 = function1;
                            if (function12 != null) {
                                function12.invoke(Boolean.FALSE);
                            }
                        }
                    }, new Function2<String, Function2<? super CacheItemStatus, ? super CacheItem, ? extends Unit>, Unit>(context, uri, bid) { // from class: X.0pmi
                        public final Uri a;
                        public final String b;
                        public final WeakReference<Context> c;

                        @Override // kotlin.jvm.functions.Function2
                        public final Unit invoke(String str2, Function2<? super CacheItemStatus, ? super CacheItem, ? extends Unit> function2) {
                            String cacheKey = str2;
                            final Function2<? super CacheItemStatus, ? super CacheItem, ? extends Unit> callback = function2;
                            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            Context context2 = this.c.get();
                            if (context2 != null) {
                                BulletContainerView bulletContainerView = new BulletContainerView(new MutableContextWrapper(context2), null, 0);
                                bulletContainerView.bind(this.b);
                                Uri uri2 = this.a;
                                final CacheItem cacheItem = new CacheItem(uri2, uri2, bulletContainerView, CacheType.PRE_RENDER);
                                cacheItem.setCacheKey(cacheKey);
                                bulletContainerView.loadUri(this.a, null, null, new PoolBulletLifeCycle() { // from class: X.0pmh
                                    @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                    public final void onKitViewCreate(Uri uri3, IKitViewService iKitViewService) {
                                        Intrinsics.checkNotNullParameter(uri3, "uri");
                                        super.onKitViewCreate(uri3, iKitViewService);
                                        C896880Z0h.LIZ(iKitViewService, "{}", "{}");
                                    }

                                    @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                    public final void onLoadUriSuccess(Uri uri3, IKitViewService iKitViewService) {
                                        Intrinsics.checkNotNullParameter(uri3, "uri");
                                        if (getHasCallback().compareAndSet(false, true)) {
                                            callback.invoke(CacheItemStatus.SUCCESS, cacheItem);
                                        }
                                        super.onLoadUriSuccess(uri3, iKitViewService);
                                    }

                                    @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                    public final void onLoadFail(Uri uri3, Throwable e) {
                                        Intrinsics.checkNotNullParameter(uri3, "uri");
                                        Intrinsics.checkNotNullParameter(e, "e");
                                        if (getHasCallback().compareAndSet(false, true)) {
                                            callback.invoke(CacheItemStatus.FAILED, cacheItem);
                                        }
                                        super.onLoadFail(uri3, e);
                                    }

                                    @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                                    public final void onLoadStart(Uri uri3, IBulletContainer iBulletContainer) {
                                        BulletContext bulletContext;
                                        BulletContainerContext containerContext;
                                        Intrinsics.checkNotNullParameter(uri3, "uri");
                                        callback.invoke(CacheItemStatus.LOADING, cacheItem);
                                        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (containerContext = bulletContext.getContainerContext()) != null) {
                                            containerContext.setPreload(Boolean.TRUE);
                                        }
                                        super.onLoadStart(uri3, iBulletContainer);
                                    }
                                });
                            }
                            return Unit.INSTANCE;
                        }

                        {
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(uri, "originSchema");
                            Intrinsics.checkNotNullParameter(bid, "bid");
                            this.a = uri;
                            this.b = bid;
                            this.c = new WeakReference<>(context);
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.we.sea437", "pre16", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
