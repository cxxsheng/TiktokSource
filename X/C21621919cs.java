package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.enterprise.settings.EnterpriseAnchorRangeSetting;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21621919cs {
    public final C19891112lO LIZ;
    public final IBaseListFragmentPanel LIZIZ;
    public InterfaceC1657860t8P LIZJ;

    public final InterfaceC1657860t8P LJIIIZ() {
        Fragment fragment = this.LIZIZ.getFragment();
        if (this.LIZJ == null && fragment != null) {
            this.LIZJ = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, this.LIZ.LIZ);
        }
        return this.LIZJ;
    }

    public final Map<String, String> LJII() {
        HashMap map = new HashMap();
        Activity activityP = this.LIZIZ.getFeedContext().getActivityP();
        if (activityP != null && activityP.getIntent() != null) {
            Intent intent = activityP.getIntent();
            String stringExtra = intent.getStringExtra("folder_id");
            String stringExtra2 = intent.getStringExtra("folder_name");
            int intExtra = intent.getIntExtra("is_from_toast", -1);
            if (!TextUtils.isEmpty(stringExtra)) {
                map.put("folder_id", stringExtra);
                if (!TextUtils.isEmpty(stringExtra2)) {
                    map.put("folder_name", stringExtra2);
                }
            }
            if (intExtra >= 0) {
                map.put("is_from_toast", String.valueOf(intExtra));
            }
        }
        return map;
    }

    public static String LJI(Aweme aweme) {
        if (aweme.getMixInfo() != null) {
            int i = aweme.getMixInfo().mixPicType;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return "picture";
                    }
                    return "";
                }
                return "video_pic_mix";
            }
            return UGCMonitor.TYPE_VIDEO;
        }
        return "";
    }

    public static boolean LJIIJ(String str) {
        if (!"trending_author_page".equalsIgnoreCase(str) && !"trending_board_page".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public final void LJ(JSONObject jSONObject) throws JSONException {
        Activity activityP = this.LIZIZ.getFeedContext().getActivityP();
        if (activityP != null && activityP.getIntent() != null) {
            try {
                String stringExtra = activityP.getIntent().getStringExtra("comment_sticker_type");
                if (!TextUtils.isEmpty(stringExtra)) {
                    jSONObject.put("comment_sticker_type", stringExtra);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.re.im.cor4", "apvistip", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public final boolean LJFF(IBaseListFragmentPanel iBaseListFragmentPanel) {
        if (iBaseListFragmentPanel != null && iBaseListFragmentPanel.getParam() != null && iBaseListFragmentPanel.getParam().getPreviousPage() != null) {
            String previousPage = iBaseListFragmentPanel.getParam().getPreviousPage();
            if (TextUtils.equals("general_search", this.LIZ.LIZ) && (TextUtils.equals(previousPage, "compilation_play") || TextUtils.equals(previousPage, "playlist_detail"))) {
                return true;
            }
        }
        return false;
    }

    public static String LJIIJJI(Aweme aweme) {
        List<Integer> list = aweme.musicGuidanceTagList;
        if (list != null && !list.isEmpty()) {
            List<Integer> list2 = aweme.musicGuidanceTagList;
            String strRelease = "";
            if (list2.contains(1)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append("50_15000");
                strRelease = StringBuilderCache.release(sb);
            }
            if (list2.contains(2)) {
                if (strRelease.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    strRelease = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("all_15000");
                return StringBuilderCache.release(sb3);
            }
            return strRelease;
        }
        return "0";
    }

    public C21621919cs(C19891112lO c19891112lO, IBaseListFragmentPanel iBaseListFragmentPanel) {
        this.LIZ = c19891112lO;
        this.LIZIZ = iBaseListFragmentPanel;
    }

    public static void LIZ(CommonMetricsEvent commonMetricsEvent, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (aweme.isAd() && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getCreativeIdStr() != null && awemeRawAdLIZIZ.getLogExtra() != null && C861680XkR.LIZ() && aweme.isAd() && C861680XkR.LIZ()) {
            commonMetricsEvent.LIZLLL("search_result_id", awemeRawAdLIZIZ.getCreativeIdStr());
            commonMetricsEvent.LIZLLL("log_extra", awemeRawAdLIZIZ.getLogExtra());
            commonMetricsEvent.LIZLLL("value", awemeRawAdLIZIZ.getCreativeIdStr());
            commonMetricsEvent.LIZLLL("list_item_id", awemeRawAdLIZIZ.getCreativeIdStr());
            if (C877410YNk.LJIILJJIL(awemeRawAdLIZIZ)) {
                commonMetricsEvent.LIZLLL("is_other_channel", "effective_ad");
                commonMetricsEvent.LIZLLL("token_type", C877410YNk.LJIIJJI(awemeRawAdLIZIZ));
            }
            commonMetricsEvent.LIZLLL("result_source", "ad");
            if (awemeRawAdLIZIZ.getAdEventData() != null) {
                commonMetricsEvent.LIZLLL("list_result_type", awemeRawAdLIZIZ.getAdEventData().getListResultType());
            }
        }
    }

    public final void LIZIZ(CommonMetricsEvent commonMetricsEvent, Aweme aweme) {
        String dcm;
        if (aweme.getDcmInfo() == null) {
            dcm = "";
        } else {
            dcm = aweme.getDcmInfo().getDcm();
        }
        commonMetricsEvent.LIZLLL("dcm", dcm);
        IFeedViewHolder leafFeedViewHolder = this.LIZIZ.getLeafFeedViewHolder();
        if (leafFeedViewHolder != null && leafFeedViewHolder.getFeedPlayerView() != null) {
            View videoView = leafFeedViewHolder.getFeedPlayerView().getVideoView();
            if (videoView == null) {
                videoView = leafFeedViewHolder.getFeedPlayerView().getLivePlayerView();
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c70244.d0", Boolean.FALSE);
            btmItemBuilder.withView(videoView);
            commonMetricsEvent.LIZLLL("btm_id", btmSDK.obtainEventBtmParams(btmItemBuilder.build()));
        }
        AnchorInfo anchorInfo = aweme.getAnchorInfo();
        if (anchorInfo != null) {
            int[] iArr = EnterpriseAnchorRangeSetting.LIZ;
            if (EnterpriseAnchorRangeSetting.LIZ(anchorInfo.getType().intValue())) {
                commonMetricsEvent.LIZLLL("component_id", anchorInfo.getId());
            }
        }
    }

    public static void LIZJ(IFeedViewHolder iFeedViewHolder, Aweme aweme, CommonMetricsEvent commonMetricsEvent) {
        boolean z;
        Object obj;
        if (iFeedViewHolder == null) {
            return;
        }
        VideoItemParams videoItemParams = iFeedViewHolder.getVideoItemParams();
        if (iFeedViewHolder.getFeedPlayerView() != null && iFeedViewHolder.getFeedPlayerView().getContentType() == 4) {
            z = true;
        } else {
            z = false;
        }
        if (videoItemParams != null) {
            String eventType = videoItemParams.getEventType();
            boolean z2 = videoItemParams.isFeedLongVideoCardInLandscape;
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (Intrinsics.areEqual(eventType, "livesdk_co_play") && aweme != null && aweme.isCopyRightLongVideo()) {
                linkedHashMap.putAll(C2379609Dz.LJFF(aweme));
                String str = ProfileManager.VERSION;
                if (!z2) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                linkedHashMap.put("is_landscape_status", obj);
                linkedHashMap.put("enter_from", eventType);
                Gson gsonLIZ = C09E0.LIZ();
                LogPbBean logPbBean = new LogPbBean();
                logPbBean.setImprId(aweme.getRequestId());
                linkedHashMap.put("log_pb", GsonProtectorUtils.toJson(gsonLIZ, logPbBean));
                if (!z) {
                    str = "0";
                }
                linkedHashMap.put("is_replay", str);
                linkedHashMap.put("module", "");
                linkedHashMap.put("previous_page", "");
                Map mapLIZ = C2316708vi.LIZ(aweme.getAid());
                if (mapLIZ != null && !mapLIZ.isEmpty()) {
                    for (Map.Entry entry : mapLIZ.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                } else {
                    linkedHashMap.put("play_mode", LiveAudienceAvatarConfig.DEFAULT);
                }
            }
            commonMetricsEvent.appendExtraParams(linkedHashMap);
        }
    }

    public static void LIZLLL(Aweme aweme, CommonMetricsEvent commonMetricsEvent, String str) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                if (jSONObject2.has("supplier_id")) {
                    commonMetricsEvent.LIZLLL("supplier_id", JSONObjectProtectorUtils.getString(jSONObject2, "supplier_id"));
                }
                if (jSONObject2.has("product_id")) {
                    commonMetricsEvent.LIZLLL("product_id", JSONObjectProtectorUtils.getString(jSONObject2, "product_id"));
                }
                if (jSONObject2.has("previous_page")) {
                    commonMetricsEvent.LIZLLL("previous_page", JSONObjectProtectorUtils.getString(jSONObject2, "previous_page"));
                }
                if (jSONObject2.has("EVENT_ORIGIN_FEATURE")) {
                    commonMetricsEvent.LIZLLL("EVENT_ORIGIN_FEATURE", JSONObjectProtectorUtils.getString(jSONObject2, "EVENT_ORIGIN_FEATURE"));
                }
                if (C1027220cjF.LIZIZ().isCommerceVideo(str)) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    if (aweme != null && aweme.getCommerceTracker() != null) {
                        jSONObject = new JSONObject(aweme.getCommerceTracker());
                    } else {
                        jSONObject = new JSONObject();
                    }
                    Iterator<String> itKeys2 = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject2.optString(next);
                        if ("similar_card_type".equals(next) && !"trend_card".equals(strOptString)) {
                            strOptString = (aweme == null || aweme.getPromotion() == null) ? "nontaken_video" : UGCMonitor.TYPE_VIDEO;
                        }
                        commonMetricsEvent.LIZLLL(next, strOptString);
                    }
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        commonMetricsEvent.LIZLLL(next2, jSONObject.optString(next2));
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.con2.re.im.cor4", "aptra7", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final String LJIIIIZZ(CommonMetricsEvent commonMetricsEvent, IBaseListFragmentPanel iBaseListFragmentPanel, Aweme aweme) {
        if (iBaseListFragmentPanel != null && aweme != null) {
            if (Aweme.SEARCH_SOURCE_MIX.equals(aweme.getSearchFeedType())) {
                if (!TextUtils.isEmpty(aweme.getMixId())) {
                    return aweme.getMixId();
                }
                return aweme.getAid();
            }
            if (!TextUtils.isEmpty(iBaseListFragmentPanel.getParam().getCidFromSearch())) {
                return iBaseListFragmentPanel.getParam().getCidFromSearch();
            }
            if (TextUtils.equals(commonMetricsEvent.LIZJ, "others_homepage") && !TextUtils.isEmpty(commonMetricsEvent.LJJIL)) {
                return C16EO.LIZIZ(aweme);
            }
            if (!TextUtils.equals(this.LIZ.LIZ, "general_search") && !TextUtils.equals(this.LIZ.LIZ, "search_ecommerce")) {
                return iBaseListFragmentPanel.getParam().getSearchResultId();
            }
            String searchResultId = iBaseListFragmentPanel.getParam().getSearchResultId();
            if (TextUtils.isEmpty(searchResultId)) {
                searchResultId = C16EO.LIZIZ(aweme);
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (!aweme.isAd() || awemeRawAdLIZIZ == null || awemeRawAdLIZIZ.getCreativeIdStr() == null || !C861680XkR.LIZ()) {
                return searchResultId;
            }
            return awemeRawAdLIZIZ.getCreativeIdStr();
        }
        return null;
    }
}
