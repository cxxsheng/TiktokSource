package X;

import android.text.TextUtils;
import android.util.LongSparseArray;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.live.impl.utils.LimitSizeQueue;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.strategy.AdStrategyFeatures;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomStats;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zst, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917880Zst extends AbstractC918200ZtP implements InterfaceC912790Zkg, InterfaceC300990BkE {
    public static final C917880Zst b;
    public static final C917890Zsu c;
    public static final LimitSizeQueue<LimitSizeQueue<JSONObject>> d;
    public static final ConcurrentHashMap<Long, JSONObject> e;
    public static long f;
    public static IRoom g;

    @Override // X.AbstractC918200ZtP
    public final void LIZLLL(String event, String name) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    @Override // X.InterfaceC300990BkE
    public final List<String> LIZ() {
        List<String> listLIZIZ = c.LIZIZ();
        if (listLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZIZ;
    }

    static {
        C917880Zst c917880Zst = new C917880Zst();
        b = c917880Zst;
        C917890Zsu value = C917900Zsv.LIZ.getValue();
        c = value;
        d = new LimitSizeQueue<>(value.LIZJ());
        e = new ConcurrentHashMap<>();
        if (value.LIZ()) {
            FeatureManager.LIZ.LJFF(c917880Zst);
            IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
            if (iMiddlewareHostAction != null) {
                iMiddlewareHostAction.registerSmartClientFeatureProducer(c917880Zst);
            }
        }
    }

    public static JSONObject LJI() throws JSONException {
        long jLongValue;
        long jLongValue2;
        int iIntValue;
        Object feature;
        IBaseUser owner;
        IBaseUser owner2;
        IFollowInfo followInfo;
        IBaseUser owner3;
        IFollowInfo followInfo2;
        try {
            JSONObject jSONObject = new JSONObject();
            IRoom iRoom = g;
            if (iRoom != null && (owner3 = iRoom.getOwner()) != null && (followInfo2 = owner3.getFollowInfo()) != null) {
                jLongValue = followInfo2.getFollowerCount();
            } else {
                jLongValue = ((Number) FeatureManager.LIZ.getFeature("anchor_fans_count", 0L)).longValue();
            }
            jSONObject.put("anchor_fans_count", jLongValue);
            IRoom iRoom2 = g;
            if (iRoom2 != null && (owner2 = iRoom2.getOwner()) != null && (followInfo = owner2.getFollowInfo()) != null) {
                jLongValue2 = followInfo.getFollowingCount();
            } else {
                jLongValue2 = ((Number) FeatureManager.LIZ.getFeature("anchor_follow_count", 0L)).longValue();
            }
            jSONObject.put("anchor_follow_count", jLongValue2);
            IRoom iRoom3 = g;
            if (iRoom3 != null && (owner = iRoom3.getOwner()) != null) {
                iIntValue = owner.getGender();
            } else {
                iIntValue = ((Number) FeatureManager.LIZ.getFeature("anchor_gender", 0)).intValue();
            }
            jSONObject.put("anchor_gender", iIntValue);
            IRoom iRoom4 = g;
            if (iRoom4 == null || (feature = iRoom4.getAnchorId()) == null) {
                feature = FeatureManager.LIZ.getFeature("anchor_id", 0);
            }
            jSONObject.put("anchor_id", feature);
            return jSONObject;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.im.log13.LiveTabGuideFeatureFilter", "generateAnchorFeatures", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveTabGuideFeatureFilter", String.valueOf(e2));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.json.JSONObject] */
    public static JSONObject LJII() throws JSONException {
        int totalUser;
        long followStatus;
        List listEmptyList;
        long followerCount;
        int gender;
        IFollowInfo followInfo;
        IFollowInfo followInfo2;
        IFollowInfo followInfo3;
        String str = "";
        IRoom iRoom = g;
        if (iRoom != null) {
            try {
                FeatureManager featureManager = FeatureManager.LIZ;
                LongSparseArray longSparseArray = (LongSparseArray) featureManager.getFeature("live_room_type", new LongSparseArray());
                ?? jSONObject = new JSONObject();
                jSONObject.put("enter_from_merge", featureManager.getFeature("preview_enter_from_merge", ""));
                jSONObject.put("enter_method", featureManager.getFeature("preview_enter_method", ""));
                jSONObject.put("room_id", iRoom.getId());
                jSONObject.put("room_user_count", iRoom.getUserCount());
                IRoomStats stats = iRoom.getStats();
                ?? r15 = 0;
                if (stats != null) {
                    totalUser = stats.getTotalUser();
                } else {
                    totalUser = 0;
                }
                jSONObject.put("room_total_user_count", totalUser);
                IBaseUser owner = iRoom.getOwner();
                long followingCount = 0;
                if (owner != null && (followInfo3 = owner.getFollowInfo()) != null) {
                    followStatus = followInfo3.getFollowStatus();
                } else {
                    followStatus = 0;
                }
                jSONObject.put("follow_status", followStatus);
                String str2 = (String) longSparseArray.get(iRoom.getRoomId());
                if (str2 == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                jSONObject.putOpt("room_tags", new JSONArray((Collection) listEmptyList));
                b.getClass();
                jSONObject.put("live_room_type", LJIIIIZZ(iRoom));
                String itemExplicitInfo = iRoom.getItemExplicitInfo();
                if (itemExplicitInfo == null) {
                    itemExplicitInfo = "";
                }
                jSONObject.put("live_recommend_info", itemExplicitInfo);
                jSONObject.put("room_position", ((Number) featureManager.getFeature("live_selected_position", 0)).intValue());
                jSONObject.put("live_mode", iRoom.getStreamType().ordinal());
                IBaseUser owner2 = iRoom.getOwner();
                if (owner2 != null && (followInfo2 = owner2.getFollowInfo()) != null) {
                    followerCount = followInfo2.getFollowerCount();
                } else {
                    followerCount = 0;
                }
                jSONObject.put("anchor_fans_count", followerCount);
                IBaseUser owner3 = iRoom.getOwner();
                if (owner3 != null && (followInfo = owner3.getFollowInfo()) != null) {
                    followingCount = followInfo.getFollowingCount();
                }
                jSONObject.put("anchor_follow_count", followingCount);
                IBaseUser owner4 = iRoom.getOwner();
                if (owner4 != null) {
                    gender = owner4.getGender();
                } else {
                    gender = 0;
                }
                jSONObject.put("anchor_gender", gender);
                String anchorId = iRoom.getAnchorId();
                if (anchorId != null) {
                    str = anchorId;
                }
                jSONObject.put("anchor_id", str);
                AdStrategyFeatures adStrategyFeatures = iRoom.getAdStrategyFeatures();
                if (adStrategyFeatures != null) {
                    boolean zIsAd = adStrategyFeatures.isAd();
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    r15 = zIsAd;
                }
                jSONObject.put("live_is_ad", r15);
                return jSONObject;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.im.log13.LiveTabGuideFeatureFilter", "generateCurRoomFeatures", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveTabGuideFeatureFilter", String.valueOf(e2));
                return null;
            }
        }
        LimitSizeQueue limitSizeQueue = (LimitSizeQueue) CollectionsKt___CollectionsKt.lastOrNull(d);
        if (limitSizeQueue == null) {
            return null;
        }
        return (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(limitSizeQueue);
    }

    public static int LJIIIIZZ(IRoom iRoom) {
        int i;
        IRoomAuthStatus roomAuthStatus;
        IRoomAuthStatus roomAuthStatus2;
        IRoomCart roomCart;
        if (TextUtils.equals(iRoom.isEcomCart(), ProfileManager.VERSION) || ((roomCart = iRoom.getRoomCart()) != null && roomCart.getShowCartExt() == 1)) {
            i = 0;
        } else {
            i = -1;
        }
        if (iRoom.getBusinessLive() == 1 && (((roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.getCommerceCard() == 0) || ((roomAuthStatus2 = iRoom.getRoomAuthStatus()) != null && roomAuthStatus2.getCommerceCard() == 1))) {
            i = 1;
        }
        if (iRoom.getHasGamePromote() == 1 || iRoom.isGameRoom() == 1) {
            return 2;
        }
        return i;
    }

    @Override // X.InterfaceC300990BkE
    public final JSONObject LIZIZ(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = jSONArray.get(i).toString();
                if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "list", false, 2, (Object) null)) {
                    jSONObject.putOpt(string, new JSONArray((Collection) FeatureManager.LIZ.getFeature(string, CollectionsKt__CollectionsKt.emptyList())));
                } else {
                    jSONObject.putOpt(string, FeatureManager.LIZ.getFeature(string, new Object()));
                }
            }
            return jSONObject;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.im.log13.LiveTabGuideFeatureFilter", "gfea", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveTabGuideFeatureFilter", String.valueOf(e2));
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4 A[PHI: r6
      0x00f4: PHI (r6v10 ??) = (r6v1 ??), (r6v2 ??), (r6v3 ??), (r6v4 ??), (r6v5 ??), (r6v6 ??), (r6v8 ??), (r6v11 ??) binds: [B:47:0x00f1, B:63:0x00f4, B:37:0x007e, B:33:0x0072, B:28:0x005b, B:29:0x005d, B:23:0x004b, B:9:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v5, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // X.InterfaceC912620ZkP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T getFeature(java.lang.String r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C917880Zst.getFeature(java.lang.String):java.lang.Object");
    }

    @Override // X.InterfaceC912790Zkg
    public void onEvent(String eventName, Map<String, String> params) throws JSONException, NumberFormatException {
        LimitSizeQueue limitSizeQueue;
        JSONObject jSONObject;
        String string;
        long j;
        LimitSizeQueue limitSizeQueue2;
        long j2;
        JSONObject jSONObject2;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Long lValueOf = null;
        if (Intrinsics.areEqual(eventName, "livesdk_live_play")) {
            ConcurrentHashMap<Long, JSONObject> concurrentHashMap = e;
            String str = params.get("room_id");
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            concurrentHashMap.remove(Long.valueOf(j));
            String str2 = params.get("entrance_room_id");
            if (str2 != null) {
                lValueOf = Long.valueOf(Long.parseLong(str2));
            }
            long j3 = f;
            if (lValueOf != null && lValueOf.longValue() == j3 && (limitSizeQueue2 = (LimitSizeQueue) CollectionsKt___CollectionsKt.lastOrNull(d)) != null) {
                try {
                    JSONObject jSONObject3 = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(limitSizeQueue2);
                    if (jSONObject3 != null) {
                        jSONObject3.put("draw_next", 1);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.im.log13.LiveTabGuideFeatureFilter", "updateLastRoomDrawStatus", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("LiveTabGuideFeatureFilter", e2.getMessage());
                }
                FeatureManager featureManager = FeatureManager.LIZ;
                LongSparseArray longSparseArray = (LongSparseArray) featureManager.getFeature("live_room_type", new LongSparseArray());
                String str3 = params.get("room_id");
                if (str3 != null) {
                    j2 = Long.parseLong(str3);
                } else {
                    j2 = 0;
                }
                try {
                    jSONObject2 = new JSONObject();
                    String str4 = params.get("enter_from_merge");
                    String str5 = "";
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject2.put("enter_from_merge", str4);
                    String str6 = params.get("enter_method");
                    if (str6 == null) {
                        str6 = "";
                    }
                    jSONObject2.put("enter_method", str6);
                    jSONObject2.put("room_id", j2);
                    jSONObject2.put("room_user_count", ((Number) featureManager.getFeature("user_count_in_cur_room", 0)).intValue());
                    jSONObject2.put("room_total_user_count", ((Number) featureManager.getFeature("total_user_count_in_cur_room", 0)).intValue());
                    jSONObject2.put("follow_status", ((Number) featureManager.getFeature("follow_status", 0)).intValue());
                    String str7 = (String) longSparseArray.get(j2);
                    if (str7 == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) str7, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    jSONObject2.putOpt("room_tags", new JSONArray((Collection) listEmptyList));
                    jSONObject2.put("live_room_type", ((Number) featureManager.getFeature("live_toolbar_status", 0)).intValue());
                    String str8 = params.get("live_recommend_info");
                    if (str8 == null) {
                        str8 = "";
                    }
                    jSONObject2.put("live_recommend_info", str8);
                    jSONObject2.put("room_position", ((Number) featureManager.getFeature("live_selected_position", 0)).intValue());
                    jSONObject2.put("live_mode", featureManager.getFeature("live_mode", ""));
                    jSONObject2.put("anchor_fans_count", ((Number) featureManager.getFeature("anchor_fans_count", 0)).intValue());
                    jSONObject2.put("anchor_follow_count", ((Number) featureManager.getFeature("anchor_follow_count", 0)).intValue());
                    jSONObject2.put("anchor_gender", ((Number) featureManager.getFeature("anchor_gender", 0)).intValue());
                    String str9 = params.get("anchor_id");
                    if (str9 != null) {
                        str5 = str9;
                    }
                    jSONObject2.put("anchor_id", str5);
                    jSONObject2.put("entrance_room_id", f);
                    jSONObject2.put("draw_next", 0);
                    boolean zBooleanValue = ((Boolean) featureManager.getFeature("live_is_ad", Boolean.FALSE)).booleanValue();
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    jSONObject2.put("live_is_ad", zBooleanValue ? 1 : 0);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.im.log13.LiveTabGuideFeatureFilter", "generateHistoryRoomFeatures", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("LiveTabGuideFeatureFilter", e3.getMessage());
                    jSONObject2 = new JSONObject();
                }
                limitSizeQueue2.add(jSONObject2);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(eventName, "livesdk_live_duration") && (limitSizeQueue = (LimitSizeQueue) CollectionsKt___CollectionsKt.lastOrNull(d)) != null && (jSONObject = (JSONObject) CollectionsKt___CollectionsKt.lastOrNull(limitSizeQueue)) != null) {
            Object objOpt = jSONObject.opt("room_id");
            if (objOpt != null) {
                string = objOpt.toString();
            } else {
                string = null;
            }
            if (TextUtils.equals(string, params.get("room_id"))) {
                String str10 = params.get("duration");
                if (str10 != null) {
                    lValueOf = Long.valueOf(Long.parseLong(str10));
                }
                jSONObject.putOpt("duration", lValueOf);
            }
        }
    }
}
