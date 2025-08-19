package X;

import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdLokiJsbUseXBridgeSetting;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiGetNativeItemMethod;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiRegisterPlayerProgress;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiSlidesPlayProgressMethod;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0qnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1568020qnV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final Map<String, Class<? extends InterfaceC1519340pWz>> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((Boolean) FeedAdLokiJsbUseXBridgeSetting.LIZ.getValue()).booleanValue()) {
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("adInfo", C1512490pLw.class), TuplesKt.to("getVideoProgressTime", C1573550qwQ.class), TuplesKt.to("getAdUserProfile", C1550830qLm.class), TuplesKt.to("appInfo", C1501750p4c.class), TuplesKt.to("getVideoShowTime", C1522650pcK.class), TuplesKt.to("uniUserInfo", C1017360cTL.class), TuplesKt.to("followUser", C116K.class), TuplesKt.to("login", C1542820q8r.class), TuplesKt.to("x.getSettings", C1017260cTB.class), TuplesKt.to("hideNativeInfoArea", C1567980qnR.class), TuplesKt.to("showNativeInfoArea", C1568000qnT.class), TuplesKt.to("videoPlayControl", C1506310pBy.class), TuplesKt.to("x.setUserDomainStorageItem", C1564040qh5.class), TuplesKt.to("x.getUserDomainStorageItem", C1564050qh6.class), TuplesKt.to("x.removeUserDomainStorageItem", C1564030qh4.class), TuplesKt.to("feed_long_press_panel", C1568360qo3.class), TuplesKt.to("feed_fullscreen_image_show", C1568250qns.class), TuplesKt.to("feed_video_playback_time_add_observer", LokiRegisterPlayerProgress.class), TuplesKt.to("feed_interactive_area_control", C1568960qp1.class), TuplesKt.to("feed_visible_status", C1568210qno.class), TuplesKt.to("openAdPage", C1568330qo0.class), TuplesKt.to("feed_double_click", C1568370qo4.class), TuplesKt.to("topViewIsShowing", C1017410cTQ.class), TuplesKt.to("prerender_transition_egg", C1568070qna.class), TuplesKt.to("play_transition_egg", C1568050qnY.class), TuplesKt.to("control_alpha_video", C1568100qnd.class), TuplesKt.to("loki_component_status", C1568390qo6.class), TuplesKt.to("dislike_and_delete_video", C1568130qng.class), TuplesKt.to("setNativeItem", C1017380cTN.class), TuplesKt.to("getFeedRoomInfo", C193H.class), TuplesKt.to("cardClick", C1566430qkw.class), TuplesKt.to("cardStatus", C1567860qnF.class), TuplesKt.to("hideLivePreviewInfo", C1568680qoZ.class), TuplesKt.to("setCard", C1558400qXz.class), TuplesKt.to("showLivePreviewInfo", C1568710qoc.class), TuplesKt.to("getNativeItem", LokiGetNativeItemMethod.class), TuplesKt.to("diggUser", C1568160qnj.class), TuplesKt.to("slidesVideoSwitch", C1665130tK8.class), TuplesKt.to("slides_video_playback_time_add_observer", LokiSlidesPlayProgressMethod.class), TuplesKt.to("playable_video_preload_task_add", C1569280qpX.class), TuplesKt.to("playable_video_preload_task_cancel", C1569260qpV.class), TuplesKt.to("subviewFramesInLynxView", C1567910qnK.class), TuplesKt.to("keepCleanMode", C1568790qok.class)));
            linkedHashMap.put("feedLearnMoreButtonClick", C1567690qmy.class);
            linkedHashMap.put("openLightLandingPage", C1552950qPC.class);
            linkedHashMap.put("openPopup", C1553340qPp.class);
            linkedHashMap.put("anchorClick", C1568830qoo.class);
            linkedHashMap.put("sendAdLog", C1555460qTF.class);
            linkedHashMap.put("sendLogV3", C1504550p98.class);
            linkedHashMap.put("subscribe_app_ad", C1568580qoP.class);
            linkedHashMap.put("download_app_ad", C1568440qoB.class);
            linkedHashMap.put("unsubscribe_app_ad", C1568570qoO.class);
            linkedHashMap.put("cancel_download_app_ad", C1568450qoC.class);
            linkedHashMap.put("get_download_pause_task", C1568550qoM.class);
            linkedHashMap.put("get_downloading_task", C1568560qoN.class);
            linkedHashMap.put("get_install_status", C1568520qoJ.class);
            linkedHashMap.put("download_order", C1568500qoH.class);
            linkedHashMap.put("ad_download_list", C1568460qoD.class);
        }
        return linkedHashMap;
    }
}
