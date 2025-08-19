package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.example.ug.explore.api.experiment.SearchWidgetStyleV2DefaultData;

@SettingsKey("search_widget_style_v2_default_data_settings")
/* renamed from: X.0f6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118700f6n {
    public static final SearchWidgetStyleV2DefaultData LIZ;

    static {
        SearchWidgetStyleV2DefaultData searchWidgetStyleV2DefaultData = new SearchWidgetStyleV2DefaultData();
        SearchWidgetStyleV2DefaultData searchWidgetStyleV2DefaultData2 = (SearchWidgetStyleV2DefaultData) SettingsManager.getInstance().getValueSafely("search_widget_style_v2_default_data_settings", SearchWidgetStyleV2DefaultData.class, searchWidgetStyleV2DefaultData);
        if (searchWidgetStyleV2DefaultData2 != null) {
            searchWidgetStyleV2DefaultData = searchWidgetStyleV2DefaultData2;
        }
        LIZ = searchWidgetStyleV2DefaultData;
    }
}
