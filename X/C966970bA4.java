package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;

@SettingsKey("bdp_stark_user_transfer_config")
/* renamed from: X.0bA4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966970bA4 {

    @Group
    public static final C966960bA3 LIZ;
    public static final C966960bA3 LIZIZ;

    static {
        C966960bA3 c966960bA3 = new C966960bA3(false, new ArrayList(), new ArrayList());
        LIZ = c966960bA3;
        LIZIZ = (C966960bA3) SettingsManager.getInstance().getValueSafely("bdp_stark_user_transfer_config", C966960bA3.class, c966960bA3);
    }
}
