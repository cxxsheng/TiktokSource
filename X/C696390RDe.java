package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("studio_optim_sidebar_list")
/* renamed from: X.0RDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696390RDe {

    @Group(isDefault = true)
    public static final C696380RDd LIZ = new C696380RDd(null, null, null, null, null, null);

    public static C696380RDd LIZ() {
        return (C696380RDd) SettingsManager.getInstance().getValueSafely("studio_optim_sidebar_list", C696380RDd.class, LIZ);
    }
}
