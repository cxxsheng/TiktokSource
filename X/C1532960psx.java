package X;

import android.view.View;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.bullet.service.base.CacheItem;
import com.bytedance.ies.bullet.service.base.IEventObserver;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0psx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532960psx {
    public final IEventObserver LIZ;
    public C1532970psy LIZIZ;

    public final boolean LIZ(String uniqueSchema) {
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        if (this.LIZIZ.get(uniqueSchema) != null) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(String uniqueSchema) {
        BulletContainerView bulletView;
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        CacheItem cacheItemRemove = this.LIZIZ.remove(uniqueSchema);
        if (cacheItemRemove != null) {
            View view = cacheItemRemove.getView();
            if (view != null && (bulletView = PoolUtilKt.toBulletView(view)) != null) {
                bulletView.release();
                return true;
            }
            return true;
        }
        return false;
    }

    public C1532960psx(int i, IEventObserver iEventObserver) {
        this.LIZ = iEventObserver;
        this.LIZIZ = new C1532970psy(i, this);
    }

    public final CacheItem LIZIZ(Object uniqueSchema, boolean z) {
        Intrinsics.checkNotNullParameter(uniqueSchema, "uniqueSchema");
        if (z) {
            return this.LIZIZ.remove(uniqueSchema);
        }
        return this.LIZIZ.get(uniqueSchema);
    }
}
