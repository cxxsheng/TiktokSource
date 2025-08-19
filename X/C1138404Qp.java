package X;

import com.bytedance.android.livesdk.utils.landscape.LiveLandscapeSlideConfig;
import kotlin.jvm.JvmStatic;

/* renamed from: X.04Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1138404Qp {
    @JvmStatic
    public static C279790Ar8 LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C279790Ar8.j);
        if (!(c1627510sLSLJFF instanceof C279790Ar8)) {
            c1627510sLSLJFF = null;
        }
        C279790Ar8 c279790Ar8 = (C279790Ar8) c1627510sLSLJFF;
        if (c279790Ar8 == null || !LiveLandscapeSlideConfig.isSettingExtEnable()) {
            return null;
        }
        return c279790Ar8;
    }

    @JvmStatic
    public static boolean LIZIZ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtFl1;
        C279790Ar8 c279790Ar8LIZ = LIZ();
        if (c279790Ar8LIZ != null && (interfaceC1162204ZtFl1 = c279790Ar8LIZ.fl1()) != null) {
            return interfaceC1162204ZtFl1.getValue().booleanValue();
        }
        return false;
    }
}
