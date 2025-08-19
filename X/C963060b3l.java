package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;

@SettingsKey("im_reduce_recommend_confirm_description")
/* renamed from: X.0b3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963060b3l {

    @Group
    public static final C958980axB LIZ = new C958980axB(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11483e), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11483b), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1145ca));

    public static C958980axB LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C958980axB c958980axB = LIZ;
        C958980axB c958980axB2 = (C958980axB) settingsManager.getValueSafely("im_reduce_recommend_confirm_description", C958980axB.class, c958980axB);
        if (c958980axB2 != null) {
            return c958980axB2;
        }
        return c958980axB;
    }
}
