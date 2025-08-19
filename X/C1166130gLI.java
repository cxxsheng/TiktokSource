package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.jvm.JvmStatic;

@SettingsKey("ec_search_btm_config")
/* renamed from: X.0gLI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166130gLI {

    @Group(isDefault = true, value = "默认空")
    public static final C1166120gLH[] LIZ = new C1166120gLH[0];

    @JvmStatic
    public static final C1166120gLH[] LIZIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1166120gLH[] c1166120gLHArr = LIZ;
        C1166120gLH[] c1166120gLHArr2 = (C1166120gLH[]) settingsManager.getValueSafely("ec_search_btm_config", C1166120gLH[].class, c1166120gLHArr);
        if (c1166120gLHArr2 != null) {
            return c1166120gLHArr2;
        }
        return c1166120gLHArr;
    }

    public static C1175110gZm LIZ(String str) {
        for (C1166120gLH c1166120gLH : LIZIZ()) {
            List<String> listLIZ = c1166120gLH.LIZ();
            if (listLIZ != null && listLIZ.contains(str)) {
                C1166140gLJ c1166140gLJLIZIZ = c1166120gLH.LIZIZ();
                if (c1166140gLJLIZIZ == null) {
                    return null;
                }
                return c1166140gLJLIZIZ.LIZIZ();
            }
        }
        return null;
    }
}
