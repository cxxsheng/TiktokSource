package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01C8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01C8 {
    public static FpsConfig LIZIZ(C01C7 c01c7, int i) {
        int iIntValue;
        FpsConfig fpsConfig;
        List<Integer> listValue = c01c7.value();
        if (listValue != null && listValue.size() == 3) {
            if (i != 0) {
                if (i != 1) {
                    iIntValue = listValue.get(2).intValue();
                } else {
                    iIntValue = listValue.get(1).intValue();
                }
            } else {
                iIntValue = listValue.get(0).intValue();
            }
            if (iIntValue < 0) {
                fpsConfig = FpsConfig.FPS_FULL;
            } else {
                FpsConfig.Companion.getClass();
                FpsConfig[] fpsConfigArr = FpsConfig._VALUES;
                int length = fpsConfigArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 < length) {
                        fpsConfig = fpsConfigArr[i2];
                        if (fpsConfig.getFps() == iIntValue) {
                            break;
                        }
                        i2++;
                    } else {
                        fpsConfig = FpsConfig.FPS_FULL;
                        break;
                    }
                }
            }
            String groupStr = c01c7.getGroup();
            Intrinsics.checkNotNullParameter(groupStr, "groupStr");
            new C537901wU(groupStr).LIZ(fpsConfig);
            boolean z = C2370111HjS.LIZ;
            return fpsConfig;
        }
        boolean z2 = C2370111HjS.LIZ;
        return null;
    }

    public static FpsConfig LIZ(C01C7 c01c7, String str, Integer num) {
        int iIntValue;
        FpsConfig fpsConfig;
        List<Integer> listValue = c01c7.value();
        if (listValue != null && listValue.size() == 2) {
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) && num != null && num.intValue() == 0) {
                iIntValue = listValue.get(1).intValue();
            } else {
                iIntValue = listValue.get(0).intValue();
            }
            if (iIntValue < 0) {
                fpsConfig = FpsConfig.FPS_FULL;
            } else {
                FpsConfig.Companion.getClass();
                FpsConfig[] fpsConfigArr = FpsConfig._VALUES;
                int length = fpsConfigArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        fpsConfig = fpsConfigArr[i];
                        if (fpsConfig.getFps() == iIntValue) {
                            break;
                        }
                        i++;
                    } else {
                        fpsConfig = FpsConfig.FPS_FULL;
                        break;
                    }
                }
            }
            String groupStr = c01c7.getGroup();
            Intrinsics.checkNotNullParameter(groupStr, "groupStr");
            new C537901wU(groupStr).LIZ(fpsConfig);
            boolean z = C2370111HjS.LIZ;
            return fpsConfig;
        }
        boolean z2 = C2370111HjS.LIZ;
        return null;
    }
}
