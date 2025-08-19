package X;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F6F, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F6F {
    public static void LIZ(C1F6E customInfo) {
        Intrinsics.checkNotNullParameter(customInfo, "customInfo");
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        if (hybridMultiMonitor != null) {
            CustomInfo.Builder builder = new CustomInfo.Builder(customInfo.LIZIZ);
            builder.setCategory(customInfo.LIZJ);
            Intrinsics.checkNotNull(builder);
            builder.setMetric(customInfo.LIZLLL);
            Intrinsics.checkNotNull(builder);
            builder.setExtra(customInfo.LJ);
            Intrinsics.checkNotNull(builder);
            builder.setTiming(customInfo.LJI);
            Intrinsics.checkNotNull(builder);
            builder.setCommon(customInfo.LJII);
            Intrinsics.checkNotNull(builder);
            builder.setMonitorId(customInfo.LJIIIIZZ);
            Intrinsics.checkNotNull(builder);
            builder.setUrl(customInfo.LJIIIZ);
            Intrinsics.checkNotNull(builder);
            builder.setVirtualAID(customInfo.LJIIJJI);
            Intrinsics.checkNotNull(builder);
            builder.setSample(customInfo.LJFF);
            Intrinsics.checkNotNull(builder);
            builder.setBid(customInfo.LIZ);
            Intrinsics.checkNotNull(builder);
            hybridMultiMonitor.customReport(builder.build());
        }
    }
}
