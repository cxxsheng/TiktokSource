package X;

import Y.ARunnableS158S0000000_31;
import Y.ARunnableS367S0100000_31;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564390qhe implements InterfaceC1561020qcD {
    public final ScheduledExecutorService LIZ;

    public C1564390qhe() {
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1);
        this.LIZ = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        ExtensionsKt.LIZLLL(new ARunnableS367S0100000_31(this, 5));
        scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.schedule(new ARunnableS158S0000000_31(3), 10L, TimeUnit.SECONDS);
    }

    @Override // X.InterfaceC1561020qcD
    public final C1560960qc7 LIZ(String scene, C1560990qcA config) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(config, "config");
        return new C1560960qc7(scene, config);
    }
}
