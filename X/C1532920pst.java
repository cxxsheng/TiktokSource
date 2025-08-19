package X;

import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;

/* renamed from: X.0pst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532920pst extends LruCache<Uri, CacheItem> {
    public C1532920pst(int i) {
        super(i);
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, Uri uri, CacheItem cacheItem, CacheItem cacheItem2) {
        View view;
        BulletContainerView bulletView;
        CacheItem cacheItem3 = cacheItem;
        super.entryRemoved(z, uri, cacheItem3, cacheItem2);
        if (z && cacheItem3 != null && (view = cacheItem3.getView()) != null && (bulletView = PoolUtilKt.toBulletView(view)) != null) {
            bulletView.release();
        }
    }
}
