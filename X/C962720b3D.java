package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("teen_push_intercept_config")
/* renamed from: X.0b3D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962720b3D {

    @Group
    public static final C958810awu LIZ;

    static {
        C958810awu c958810awu = (C958810awu) SettingsManager.getInstance().getValueSafely("teen_push_intercept_config", C958810awu.class, LIZ);
        if (c958810awu == null) {
            c958810awu = new C958810awu(1200, 480);
        }
        LIZ = c958810awu;
    }
}
