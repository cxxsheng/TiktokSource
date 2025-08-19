package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.profile.ui.HeaderDetailActivity;
import com.ss.android.ugc.aweme.profile.ui.HeaderStampConfig;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15vS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20717915vS implements C1D82, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final FrameLayout b;
    public final HeaderStampConfig c;
    public final C1009670cGw d;
    public final String e;
    public final BulletContainerView f;
    public final ContextProviderFactory g;
    public long h;
    public final TransmitHandler i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C1D82
    public final void dc() {
        UtilityKotlinExtentionsKt.setVisibilityGone(this.b);
    }

    @Override // X.C1D82
    public final void onBackPressed() {
        ALog.i(this.e, "onBackPressed");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        this.f.release();
        QmiHandler.removeCallbacksAndMessages2(this.i, null);
        this.g.removeProvider(C1D82.class);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onCreate() {
        this.g.registerHolder(C1D82.class, this);
        this.h = System.currentTimeMillis();
        BulletContainerView bulletContainerView = this.f;
        String url = this.c.getUrl();
        if (url == null) {
            url = "";
        }
        bulletContainerView.loadUri(BulletUriBuilder.oldToNew(url), null, this.g, this.d);
        if (this.c.getLoadThreadHold() > 0) {
            this.i.postDelayed(new Runnable() { // from class: X.15vT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20717915vS c20717915vS = this.a;
                    String url2 = c20717915vS.c.getUrl();
                    if (url2 == null) {
                        url2 = "";
                    }
                    c20717915vS.LIZIZ(-1, url2, "timeout");
                }
            }, this.c.getLoadThreadHold());
        }
    }

    public final void LIZIZ(int i, String url, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("duration", Long.valueOf(System.currentTimeMillis() - this.h));
        eventJsonBuilderNewBuilder.addValuePair("urlpath", url);
        eventJsonBuilderNewBuilder.addValuePair("error_msg", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        TerminalMonitor.monitorStatusRate("stamp_load_result", 0, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0cGw] */
    public C20717915vS(FragmentActivity fragmentActivity, FrameLayout container, HeaderStampConfig config) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = fragmentActivity;
        this.b = container;
        this.c = config;
        this.d = new IBulletLifeCycle.Base() { // from class: X.0cGw
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                String str = this.a.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadKitInstanceSuccess(");
                sb.append(uri);
                sb.append(')');
                ALog.i(str, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadStart(uri, iBulletContainer);
                String str = this.a.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadStart(");
                sb.append(uri);
                sb.append(')');
                ALog.i(str, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onLoadUriSuccess(uri, iKitViewService);
                String str = this.a.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadUriSuccess(");
                sb.append(uri);
                sb.append(')');
                ALog.i(str, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                String str = this.a.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFailed(");
                sb.append(uri);
                sb.append(',');
                sb.append(e.getMessage());
                sb.append(')');
                ALog.i(str, StringBuilderCache.release(sb));
                C20717915vS c20717915vS = this.a;
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c20717915vS.LIZIZ(-2, string, e.getMessage());
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                String str = this.a.e;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadModelSuccess(");
                sb.append(uri);
                sb.append(')');
                ALog.i(str, StringBuilderCache.release(sb));
            }
        };
        this.e = C20717915vS.class.getSimpleName();
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        this.f = bulletContainerView;
        this.g = new ContextProviderFactory();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "HeaderStampImpl_<init>_handler");
        this.i = transmitHandler;
        ImmersionBar immersionBarWith = ImmersionBar.with(fragmentActivity);
        immersionBarWith.statusBarColor(R.color.Transparent);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
        container.addView(bulletContainerView, new ViewGroup.LayoutParams(-1, -1));
        fragmentActivity.getLifecycle().addObserver(this);
    }

    @Override // X.C1D82
    public final void LIZ(InterfaceC537170KvI iReturn, String name, JSONObject params) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onJsbHandle(");
        sb.append(name);
        sb.append(')');
        ALog.i(str, StringBuilderCache.release(sb));
        int iHashCode = name.hashCode();
        if (iHashCode != -668015176) {
            if (iHashCode != 282595769) {
                if (iHashCode == 1645011066 && name.equals("stampLoadSuccess")) {
                    QmiHandler.removeCallbacksAndMessages2(this.i, null);
                    ViewParent parent = this.b.getParent();
                    if (parent instanceof ViewGroup) {
                        viewGroup2 = (ViewGroup) parent;
                    } else {
                        viewGroup2 = null;
                    }
                    if (viewGroup2 != null) {
                        viewGroup2.setMotionEventSplittingEnabled(false);
                    }
                    this.b.setVisibility(0);
                    String url = this.c.getUrl();
                    if (url == null) {
                        url = "";
                    }
                    LIZIZ(0, url, "success");
                    iReturn.onSuccess(null);
                    return;
                }
                return;
            }
            if (!name.equals("stampRecognized")) {
                return;
            }
            ViewParent parent2 = this.b.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.b);
                viewGroup.addView(this.b);
            }
            iReturn.onSuccess(null);
            return;
        }
        if (!name.equals("stampSingleTap")) {
            return;
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity instanceof HeaderDetailActivity) {
            HeaderDetailActivity headerDetailActivity = (HeaderDetailActivity) fragmentActivity;
            if (!headerDetailActivity.K) {
                headerDetailActivity.onBackPressed();
            }
        } else {
            fragmentActivity.onBackPressed();
        }
        iReturn.onSuccess(null);
    }
}
