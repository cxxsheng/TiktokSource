package com.bytedance.android.ec.common.api.jump.model;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.log.ECBaseExceptionMonitor;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.model.response.RoomInfo;
import com.bytedance.android.shopping.anchorv3.utils.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class LiveRoomParams extends AbsBaseParams implements Serializable, IEntranceInfo, IAddToCartEntranceInfo {
    public final String authorId;
    public final String displayAnchorId;
    public final Map<String, String> displayReportParams;
    public final String displayRoomId;
    public final String displaySecAnchorId;
    public final Map<String, String> ecomLiveParams;
    public final String ecomSceneId;
    public final Function0<Unit> hasShowNoticeInShop;
    public final Function0<String> hourlyPurchaseShopId;
    public final Function0<Integer> instantType;
    public final Function0<Boolean> isHourArrivedRoom;
    public final JSONObject multiRoomData;
    public final JSONObject passThroughLogData;
    public final Map<String, String> reportParams;
    public final String roomId;
    public final Function0<RoomInfo> roomInfo;
    public final Function0<Integer> roomType;
    public final String roomUniqueKey;
    public final Function0<String> screenType;
    public final Lazy searchParams$delegate;
    public final String secAuthorId;
    public final Function0<Boolean> shouldShowAddressNotice;

    public final LiveRoomParams copy(String roomId, String roomUniqueKey, String authorId, String secAuthorId, Function0<String> screenType, String ecomSceneId, Map<String, String> reportParams, Map<String, String> ecomLiveParams, JSONObject jSONObject, Function0<String> hourlyPurchaseShopId, Function0<Boolean> shouldShowAddressNotice, Function0<Unit> hasShowNoticeInShop, Function0<Boolean> isHourArrivedRoom, Function0<Integer> roomType, String displayRoomId, String displayAnchorId, String displaySecAnchorId, Map<String, String> displayReportParams, Function0<RoomInfo> roomInfo, JSONObject jSONObject2, Function0<Integer> instantType) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        Intrinsics.checkNotNullParameter(hourlyPurchaseShopId, "hourlyPurchaseShopId");
        Intrinsics.checkNotNullParameter(shouldShowAddressNotice, "shouldShowAddressNotice");
        Intrinsics.checkNotNullParameter(hasShowNoticeInShop, "hasShowNoticeInShop");
        Intrinsics.checkNotNullParameter(isHourArrivedRoom, "isHourArrivedRoom");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(displayRoomId, "displayRoomId");
        Intrinsics.checkNotNullParameter(displayAnchorId, "displayAnchorId");
        Intrinsics.checkNotNullParameter(displaySecAnchorId, "displaySecAnchorId");
        Intrinsics.checkNotNullParameter(displayReportParams, "displayReportParams");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(instantType, "instantType");
        return new LiveRoomParams(roomId, roomUniqueKey, authorId, secAuthorId, screenType, ecomSceneId, reportParams, ecomLiveParams, jSONObject, hourlyPurchaseShopId, shouldShowAddressNotice, hasShowNoticeInShop, isHourArrivedRoom, roomType, displayRoomId, displayAnchorId, displaySecAnchorId, displayReportParams, roomInfo, jSONObject2, instantType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveRoomParams)) {
            return false;
        }
        LiveRoomParams liveRoomParams = (LiveRoomParams) obj;
        return Intrinsics.areEqual(this.roomId, liveRoomParams.roomId) && Intrinsics.areEqual(this.roomUniqueKey, liveRoomParams.roomUniqueKey) && Intrinsics.areEqual(this.authorId, liveRoomParams.authorId) && Intrinsics.areEqual(this.secAuthorId, liveRoomParams.secAuthorId) && Intrinsics.areEqual(this.screenType, liveRoomParams.screenType) && Intrinsics.areEqual(this.ecomSceneId, liveRoomParams.ecomSceneId) && Intrinsics.areEqual(this.reportParams, liveRoomParams.reportParams) && Intrinsics.areEqual(this.ecomLiveParams, liveRoomParams.ecomLiveParams) && Intrinsics.areEqual(this.passThroughLogData, liveRoomParams.passThroughLogData) && Intrinsics.areEqual(this.hourlyPurchaseShopId, liveRoomParams.hourlyPurchaseShopId) && Intrinsics.areEqual(this.shouldShowAddressNotice, liveRoomParams.shouldShowAddressNotice) && Intrinsics.areEqual(this.hasShowNoticeInShop, liveRoomParams.hasShowNoticeInShop) && Intrinsics.areEqual(this.isHourArrivedRoom, liveRoomParams.isHourArrivedRoom) && Intrinsics.areEqual(this.roomType, liveRoomParams.roomType) && Intrinsics.areEqual(this.displayRoomId, liveRoomParams.displayRoomId) && Intrinsics.areEqual(this.displayAnchorId, liveRoomParams.displayAnchorId) && Intrinsics.areEqual(this.displaySecAnchorId, liveRoomParams.displaySecAnchorId) && Intrinsics.areEqual(this.displayReportParams, liveRoomParams.displayReportParams) && Intrinsics.areEqual(this.roomInfo, liveRoomParams.roomInfo) && Intrinsics.areEqual(this.multiRoomData, liveRoomParams.multiRoomData) && Intrinsics.areEqual(this.instantType, liveRoomParams.instantType);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((this.roomId.hashCode() * 31) + this.roomUniqueKey.hashCode()) * 31) + this.authorId.hashCode()) * 31) + this.secAuthorId.hashCode()) * 31) + this.screenType.hashCode()) * 31) + this.ecomSceneId.hashCode()) * 31) + this.reportParams.hashCode()) * 31) + this.ecomLiveParams.hashCode()) * 31;
        JSONObject jSONObject = this.passThroughLogData;
        int iHashCode2 = (((((((((((((((((((((iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31) + this.hourlyPurchaseShopId.hashCode()) * 31) + this.shouldShowAddressNotice.hashCode()) * 31) + this.hasShowNoticeInShop.hashCode()) * 31) + this.isHourArrivedRoom.hashCode()) * 31) + this.roomType.hashCode()) * 31) + this.displayRoomId.hashCode()) * 31) + this.displayAnchorId.hashCode()) * 31) + this.displaySecAnchorId.hashCode()) * 31) + this.displayReportParams.hashCode()) * 31) + this.roomInfo.hashCode()) * 31;
        JSONObject jSONObject2 = this.multiRoomData;
        return ((iHashCode2 + (jSONObject2 != null ? jSONObject2.hashCode() : 0)) * 31) + this.instantType.hashCode();
    }

    public String toString() {
        return "LiveRoomParams(roomId=" + this.roomId + ", roomUniqueKey=" + this.roomUniqueKey + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", screenType=" + this.screenType + ", ecomSceneId=" + this.ecomSceneId + ", reportParams=" + this.reportParams + ", ecomLiveParams=" + this.ecomLiveParams + ", passThroughLogData=" + this.passThroughLogData + ", hourlyPurchaseShopId=" + this.hourlyPurchaseShopId + ", shouldShowAddressNotice=" + this.shouldShowAddressNotice + ", hasShowNoticeInShop=" + this.hasShowNoticeInShop + ", isHourArrivedRoom=" + this.isHourArrivedRoom + ", roomType=" + this.roomType + ", displayRoomId=" + this.displayRoomId + ", displayAnchorId=" + this.displayAnchorId + ", displaySecAnchorId=" + this.displaySecAnchorId + ", displayReportParams=" + this.displayReportParams + ", roomInfo=" + this.roomInfo + ", multiRoomData=" + this.multiRoomData + ", instantType=" + this.instantType + ')';
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getDisplayAnchorId() {
        return this.displayAnchorId;
    }

    public final Map<String, String> getDisplayReportParams() {
        return this.displayReportParams;
    }

    public final String getDisplayRoomId() {
        return this.displayRoomId;
    }

    public final String getDisplaySecAnchorId() {
        return this.displaySecAnchorId;
    }

    public final Map<String, String> getEcomLiveParams() {
        return this.ecomLiveParams;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final Function0<Unit> getHasShowNoticeInShop() {
        return this.hasShowNoticeInShop;
    }

    public final Function0<String> getHourlyPurchaseShopId() {
        return this.hourlyPurchaseShopId;
    }

    public final Function0<Integer> getInstantType() {
        return this.instantType;
    }

    public final JSONObject getMultiRoomData() {
        return this.multiRoomData;
    }

    public final JSONObject getPassThroughLogData() {
        return this.passThroughLogData;
    }

    public final Map<String, String> getReportParams() {
        return this.reportParams;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final Function0<RoomInfo> getRoomInfo() {
        return this.roomInfo;
    }

    public final Function0<Integer> getRoomType() {
        return this.roomType;
    }

    public final String getRoomUniqueKey() {
        return this.roomUniqueKey;
    }

    public final Function0<String> getScreenType() {
        return this.screenType;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final Function0<Boolean> getShouldShowAddressNotice() {
        return this.shouldShowAddressNotice;
    }

    public final Function0<Boolean> isHourArrivedRoom() {
        return this.isHourArrivedRoom;
    }

    public final String getActionType() {
        String str = this.reportParams.get("action_type");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getAwemeAdType() {
        return this.reportParams.get("aweme_ad_type");
    }

    public final String getCreativeId() {
        return this.reportParams.get("creative_id");
    }

    public final String getDisplayFollowStatus() {
        String str = this.displayReportParams.get("follow_status");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getEnterFromMerge() {
        String str = this.reportParams.get("enter_from_merge");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getEnterMethod() {
        String str = this.reportParams.get("enter_method");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getFollowStatus() {
        String str = this.reportParams.get("follow_status");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getGroupId() {
        return this.reportParams.get("group_id");
    }

    public final String getLiveRecommendInfo() {
        return this.reportParams.get("live_recommend_info");
    }

    public final String getLiveTrackerParams() {
        return this.reportParams.get("live_tracker_params");
    }

    public final String getLogExtra() {
        return this.reportParams.get("log_extra");
    }

    public final String getRequestId() {
        return this.reportParams.get("request_id");
    }

    public final String getSearchId() {
        return this.reportParams.get("search_id");
    }

    public final String getSearchParams() {
        return (String) this.searchParams$delegate.getValue();
    }

    public final String getSearchType() {
        return this.reportParams.get("search_type");
    }

    public final boolean isDisplayRoom() {
        return Intrinsics.areEqual(this.roomId, this.displayRoomId);
    }

    public final String isOtherChannel() {
        return this.reportParams.get("is_other_channel");
    }

    public final Map<String, String> getEcomLiveParamsEventParams() {
        HashMap map = new HashMap(this.ecomLiveParams);
        map.remove("jump_schema");
        map.remove("pass_through_log_data");
        map.remove("multi_room_data");
        map.remove("single_room_data");
        return map;
    }

    public final String getSourcePage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getEnterFromMerge());
        sb.append("_temai_");
        sb.append(getEnterMethod());
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> generaInitialData() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("room_id", this.roomId);
        pairArr[1] = TuplesKt.to("author_id", this.authorId);
        pairArr[2] = TuplesKt.to("sec_author_id", this.secAuthorId);
        pairArr[3] = TuplesKt.to("is_followed", getFollowStatus());
        Map mutableMap = MapsKt__MapsKt.toMutableMap(this.ecomLiveParams);
        JSONObject jSONObject = this.passThroughLogData;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        String str = "";
        if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        }
        mutableMap.put("pass_through_log_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        JSONObject jSONObject2 = this.multiRoomData;
        if (jSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)) != null) {
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        mutableMap.put("multi_room_data", str);
        pairArr[4] = TuplesKt.to("ecom_live_params", mutableMap);
        pairArr[5] = TuplesKt.to("ecom_scene_id", this.ecomSceneId);
        pairArr[6] = TuplesKt.to("report_params", this.reportParams);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IEntranceInfo
    public JSONObject entranceInfo() throws JSONException {
        List<Long> ecomLinkmicRoomIds;
        String sourcePage;
        Map<String, String> map;
        JSONObject jSONObject = new JSONObject();
        LiveRoomParams liveRoomParams = (LiveRoomParams) getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
        if (liveRoomParams != null && (map = liveRoomParams.reportParams) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.com.api.ju.mo.liv77", "enti", "java/lang/Exception", ProfileManager.VERSION);
                    ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
                }
            }
        }
        try {
            jSONObject.put("enter_from", "live");
            if (liveRoomParams != null) {
                sourcePage = liveRoomParams.getSourcePage();
            } else {
                sourcePage = null;
            }
            jSONObject.put("category_name", sourcePage);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.com.api.ju.mo.liv77", "enti", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e2);
        }
        for (Map.Entry<String, String> entry2 : getEcomLiveParamsEventParams().entrySet()) {
            try {
                jSONObject.put(entry2.getKey(), entry2.getValue());
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.e.com.api.ju.mo.liv77", "enti", "java/lang/Exception", ProfileManager.VERSION);
                ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e3);
            }
        }
        try {
            jSONObject.put("ecom_scene_id", this.ecomSceneId);
            jSONObject.put("display_room_id", this.displayRoomId);
            jSONObject.put("display_anchor_id", this.displayAnchorId);
            jSONObject.put("display_sec_anchor_id", this.displaySecAnchorId);
            jSONObject.put("display_follow_status", getDisplayFollowStatus());
            RoomInfo roomInfoInvoke = this.roomInfo.invoke();
            if (roomInfoInvoke != null && (ecomLinkmicRoomIds = roomInfoInvoke.getEcomLinkmicRoomIds()) != null) {
                jSONObject.put("ecom_linkmic_room_ids", GsonHelper.get().toJson(ecomLinkmicRoomIds));
                return jSONObject;
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.com.api.ju.mo.liv77", "enti", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e4);
        }
        return jSONObject;
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IAddToCartEntranceInfo
    public JSONObject addToCartEntranceInfo() throws JSONException {
        List<Long> ecomLinkmicRoomIds;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("carrier_source", getEnterFromMerge());
            jSONObject.putOpt("source_method", getEnterMethod());
            jSONObject.putOpt("ecom_group_type", "live");
            jSONObject.putOpt("carrier_type", "live_add_to_cart");
            jSONObject.putOpt("room_id", this.roomId);
            jSONObject.putOpt("anchor_id", this.authorId);
            jSONObject.putOpt("follow_status", getFollowStatus());
            jSONObject.putOpt("request_id", getRequestId());
            jSONObject.putOpt("group_id", getGroupId());
            jSONObject.putOpt("enter_from_merge", getEnterFromMerge());
            jSONObject.putOpt("enter_method", getEnterMethod());
            jSONObject.putOpt("action_type", getActionType());
            jSONObject.putOpt("creative_id", getCreativeId());
            jSONObject.putOpt("is_other_channel", isOtherChannel());
            jSONObject.putOpt("live_tracker_params", getLiveTrackerParams());
            jSONObject.putOpt("add_cart_source", "live");
            String str = this.reportParams.get("search_params");
            if (str != null) {
                jSONObject.putOpt("search_params", str);
            } else {
                jSONObject.putOpt("search_params", getSearchParams());
            }
            jSONObject.putOpt("log_extra", getLogExtra());
            JSONObject jSONObject2 = this.passThroughLogData;
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject2.opt(next);
                    if (objOpt != null) {
                        jSONObject.putOpt(next, objOpt.toString());
                    }
                }
            }
            jSONObject.put("ecom_scene_id", this.ecomSceneId);
            jSONObject.put("display_room_id", this.displayRoomId);
            jSONObject.put("display_anchor_id", this.displayAnchorId);
            jSONObject.put("display_sec_anchor_id", this.displaySecAnchorId);
            jSONObject.put("display_follow_status", getDisplayFollowStatus());
            RoomInfo roomInfoInvoke = this.roomInfo.invoke();
            if (roomInfoInvoke != null && (ecomLinkmicRoomIds = roomInfoInvoke.getEcomLinkmicRoomIds()) != null) {
                jSONObject.put("ecom_linkmic_room_ids", GsonHelper.get().toJson(ecomLinkmicRoomIds));
                return jSONObject;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.com.api.ju.mo.liv77", "atcar1enti", "java/lang/Exception", ProfileManager.VERSION);
            ECBaseExceptionMonitor.INSTANCE.ensureNotReachHere(e);
        }
        return jSONObject;
    }

    public static final class Factory implements AbsBaseParams.Factory {
        public final String LIZ;
        public final String LIZIZ;
        public final String LIZJ;
        public final String LIZLLL;
        public final Function0<String> LJ;
        public final String LJFF;
        public final Map<String, String> LJI;
        public final Map<String, String> LJII;
        public final JSONObject LJIIIIZZ;
        public final Function0<String> LJIIIZ;
        public final Function0<Boolean> LJIIJ;
        public final Function0<Unit> LJIIJJI;
        public final Function0<Boolean> LJIIL;
        public final Function0<Integer> LJIILIIL;
        public final String LJIILJJIL;
        public final String LJIILL;
        public final String LJIILLIIL;
        public final Map<String, String> LJIIZILJ;
        public final Function0<RoomInfo> LJIJ;
        public final JSONObject LJIJI;
        public final Function0<Integer> LJIJJ;

        public Factory() {
            throw null;
        }

        @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams.Factory
        public final <T extends AbsBaseParams> T create(KClass<T> modelClass) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (Intrinsics.areEqual(modelClass, Reflection.getOrCreateKotlinClass(LiveRoomParams.class))) {
                return new LiveRoomParams(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ);
            }
            Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) modelClass).newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (T) objNewInstance;
        }

        public Factory(String roomId, String authorId, String secAuthorId, String ecomSceneId, Map reportParams, Map ecomLiveParams) {
            AFLambdaS311S0000000_14 screenType = AFLambdaS311S0000000_14.get$arr$(4);
            AFLambdaS311S0000000_14 hourlyPurchaseShopId = AFLambdaS311S0000000_14.get$arr$(5);
            AFLambdaS311S0000000_14 shouldShowAddressNotice = AFLambdaS311S0000000_14.get$arr$(6);
            AFLambdaS311S0000000_14 hasShowNoticeInShop = AFLambdaS311S0000000_14.get$arr$(7);
            AFLambdaS311S0000000_14 isHourArrivedRoom = AFLambdaS311S0000000_14.get$arr$(8);
            AFLambdaS311S0000000_14 roomType = AFLambdaS311S0000000_14.get$arr$(9);
            AFLambdaS311S0000000_14 roomInfo = AFLambdaS311S0000000_14.get$arr$(10);
            AFLambdaS311S0000000_14 instantType = AFLambdaS311S0000000_14.get$arr$(11);
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(authorId, "authorId");
            Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
            Intrinsics.checkNotNullParameter(reportParams, "reportParams");
            Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
            Intrinsics.checkNotNullParameter(hourlyPurchaseShopId, "hourlyPurchaseShopId");
            Intrinsics.checkNotNullParameter(shouldShowAddressNotice, "shouldShowAddressNotice");
            Intrinsics.checkNotNullParameter(hasShowNoticeInShop, "hasShowNoticeInShop");
            Intrinsics.checkNotNullParameter(isHourArrivedRoom, "isHourArrivedRoom");
            Intrinsics.checkNotNullParameter(roomType, "roomType");
            Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
            Intrinsics.checkNotNullParameter(instantType, "instantType");
            this.LIZ = roomId;
            this.LIZIZ = "";
            this.LIZJ = authorId;
            this.LIZLLL = secAuthorId;
            this.LJ = screenType;
            this.LJFF = ecomSceneId;
            this.LJI = reportParams;
            this.LJII = ecomLiveParams;
            this.LJIIIIZZ = null;
            this.LJIIIZ = hourlyPurchaseShopId;
            this.LJIIJ = shouldShowAddressNotice;
            this.LJIIJJI = hasShowNoticeInShop;
            this.LJIIL = isHourArrivedRoom;
            this.LJIILIIL = roomType;
            this.LJIILJJIL = roomId;
            this.LJIILL = authorId;
            this.LJIILLIIL = secAuthorId;
            this.LJIIZILJ = reportParams;
            this.LJIJ = roomInfo;
            this.LJIJI = null;
            this.LJIJJ = instantType;
        }
    }

    public LiveRoomParams(String roomId, String roomUniqueKey, String authorId, String secAuthorId, Function0<String> screenType, String ecomSceneId, Map<String, String> reportParams, Map<String, String> ecomLiveParams, JSONObject jSONObject, Function0<String> hourlyPurchaseShopId, Function0<Boolean> shouldShowAddressNotice, Function0<Unit> hasShowNoticeInShop, Function0<Boolean> isHourArrivedRoom, Function0<Integer> roomType, String displayRoomId, String displayAnchorId, String displaySecAnchorId, Map<String, String> displayReportParams, Function0<RoomInfo> roomInfo, JSONObject jSONObject2, Function0<Integer> instantType) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomUniqueKey, "roomUniqueKey");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        Intrinsics.checkNotNullParameter(ecomLiveParams, "ecomLiveParams");
        Intrinsics.checkNotNullParameter(hourlyPurchaseShopId, "hourlyPurchaseShopId");
        Intrinsics.checkNotNullParameter(shouldShowAddressNotice, "shouldShowAddressNotice");
        Intrinsics.checkNotNullParameter(hasShowNoticeInShop, "hasShowNoticeInShop");
        Intrinsics.checkNotNullParameter(isHourArrivedRoom, "isHourArrivedRoom");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(displayRoomId, "displayRoomId");
        Intrinsics.checkNotNullParameter(displayAnchorId, "displayAnchorId");
        Intrinsics.checkNotNullParameter(displaySecAnchorId, "displaySecAnchorId");
        Intrinsics.checkNotNullParameter(displayReportParams, "displayReportParams");
        Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
        Intrinsics.checkNotNullParameter(instantType, "instantType");
        this.roomId = roomId;
        this.roomUniqueKey = roomUniqueKey;
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        this.screenType = screenType;
        this.ecomSceneId = ecomSceneId;
        this.reportParams = reportParams;
        this.ecomLiveParams = ecomLiveParams;
        this.passThroughLogData = jSONObject;
        this.hourlyPurchaseShopId = hourlyPurchaseShopId;
        this.shouldShowAddressNotice = shouldShowAddressNotice;
        this.hasShowNoticeInShop = hasShowNoticeInShop;
        this.isHourArrivedRoom = isHourArrivedRoom;
        this.roomType = roomType;
        this.displayRoomId = displayRoomId;
        this.displayAnchorId = displayAnchorId;
        this.displaySecAnchorId = displaySecAnchorId;
        this.displayReportParams = displayReportParams;
        this.roomInfo = roomInfo;
        this.multiRoomData = jSONObject2;
        this.instantType = instantType;
        this.searchParams$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 4));
    }
}
