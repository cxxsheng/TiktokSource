package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;

@ABKey(preciseExperiment = true, value = "service_container_business")
/* renamed from: X.0upm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723190upm {

    @Group("V1 实验组：有服务消息感知弹窗，并去掉主态notice")
    public static final int LIZ;

    static {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        LIZ = 1;
    }

    public static boolean LIZ() {
        int intValue;
        if (C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds())) {
            intValue = ABManager.getInstance().getIntValue(true, "service_container_business", 31744, 0);
        } else {
            intValue = 0;
        }
        if (intValue == LIZ) {
            return true;
        }
        return false;
    }
}
