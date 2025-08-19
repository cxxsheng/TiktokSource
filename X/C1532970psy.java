package X;

import android.util.LruCache;
import android.view.View;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.IEventObserver;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;

/* renamed from: X.0psy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532970psy extends LruCache<String, CacheItem> {
    public final /* synthetic */ C1532960psx LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1532970psy(int i, C1532960psx c1532960psx) {
        super(i);
        this.LIZ = c1532960psx;
    }

    @Override // android.util.LruCache
    public final void entryRemoved(boolean z, String str, CacheItem cacheItem, CacheItem cacheItem2) {
        View view;
        BulletContainerView bulletView;
        String str2 = str;
        CacheItem cacheItem3 = cacheItem;
        CacheItem cacheItem4 = cacheItem2;
        super.entryRemoved(z, str2, cacheItem3, cacheItem4);
        if (z && cacheItem3 != null && (view = cacheItem3.getView()) != null && (bulletView = PoolUtilKt.toBulletView(view)) != null) {
            bulletView.release();
        }
        IEventObserver iEventObserver = this.LIZ.LIZ;
        if (iEventObserver != null) {
            iEventObserver.onItemRemove(z, str2, cacheItem3, cacheItem4);
        }
    }
}
