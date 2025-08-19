package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.mob.service.PadMobServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.IMShareRecordStruct;
import com.ss.ugc.aweme.IMShareStruct;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16EO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16EO {
    public static String LJIIZILJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            return "";
        }
        if (curUser.getFollowerCount() < 1000) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJI() {
        NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
        if (cityBeanLJIIIZ != null) {
            if (cityBeanLJIIIZ.getCode() == null) {
                return "";
            }
            return cityBeanLJIIIZ.getCode();
        }
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        if (cityBeanLIZ == null || cityBeanLIZ.getCode() == null) {
            return "";
        }
        return cityBeanLIZ.getCode();
    }

    public static boolean LJJIL(String str) {
        return TextUtils.equals("homepage_familiar", str);
    }

    public static boolean LJJJI(String str) {
        return TextUtils.equals("homepage_hangout", str);
    }

    public static String LIZIZ(Aweme aweme) {
        if (aweme != null) {
            return aweme.getAid();
        }
        return "";
    }

    public static String LIZLLL(User user) {
        if (user != null) {
            return user.getUid();
        }
        return "";
    }

    public static String LJIIIZ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        return LJJI(aweme.getDistance());
    }

    public static String LJIJ(String str) {
        return C1972707hK.LIZ.LIZIZ(LJJIIZI(0, str));
    }

    public static String LJIJI(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        return aweme.getMixId();
    }

    public static String LJJIJ(Aweme aweme) {
        if (aweme == null || aweme.getRequestId() == null) {
            return "";
        }
        return aweme.getRequestId();
    }

    public static String LJJIJIL(Aweme aweme) {
        if (aweme != null) {
            return aweme.getAuthorUid();
        }
        return "";
    }

    public static String LJJIJL(User user) {
        if (user == null) {
            return "";
        }
        return user.getUid();
    }

    public static String LJJJJI(Aweme aweme) {
        if (aweme == null || !aweme.isKaraoke()) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public static Object LIZ(String str) {
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.MobUtils", "convert2JsonIfNeeded", "org/json/JSONException", ProfileManager.VERSION);
            return C1972707hK.LIZ.LIZIZ(str);
        }
    }

    public static String LIZJ(Aweme aweme) {
        if (aweme == null || aweme.getAuthor() == null) {
            return "";
        }
        return aweme.getAuthor().getUid();
    }

    public static String LJ(Aweme aweme) {
        if (aweme != null && aweme.getVideo() != null) {
            return String.valueOf(aweme.getVideo().getDuration());
        }
        return "";
    }

    public static String LJFF(Aweme aweme) {
        if (aweme == null || aweme.getPoiStruct() == null) {
            return "";
        }
        return aweme.getPoiStruct().getBackendTypeCode();
    }

    public static String LJII(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        int awemeType = aweme.getAwemeType();
        if (awemeType != 2) {
            if (awemeType != 101) {
                return UGCMonitor.TYPE_VIDEO;
            }
            return "live";
        }
        return UGCMonitor.TYPE_PHOTO;
    }

    public static String LJIIL(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (!aweme.isForwardAweme() && TextUtils.isEmpty(aweme.getRepostFromUserId())) {
            return "item";
        }
        return UGCMonitor.TYPE_REPOST;
    }

    public static String LJIILIIL(Aweme aweme) {
        if (aweme != null && aweme.isStory()) {
            if (aweme.getAwemeType() == 0) {
                return "fast_video";
            }
            return "fast_photo";
        }
        return "";
    }

    public static String LJIILLIIL(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (aweme.isImage()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJJ(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str) || (iIndexOf = str.indexOf("km")) == -1) {
            return "";
        }
        return str.substring(0, iIndexOf);
    }

    public static String LJJIFFI(Aweme aweme) {
        if (aweme == null || aweme.getPoiStruct() == null) {
            return "";
        }
        return aweme.getPoiStruct().getPoiId();
    }

    public static String LJJII(Aweme aweme) {
        if (aweme == null || aweme.getPoiStruct() == null) {
            return "";
        }
        return String.valueOf(aweme.getPoiStruct().typeCode);
    }

    public static String LJJIII(Aweme aweme) {
        if (aweme != null && aweme.getRelationRecommendInfo() != null) {
            return String.valueOf(aweme.getRelationRecommendInfo().getRecommendType());
        }
        return "";
    }

    public static String LJJIIJZLJL(Aweme aweme) {
        if (aweme != null && aweme.getRelationRecommendInfo() != null) {
            return String.valueOf(aweme.getRelationRecommendInfo().getRelationTextKey());
        }
        return "";
    }

    public static String LJJIJIIJI(Aweme aweme) {
        if (aweme != null && aweme.getAuthor() != null) {
            return aweme.getAuthor().getSecUid();
        }
        return "";
    }

    public static int LJJIJLIJ(Aweme aweme) {
        if (aweme == null) {
            return -1;
        }
        if (aweme.getSource() == 0) {
            return 0;
        }
        if (aweme.isFromFamiliarCache() != 0) {
            return 2;
        }
        return aweme.getSource();
    }

    public static boolean LJJIZ(String str) {
        if (!TextUtils.equals("homepage_follow", str) && !TextUtils.equals("homepage_friends", str)) {
            return false;
        }
        return true;
    }

    public static boolean LJJJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.equals("game_detail") || str.startsWith("promote_detail_")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJJJJJL(Aweme aweme) {
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (aweme != null && TextUtils.equals(aweme.getAuthorUid(), iAccountUserServiceUserService.getCurUserId())) {
            return true;
        }
        return false;
    }

    public static String LJJJJL(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if ((aweme.getAwemeType() != 13 || (aweme = aweme.getForwardItem()) != null) && aweme.isImage()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LJIIIIZZ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (aweme.isImage()) {
            return UGCMonitor.TYPE_PHOTO;
        }
        if (aweme.isLive()) {
            return "live";
        }
        if (aweme.isMultiImage()) {
            return "multi_photo";
        }
        if (C21629519e6.LJJIZ(aweme)) {
            if (C21629519e6.LJIIIIZZ(aweme) == 30) {
                return "im_video";
            }
            return "pic";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static String LJIIJ(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (aweme.getDistributeType() == 1) {
            return "short";
        }
        if (aweme.getDistributeType() == 2) {
            return "long_direct";
        }
        if (aweme.getDistributeType() != 3) {
            return "";
        }
        return "long_with_short";
    }

    public static String LJIIJJI(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (aweme.isForwardAweme()) {
            return aweme.getAuthorUid();
        }
        if (!TextUtils.isEmpty(aweme.getRepostFromUserId())) {
            return aweme.getRepostFromUserId();
        }
        return aweme.getAuthorUid();
    }

    public static String LJIILL(Aweme aweme) {
        User curUser = AccountProxyService.userService().getCurUser();
        if (aweme != null && curUser != null) {
            if (TextUtils.equals(aweme.getAuthorUid(), curUser.getUid())) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return "";
    }

    public static Long LJIJJ(Aweme aweme) {
        long id = 0;
        if (aweme == null) {
            return 0L;
        }
        if (aweme.getAwemeType() == 13 && (aweme = aweme.getForwardItem()) == null) {
            return 0L;
        }
        if (aweme.getMusic() != null) {
            id = aweme.getMusic().getId();
        }
        return Long.valueOf(id);
    }

    public static String LJIJJLI(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if ((aweme.getAwemeType() == 13 && (aweme = aweme.getForwardItem()) == null) || aweme.getMusic() == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getMusic().getId());
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public static String LJJIIJ(Aweme aweme) {
        if (!AccountProxyService.userService().isLogin() || aweme == null || aweme.getAuthor() == null || C10W6.LJIL(aweme.getAuthor())) {
            return "";
        }
        return String.valueOf(aweme.getAuthor().getFollowStatus());
    }

    public static boolean LJJJJJ(String str) {
        if (!"homepage_fresh".equalsIgnoreCase(str) && !"poi_page".equalsIgnoreCase(str) && !"poi_page_hot".equalsIgnoreCase(str) && !"poi_page_new".equalsIgnoreCase(str) && !"categorized_city_poi".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static String LJJI(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if ("<1km".equalsIgnoreCase(str)) {
            return "type_0_1";
        }
        if (">100km".equalsIgnoreCase(str)) {
            return "type_20+";
        }
        int iIndexOf = str.indexOf("km");
        if (iIndexOf == -1) {
            return "";
        }
        try {
            float f = Float.parseFloat(str.substring(0, iIndexOf));
            if (f > 1.0f) {
                if (f > 1.0f && f <= 3.0f) {
                    return "type_1_3";
                }
                if (f > 3.0f && f <= 5.0f) {
                    return "type_3_5";
                }
                if (f > 5.0f && f <= 10.0f) {
                    return "type_5_10";
                }
                if (f > 10.0f && f <= 20.0f) {
                    return "type_10_20";
                }
                if (f <= 20.0f) {
                    return "";
                }
                return "type_20+";
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.MobUtils", "gpoidis5ty", "java/lang/Exception", ProfileManager.VERSION);
        }
        return "type_0_1";
    }

    public static String LJJIJIIJIL(Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        if (aweme.getStickerEntranceInfo() != null && !TextUtils.isEmpty(aweme.getStickerEntranceInfo().id)) {
            return aweme.getStickerEntranceInfo().id;
        }
        if (aweme.getAnchorInfo() == null || aweme.getAnchorInfo().getType().intValue() != 1002 || TextUtils.isEmpty(aweme.getAnchorInfo().getId())) {
            return "";
        }
        return aweme.getAnchorInfo().getId();
    }

    public static boolean LJJJJ(String str) {
        if (StringUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.equals("general_search", str) && !TextUtils.equals("search_result", str) && !TextUtils.equals("search_ecommerce", str) && !TextUtils.equals("search_result_live", str) && !TextUtils.equals("search_image", str) && !TextUtils.equals("search_experience", str) && !TextUtils.equals("search_middle_page", str) && !TextUtils.equals("search_result_lifeservice_video", str)) {
            return false;
        }
        return true;
    }

    public static JSONObject LJJJJLI(Map<String, Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    Object obj = map.get(str);
                    if (TextUtils.equals("log_pb", str)) {
                        if (obj instanceof String) {
                            jSONObject.put(str, LIZ((String) obj));
                        }
                    } else {
                        jSONObject.put(str, obj);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.MobUtils", "transformObjParams", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e);
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject LJJJJLL(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (String str : map.keySet()) {
                try {
                    String str2 = map.get(str);
                    if (TextUtils.equals("log_pb", str)) {
                        jSONObject.put(str, LIZ(str2));
                    } else {
                        jSONObject.put(str, str2);
                    }
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.met2.MobUtils", "tra2p", "java/lang/ClassCastException", ProfileManager.VERSION);
                    String strC = O.C("MetricsEventPost, value should be String, error key is ", str);
                    EnsureManager.ensureNotReachHere(e, strC);
                    throw new ClassCastException(strC);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.met2.MobUtils", "tra2p", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.logException(e2);
                }
            }
        }
        return jSONObject;
    }

    public static boolean LJJJJIZL(String str) {
        if (!"homepage_hot".equals(str) && !"personal_sidebar".equals(str) && !"homepage_discovery".equals(str) && !"homepage_follow".equals(str) && !"rec_follow".equals(str) && !"homepage_fresh".equals(str) && !"general_search".equals(str) && !"search_result".equals(str) && !"search_sug".equals(str) && !"others_homepage".equals(str) && !"find_friends".equals(str) && !"categorized_city_poi".equalsIgnoreCase(str) && !"challenge".equalsIgnoreCase(str) && !"hot_search_video_board".equals(str) && !"homepage_country".equals(str) && !"homepage_friends".equals(str) && !"personal_homepage".equals(str) && !"playlist".equals(str) && !"homepage_fresh_feed".equalsIgnoreCase(str) && !"like_list".equals(str) && !"homepage_familiar".equals(str) && !TextUtils.equals("discovery_category", str) && !"compilation_detail".equals(str) && !"compilation_play".equals(str) && !"playlist_detail".equals(str) && ((TextUtils.isEmpty(str) || !str.endsWith("landscape_mode")) && !LJJJI(str) && !TextUtils.equals("homepage_learn", str) && !"homepage_follow_ecom".equals(str) && !"face_to_face".equals(str) && !"trending_detail_page".equals(str) && !"trending_detail_subpage".equals(str) && !PadMobServiceImpl.LJIIIIZZ().LIZ(str) && !"homepage_square".equals(str) && !"homepage_video_hotsoon".equals(str) && !"recommend_page".equals(str) && !"homepage_pad_kids".equals(str) && !"homepage_mediumvideo".equals(str) && !"hubble_search_result_page".equals(str) && !"interest_square".equals(str) && !"interest_card".equals(str))) {
            return false;
        }
        return true;
    }

    public static String LJJIIZ(int i, Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        return LJJIIZI(i, aweme.getAid());
    }

    public static String LJIL(int i, Aweme aweme) {
        JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(i, aweme);
        if (jSONObjectLIZ != null) {
            return jSONObjectLIZ.optString("order");
        }
        return "";
    }

    public static boolean LJJJIL(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && str.equals("video_playlist_play") && str2.startsWith("promote_detail_")) {
            return true;
        }
        return false;
    }

    public static String LJJIIZI(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(i);
        return RequestIdService.LJ().LIZLLL(StringBuilderCache.release(sb)).LIZ;
    }

    public static String LJIILJJIL(Aweme aweme, FeedParam feedParam) {
        String imShareId;
        List<IMShareRecordStruct> list;
        IMShareRecordStruct iMShareRecordStruct;
        String str = "";
        if (aweme == null) {
            return "";
        }
        IMShareStruct iMShareStruct = aweme.imShare;
        if (iMShareStruct != null && (list = iMShareStruct.shareRecords) != null && list.size() >= 1 && (iMShareRecordStruct = aweme.imShare.shareRecords.get(0)) != null) {
            str = iMShareRecordStruct.shareId;
        }
        if (TextUtils.isEmpty(str) && feedParam != null && (imShareId = feedParam.getImShareId()) != null && aweme.getAid() != null && imShareId.contains(aweme.getAid())) {
            return imShareId;
        }
        return str;
    }
}
