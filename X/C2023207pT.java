package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("hp_activity_tab_optimize")
/* renamed from: X.07pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2023207pT {

    @Group(isDefault = true, value = "线上对照")
    public static final C2023107pS LIZ = new C2023107pS(0, 0);
    public static C2023107pS LIZIZ;

    @JvmStatic
    public static final boolean LIZ() {
        Integer numLIZIZ;
        C2023107pS c2023107pS = LIZIZ;
        if (c2023107pS == null) {
            c2023107pS = (C2023107pS) SettingsManager.getInstance().getValueSafely("hp_activity_tab_optimize", C2023107pS.class, LIZ);
            LIZIZ = c2023107pS;
        }
        if (c2023107pS == null || (numLIZIZ = c2023107pS.LIZIZ()) == null || numLIZIZ.intValue() <= 0) {
            return false;
        }
        return true;
    }
}
