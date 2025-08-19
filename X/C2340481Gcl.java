package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Gcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340481Gcl {
    public static long LIZIZ;
    public static ObservableEmitter<Map<String, Object>> LIZLLL;
    public static final C2340481Gcl LIZ = new C2340481Gcl();
    public static boolean LIZJ = true;

    public static String LJ() {
        String strValueOf = String.valueOf(((InterfaceC1533830puM) LiveLifeSaaSUtil.LJIIIZ.getValue()).LIZLLL(LiveLifeSaaSUtil.LIZIZ(), "live_local_life_shelf_components"));
        if (strValueOf == null) {
            return GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return strValueOf;
    }

    static {
        Observable.create(new ObservableOnSubscribe() { // from class: X.0Ay8
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Map<String, Object>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C2340481Gcl.LIZLLL = emitter;
            }
        }).throttleFirst(500L, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) new Consumer() { // from class: X.0pJr
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                Map paramMap = (Map) obj;
                Intrinsics.checkNotNullExpressionValue(paramMap, "paramMap");
                C2339721GbX.LIZ(null, paramMap);
            }
        });
    }

    @JvmStatic
    public static final boolean LJI(Integer num) {
        if (num != null) {
            if (num.intValue() == 16 || num.intValue() == 17) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final Room LIZJ(String uniqueKey) {
        ILiveService liveService;
        ILiveLocalLifeService iLiveLocalLifeService;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(uniqueKey);
        if (fragmentActivityLIZ != null && (liveService = TTLiveService.getLiveService()) != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            return iLiveLocalLifeService.getRoomInfoByUniqueKey(fragmentActivityLIZ, uniqueKey);
        }
        return null;
    }

    public static JSONObject LIZIZ(String uniqueKey) {
        boolean z;
        JSONObject jSONObjectLJ;
        ILiveLocalLifeService iLiveLocalLifeService;
        Bundle liveLocalRoomInfo;
        String string;
        String string2;
        String string3;
        boolean z2;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        ILiveLocalLifeService iLiveLocalLifeService2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
        boolean z3 = false;
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            z = true;
        } else {
            z = false;
        }
        Bundle liveLocalRoomInfo2 = null;
        String str = "";
        if (z) {
            FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(uniqueKey);
            if (fragmentActivityLIZ == null) {
                return new JSONObject();
            }
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (iLiveLocalLifeService2 = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                liveLocalRoomInfo2 = iLiveLocalLifeService2.getLiveLocalRoomInfo(fragmentActivityLIZ, uniqueKey, true);
            }
            JSONObject jSONObject = new JSONObject();
            if (liveLocalRoomInfo2 == null || (string2 = liveLocalRoomInfo2.getString("room_id")) == null) {
                string2 = "";
            }
            jSONObject.put("room_id", string2);
            if (liveLocalRoomInfo2 == null || (string3 = liveLocalRoomInfo2.getString("anchor_id")) == null) {
                string3 = "";
            }
            jSONObject.put("anchor_id", string3);
            if (liveLocalRoomInfo2 != null) {
                z2 = liveLocalRoomInfo2.getBoolean("is_portrait");
            } else {
                z2 = false;
            }
            jSONObject.put("is_portrait", z2);
            if (liveLocalRoomInfo2 == null || (string4 = liveLocalRoomInfo2.getString("is_life")) == null) {
                string4 = "";
            }
            jSONObject.put("is_life", string4);
            if (liveLocalRoomInfo2 != null) {
                z3 = liveLocalRoomInfo2.getBoolean("is_anchor");
            }
            jSONObject.put("is_anchor", z3);
            if (liveLocalRoomInfo2 == null || (string5 = liveLocalRoomInfo2.getString("enter_method")) == null) {
                string5 = "";
            }
            jSONObject.put("enter_method", string5);
            if (liveLocalRoomInfo2 == null || (string6 = liveLocalRoomInfo2.getString("action_type")) == null) {
                string6 = "";
            }
            jSONObject.put("action_type", string6);
            if (liveLocalRoomInfo2 == null || (string7 = liveLocalRoomInfo2.getString("video_id")) == null) {
                string7 = "";
            }
            jSONObject.put("video_id", string7);
            if (liveLocalRoomInfo2 == null || (string8 = liveLocalRoomInfo2.getString("request_id")) == null) {
                string8 = "";
            }
            jSONObject.put("request_id", string8);
            if (liveLocalRoomInfo2 != null && (string9 = liveLocalRoomInfo2.getString("enter_from_merge")) != null) {
                str = string9;
            }
            jSONObject.put("enter_from_merge", str);
            return jSONObject;
        }
        FragmentActivity fragmentActivityLIZ2 = C2339871Gbm.LIZ(uniqueKey);
        if (fragmentActivityLIZ2 == null || (jSONObjectLJ = LiveLifeSaaSUtil.LJI().LJ(fragmentActivityLIZ2)) == null) {
            return null;
        }
        if (C5815028k.LIZ()) {
            ILiveService liveService2 = TTLiveService.getLiveService();
            if (liveService2 != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService2.liveLocalLifeService(ILiveLocalLifeService.class)) != null && (liveLocalRoomInfo = iLiveLocalLifeService.getLiveLocalRoomInfo(fragmentActivityLIZ2, uniqueKey, true)) != null && (string = liveLocalRoomInfo.getString("room_id", "")) != null) {
                str = string;
            }
            jSONObjectLJ.put("room_id", str);
        }
        return jSONObjectLJ;
    }

    @JvmStatic
    public static final Map<String, Object> LJFF(String uniqueKey) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strOptString7;
        String strOptString8;
        String strOptString9;
        String strOptString10;
        User owner;
        FollowInfo followInfo;
        User owner2;
        FollowInfo followInfo2;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Room roomLIZJ = LIZJ(uniqueKey);
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = LIZLLL(uniqueKey);
        boolean zLIZ = C5815028k.LIZ();
        String str = ProfileManager.VERSION;
        if (zLIZ) {
            Pair[] pairArr = new Pair[8];
            Pair[] pairArr2 = new Pair[6];
            pairArr2[0] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
            pairArr2[1] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLIZLLL.getAnchorId());
            pairArr2[2] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
            pairArr2[3] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
            pairArr2[4] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLIZLLL.getRequestId());
            if (roomLIZJ == null || (owner2 = roomLIZJ.getOwner()) == null || (followInfo2 = owner2.getFollowInfo()) == null || !followInfo2.isFollowing()) {
                str = "0";
            }
            pairArr2[5] = TuplesKt.to("is_following", str);
            pairArr[0] = TuplesKt.to("live_room_data", MapsKt__MapsKt.mutableMapOf(pairArr2));
            pairArr[1] = TuplesKt.to("video_id", liveLocalLifeRoomInfoLIZLLL.getVideoId());
            pairArr[2] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
            pairArr[3] = TuplesKt.to("cid", liveLocalLifeRoomInfoLIZLLL.getCid());
            pairArr[4] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLIZLLL.getLogExtra());
            pairArr[5] = TuplesKt.to("is_other_channel", liveLocalLifeRoomInfoLIZLLL.isOtherChannel());
            pairArr[6] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLIZLLL.getLogPb());
            pairArr[7] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLIZLLL.isLife());
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        LIZ.getClass();
        JSONObject jSONObjectLIZIZ = LIZIZ(uniqueKey);
        Pair[] pairArr3 = new Pair[8];
        Pair[] pairArr4 = new Pair[6];
        String str2 = "";
        if (jSONObjectLIZIZ != null) {
            strOptString = jSONObjectLIZIZ.optString("enter_from_merge", "");
        } else {
            strOptString = null;
        }
        if (strOptString == null) {
            strOptString = "";
        }
        pairArr4[0] = TuplesKt.to("enter_from_merge", strOptString);
        if (jSONObjectLIZIZ == null || (strOptString2 = jSONObjectLIZIZ.optString("anchor_id", "")) == null) {
            strOptString2 = "";
        }
        pairArr4[1] = TuplesKt.to("anchor_id", strOptString2);
        if (jSONObjectLIZIZ == null || (strOptString3 = jSONObjectLIZIZ.optString("room_id", "")) == null) {
            strOptString3 = "";
        }
        pairArr4[2] = TuplesKt.to("room_id", strOptString3);
        if (jSONObjectLIZIZ == null || (strOptString4 = jSONObjectLIZIZ.optString("action_type", "")) == null) {
            strOptString4 = "";
        }
        pairArr4[3] = TuplesKt.to("action_type", strOptString4);
        if (jSONObjectLIZIZ == null || (strOptString5 = jSONObjectLIZIZ.optString("request_id", "")) == null) {
            strOptString5 = "";
        }
        pairArr4[4] = TuplesKt.to("request_id", strOptString5);
        if (roomLIZJ == null || (owner = roomLIZJ.getOwner()) == null || (followInfo = owner.getFollowInfo()) == null || !followInfo.isFollowing()) {
            str = "0";
        }
        pairArr4[5] = TuplesKt.to("is_following", str);
        pairArr3[0] = TuplesKt.to("live_room_data", MapsKt__MapsKt.mutableMapOf(pairArr4));
        if (jSONObjectLIZIZ == null || (strOptString6 = jSONObjectLIZIZ.optString("video_id", "")) == null) {
            strOptString6 = "";
        }
        pairArr3[1] = TuplesKt.to("video_id", strOptString6);
        if (jSONObjectLIZIZ == null || (strOptString7 = jSONObjectLIZIZ.optString("enter_method", "")) == null) {
            strOptString7 = "";
        }
        pairArr3[2] = TuplesKt.to("enter_method", strOptString7);
        if (jSONObjectLIZIZ == null || (strOptString8 = jSONObjectLIZIZ.optString("value", "")) == null) {
            strOptString8 = "";
        }
        pairArr3[3] = TuplesKt.to("cid", strOptString8);
        if (jSONObjectLIZIZ == null || (strOptString9 = jSONObjectLIZIZ.optString("log_extra", "")) == null) {
            strOptString9 = "";
        }
        pairArr3[4] = TuplesKt.to("log_extra", strOptString9);
        if (jSONObjectLIZIZ != null && (strOptString10 = jSONObjectLIZIZ.optString("is_other_channel", "")) != null) {
            str2 = strOptString10;
        }
        pairArr3[5] = TuplesKt.to("is_other_channel", str2);
        pairArr3[6] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLIZLLL.getLogPb());
        pairArr3[7] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLIZLLL.isLife());
        return MapsKt__MapsKt.mutableMapOf(pairArr3);
    }

    @JvmStatic
    public static final LiveLocalLifeRoomInfo LIZLLL(String uniqueKey) {
        Bundle liveLocalRoomInfo;
        ILiveLocalLifeService iLiveLocalLifeService;
        boolean z;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfo = new LiveLocalLifeRoomInfo();
        FragmentActivity fragmentActivityLIZ = C2339871Gbm.LIZ(uniqueKey);
        if (fragmentActivityLIZ == null) {
            return liveLocalLifeRoomInfo;
        }
        ILiveService liveService = TTLiveService.getLiveService();
        JSONObject jSONObjectLIZIZ = null;
        if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey);
            if (liveLocalLifeViewModelLIZ != null) {
                z = liveLocalLifeViewModelLIZ.l;
            } else {
                z = false;
            }
            liveLocalRoomInfo = iLiveLocalLifeService.getLiveLocalRoomInfo(fragmentActivityLIZ, uniqueKey, z);
        } else {
            liveLocalRoomInfo = null;
        }
        try {
            LIZ.getClass();
            jSONObjectLIZIZ = LIZIZ(uniqueKey);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.l.uti.liv489", "getLiveRoomData", "java/lang/Exception", ProfileManager.VERSION);
        }
        liveLocalLifeRoomInfo.setUniqueKey(uniqueKey);
        if (liveLocalRoomInfo != null) {
            String string = liveLocalRoomInfo.getString("room_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(LiveLocalLifeConst.ROOM_ID, \"\")");
            liveLocalLifeRoomInfo.setRoomId(string);
            String string2 = liveLocalRoomInfo.getString("anchor_id", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(LiveLocalLifeConst.ANCHOR_ID, \"\")");
            liveLocalLifeRoomInfo.setAnchorId(string2);
            String string3 = liveLocalRoomInfo.getString("enter_method", "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(LiveLocalLifeConst.ENTER_METHOD, \"\")");
            liveLocalLifeRoomInfo.setEnterMethod(string3);
            String string4 = liveLocalRoomInfo.getString("click_method", "");
            Intrinsics.checkNotNullExpressionValue(string4, "getString(LiveLocalLifeConst.CLICK_METHOD, \"\")");
            liveLocalLifeRoomInfo.setClickMethod(string4);
            String string5 = liveLocalRoomInfo.getString("action_type", "");
            Intrinsics.checkNotNullExpressionValue(string5, "getString(LiveLocalLifeConst.ACTION_TYPE, \"\")");
            liveLocalLifeRoomInfo.setActionType(string5);
            String string6 = liveLocalRoomInfo.getString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(string6, "getString(LiveLocalLifeC…st.VIDEO_ID, \"undefined\")");
            liveLocalLifeRoomInfo.setVideoId(string6);
            String string7 = liveLocalRoomInfo.getString("request_id", "");
            Intrinsics.checkNotNullExpressionValue(string7, "getString(LiveLocalLifeConst.REQUEST_ID, \"\")");
            liveLocalLifeRoomInfo.setRequestId(string7);
            liveLocalLifeRoomInfo.setAnchor(liveLocalRoomInfo.getBoolean("is_anchor", false));
            liveLocalLifeRoomInfo.setPortrait(liveLocalRoomInfo.getBoolean("is_portrait", false));
            String string8 = liveLocalRoomInfo.getString("data_enter_locallife_live_params", "");
            Intrinsics.checkNotNullExpressionValue(string8, "getString(\"data_enter_locallife_live_params\", \"\")");
            liveLocalLifeRoomInfo.setEnterLocalLifeLiveParams(string8);
            String string9 = liveLocalRoomInfo.getString("locallife_live_enter_action_params", "");
            Intrinsics.checkNotNullExpressionValue(string9, "getString(\"locallife_liv…enter_action_params\", \"\")");
            liveLocalLifeRoomInfo.setEnterLocalLifeLiveActionParams(string9);
            String string10 = liveLocalRoomInfo.getString("data_enter_locallife_live_env_params", "");
            Intrinsics.checkNotNullExpressionValue(string10, "getString(\"data_enter_lo…ife_live_env_params\", \"\")");
            liveLocalLifeRoomInfo.setEnterLocalLifeLiveEnvParams(string10);
            String string11 = liveLocalRoomInfo.getString("search_params", "");
            Intrinsics.checkNotNullExpressionValue(string11, "getString(LiveLocalLifeConst.SEARCH_PARAMS, \"\")");
            liveLocalLifeRoomInfo.setSearchParams(string11);
            String string12 = liveLocalRoomInfo.getString("search_id", "");
            Intrinsics.checkNotNullExpressionValue(string12, "getString(LiveLocalLifeConst.SEARCH_ID, \"\")");
            liveLocalLifeRoomInfo.setSearchId(string12);
            String string13 = liveLocalRoomInfo.getString("search_result_id", "");
            Intrinsics.checkNotNullExpressionValue(string13, "getString(LiveLocalLifeConst.SEARCH_RESULT_ID, \"\")");
            liveLocalLifeRoomInfo.setSearchResultId(string13);
            String string14 = liveLocalRoomInfo.getString("im_tracker_extra", "");
            Intrinsics.checkNotNullExpressionValue(string14, "getString(LiveLocalLifeConst.IM_TRACKER_EXTRA, \"\")");
            liveLocalLifeRoomInfo.setImTrackerExtra(string14);
            String string15 = liveLocalRoomInfo.getString("extra_params", "");
            Intrinsics.checkNotNullExpressionValue(string15, "getString(LiveLocalLifeConst.EXTRA_PARAMS, \"\")");
            liveLocalLifeRoomInfo.setExtraParams(string15);
            String string16 = liveLocalRoomInfo.getString("delivery_status_start", "");
            Intrinsics.checkNotNullExpressionValue(string16, "getString(LiveLocalLifeC…ELIVERY_STATUS_START, \"\")");
            liveLocalLifeRoomInfo.setDeliveryStatusStart(string16);
            String string17 = liveLocalRoomInfo.getString("log_pb", "");
            Intrinsics.checkNotNullExpressionValue(string17, "getString(LiveLocalLifeConst.LOG_PB, \"\")");
            liveLocalLifeRoomInfo.setLogPb(string17);
            String string18 = liveLocalRoomInfo.getString("is_life", "");
            Intrinsics.checkNotNullExpressionValue(string18, "getString(LiveLocalLifeConst.IS_LIFE, \"\")");
            liveLocalLifeRoomInfo.setLife(string18);
            String string19 = liveLocalRoomInfo.getString("feed_resp_from", "");
            Intrinsics.checkNotNullExpressionValue(string19, "getString(LiveLocalLifeConst.FEED_RESP_FROM, \"\")");
            liveLocalLifeRoomInfo.setFeedRespFrom(string19);
            String string20 = liveLocalRoomInfo.getString("life_reflux_info", "");
            Intrinsics.checkNotNullExpressionValue(string20, "getString(LiveLocalLifeC…KEY_LIFE_REFLUX_INFO, \"\")");
            liveLocalLifeRoomInfo.setLifeRefluxInfo(string20);
            String string21 = liveLocalRoomInfo.getString("life_share_id", "");
            Intrinsics.checkNotNullExpressionValue(string21, "getString(LiveLocalLifeC…st.KEY_LIFE_SHARE_ID, \"\")");
            liveLocalLifeRoomInfo.setLifeShareId(string21);
            String string22 = liveLocalRoomInfo.getString("life_live_pack_component_config", "");
            Intrinsics.checkNotNullExpressionValue(string22, "getString(LiveLocalLifeC…ACK_COMPONENT_CONFIG, \"\")");
            liveLocalLifeRoomInfo.setLifeLivePackComponentConfig(string22);
            liveLocalLifeRoomInfo.setLiveLifeEnterParamsString(liveLocalRoomInfo.getString("life_enter_params", ""));
            String string23 = liveLocalRoomInfo.getString("live_recommend_info", "");
            Intrinsics.checkNotNullExpressionValue(string23, "getString(LiveLocalLifeC….LIVE_RECOMMEND_INFO, \"\")");
            liveLocalLifeRoomInfo.setLiveRecommendInfo(string23);
            if (jSONObjectLIZIZ != null) {
                String strOptString = jSONObjectLIZIZ.optString("enter_from_merge");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(ENTER_FROM_MERGE)");
                liveLocalLifeRoomInfo.setEnterFromMerge(strOptString);
                String strOptString2 = jSONObjectLIZIZ.optString("is_other_channel");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(IS_OTHER_CHANNEL)");
                liveLocalLifeRoomInfo.setOtherChannel(strOptString2);
                String strOptString3 = jSONObjectLIZIZ.optString("log_extra");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(LOG_EXTRA)");
                liveLocalLifeRoomInfo.setLogExtra(strOptString3);
                String strOptString4 = jSONObjectLIZIZ.optString("creative_id");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(CREATIVE_ID)");
                liveLocalLifeRoomInfo.setCid(strOptString4);
            }
        } else if (jSONObjectLIZIZ != null) {
            String strOptString5 = jSONObjectLIZIZ.optString("room_id");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(LiveLocalLifeConst.ROOM_ID)");
            liveLocalLifeRoomInfo.setRoomId(strOptString5);
            String strOptString6 = jSONObjectLIZIZ.optString("anchor_id");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(LiveLocalLifeConst.ANCHOR_ID)");
            liveLocalLifeRoomInfo.setAnchorId(strOptString6);
            String strOptString7 = jSONObjectLIZIZ.optString("enter_method");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(LiveLocalLifeConst.ENTER_METHOD)");
            liveLocalLifeRoomInfo.setEnterMethod(strOptString7);
            String strOptString8 = jSONObjectLIZIZ.optString("action_type");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(LiveLocalLifeConst.ACTION_TYPE)");
            liveLocalLifeRoomInfo.setActionType(strOptString8);
            String strOptString9 = jSONObjectLIZIZ.optString("video_id", "undefined");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(LiveLocalLifeC…st.VIDEO_ID, \"undefined\")");
            liveLocalLifeRoomInfo.setVideoId(strOptString9);
            String strOptString10 = jSONObjectLIZIZ.optString("request_id");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(LiveLocalLifeConst.REQUEST_ID)");
            liveLocalLifeRoomInfo.setRequestId(strOptString10);
            String strOptString11 = jSONObjectLIZIZ.optString("enter_from_merge");
            Intrinsics.checkNotNullExpressionValue(strOptString11, "optString(ENTER_FROM_MERGE)");
            liveLocalLifeRoomInfo.setEnterFromMerge(strOptString11);
            String strOptString22 = jSONObjectLIZIZ.optString("is_other_channel");
            Intrinsics.checkNotNullExpressionValue(strOptString22, "optString(IS_OTHER_CHANNEL)");
            liveLocalLifeRoomInfo.setOtherChannel(strOptString22);
            String strOptString32 = jSONObjectLIZIZ.optString("log_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString32, "optString(LOG_EXTRA)");
            liveLocalLifeRoomInfo.setLogExtra(strOptString32);
            String strOptString42 = jSONObjectLIZIZ.optString("creative_id");
            Intrinsics.checkNotNullExpressionValue(strOptString42, "optString(CREATIVE_ID)");
            liveLocalLifeRoomInfo.setCid(strOptString42);
        }
        return liveLocalLifeRoomInfo;
    }

    @JvmStatic
    public static final <T> void LJIIIIZZ(View view, Function0<? extends T> action) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(action, "action");
        if (AnonymousClass0528.LIZ(view)) {
            return;
        }
        action.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(android.content.Context r10, java.lang.String r11) throws java.lang.NumberFormatException {
        /*
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            int r0 = r11.length()
            r9 = 1
            r6 = 0
            if (r0 != 0) goto Le
            return
        Le:
            java.lang.String r1 = "show_live_window_when_open_next_page"
            r5 = 2
            r3 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r11, r1, r6, r5, r3)
            java.lang.String r4 = ""
            if (r0 == 0) goto L34
            android.net.Uri r2 = android.net.Uri.parse(r11)
            java.lang.String r0 = r2.getQueryParameter(r1)
            if (r0 == 0) goto L41
            int r1 = java.lang.Integer.parseInt(r0)
        L28:
            java.lang.String r0 = "show_live_window_request_page"
            java.lang.String r0 = r2.getQueryParameter(r0)
            if (r0 != 0) goto L31
            r0 = r4
        L31:
            X.C2340571Gcu.LIZIZ(r1, r0)
        L34:
            if (r10 != 0) goto L43
            X.0qZr r0 = com.bytedance.locallife.live.util.LiveLifeSaaSUtil.LIZLLL()
            android.app.Activity r10 = r0.getCurrentActivity()
            if (r10 != 0) goto L43
            return
        L41:
            r1 = 0
            goto L28
        L43:
            android.net.Uri r0 = android.net.Uri.parse(r11)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r7 = r0.getAuthority()     // Catch: java.lang.Exception -> Lb2
            if (r7 != 0) goto L4e
            r7 = r4
        L4e:
            java.lang.String r8 = r0.getScheme()     // Catch: java.lang.Exception -> Lb2
            if (r8 != 0) goto L55
            r8 = r4
        L55:
            java.lang.String r2 = r0.getPath()     // Catch: java.lang.Exception -> Lb2
            if (r2 == 0) goto L68
            char[] r1 = new char[r9]     // Catch: java.lang.Exception -> Lb2
            r0 = 47
            r1[r6] = r0     // Catch: java.lang.Exception -> Lb2
            java.lang.String r0 = kotlin.text.StringsKt.trimEnd(r2, r1)     // Catch: java.lang.Exception -> Lb2
            if (r0 == 0) goto L68
            r4 = r0
        L68:
            java.lang.String r0 = "http"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)     // Catch: java.lang.Exception -> Lb2
            if (r0 != 0) goto Lbe
            java.lang.String r0 = "https"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)     // Catch: java.lang.Exception -> Lb2
            if (r0 != 0) goto Lbe
            java.lang.String r0 = "aweme://lynxview"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r11, r0, r6, r5, r3)     // Catch: java.lang.Exception -> Lb2
            java.lang.String r2 = "_popup"
            if (r0 != 0) goto L8a
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r7, r2, r6, r5, r3)     // Catch: java.lang.Exception -> Lb2
            if (r0 != 0) goto L8a
            r1 = 0
            goto L8b
        L8a:
            r1 = 1
        L8b:
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r7, r2, r6, r5, r3)     // Catch: java.lang.Exception -> Lb2
            if (r0 != 0) goto L99
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r4, r2, r6, r5, r3)     // Catch: java.lang.Exception -> Lb2
            if (r0 != 0) goto L99
            r0 = 0
            goto L9a
        L99:
            r0 = 1
        L9a:
            if (r1 == 0) goto Lbe
            if (r0 == 0) goto Lbe
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, java.lang.Object> r0 = com.bytedance.android.locallife.core.service.LifeServiceManager.LIZ
            java.lang.Class<com.bytedance.locallife.host.ILifeBulletService> r0 = com.bytedance.locallife.host.ILifeBulletService.class
            java.lang.Object r2 = com.bytedance.android.locallife.core.service.LifeServiceManager.LIZ(r0)
            com.bytedance.locallife.host.ILifeBulletService r2 = (com.bytedance.locallife.host.ILifeBulletService) r2
            kotlin.jvm.internal.ALambdaS114S1000000_19 r1 = new kotlin.jvm.internal.ALambdaS114S1000000_19
            r0 = 3
            r1.<init>(r11, r0)
            r2.open(r10, r11, r3, r1)
            return
        Lb2:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.l.uti.liv489"
            java.lang.String r0 = "useBulletPopup"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lbe:
            X.0pDU r0 = com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt.LJJJJI()
            r0.openSchema(r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2340481Gcl.LJII(android.content.Context, java.lang.String):void");
    }

    @JvmStatic
    public static final void LIZ(Context context, final Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!HostServiceUtilsKt.LJI().isLogin()) {
            HostServiceUtilsKt.LJI().LIZ(context, "live_detail", "live_room", new C161Z() { // from class: X.1Gcm
                @Override // X.C161Z
                public final void LIZ() {
                }

                @Override // X.C161Z
                public final void onResultOK() {
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }
            });
            if (function02 != null) {
                function02.invoke();
                return;
            }
            return;
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }
}
