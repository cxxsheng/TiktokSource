package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.settings.SearchMultiColumnTipsConfig;

@SettingsKey("general_search_double_column_tips")
/* renamed from: X.0gby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176470gby {
    public static final SearchMultiColumnTipsConfig LIZ;

    static {
        SearchMultiColumnTipsConfig searchMultiColumnTipsConfig = new SearchMultiColumnTipsConfig(1.0f, 0.017f, 10, 0, -1);
        SearchMultiColumnTipsConfig searchMultiColumnTipsConfig2 = (SearchMultiColumnTipsConfig) SettingsManager.getInstance().getValueSafely("general_search_double_column_tips", SearchMultiColumnTipsConfig.class, searchMultiColumnTipsConfig);
        if (searchMultiColumnTipsConfig2 != null) {
            searchMultiColumnTipsConfig = searchMultiColumnTipsConfig2;
        }
        LIZ = searchMultiColumnTipsConfig;
    }
}
