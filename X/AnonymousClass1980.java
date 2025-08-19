package X;

import Y.ACallableS1S2300000_22;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commercialize.anchors.api.AnchorServiceProvider;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedLiveMobAsync;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.playable.interactive.service.InteractivePlayableServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiAnchorInfoExtra;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTradeGoodsLifeComment;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1980, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1980 {
    public static final AnonymousClass1980 LIZ = new AnonymousClass1980();

    @JvmStatic
    public static final String LJIIJ(int i) {
        if (i == 2) {
            return "draw_ad";
        }
        if (i == 3) {
            return "background_ad";
        }
        if (i == 6) {
            return "comment_end_ad";
        }
        if (i == 8) {
            return "homepage_ad";
        }
        if (i == 70) {
            return "fallfeed_ad";
        }
        switch (i) {
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return "background_ad";
            default:
                switch (i) {
                    case 19:
                    case 20:
                    case 21:
                        return "background_ad";
                    default:
                        return null;
                }
        }
    }

    public static boolean LJLIIL() {
        if (SplashAdServices.LJII().LJ()) {
            return false;
        }
        SplashAdServices.LJII().LJII();
        return true;
    }

    @JvmStatic
    public static final long LJIJI(AwemeRawAd awemeRawAd) {
        Long groupId;
        if (awemeRawAd != null && (groupId = awemeRawAd.getGroupId()) != null) {
            return groupId.longValue();
        }
        return 0L;
    }

    @JvmStatic
    public static final Map<String, String> LJIIIZ(Map<String, ? extends Object> map) {
        HashMap map2 = new HashMap();
        map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        return map2;
    }

    @JvmStatic
    public static final String LJIIJJI(AwemeRawAd awemeRawAd) {
        Long creativeId;
        String string;
        if (awemeRawAd == null || (creativeId = awemeRawAd.getCreativeId()) == null || (string = creativeId.toString()) == null) {
            return "0";
        }
        return string;
    }

    @JvmStatic
    public static final long LJIJ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return 0L;
        }
        return LJIJI(awemeRawAdLIZIZ);
    }

    public static boolean LJIJJLI(Aweme aweme) {
        if (aweme != null && aweme.isAd() && aweme.isLive() && !LJIL(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LJIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHardAd()) {
            return true;
        }
        return false;
    }

    public static boolean LJJI(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        List<ImageUrlStruct> list = null;
        if (aweme != null) {
            list = aweme.images;
        }
        if (list == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.searchAlbumParams == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LJJLIIIJJIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("homepage_ad", awemeRawAdLIZIZ, "otherclick", null);
        c19818112ZcLJ.LJII(MiPushMessage.KEY_TITLE);
        c19818112ZcLJ.LJIIIZ();
    }

    public static HashMap LIZ(Aweme aweme) {
        SimplePromotion promotion;
        if (aweme != null && (promotion = aweme.getPromotion()) != null) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map2.put("commodity_id", promotion.getPromotionId());
            map2.put("commodity_type", Integer.valueOf(promotion.getPromotionSource()));
            map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map2));
            return map;
        }
        return null;
    }

    public static void LJLIIIL(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!C1975207hj.LIZ(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return;
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
    }

    @JvmStatic
    public static final JSONObject LJIIL(Context context, Aweme aweme) {
        LIZ.getClass();
        return LJIILJJIL(context, aweme, null, false);
    }

    public static boolean LJJ(Context context, Aweme aweme) {
        if (context != null && aweme != null) {
            return aweme.isAd();
        }
        return false;
    }

    @JvmStatic
    public static final void LJJIJIL(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = LIZ;
        JSONObject jSONObjectLJIIL = LJIIL(context, aweme);
        anonymousClass1980.getClass();
        LJJLIL(context, aweme, "click_button", jSONObjectLJIIL);
    }

    @JvmStatic
    public static final void LJJIL(Context context, Aweme aweme) {
        AnonymousClass1980 anonymousClass1980 = LIZ;
        JSONObject jSONObjectLJIIL = LJIIL(context, aweme);
        anonymousClass1980.getClass();
        LJJLJLI(context, aweme, "load_fail", jSONObjectLJIIL);
    }

    @JvmStatic
    public static final void LJJJJZ(Context context, Aweme aweme) {
        onRawAdEvent(context, "click_form", aweme, LJIIL(context, aweme));
    }

    @JvmStatic
    public static final void LJJJLZIJ(Context context, Aweme aweme) {
        onRawAdEvent(context, "click_call", aweme, LJIIL(context, aweme));
    }

    @JvmStatic
    public static final void LJJIZ(Context context, Aweme aweme) {
        LIZ.getClass();
        onRawAdEvent(context, "click_message", aweme, LJIILJJIL(context, aweme, null, false));
    }

    @JvmStatic
    public static final void LJJJZ(Context context, Aweme aweme) {
        onRawAdEvent(context, "share", aweme, LJIILIIL(context, aweme, "share_sign"));
        SplashAdServices.getSplashAdService().LJIIJ(aweme, "draw_ad", "topview_splash_share", null, null);
    }

    @JvmStatic
    public static final void LJJLI(Context context, Aweme aweme) {
        HashMap map = new HashMap();
        map.put("render_type", "lynx");
        onRawAdEvent(context, "open_url_h5", aweme, LJIILJJIL(context, aweme, LJIIIZ(map), false));
    }

    public static void LJLI(Aweme aweme, Map map) {
        if (aweme != null && aweme.isMultiImage() && LJIL(aweme)) {
            ((HashMap) map).put("image_list", Integer.valueOf(C1672940tWj.LIZ));
        }
    }

    public static void LJ(JSONObject jSONObject, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String microAppId;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (microAppId = awemeRawAdLIZIZ.getMicroAppId()) != null && microAppId.length() != 0) {
            try {
                jSONObject.put("mp_id", microAppId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "apmpexd", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    @JvmStatic
    public static final void LJJII(Context context, Aweme aweme) throws JSONException {
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("click_type", "play");
            map.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "ladduabut", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJJJJIZL(context, aweme, "button", map);
    }

    @JvmStatic
    public static final void LJJIJLIJ(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        AnonymousClass1980 anonymousClass1980 = LIZ;
        JSONObject jSONObjectLJIILIIL = LJIILIIL(context, aweme, "button");
        anonymousClass1980.getClass();
        LJJLIL(context, aweme, "replay", jSONObjectLJIILIIL);
        if (!C1975207hj.LIZ(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return;
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("play", awemeRawAdLIZIZ.getPlayTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
    }

    public static void LIZIZ(JSONObject jSONObject, Aweme aweme) throws JSONException {
        StyleTemplate styleTemplate;
        Map<String, ComponentData> componentDataMap;
        ComponentData componentData;
        if (aweme != null) {
            try {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get("1256")) != null) {
                    AdALogHelper.LJIIIIZZ("Spider_Mannor_SDK_Info", "mask click component_id = " + componentData.getId());
                    jSONObject.put("component_id", componentData.getId());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "apcom2id", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
    }

    public static void LIZJ(JSONObject jSONObject, Aweme aweme) {
        if (aweme == null) {
            return;
        }
        try {
            User author = aweme.getAuthor();
            if (author != null) {
                jSONObject.put("author_id", author.getUid());
                jSONObject.put("anchor_id", author.getUid());
                long id = author.roomId;
                if (id == 0 && aweme.getLiveRoom() != null) {
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null) {
                        id = liveRoom.getId();
                    } else {
                        return;
                    }
                }
                if (id != 0) {
                    jSONObject.put("room_id", String.valueOf(id));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "aplivadex", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public static void LIZLLL(JSONObject jSONObject, Aweme aweme) {
        String extra;
        String spuId;
        PoiAnchorInfoExtra poiAnchorInfoExtra;
        if (aweme == null) {
            return;
        }
        try {
            jSONObject.put("group_id", aweme.getGroupIdForMob());
            jSONObject.put("author_id", aweme.getAuthorUid());
            PoiStruct poiStruct = aweme.getPoiStruct();
            if (poiStruct != null) {
                jSONObject.put("poi_id", poiStruct.poiId);
                PoiExtJsonStruct poiExtJsonStruct = poiStruct.poiJsonStruct;
                if (poiExtJsonStruct != null && (poiAnchorInfoExtra = poiExtJsonStruct.getPoiAnchorInfoExtra()) != null) {
                    jSONObject.put("groupon_id", poiAnchorInfoExtra.getBizId());
                }
            }
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) C345870DaQ.LIZIZ.LIZ.fromJson(extra, PoiTradeGoodsLifeComment.class);
                    if (poiTradeGoodsLifeComment != null) {
                        spuId = poiTradeGoodsLifeComment.getSpuId();
                    } else {
                        spuId = null;
                    }
                    jSONObject.put("groupon_id", spuId);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "aploclifex", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "aploclifex", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2);
        }
    }

    @JvmStatic
    public static final Map<String, String> LJIIIIZZ(int i, Aweme aweme) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("play_order", Integer.valueOf(i));
        LIZ.getClass();
        LJLI(aweme, map2);
        if (aweme != null && aweme.isMultiImage() && LJIL(aweme)) {
            map.put("refer", "image");
            map.put("duration", String.valueOf(C1672940tWj.LIZ()));
        }
        map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map2));
        return map;
    }

    @JvmStatic
    public static final void LJJIII(Context context, Aweme aweme) throws JSONException {
        LIZ.getClass();
        if (LJJ(context, aweme) && C1975207hj.LIZ(aweme)) {
            AwemeRawAd awemeRawAdLIZIZ = null;
            JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, null, true);
            try {
                jSONObjectLJIILJJIL.put("refer", "feed_endbar");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "ladfebotbarrea1ticl", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            onV1AdEvent(context, "draw_ad", "click", jSONObjectLJIILJJIL, awemeRawAdLIZIZ, (Aweme) null);
            LIZ.getClass();
            LJLIIIL(aweme);
        }
    }

    @JvmStatic
    public static final void LJJJJ(Context context, Aweme aweme) {
        String openUrl;
        InterfaceC1557730qWu interfaceC1557730qWuLIZ;
        onRawAdEvent(context, "click_button", aweme, LJIIL(context, aweme));
        if (aweme != null) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 24 && awemeRawAdLIZIZ.getExternalAction() == 182) {
                onRawAdEvent(context, "click_cart", aweme, LJIIL(context, aweme));
                onRawAdEvent(context, "shopping_click", aweme, LJIIL(context, aweme));
            }
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                if (awemeRawAdLIZIZ != null) {
                    openUrl = awemeRawAdLIZIZ.getOpenUrl();
                } else {
                    openUrl = null;
                }
                if (iLiveOuterServiceLLLLLLIL.LLJJIJI(openUrl) && (interfaceC1557730qWuLIZ = AnchorServiceProvider.LIZ()) != null) {
                    interfaceC1557730qWuLIZ.logGamePromoteMonitor("livesdk_game_promote_user_btn_click", aweme);
                }
            }
        }
    }

    public static void LJJZZIII(Map map, JSONObject jSONObject) {
        if (map == null || map.isEmpty()) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!(value instanceof String) || !TextUtils.isEmpty((String) value)) {
                    if (!(value instanceof Long) || !Intrinsics.areEqual(value, (Object) 0L)) {
                        jSONObjectOptJSONObject.put(str, value);
                    }
                }
            }
            if (jSONObjectOptJSONObject.length() > 0) {
                jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "puadexd", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LJJIFFI(Context context, Aweme aweme, String str) {
        if (!CommonAdDataBaseUtils.LJJJJL(aweme)) {
            return;
        }
        LIZ.getClass();
        LJJLJ(context, str, "click_cart", aweme, LJIILJJIL(context, aweme, LIZ(aweme), false));
    }

    public static void LJFF(int i, long j, JSONObject jSONObject) {
        int i2;
        if (i > 0 && j > 0) {
            i2 = 100;
            try {
                int i3 = (int) ((j * 100) / i);
                if (i3 <= 100) {
                    i2 = i3;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.log.fee", "apviper8", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        } else {
            i2 = 0;
        }
        jSONObject.put("percent", i2);
    }

    @JvmStatic
    public static final JSONObject LJIILIIL(Context context, Aweme aweme, String str) {
        LIZ.getClass();
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, null, false);
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectLJIILJJIL.put("refer", str);
                return jSONObjectLJIILJJIL;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObjectLJIILJJIL;
    }

    public static JSONObject LJIILL(Context context, Aweme aweme, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (LJJ(context, aweme)) {
            String logExtra = null;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                try {
                    logExtra = awemeRawAdLIZIZ.getLogExtra();
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
            LJL(context, logExtra, jSONObject);
            return jSONObject;
        }
        return jSONObject;
    }

    public static JSONObject LJIJJ(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("refer", str);
            }
            jSONObject.put("log_extra", str2);
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            if (str3 == null) {
                str3 = "";
            }
            C21403418ij.LIZLLL(str3, jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gseaext1j", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final void LJJIJIIJIL(Context context, AwemeRawAd awemeRawAd, String str) throws JSONException {
        if (awemeRawAd == null) {
            return;
        }
        AnonymousClass1980 anonymousClass1980 = LIZ;
        String creativeIdStr = awemeRawAd.getCreativeIdStr();
        String logExtra = awemeRawAd.getLogExtra();
        anonymousClass1980.getClass();
        LJJIJIIJI(context, "click", creativeIdStr, str, logExtra);
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }

    @JvmStatic
    public static final void LJJJ(Context context, Aweme aweme, int i) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map2.put("filter_reason", Integer.valueOf(i));
        map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map2));
        onRawAdEvent(context, "item_repeat", aweme, LJIILJJIL(context, aweme, map, false));
    }

    @JvmStatic
    public static final void LJJJJJ(Context context, AwemeRawAd awemeRawAd, String str) {
        LIZ.getClass();
        JSONObject jSONObjectLJIIZILJ = LJIIZILJ(context, awemeRawAd, true, null);
        if (str != null) {
            try {
                jSONObjectLJIIZILJ.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadcl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        onRawAdEvent(context, "click", awemeRawAd, jSONObjectLJIIZILJ);
        if (awemeRawAd == null) {
            return;
        }
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }

    @JvmStatic
    public static final JSONObject LJL(Context context, String str, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("log_extra", str);
            }
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            if (context != null) {
                String networkAccessTypeWithCert = NetworkUtils.getNetworkAccessTypeWithCert(context, TokenCert.Companion.with("bpea-commercialize_log_FeedRawAdLogUtils"));
                if (!StringUtils.isEmpty(networkAccessTypeWithCert)) {
                    jSONObject.put("nt", networkAccessTypeWithCert);
                    return jSONObject;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "pucomext1", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final void onRawAdHideAppEvent(Context context, AwemeRawAd awemeRawAd, String str) {
        LIZ.getClass();
        if (context == null || awemeRawAd == null || TextUtils.isEmpty(str)) {
            return;
        }
        onV1AdEvent(context, str, "hide_app", LJIIZILJ(context, awemeRawAd, false, null), awemeRawAd, (Aweme) null);
    }

    public static JSONObject LJII(Aweme aweme, JSONObject jSONObject, long j) throws JSONException {
        Object flexOriginInstance;
        IRoom liveRoom;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            HashMap map = new HashMap();
            if (CommonAdDataBaseUtils.LJJLIIIJLJLI(aweme)) {
                Room room = null;
                if (aweme == null || (liveRoom = aweme.getLiveRoom()) == null) {
                    flexOriginInstance = null;
                } else {
                    flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(liveRoom);
                }
                if (flexOriginInstance instanceof Room) {
                    room = (Room) flexOriginInstance;
                }
                if (room != null) {
                    map.put("anchor_id", room.getOwnerUserIdString());
                    map.put("room_id", String.valueOf(room.getId()));
                }
            }
            map.put("launchduration", Long.valueOf(j));
            jSONObject.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gespfirvjsonob", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final void LJJIIJZLJL(Context context, Aweme aweme, String str) throws JSONException {
        HashMap map;
        LIZ.getClass();
        if (LJJ(context, aweme) && C1975207hj.LIZ(aweme)) {
            AwemeRawAd awemeRawAdLIZIZ = null;
            if (!TextUtils.isEmpty(str)) {
                map = new HashMap();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("click_type", str);
                    map.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "ladnebut", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else {
                map = null;
            }
            JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, map, true);
            try {
                jSONObjectLJIILJJIL.put("refer", "button");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "ladnebut", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            onV1AdEvent(context, "draw_ad", "click", jSONObjectLJIILJJIL, awemeRawAdLIZIZ, (Aweme) null);
            LIZ.getClass();
            LJLIIIL(aweme);
        }
    }

    @JvmStatic
    public static final void LJJIJL(Context context, Aweme aweme, Map<String, String> map) {
        String str = "";
        try {
            JSONObject jSONObject = new JSONObject();
            String str2 = map.get("ad_extra_data");
            if (str2 == null) {
                str2 = "";
            }
            if (str2.length() > 0) {
                jSONObject = new JSONObject(str2);
            }
            LIZ.getClass();
            LIZJ(jSONObject, aweme);
            LIZLLL(jSONObject, aweme);
            LIZIZ(jSONObject, aweme);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            map.put("ad_extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lfebaraadcl", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        AnonymousClass1980 anonymousClass1980 = LIZ;
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, map, true);
        anonymousClass1980.getClass();
        LJJLIL(context, aweme, "click", jSONObjectLJIILJJIL);
        LJLIIIL(aweme);
        map.get("refer");
        String str3 = map.get("refer");
        if (str3 != null) {
            str = str3;
        }
        LJJLIIIJL(aweme, "background_ad", "topview_splash_click", str, null, null, 48);
    }

    @JvmStatic
    public static final void LJJJJI(Context context, Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        String groupIdForMob;
        String authorUid;
        Integer numValueOf;
        if (str != null) {
            LIZ.getClass();
            if (!LJJ(context, aweme)) {
                return;
            }
            String pageFrom = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, awemeRawAdLIZIZ, "like_cancel", null);
            if (aweme != null) {
                groupIdForMob = aweme.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            c19818112ZcLJ.LIZJ(groupIdForMob, "group_id");
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            c19818112ZcLJ.LIZJ(authorUid, "author_id");
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getAnchorType());
            } else {
                numValueOf = null;
            }
            c19818112ZcLJ.LIZJ(numValueOf, "anchor_type");
            if (awemeRawAdLIZIZ != null) {
                pageFrom = awemeRawAdLIZIZ.getPageFrom();
            }
            c19818112ZcLJ.LIZJ(pageFrom, "enter_from");
            c19818112ZcLJ.LJIIIZ();
            return;
        }
        onRawAdEvent(context, "like_cancel", aweme, LJIIL(context, aweme));
    }

    @JvmStatic
    public static final void LJJJJLL(Context context, Aweme aweme, FollowStatus followStatus) {
        JSONObject jSONObjectLJIIL;
        int i;
        if (CommonAdDataBaseUtils.LJJJLL(aweme)) {
            HashMap map = new HashMap();
            int followStatus2 = 1;
            if (followStatus != null && followStatus.isCheating()) {
                i = 1;
            } else {
                i = 0;
            }
            map.put("is_cheated_follow", Integer.valueOf(i));
            if (followStatus != null) {
                followStatus2 = followStatus.getFollowStatus();
            }
            map.put("follow_status", Integer.valueOf(followStatus2));
            jSONObjectLJIIL = LJIILJJIL(context, aweme, LJIIIZ(map), false);
        } else {
            jSONObjectLJIIL = LJIIL(context, aweme);
        }
        onRawAdEvent(context, "follow", aweme, jSONObjectLJIIL);
    }

    @JvmStatic
    public static final void LJJJJZI(Context context, Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        String groupIdForMob;
        String authorUid;
        Integer numValueOf;
        if (str != null) {
            LIZ.getClass();
            if (!LJJ(context, aweme)) {
                return;
            }
            String pageFrom = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, awemeRawAdLIZIZ, "like", null);
            if (aweme != null) {
                groupIdForMob = aweme.getGroupIdForMob();
            } else {
                groupIdForMob = null;
            }
            c19818112ZcLJ.LIZJ(groupIdForMob, "group_id");
            if (aweme != null) {
                authorUid = aweme.getAuthorUid();
            } else {
                authorUid = null;
            }
            c19818112ZcLJ.LIZJ(authorUid, "author_id");
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getAnchorType());
            } else {
                numValueOf = null;
            }
            c19818112ZcLJ.LIZJ(numValueOf, "anchor_type");
            if (awemeRawAdLIZIZ != null) {
                pageFrom = awemeRawAdLIZIZ.getPageFrom();
            }
            c19818112ZcLJ.LIZJ(pageFrom, "enter_from");
            c19818112ZcLJ.LJIIIZ();
            return;
        }
        onRawAdEvent(context, "like", aweme, LJIIL(context, aweme));
        SplashAdServices.getSplashAdService().LJIIJ(aweme, "draw_ad", "topview_splash_like", null, null);
    }

    @JvmStatic
    public static final void LJJJLIIL(Context context, Aweme aweme, String str) {
        HashMap map = new HashMap();
        LIZ.getClass();
        LJLI(aweme, map);
        Map<String, String> mapLJIIIZ = LJIIIZ(map);
        if (aweme != null && aweme.isMultiImage() && LJIL(aweme)) {
            ((HashMap) mapLJIIIZ).put("duration", String.valueOf(C1672940tWj.LIZ()));
        }
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, mapLJIIIZ, false);
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObjectLJIILJJIL.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadotcl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        onRawAdEvent(context, "otherclick", aweme, jSONObjectLJIILJJIL);
    }

    @JvmStatic
    public static final void LJJLIIIJILLIZJL(Context context, Aweme aweme, String str) {
        LIZ.getClass();
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, null, true);
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectLJIILJJIL.put("refer", str);
                String strOptString = jSONObjectLJIILJJIL.optString("ad_extra_data");
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(strOptString)) {
                    jSONObject = new JSONObject(strOptString);
                }
                LIZJ(jSONObject, aweme);
                LIZLLL(jSONObject, aweme);
                LJ(jSONObject, aweme);
                jSONObjectLJIILJJIL.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lhomraadclwref4", "org/json/JSONException", ProfileManager.VERSION);
        }
        LIZ.getClass();
        LJJLL(context, aweme, "click", jSONObjectLJIILJJIL);
        LJLIIIL(aweme);
        LJJLIIIJL(aweme, "homepage_ad", "topview_splash_click", str, null, null, 48);
    }

    @JvmStatic
    public static final void LJJLIIIJJI(Context context, Aweme aweme, FollowStatus followStatus) {
        JSONObject jSONObjectLJIIL;
        int i;
        if (CommonAdDataBaseUtils.LJJJLL(aweme)) {
            HashMap map = new HashMap();
            int followStatus2 = 1;
            if (followStatus != null && followStatus.isCheating()) {
                i = 1;
            } else {
                i = 0;
            }
            map.put("is_cheated_follow", Integer.valueOf(i));
            if (followStatus != null) {
                followStatus2 = followStatus.getFollowStatus();
            }
            map.put("follow_status", Integer.valueOf(followStatus2));
            jSONObjectLJIIL = LJIILJJIL(context, aweme, LJIIIZ(map), false);
        } else {
            jSONObjectLJIIL = LJIIL(context, aweme);
        }
        if (C877410YNk.LJIIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
            try {
                jSONObjectLJIIL.put("refer", "follow_button");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lhomraadfol", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        LIZ.getClass();
        LJJLL(context, aweme, "follow", jSONObjectLJIIL);
    }

    @JvmStatic
    public static final JSONObject LJIILJJIL(Context context, Aweme aweme, Map map, boolean z) {
        LIZ.getClass();
        if (!LJJ(context, aweme)) {
            return new JSONObject();
        }
        return LJIIZILJ(context, AwemeRawAdExtensions.LIZIZ(aweme), z, map);
    }

    public static JSONObject LJIILLIIL(Context context, AwemeRawAd awemeRawAd, String str, Map map) {
        JSONObject jSONObjectLJIIZILJ = LJIIZILJ(context, awemeRawAd, false, map);
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObjectLJIIZILJ.put("refer", str);
                return jSONObjectLJIIZILJ;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObjectLJIIZILJ;
    }

    public static void LJJJIL(final Context context, final Aweme aweme, final long j, final int i) {
        final String str = "break";
        final Integer num = null;
        AnonymousClass1980 anonymousClass1980 = LIZ;
        Callable callable = new Callable() { // from class: X.1969
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                AnonymousClass1980 anonymousClass19802 = AnonymousClass1980.LIZ;
                Context context2 = context;
                Aweme aweme2 = aweme;
                long j2 = j;
                int i2 = i;
                String str2 = str;
                Integer num2 = num;
                anonymousClass19802.getClass();
                if (aweme2 != null && AwemeRawAdExtensions.LIZIZ(aweme2) != null) {
                    HashMap map = new HashMap();
                    map.put("play_order", Integer.valueOf(i2));
                    C21400218iD.LJIIIZ();
                    TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
                    if (trueViewPlayRecorder.LJIIJJI(aweme2)) {
                        C21400218iD.LJIIIZ();
                        map.put("is_pre_valid_action", Integer.valueOf(trueViewPlayRecorder.LJ(aweme2) ? 1 : 0));
                    }
                    int videoLength = 0;
                    JSONObject jSONObjectLJIILJJIL = AnonymousClass1980.LJIILJJIL(context2, aweme2, AnonymousClass1980.LJIIIZ(map), false);
                    try {
                        jSONObjectLJIILJJIL.put("duration", j2);
                        Video video = aweme2.getVideo();
                        if (video != null) {
                            videoLength = video.getVideoLength();
                        }
                        jSONObjectLJIILJJIL.put("video_length", videoLength);
                        if (TextUtils.equals(str2, "play_break")) {
                            jSONObjectLJIILJJIL.put("user_id", AccountProxyService.userService().getCurUserId());
                        }
                        AnonymousClass1980.LJFF(videoLength, j2, jSONObjectLJIILJJIL);
                        if (num2 != null) {
                            jSONObjectLJIILJJIL.put("break_reason", num2.intValue());
                        }
                        if (C1569510qpu.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme2))) {
                            C951850alg.LIZIZ(context2, jSONObjectLJIILJJIL);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "dolferaadbre", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    if (!AwemeRawAdExtensions.LJIIIZ(aweme2) && !AwemeRawAdExtensions.LJIILLIIL(aweme2)) {
                        C21400218iD.LJIIIZ();
                        TrueViewPlayRecorder.LIZ.LJI(j2, aweme2);
                        if (C951850alg.LIZ(context2, aweme2)) {
                            AnonymousClass1980.LJJLJ(context2, "inner_aggregation_ad", str2, aweme2, jSONObjectLJIILJJIL);
                            return null;
                        }
                        AnonymousClass1980.onRawAdEvent(context2, str2, aweme2, jSONObjectLJIILJJIL);
                        return null;
                    }
                    InteractivePlayableServiceImpl.LJI().LIZ(jSONObjectLJIILJJIL, aweme2);
                    AnonymousClass1980.onRawAdEvent(context2, str2, aweme2, jSONObjectLJIILJJIL);
                    return null;
                }
                return null;
            }
        };
        anonymousClass1980.getClass();
        Task.call(callable, MobClickHelper.getExecutorService());
    }

    public static void LJJLIL(Context context, Aweme aweme, String str, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LJJ(context, aweme)) {
            return;
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        onV1AdEvent(context, "background_ad", str, jSONObject, awemeRawAdLIZIZ, (Aweme) null);
    }

    public static void LJJLJLI(Context context, Aweme aweme, String str, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LJJ(context, aweme)) {
            return;
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        onV1AdEvent(context, "feed_form", str, jSONObject, awemeRawAdLIZIZ, (Aweme) null);
    }

    public static void LJJLL(Context context, Aweme aweme, String str, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LJJ(context, aweme)) {
            return;
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        onV1AdEvent(context, "homepage_ad", str, jSONObject, awemeRawAdLIZIZ, (Aweme) null);
    }

    public static void LJJZ(Context context, Aweme aweme, String str, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LJJ(context, aweme)) {
            return;
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        onV1AdEvent(context, "comment_ad", str, jSONObject, awemeRawAdLIZIZ, (Aweme) null);
    }

    @JvmStatic
    public static final void onRawAdEvent(Context context, String str, AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        LIZ.getClass();
        if (context != null && awemeRawAd != null) {
            onV1AdEvent(context, "draw_ad", str, jSONObject, awemeRawAd, (Aweme) null);
        }
    }

    @JvmStatic
    public static final void LJJIIZ(Context context, Aweme aweme, String str, String str2) {
        JSONObject jSONObjectLJIIL = LJIIL(context, aweme);
        try {
            jSONObjectLJIIL.put("refer", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lapp8adapp8cli11douplu1", "org/json/JSONException", ProfileManager.VERSION);
        }
        LIZ.getClass();
        LJJLJ(context, str, "applet_click", aweme, jSONObjectLJIIL);
    }

    @JvmStatic
    public static final void LJJJJJL(Context context, Aweme aweme, String str, String str2) throws JSONException {
        LIZ.getClass();
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, LIZ(aweme), false);
        try {
            jSONObjectLJIILJJIL.put("refer", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadclpro5", "org/json/JSONException", ProfileManager.VERSION);
        }
        LIZ.getClass();
        LJJLJ(context, str, "click_product", aweme, jSONObjectLJIILJJIL);
    }

    @JvmStatic
    public static final void LJJJJL(Context context, Aweme aweme, String str, Map<String, ? extends Object> map) throws JSONException {
        Map<String, String> mapLJIIIZ;
        if (map == null) {
            mapLJIIIZ = null;
        } else {
            mapLJIIIZ = LJIIIZ(map);
        }
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, mapLJIIIZ, false);
        if (str != null) {
            try {
                jSONObjectLJIILJJIL.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadclso", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        onRawAdEvent(context, "click_source", aweme, jSONObjectLJIILJJIL);
    }

    @JvmStatic
    public static final void LJJJJLI(Context context, Aweme aweme, String str, Map<String, ? extends Object> map) {
        Map<String, String> mapLJIIIZ;
        if (map == null) {
            mapLJIIIZ = null;
        } else {
            mapLJIIIZ = LJIIIZ(map);
        }
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, mapLJIIIZ, true);
        if (str != null) {
            try {
                jSONObjectLJIILJJIL.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadclwex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        onRawAdEvent(context, "click", aweme, jSONObjectLJIILJJIL);
        LIZ.getClass();
        LJLIIIL(aweme);
        CommonAdDataBaseUtils.LJJJLIIL(aweme);
        LJJLIIIJL(aweme, "draw_ad", "topview_splash_click", str, null, null, 48);
    }

    @JvmStatic
    public static final JSONObject LJIIZILJ(Context context, AwemeRawAd awemeRawAd, boolean z, Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (awemeRawAd == null) {
            return jSONObject;
        }
        try {
            LJL(context, awemeRawAd.getLogExtra(), jSONObject);
            if (z) {
                jSONObject.put("has_v3", ProfileManager.VERSION);
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
        }
        return jSONObject;
    }

    @JvmStatic
    public static final void LJJJJIZL(Context context, Aweme aweme, String str, Map<String, String> map) {
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, map, true);
        try {
            Object objOpt = jSONObjectLJIILJJIL.opt("ad_extra_data");
            Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type kotlin.String");
            JSONObject jSONObject = new JSONObject((String) objOpt);
            if (str != null) {
                if (Intrinsics.areEqual("button", str) && !jSONObject.has("click_area")) {
                    jSONObject.put("click_area", "button_hot_area");
                }
                jSONObjectLJIILJJIL.put("refer", str);
            }
            AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
            if (awemeSplashInfoLJIILLIIL != null && (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) != null) {
                jSONObject.put("compliance_type", String.valueOf(newStyleInfo.getStyle()));
            }
            jSONObjectLJIILJJIL.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadcl", "java/lang/Exception", ProfileManager.VERSION);
        }
        onRawAdEvent(context, "click", aweme, jSONObjectLJIILJJIL);
        LIZ.getClass();
        LJLIIIL(aweme);
        LJJLIIIJL(aweme, "draw_ad", "topview_splash_click", str, null, map, 16);
    }

    @JvmStatic
    public static final void LJJL(Context context, Aweme aweme, boolean z, String str) throws JSONException {
        JSONObject jSONObjectLJIIL = LJIIL(context, aweme);
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObjectLJIIL.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadsl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        onRawAdEvent(context, "slide", aweme, jSONObjectLJIIL);
        if (CommonAdDataBaseUtils.LJJJLL(aweme)) {
            JSONObject jSONObjectLJIIL2 = LJIIL(context, aweme);
            try {
                jSONObjectLJIIL2.put("refer", "slide");
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "lferaadsl", "org/json/JSONException", ProfileManager.VERSION);
            }
            if (CommonAdDataBaseUtils.LJLI(aweme)) {
                return;
            }
            if (z) {
                onRawAdEvent(context, "click", aweme, jSONObjectLJIIL2);
            }
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            }
        }
    }

    @JvmStatic
    public static final void LJJLIIIIJ(Context context, Aweme aweme, Map map, boolean z) throws JSONException {
        HashMap map2 = new HashMap();
        if (map != null) {
            if (z) {
                String webUrl = "";
                map.put("url", webUrl);
            } else {
                String webUrl2 = "";
                map.put("url", webUrl2);
            }
        }
        map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, map2, true);
        try {
            jSONObjectLJIILJJIL.put("refer", "splash");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaspadcl", "org/json/JSONException", ProfileManager.VERSION);
        }
        onRawAdEvent(context, "click", aweme, jSONObjectLJIILJJIL);
        LIZ.getClass();
        LJLIIIL(aweme);
    }

    @JvmStatic
    public static final void onRawAdEvent(Context context, String str, Aweme aweme, JSONObject jSONObject) {
        LIZ.getClass();
        if (!LJJ(context, aweme)) {
            return;
        }
        if (aweme != null && jSONObject != null) {
            C21403218ih.LIZ.getClass();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            String strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
            if (StringUtilKt.isNotNullOrEmpty(aid) && ((LinkedHashMap) C21403418ij.LIZ).get(aid) != null) {
                C21403418ij.LIZLLL(aid, jSONObject);
            } else if (StringUtilKt.isNotNullOrEmpty(strLIZJ) && ((LinkedHashMap) C21403418ij.LIZ).get(strLIZJ) != null) {
                C21403418ij.LIZLLL(strLIZJ, jSONObject);
            }
        }
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (CommonAdUtilsKt.LJIIJJI(aweme)) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            onV1AdEvent(context, "interstitial_ad", str, jSONObject, awemeRawAdLIZIZ, aweme);
        } else {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            }
            onV1AdEvent(context, "draw_ad", str, jSONObject, awemeRawAdLIZIZ, aweme);
        }
    }

    @JvmStatic
    public static final void LJJIIZI(Context context, Aweme aweme, boolean z, String str) {
        IRoom liveRoom;
        AwemeRawAd awemeRawAdLIZIZ;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str != null) {
            map.put("refer", str);
        }
        if (aweme != null) {
            try {
                User author = aweme.getAuthor();
                if (author != null) {
                    String uid = author.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    map2.put("anchor_id", uid);
                    long id = author.roomId;
                    if (id == 0 && (liveRoom = aweme.getLiveRoom()) != null) {
                        id = liveRoom.getId();
                    }
                    map2.put("room_id", String.valueOf(id));
                }
            } catch (NullPointerException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lbid1innraadcl", "java/lang/NullPointerException", ProfileManager.VERSION);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "lbid1innraadcl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (z) {
            map2.put("track_type", "auto");
        }
        map.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map2));
        onRawAdEvent(context, "click", aweme, LJIILJJIL(context, aweme, map, true));
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "live_click_source", null);
        c19818112ZcLJ.LIZ(MapsKt__MapsKt.toMap(map2));
        c19818112ZcLJ.LJIIIZ();
        LIZ.getClass();
        LJLIIIL(aweme);
        CommonAdDataBaseUtils.LJJJLIIL(aweme);
    }

    @JvmStatic
    public static final void LJJLIIIJ(Context context, Aweme aweme, String str, String str2) throws JSONException {
        SimplePromotion promotion;
        SimplePromotion promotion2;
        LIZ.getClass();
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, LIZ(aweme), true);
        try {
            jSONObjectLJIILJJIL.put("refer", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lgoo1feraadcl", "org/json/JSONException", ProfileManager.VERSION);
        }
        LIZ.getClass();
        LJJLJ(context, str, "click", aweme, jSONObjectLJIILJJIL);
        LJLIIIL(aweme);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (Intrinsics.areEqual("cart", str2) && awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getExternalAction() == 182 && awemeRawAdLIZIZ.getOriginalSystemOrigin() == 24 && awemeRawAdLIZIZ.getDouPlusType() == 2) {
            if (Intrinsics.areEqual("draw_ad", str)) {
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ(str, awemeRawAdLIZIZ, "click_cart", null);
                c19818112ZcLJ.LIZLLL(str2, "refer");
                if (aweme != null && (promotion2 = aweme.getPromotion()) != null) {
                    c19818112ZcLJ.LIZJ(promotion2.getPromotionId(), "commodity_id");
                    c19818112ZcLJ.LIZJ(Integer.valueOf(promotion2.getPromotionSource()), "commodity_type");
                }
                c19818112ZcLJ.LJIIIZ();
                C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ(str, awemeRawAdLIZIZ, "shopping_click", null);
                c19818112ZcLJ2.LIZLLL(str2, "refer");
                c19818112ZcLJ2.LIZJ(0, "inspire_style_type");
                c19818112ZcLJ2.LJIIIZ();
                return;
            }
            if (!Intrinsics.areEqual("comment_ad", str)) {
                return;
            }
            C19818112Zc c19818112ZcLJ3 = AdLogService.LJI().LJ(str, awemeRawAdLIZIZ, "click_product", null);
            c19818112ZcLJ3.LIZLLL(str2, "refer");
            if (aweme != null && (promotion = aweme.getPromotion()) != null) {
                c19818112ZcLJ3.LIZJ(promotion.getPromotionId(), "commodity_id");
                c19818112ZcLJ3.LIZJ(Integer.valueOf(promotion.getPromotionSource()), "commodity_type");
            }
            c19818112ZcLJ3.LJIIIZ();
        }
    }

    @JvmStatic
    public static final void LJJLIIIJLJLI(Context context, Aweme aweme, String str, String str2) {
        String uid;
        Long lValueOf;
        LIZ.getClass();
        if (!LJJ(context, aweme)) {
            return;
        }
        HashMap map = new HashMap();
        AwemeRawAd awemeRawAdLIZIZ = null;
        if (aweme != null && aweme.getAuthor() != null) {
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            map.put("anchor_id", uid);
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                lValueOf = Long.valueOf(author2.roomId);
                if (lValueOf != null && lValueOf.longValue() == 0 && aweme.getLiveRoom() != null) {
                    IRoom liveRoom = aweme.getLiveRoom();
                    lValueOf = liveRoom != null ? Long.valueOf(liveRoom.getId()) : null;
                }
            } else {
                lValueOf = null;
            }
            map.put("room_id", String.valueOf(lValueOf));
        }
        JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, LJIIIZ(map), false);
        if (!TextUtils.isEmpty(str2)) {
            try {
                jSONObjectLJIILJJIL.put("refer", str2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lraadlivcl", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        onV1AdEvent(context, str, "live_click_source", jSONObjectLJIILJJIL, awemeRawAdLIZIZ, (Aweme) null);
    }

    @JvmStatic
    public static final void LJJLIIIJLLLLLLLZ(Context context, Aweme aweme, long j, int i) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme != null && aweme.isAd() && !AwemeRawAdExtensions.LJIIIZ(aweme) && !AwemeRawAdExtensions.LJIILLIIL(aweme)) {
            HashMap map = new HashMap();
            C21400218iD.LJIIIZ();
            TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
            if (trueViewPlayRecorder.LJIIJJI(aweme)) {
                C21400218iD.LJIIIZ();
                map.put("is_pre_valid_action", Integer.valueOf(trueViewPlayRecorder.LJ(aweme) ? 1 : 0));
            }
            JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, LJIIIZ(map), false);
            try {
                jSONObjectLJIILJJIL.put("duration", j);
                jSONObjectLJIILJJIL.put("video_length", i);
                LIZ.getClass();
                LJFF(i, j, jSONObjectLJIILJJIL);
                if (C1569510qpu.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme))) {
                    C951850alg.LIZIZ(context, jSONObjectLJIILJJIL);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lraadove", "org/json/JSONException", ProfileManager.VERSION);
            }
            C21400218iD.LJIIIZ();
            TrueViewPlayRecorder.LIZ.LJIIIIZZ(aweme);
            if (C951850alg.LIZ(context, aweme)) {
                LIZ.getClass();
                LJJLJ(context, "inner_aggregation_ad", "over", aweme, jSONObjectLJIILJJIL);
            } else {
                onRawAdEvent(context, "over", aweme, jSONObjectLJIILJJIL);
            }
            if (C1975207hj.LIZ(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                ISendTrackService.LIZ.getClass();
                C930390aD4.LIZ().LIZ("play_over", awemeRawAdLIZIZ.getPlayOverTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
            }
        }
    }

    @JvmStatic
    public static final void LJJJLL(Context context, Aweme aweme, long j, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        Object objValueOf;
        SearchData searchAdData;
        String videoModule;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null && !AwemeRawAdExtensions.LJIIIZ(aweme) && !AwemeRawAdExtensions.LJIILLIIL(aweme)) {
            LIZ.getClass();
            if (LJJI(aweme)) {
                List<ImageUrlStruct> listEmptyList = aweme.images;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (listEmptyList.size() <= 1) {
                    return;
                }
            }
            HashMap map = new HashMap();
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && (videoModule = searchAdData.getVideoModule()) != null) {
                map.put("module", videoModule);
            }
            map.put("play_order", Integer.valueOf(i));
            C21400218iD.LJIIIZ();
            TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
            if (trueViewPlayRecorder.LJIIJJI(aweme)) {
                C21400218iD.LJIIIZ();
                map.put("is_pre_valid_action", Integer.valueOf(trueViewPlayRecorder.LJ(aweme) ? 1 : 0));
            }
            if (CommonAdDataBaseUtils.LJL(aweme)) {
                LJLI(aweme, map);
            }
            int videoLength = 0;
            JSONObject jSONObjectLJIILJJIL = LJIILJJIL(context, aweme, LJIIIZ(map), false);
            try {
                Video video = aweme.getVideo();
                if (video != null && (videoLength = video.getVideoLength()) != 0) {
                    objValueOf = Integer.valueOf(videoLength);
                } else {
                    objValueOf = Long.valueOf(j);
                }
                jSONObjectLJIILJJIL.put("duration", objValueOf);
                jSONObjectLJIILJJIL.put("video_length", videoLength);
                LJFF(videoLength, j, jSONObjectLJIILJJIL);
                if (C1569510qpu.LIZIZ(AwemeRawAdExtensions.LIZIZ(aweme))) {
                    C951850alg.LIZIZ(context, jSONObjectLJIILJJIL);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lferaadove", "org/json/JSONException", ProfileManager.VERSION);
            }
            C21400218iD.LJIIIZ();
            TrueViewPlayRecorder.LIZ.LJIIIIZZ(aweme);
            if (C951850alg.LIZ(context, aweme)) {
                LIZ.getClass();
                LJJLJ(context, "inner_aggregation_ad", "over", aweme, jSONObjectLJIILJJIL);
            } else {
                onRawAdEvent(context, "over", aweme, jSONObjectLJIILJJIL);
            }
            HashMap map2 = new HashMap();
            map2.put("duration", String.valueOf(j));
            SplashAdServices.getSplashAdService().LJIIJ(aweme, "draw_ad", "topview_splash_over", map2, null);
            if (!C1975207hj.LIZ(aweme) || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
                return;
            }
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("play_over", awemeRawAdLIZIZ.getPlayOverTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
        }
    }

    @JvmStatic
    public static final void onRawAdEvent(Context context, String str, String str2, AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        if (context != null && awemeRawAd != null) {
            onV1AdEvent(context, str, str2, jSONObject, awemeRawAd, (Aweme) null);
        }
    }

    public static void LJJLIIJ(Context context, String str, String str2, String str3, String str4) {
        onV1AdEvent(context, "result_ad", str, LJIJJ(str3, str4, str2), str2, (Long) 0L);
    }

    public static void LJJLJ(Context context, String str, String str2, Aweme aweme, JSONObject jSONObject) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!LJJ(context, aweme)) {
            return;
        }
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        onV1AdEvent(context, str, str2, jSONObject, awemeRawAdLIZIZ, (Aweme) null);
    }

    @JvmStatic
    public static final void LJJJI(Context context, Aweme aweme, Long l, String str, String str2) {
        ACallableS1S2300000_22 aCallableS1S2300000_22 = new ACallableS1S2300000_22(context, aweme, l, str2, str, 0);
        if (((Boolean) FeedLiveMobAsync.LIZ.getValue()).booleanValue()) {
            LIZ.getClass();
            Task.call(aCallableS1S2300000_22, MobClickHelper.getExecutorService());
            return;
        }
        try {
            aCallableS1S2300000_22.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lfenelivroade", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    @JvmStatic
    public static final void onV1AdEvent(Context context, String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        onV1AdEvent(context, str, str2, jSONObject, awemeRawAd, (Aweme) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    @kotlin.Deprecated(message = "")
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJJIIJ(java.lang.String r11, android.content.Context r12, com.ss.android.ugc.aweme.commercialize.model.LinkData r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, boolean r15) throws org.json.JSONException {
        /*
            r5 = r12
            if (r5 == 0) goto L7
            if (r13 != 0) goto L8
            if (r15 == 0) goto La
        L7:
            return
        L8:
            if (r15 != 0) goto L13
        La:
            if (r14 == 0) goto L12
            boolean r0 = r14.isAd()
            if (r0 != 0) goto L13
        L12:
            return
        L13:
            java.lang.String r2 = "link"
            if (r15 == 0) goto L46
            X.1980 r0 = X.AnonymousClass1980.LIZ
            r9 = 0
            if (r14 == 0) goto L2b
            java.lang.String r1 = r14.getAid()
        L20:
            r0.getClass()
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            if (r13 == 0) goto L2d
            goto L30
        L2b:
            r1 = r9
            goto L20
        L2d:
            java.lang.String r0 = ""
            goto L32
        L30:
            java.lang.String r0 = r13.logExtra     // Catch: org.json.JSONException -> L53
        L32:
            LJL(r5, r0, r8)     // Catch: org.json.JSONException -> L53
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: org.json.JSONException -> L53
            if (r0 != 0) goto L5f
            java.lang.String r0 = "refer"
            r8.put(r0, r2)     // Catch: org.json.JSONException -> L53
            java.lang.String r0 = "item_id"
            r8.put(r0, r1)     // Catch: org.json.JSONException -> L53
            goto L5f
        L46:
            org.json.JSONObject r8 = LJIILIIL(r5, r14, r2)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r14)
            java.lang.String r9 = LJIIJJI(r0)
            goto L63
        L53:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "gext1j"
            java.lang.String r1 = "c.s.a.u.aw.com1.log.fee"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r2, r3, r0)
        L5f:
            if (r13 == 0) goto L63
            java.lang.String r9 = r13.creativeId
        L63:
            java.lang.String r6 = "comment_ad"
            long r0 = LJIJ(r14)
            java.lang.Long r10 = java.lang.Long.valueOf(r0)
            r7 = r11
            onV1AdEvent(r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1980.LJJIIJ(java.lang.String, android.content.Context, com.ss.android.ugc.aweme.commercialize.model.LinkData, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }

    public static void LJJIJIIJI(Context context, String str, String str2, String str3, String str4) throws JSONException {
        String str5;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refer", str3);
            jSONObject.put("log_extra", str4);
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            Gson gson = new Gson();
            if (str2 != null) {
                str5 = str2;
            } else {
                str5 = "";
            }
            jSONObject.put("ad_extra_data", GsonProtectorUtils.toJson(gson, C21403418ij.LIZ(str5)));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "ldetade", "org/json/JSONException", ProfileManager.VERSION);
        }
        onV1AdEvent(context, "draw_ad", str, jSONObject, str2, (Long) 0L);
    }

    @JvmStatic
    public static final void LJJIJ(Context context, Aweme aweme, String str, String str2, String str3) throws JSONException {
        String strLIZJ;
        JSONObject jSONObject;
        LIZ.getClass();
        if (!LJJ(context, aweme)) {
            return;
        }
        JSONObject jSONObjectLJIIL = LJIIL(context, aweme);
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            if (!TextUtils.isEmpty(creativeIdStr)) {
                try {
                    String strOptString = jSONObjectLJIIL.optString("ad_extra_data");
                    if (!TextUtils.isEmpty(strOptString)) {
                        jSONObject = new JSONObject(strOptString);
                    } else {
                        jSONObject = new JSONObject();
                    }
                    LinkedHashMap linkedHashMap = (LinkedHashMap) C21403418ij.LIZ(creativeIdStr);
                    jSONObject.put("business_type", linkedHashMap.get("business_type"));
                    jSONObject.put("ad_rit", linkedHashMap.get("ad_rit"));
                    jSONObject.put("pricing_type", linkedHashMap.get("pricing_type"));
                    jSONObject.put(Scene.SCENE_SERVICE, linkedHashMap.get(Scene.SCENE_SERVICE));
                    jSONObjectLJIIL.put("ad_extra_data", jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lcom1adloc1cl", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        try {
            jSONObjectLJIIL.put("refer", str3);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.log.fee", "lcom1adloc1cl", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1339490kqu.LIZJ(str, jSONObjectLJIIL);
        if (aweme != null) {
            strLIZJ = AwemeRawAdExtensions.LIZJ(aweme);
        } else {
            strLIZJ = null;
        }
        onV1AdEvent(context, str2, "location_click", jSONObjectLJIIL, strLIZJ, Long.valueOf(LJIJ(aweme)));
    }

    @JvmStatic
    public static final void onV1AdEvent(Context context, String str, String str2, JSONObject jSONObject, String str3, Long l) {
        LJI(str, str2, jSONObject, str3, l, null);
    }

    @JvmStatic
    public static final void onAdDownloadEvent(Context context, String str, String str2, String str3, Long l, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        onV1AdEvent(context, str, str2, jSONObject2, str3, l);
    }

    @JvmStatic
    public static final void LJI(String str, String str2, JSONObject jSONObject, String str3, Long l, String str4) throws JSONException {
        String str5;
        String str6 = str2;
        String str7 = str;
        String str8 = "";
        if (TextUtils.equals("click", str6)) {
            C21400218iD.LJIIIZ();
            TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
            if (str3 == null) {
                str5 = "";
            } else {
                str5 = str3;
            }
            trueViewPlayRecorder.LJII(str5);
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        if (str7 == null) {
            str7 = "";
        }
        if (str6 == null) {
            str6 = "";
        }
        if (str3 != null) {
            str8 = str3;
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str7, str6, str8, null, String.valueOf(l), str4);
        c19818112ZcLIZ.LJIIJ(jSONObject);
        c19818112ZcLIZ.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onV1AdEvent(android.content.Context r12, java.lang.String r13, java.lang.String r14, org.json.JSONObject r15, com.ss.android.ugc.aweme.feed.model.AwemeRawAd r16, com.ss.android.ugc.aweme.feed.model.Aweme r17) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1980.onV1AdEvent(android.content.Context, java.lang.String, java.lang.String, org.json.JSONObject, com.ss.android.ugc.aweme.feed.model.AwemeRawAd, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @JvmStatic
    public static final void onV1AdEvent(Context context, String str, String str2, JSONObject jSONObject, String str3, Long l, String str4) {
        LJI(str, str2, jSONObject, str3, l, str4);
    }

    public static void LJJLIIIJL(Aweme aweme, String str, String str2, String str3, Map map, Map map2, int i) {
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        int rit;
        String str4 = str3;
        Map map3 = map;
        Map map4 = map2;
        Long l = null;
        if ((i & 16) != 0) {
            map3 = null;
        }
        if ((i & 32) != 0) {
            map4 = null;
        }
        if (CommonAdDataBaseUtils.LJJJ(aweme)) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            HashMap map5 = new HashMap();
            Object map6 = new HashMap();
            if (map4 != null && map4.containsKey("ad_extra_data")) {
                String str5 = (String) map4.get("ad_extra_data");
                if (!TextUtils.isEmpty(str5)) {
                    map6 = GsonProtectorUtils.fromJson(new Gson(), str5, new TypeToken<Map<String, String>>() { // from class: X.08AA
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(map6, "fromJson(...)");
                }
            }
            if (CommonAdDataBaseUtils.LJJLJ(aweme)) {
                Map map7 = (Map) map6;
                if (aweme != null) {
                    l = aweme.authorUserId;
                }
                map7.put("anchor_id", String.valueOf(l));
                map7.put(Scene.SCENE_SERVICE, "top_live");
            } else {
                ((Map) map6).put(Scene.SCENE_SERVICE, "top_view");
            }
            if (Intrinsics.areEqual("button", str4)) {
                ((Map) map6).put("click_area", "button_hot_area");
            }
            Map map8 = (Map) map6;
            map8.put("business_type", "top_ad");
            map8.put("pricing_type", String.valueOf(C21403518ik.LIZ(AwemeRawAdExtensions.LIZIZ(aweme))));
            if (awemeRawAdLIZIZ != null && (rit = awemeRawAdLIZIZ.getRit()) != -1) {
                map8.put("ad_rit", String.valueOf(rit));
            }
            AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(aweme);
            if (awemeSplashInfoLJIILLIIL != null && (newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) != null) {
                map8.put("compliance_type", String.valueOf(newStyleInfo.getStyle()));
            }
            map5.putAll(map8);
            if (map3 != null) {
                map5.putAll(map3);
            }
            HashMap map9 = new HashMap();
            if (str4 == null) {
                str4 = "";
            }
            map9.put("refer", str4);
            if (map4 != null && (!map4.isEmpty())) {
                map9.putAll(map4);
            }
            SplashAdServices.getSplashAdService().LJJIIZ(awemeRawAdLIZIZ, str, str2, map9, map5);
        }
    }
}
