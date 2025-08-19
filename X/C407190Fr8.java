package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("fold_adjust_card_bundle_list")
/* renamed from: X.0Fr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407190Fr8 {

    @Group(isDefault = true)
    public static final C407200Fr9 LIZ = new C407200Fr9(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());

    public static C407200Fr9 LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C407200Fr9 c407200Fr9 = LIZ;
            C407200Fr9 c407200Fr92 = (C407200Fr9) settingsManager.getValueSafely("fold_adjust_card_bundle_list", C407200Fr9.class, c407200Fr9);
            if (c407200Fr92 != null) {
                return c407200Fr92;
            }
            return c407200Fr9;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.fol60", "li", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
