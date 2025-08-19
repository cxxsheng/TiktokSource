package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.feed.older_guide.OlderGuideSetting;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("older_interactive_guide")
/* renamed from: X.1Dlm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269631Dlm {

    @Group
    public static final OlderGuideSetting LIZ = new OlderGuideSetting(86400, C2269551Dle.LIZ, 7, 5, CollectionsKt__CollectionsKt.emptyList());

    public static OlderGuideSetting LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        OlderGuideSetting olderGuideSetting = LIZ;
        OlderGuideSetting olderGuideSetting2 = (OlderGuideSetting) settingsManager.getValueSafely("older_interactive_guide", OlderGuideSetting.class, olderGuideSetting);
        if (olderGuideSetting2 != null) {
            return olderGuideSetting2;
        }
        return olderGuideSetting;
    }
}
