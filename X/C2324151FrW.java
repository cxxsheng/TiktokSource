package X;

import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.dynamic.ability.common.preserve_data.BulletContainerWithDataCompat;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FrW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2324151FrW {
    public final WeakReference<BulletContainerWithDataCompat> LIZ;
    public final AtomicBoolean LIZIZ;

    public String LIZ() {
        throw null;
    }

    public C2324151FrW(WeakReference<BulletContainerWithDataCompat> viewWithDataRef) {
        Intrinsics.checkNotNullParameter(viewWithDataRef, "viewWithDataRef");
        this.LIZ = viewWithDataRef;
        this.LIZIZ = new AtomicBoolean(false);
    }

    public final boolean LIZIZ(String str) {
        InterfaceC1170040gRb interfaceC1170040gRb;
        WeakReference<InterfaceC1170040gRb> weakReference;
        WeakReference<InterfaceC1170040gRb> weakReference2;
        WeakReference<InterfaceC1170040gRb> weakReference3;
        InterfaceC1170040gRb interfaceC1170040gRb2;
        WeakReference<InterfaceC1170040gRb> weakReference4;
        InterfaceC1170040gRb interfaceC1170040gRb3 = null;
        if (this.LIZ.get() == null) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Broadcast: ");
            sb.append(LIZ());
            sb.append(" unregister listener ");
            sb.append(this.LIZ.get());
            sb.append(" , ");
            BulletContainerWithDataCompat bulletContainerWithDataCompat = this.LIZ.get();
            if (bulletContainerWithDataCompat != null && (weakReference4 = bulletContainerWithDataCompat.LIZ) != null) {
                interfaceC1170040gRb2 = weakReference4.get();
            } else {
                interfaceC1170040gRb2 = null;
            }
            sb.append(interfaceC1170040gRb2);
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "PreserveData");
            EventBusWrapper.unregister(this);
        }
        BulletContainerWithDataCompat bulletContainerWithDataCompat2 = this.LIZ.get();
        if (bulletContainerWithDataCompat2 != null && (weakReference3 = bulletContainerWithDataCompat2.LIZ) != null) {
            interfaceC1170040gRb = weakReference3.get();
        } else {
            interfaceC1170040gRb = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(interfaceC1170040gRb))) {
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Broadcast: ");
            sb2.append(LIZ());
            sb2.append(" receive self, skip ");
            sb2.append(this.LIZ.get());
            sb2.append(" , ");
            BulletContainerWithDataCompat bulletContainerWithDataCompat3 = this.LIZ.get();
            if (bulletContainerWithDataCompat3 != null && (weakReference2 = bulletContainerWithDataCompat3.LIZ) != null) {
                interfaceC1170040gRb3 = weakReference2.get();
            }
            sb2.append(interfaceC1170040gRb3);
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
        BulletContainerWithDataCompat bulletContainerWithDataCompat4 = this.LIZ.get();
        if (bulletContainerWithDataCompat4 != null && (weakReference = bulletContainerWithDataCompat4.LIZ) != null) {
            interfaceC1170040gRb3 = weakReference.get();
        }
        sb3.append(interfaceC1170040gRb3);
        bulletLogger3.printLog(StringBuilderCache.release(sb3), LogLevel.I, "PreserveData");
        return true;
    }
}
