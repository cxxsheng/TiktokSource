package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.business.compress.experiment.AcpOptABTestUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11SI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11SI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, String str2, Double d) {
        boolean z;
        boolean z2 = false;
        if (!Intrinsics.areEqual(C11VE.LIZ.getValue().LIZ(), Boolean.TRUE)) {
            return false;
        }
        AcpOptABTestUtils acpOptABTestUtils = AcpOptABTestUtils.LIZ;
        if (!((Boolean) AcpOptABTestUtils.LIZLLL(d, str, str2, "from_order").getFirst()).booleanValue()) {
            return false;
        }
        if (ABManager.getInstance().getIntValue(true, "gamecp_order_ac_abtest", 31744, -1) == 1) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预约静默下载空压精准实验 是否实验组 = ");
        sb.append(z);
        GameCPLogger.LIZ("AcpOrderABTestUtils", StringBuilderCache.release(sb));
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("预约静默下载空压实验组=");
        sb2.append(z);
        sb2.append(",对照组=");
        if (ABManager.getInstance().getIntValue(true, "gamecp_order_ac_abtest", 31744, -1) == 0) {
            z2 = true;
        }
        sb2.append(z2);
        sb2.append(',');
        AirCompressManager.LJJJ(StringBuilderCache.release(sb2));
        if (z) {
            AirCompressReport.LJIILL(-1, 0, "ac_is_support_finish", str2, "precise enter matched group", "", "", "from_order");
        }
        return z;
    }
}
