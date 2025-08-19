package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("pitaya_general_settings")
/* renamed from: X.0faT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137100faT {

    @Group(isDefault = true, value = "默认无配置")
    public static final C1137090faS LIZ = C1137090faS.LIZIZ;

    public static C1137090faS LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C1137090faS c1137090faS = LIZ;
        C1137090faS c1137090faS2 = (C1137090faS) aBManager.getValueSafely(true, "pitaya_general_settings", 31744, C1137090faS.class, c1137090faS);
        if (c1137090faS2 != null) {
            return c1137090faS2;
        }
        return c1137090faS;
    }
}
