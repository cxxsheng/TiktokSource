package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.discover.settings.SearchEnterFrom2HistoryKeySettings;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("search_custom_history_keys")
/* renamed from: X.01hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C447501hu {

    @Group(isDefault = true)
    public static final Set<String> LIZ = SetsKt__SetsKt.mutableSetOf("search_order_center_mix_activity");

    @JvmStatic
    public static final Set<String> LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        Set<String> set = LIZ;
        Set<String> set2 = (Set) settingsManager.getValueSafely("search_custom_history_keys", Set.class, set);
        if (set2 != null) {
            set = set2;
        }
        set.addAll(SearchEnterFrom2HistoryKeySettings.LIZ().values());
        return set;
    }
}
