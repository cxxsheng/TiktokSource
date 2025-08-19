package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import kotlin.ranges.RangesKt___RangesKt;

@SettingsKey("search_general_waterfall_auto_play_config")
/* renamed from: X.0YbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881600YbT {
    public static final int LIZ;
    public static final int LIZIZ;
    public static final C881590YbS LIZJ;

    static {
        C881590YbS c881590YbS = new C881590YbS(0, null, null, null, null);
        C881590YbS c881590YbS2 = (C881590YbS) SettingsManager.getInstance().getValueSafely("search_general_waterfall_auto_play_config", C881590YbS.class, c881590YbS);
        if (c881590YbS2 != null) {
            c881590YbS = c881590YbS2;
        }
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfigLIZIZ = c881590YbS.LIZIZ();
        if (searchCommodityAutoPlayConfigLIZIZ != null) {
            C850710XIs.LIZ(searchCommodityAutoPlayConfigLIZIZ.getFocusAreaTop());
            LIZ = (int) C850710XIs.LIZ(searchCommodityAutoPlayConfigLIZIZ.getFocusAreaBottom());
            LIZIZ = RangesKt___RangesKt.coerceAtLeast(LIZIZ, (int) C850710XIs.LIZ(searchCommodityAutoPlayConfigLIZIZ.getRightFirstVerticalVariant()));
            if (searchCommodityAutoPlayConfigLIZIZ.getAutoPlaySession() < 1000) {
                searchCommodityAutoPlayConfigLIZIZ.setAutoPlaySession(searchCommodityAutoPlayConfigLIZIZ.getAutoPlaySession() * 1000);
            }
        }
        LIZJ = c881590YbS;
    }
}
