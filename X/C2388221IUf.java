package X;

import com.ss.android.ugc.aweme.life_service.im.nunki.CategoryFeedAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.GoodsFeedsAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.MediumFeedsAnchorInfoNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.MiniappFeedsAnchorInfoNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.MinigameFeedsAnchorInfoNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.MovieTagFeedsAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.MusicPlaylistFeedsAnchorInfoNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiAnchorGroupNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiAnchorGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiAsyncGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiAsyncGroupV7NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiComponentLogicDelayGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeAsyncGroupV5NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeDelayGroupV5NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeDelayGroupV6NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeDelayGroupV7NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeDelayGroupV8NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeGroupV5NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeGroupV6NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDegradeGroupV7NunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDelayComponentGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDelayFiveSecGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDelaySettingRequestNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiDelaySettingResponseGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiFeedBindDelayNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.NunkiQuickGroupNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.OpenPlatformFeedsAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.PoiFeedAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.PushGuideShowNunkiStrategyNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.SchoolDailyFeedsAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.ShopFeedsAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.StickerFeedsAnchorNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.UGFeedsAnchorInfoNNunkiInfo;
import com.ss.android.ugc.aweme.life_service.im.nunki.XiguaFeedAnchorNNunkiInfo;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1IUf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2388221IUf {
    public static final Map<String, InterfaceC20172313pe> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("nunki_component_logic_group", new NunkiComponentLogicDelayGroupNunkiInfo());
        linkedHashMap.put("nunki_delay_component_group", new NunkiDelayComponentGroupNunkiInfo());
        linkedHashMap.put("nunki_group_anchor", new NunkiAnchorGroupNunkiInfo());
        linkedHashMap.put("nunki_group_anchorN", new NunkiAnchorGroupNNunkiInfo());
        linkedHashMap.put("nunki_group_async", new NunkiAsyncGroupNunkiInfo());
        linkedHashMap.put("nunki_group_async_v7", new NunkiAsyncGroupV7NunkiInfo());
        linkedHashMap.put("nunki_group_biz_async_v5", new NunkiDegradeAsyncGroupV5NunkiInfo());
        linkedHashMap.put("nunki_group_biz_delay_v5", new NunkiDegradeDelayGroupV5NunkiInfo());
        linkedHashMap.put("nunki_group_biz_delay_v6", new NunkiDegradeDelayGroupV6NunkiInfo());
        linkedHashMap.put("nunki_group_biz_delay_v7", new NunkiDegradeDelayGroupV7NunkiInfo());
        linkedHashMap.put("nunki_group_biz_delay_v8", new NunkiDegradeDelayGroupV8NunkiInfo());
        linkedHashMap.put("nunki_group_degrade", new NunkiDegradeGroupNunkiInfo());
        linkedHashMap.put("nunki_group_biz_degrade_v5", new NunkiDegradeGroupV5NunkiInfo());
        linkedHashMap.put("nunki_group_biz_degrade_v6", new NunkiDegradeGroupV6NunkiInfo());
        linkedHashMap.put("nunki_group_biz_degrade_v7", new NunkiDegradeGroupV7NunkiInfo());
        linkedHashMap.put("nunki_group_delay_5000", new NunkiDelayFiveSecGroupNunkiInfo());
        linkedHashMap.put("nunki_group_setting_response", new NunkiDelaySettingResponseGroupNunkiInfo());
        linkedHashMap.put("nunki_group_feed_bind_delay", new NunkiFeedBindDelayNunkiInfo());
        linkedHashMap.put("nunki_group_quick", new NunkiQuickGroupNunkiInfo());
        linkedHashMap.put("CategoryFeedAnchorN", new CategoryFeedAnchorNNunkiInfo());
        linkedHashMap.put("GoodsFeedsAnchorN", new GoodsFeedsAnchorNNunkiInfo());
        linkedHashMap.put("MediumFeedsAnchorInfoN", new MediumFeedsAnchorInfoNNunkiInfo());
        linkedHashMap.put("MiniappFeedsAnchorInfoN", new MiniappFeedsAnchorInfoNNunkiInfo());
        linkedHashMap.put("MinigameFeedsAnchorInfoN", new MinigameFeedsAnchorInfoNNunkiInfo());
        linkedHashMap.put("MovieTagFeedsAnchorN", new MovieTagFeedsAnchorNNunkiInfo());
        linkedHashMap.put("MusicPlaylistFeedsAnchorInfoN", new MusicPlaylistFeedsAnchorInfoNNunkiInfo());
        linkedHashMap.put("setting_response_delay", new NunkiDelaySettingRequestNunkiInfo());
        linkedHashMap.put("OpenPlatformFeedsAnchorN", new OpenPlatformFeedsAnchorNNunkiInfo());
        linkedHashMap.put("PoiFeedAnchorN", new PoiFeedAnchorNNunkiInfo());
        linkedHashMap.put("nunki_push_guide_show", new PushGuideShowNunkiStrategyNunkiInfo());
        linkedHashMap.put("SchoolDailyFeedsAnchorN", new SchoolDailyFeedsAnchorNNunkiInfo());
        linkedHashMap.put("ShopFeedsAnchorN", new ShopFeedsAnchorNNunkiInfo());
        linkedHashMap.put("StickerFeedsAnchorN", new StickerFeedsAnchorNNunkiInfo());
        linkedHashMap.put("UGFeedsAnchorInfoN", new UGFeedsAnchorInfoNNunkiInfo());
        linkedHashMap.put("XiguaFeedAnchorN", new XiguaFeedAnchorNNunkiInfo());
    }
}
