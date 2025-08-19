package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.xbridge.XReadableMap;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.ShareScreenShotResultEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageShowEvent;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207800hQV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Fragment fragment, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_share_cancel");
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        searchAiPageClickEvent.LJJJLL(str);
        searchAiPageClickEvent.LJLJLLL("ai_chat_share_page");
        searchAiPageClickEvent.LJJIIZ(C897670Z3i.LIZ(fragment, "a1128.b91781.c11472.d240157"));
        searchAiPageClickEvent.post();
    }

    public static void LIZJ(String enterFrom, String str, PageFinder pageFinder) {
        Map<String, Object> mapCreateReportParams;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        searchAiPageClickEvent.LJLJL("click_close");
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        searchAiPageClickEvent.LJJJLL(str);
        searchAiPageClickEvent.LJLJLLL("ai_chat_share_page");
        if (pageFinder != null) {
            mapCreateReportParams = BtmSDK.INSTANCE.createReportParams("a1128.b91781.c18989.d57484", pageFinder);
        } else {
            mapCreateReportParams = null;
        }
        searchAiPageClickEvent.LJJIIZ(mapCreateReportParams);
        searchAiPageClickEvent.post();
    }

    public static void LIZLLL(String enterFrom, String str, PageFinder pageFinder) {
        Map<String, Object> mapCreateReportParams;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        SearchAiPageShowEvent searchAiPageShowEvent = new SearchAiPageShowEvent();
        searchAiPageShowEvent.LJJIJIIJI(enterFrom);
        searchAiPageShowEvent.LJJJLL(str);
        searchAiPageShowEvent.LJLJLLL("ai_chat_share_page");
        if (pageFinder != null) {
            mapCreateReportParams = BtmSDK.INSTANCE.createReportParams("a1128.b91781.c18989.d0", pageFinder);
        } else {
            mapCreateReportParams = null;
        }
        searchAiPageShowEvent.LJJIIZ(mapCreateReportParams);
        searchAiPageShowEvent.post();
    }

    public static void LIZIZ(String enterFrom, String channelKey, String str, PageFinder pageFinder) {
        String str2;
        Map<String, Object> mapCreateReportParams;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        SearchAiPageClickEvent searchAiPageClickEvent = new SearchAiPageClickEvent();
        ChannelKey channelKey2 = ChannelKey.copyLink;
        String str3 = "";
        if (Intrinsics.areEqual(channelKey, channelKey2.getValue())) {
            str2 = "share_url";
        } else if (Intrinsics.areEqual(channelKey, ChannelKey.qrCode.getValue())) {
            str2 = "generate_image";
        } else if (!Intrinsics.areEqual(channelKey, ChannelKey.chat_merge.getValue())) {
            str2 = "";
        } else {
            str2 = "aweme_friends";
        }
        searchAiPageClickEvent.LJLJL(str2);
        searchAiPageClickEvent.LJJIJIIJI(enterFrom);
        searchAiPageClickEvent.LJJJLL(str);
        searchAiPageClickEvent.LJLJLLL("ai_chat_share_page");
        if (pageFinder != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            if (Intrinsics.areEqual(channelKey, channelKey2.getValue())) {
                str3 = "a1128.b91781.c18989.d152087";
            } else if (Intrinsics.areEqual(channelKey, ChannelKey.qrCode.getValue())) {
                str3 = "a1128.b91781.c18989.d43489";
            } else if (Intrinsics.areEqual(channelKey, ChannelKey.chat_merge.getValue())) {
                str3 = "a1128.b91781.c18989.d06525";
            }
            mapCreateReportParams = btmSDK.createReportParams(str3, pageFinder);
        } else {
            mapCreateReportParams = null;
        }
        searchAiPageClickEvent.LJJIIZ(mapCreateReportParams);
        searchAiPageClickEvent.post();
    }

    public static void LJ(int i, String str, C1219690hjg c1219690hjg, Map map, PageFinder pageFinder) {
        Map<String, Object> mapCreateReportParams;
        String string;
        String string2;
        String string3;
        String string4;
        XReadableMap xReadableMap;
        String string5;
        XReadableMap xReadableMap2;
        XReadableMap xReadableMap3;
        XReadableMap xReadableMap4;
        XReadableMap xReadableMap5;
        ShareScreenShotResultEvent shareScreenShotResultEvent = new ShareScreenShotResultEvent();
        shareScreenShotResultEvent.LJJI("page_name", "ai_chat_share_page");
        Intrinsics.checkNotNull(shareScreenShotResultEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.SearchAiTechEvent");
        shareScreenShotResultEvent.LJJI("result", String.valueOf(i));
        shareScreenShotResultEvent.LJJI("search_hash", str);
        if (pageFinder != null) {
            mapCreateReportParams = BtmSDK.INSTANCE.createReportParams("a1128.b91781.c18989.d43489", pageFinder);
        } else {
            mapCreateReportParams = null;
        }
        shareScreenShotResultEvent.LJJIIZ(mapCreateReportParams);
        String str2 = "";
        if (c1219690hjg == null || (xReadableMap5 = c1219690hjg.LJI) == null || (string = xReadableMap5.getString("api_cost")) == null) {
            string = "";
        }
        shareScreenShotResultEvent.LJJI("h5_api_cost", string);
        if (c1219690hjg == null || (xReadableMap4 = c1219690hjg.LJI) == null || (string2 = xReadableMap4.getString("total_time")) == null) {
            string2 = "";
        }
        shareScreenShotResultEvent.LJJI("h5_total_time", string2);
        if (c1219690hjg == null || (xReadableMap3 = c1219690hjg.LJI) == null || (string3 = xReadableMap3.getString("message")) == null) {
            string3 = "";
        }
        shareScreenShotResultEvent.LJJI("h5_message", string3);
        if (c1219690hjg == null || (xReadableMap2 = c1219690hjg.LJI) == null || (string4 = xReadableMap2.getString("render_time")) == null) {
            string4 = "";
        }
        shareScreenShotResultEvent.LJJI("h5_render_time", string4);
        if (c1219690hjg != null && (xReadableMap = c1219690hjg.LJI) != null && (string5 = xReadableMap.getString("api_prefetch_cost")) != null) {
            str2 = string5;
        }
        shareScreenShotResultEvent.LJJI("h5_api_prefetch_cost", str2);
        if (map != null) {
            shareScreenShotResultEvent.appendExtraParams(map);
        }
        shareScreenShotResultEvent.post();
    }
}
