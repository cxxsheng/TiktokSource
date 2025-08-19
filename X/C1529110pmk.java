package X;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.PoolBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.CacheItemStatus;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529110pmk implements Function2<String, Function2<? super CacheItemStatus, ? super CacheItem, ? extends Unit>, Unit> {
    public final Uri a;
    public final String b;
    public Bundle c;
    public final WeakReference<Context> d;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(String str, Function2<? super CacheItemStatus, ? super CacheItem, ? extends Unit> function2) {
        String cacheKey = str;
        final Function2<? super CacheItemStatus, ? super CacheItem, ? extends Unit> callback = function2;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Context context = this.d.get();
        if (context != null) {
            String string = null;
            BulletContainerView bulletContainerView = new BulletContainerView(new MutableContextWrapper(context), null, 0);
            bulletContainerView.bind(this.b);
            Uri uri = this.a;
            final CacheItem cacheItem = new CacheItem(uri, uri, bulletContainerView, CacheType.PRE_RENDER);
            cacheItem.setCacheKey(cacheKey);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create View Success, Start Load uri, sessionId=");
            Bundle bundle = this.c;
            if (bundle != null) {
                string = bundle.getString("__x_session_id");
            }
            sb.append(string);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XPreRender");
            bulletContainerView.loadUri(this.a, this.c, null, new PoolBulletLifeCycle() { // from class: X.0pmj
                @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    if (getHasCallback().compareAndSet(false, true)) {
                        callback.invoke(CacheItemStatus.SUCCESS, cacheItem);
                    }
                    super.onLoadUriSuccess(uri2, iKitViewService);
                }

                @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (getHasCallback().compareAndSet(false, true)) {
                        callback.invoke(CacheItemStatus.FAILED, cacheItem);
                    }
                    super.onLoadFail(uri2, e);
                }

                @Override // com.bytedance.ies.bullet.core.PoolBulletLifeCycle, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadStart(Uri uri2, IBulletContainer iBulletContainer) {
                    BulletContext bulletContext;
                    BulletContainerContext containerContext;
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    callback.invoke(CacheItemStatus.LOADING, cacheItem);
                    if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null && (containerContext = bulletContext.getContainerContext()) != null) {
                        containerContext.setPreload(Boolean.TRUE);
                    }
                    super.onLoadStart(uri2, iBulletContainer);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public C1529110pmk(Context context, Uri originSchema, String bid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.a = originSchema;
        this.b = bid;
        this.d = new WeakReference<>(context);
    }
}
