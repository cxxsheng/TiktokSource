package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsKt;

@NoCache
@SettingsKey("teen_lynx_monitor_config")
/* renamed from: X.0b96, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966370b96 {

    @Group
    public static final C966380b97 LIZ = new C966380b97(true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/lynx/kyApp/components/", "/lynx/kyApp/pages/"}), CollectionsKt__CollectionsKt.emptyList());

    public static C966380b97 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C966380b97 c966380b97 = LIZ;
        C966380b97 c966380b972 = (C966380b97) settingsManager.getValueSafely("teen_lynx_monitor_config", C966380b97.class, c966380b97);
        if (c966380b972 != null) {
            return c966380b972;
        }
        return c966380b97;
    }
}
