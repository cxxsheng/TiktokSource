package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bullet.data.BulletContainerWithData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2324141FrV {
    public final WeakReference<BulletContainerWithData> LIZ;
    public final AtomicBoolean LIZIZ;

    public String LIZ() {
        throw null;
    }

    public C2324141FrV(WeakReference<BulletContainerWithData> viewWithDataRef) {
        Intrinsics.checkNotNullParameter(viewWithDataRef, "viewWithDataRef");
        this.LIZ = viewWithDataRef;
        this.LIZIZ = new AtomicBoolean(false);
    }

    public final boolean LIZIZ(String str) {
        BulletContainerView bulletContainerView;
        WeakReference<BulletContainerView> weakReference;
        WeakReference<BulletContainerView> weakReference2;
        WeakReference<BulletContainerView> weakReference3;
        BulletContainerView bulletContainerView2;
        WeakReference<BulletContainerView> weakReference4;
        BulletContainerView bulletContainerView3 = null;
        if (this.LIZ.get() == null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Broadcast: ");
            sb.append(LIZ());
            sb.append(" unregister listener ");
            sb.append(this.LIZ.get());
            sb.append(" , ");
            BulletContainerWithData bulletContainerWithData = this.LIZ.get();
            if (bulletContainerWithData != null && (weakReference4 = bulletContainerWithData.LIZ) != null) {
                bulletContainerView2 = weakReference4.get();
            } else {
                bulletContainerView2 = null;
            }
            sb.append(bulletContainerView2);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "PreserveData");
            EventBusWrapper.unregister(this);
        }
        BulletContainerWithData bulletContainerWithData2 = this.LIZ.get();
        if (bulletContainerWithData2 != null && (weakReference3 = bulletContainerWithData2.LIZ) != null) {
            bulletContainerView = weakReference3.get();
        } else {
            bulletContainerView = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(bulletContainerView))) {
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Broadcast: ");
            sb2.append(LIZ());
            sb2.append(" receive self, skip ");
            sb2.append(this.LIZ.get());
            sb2.append(" , ");
            BulletContainerWithData bulletContainerWithData3 = this.LIZ.get();
            if (bulletContainerWithData3 != null && (weakReference2 = bulletContainerWithData3.LIZ) != null) {
                bulletContainerView3 = weakReference2.get();
            }
            sb2.append(bulletContainerView3);
            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "PreserveData");
            this.LIZIZ.compareAndSet(true, false);
            return false;
        }
        BulletLogger bulletLogger3 = BulletLogger.INSTANCE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Broadcast: ");
        sb3.append(LIZ());
        sb3.append(" EventBus handle ");
        sb3.append(this.LIZ.get());
        sb3.append(" , ");
        BulletContainerWithData bulletContainerWithData4 = this.LIZ.get();
        if (bulletContainerWithData4 != null && (weakReference = bulletContainerWithData4.LIZ) != null) {
            bulletContainerView3 = weakReference.get();
        }
        sb3.append(bulletContainerView3);
        bulletLogger3.printLog(StringBuilderCache.release(sb3), LogLevel.I, "PreserveData");
        return true;
    }
}
