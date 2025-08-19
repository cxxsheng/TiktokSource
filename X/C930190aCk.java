package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotsearch.HotSearchLiveItem;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930190aCk extends BaseStatefulMethod<C821150W3a, Object> {
    public static final C930190aCk a = new C930190aCk();
    public static final C930200aCl b = C930200aCl.a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
    public final PermissionGroup getPermissionGroup() {
        return PermissionGroup.PROTECTED;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C821150W3a c821150W3a, CallContext p1) throws JSONException {
        String idString;
        String idStr;
        String idString2;
        String idStr2;
        String requestId;
        String string;
        String idString3;
        String idStr3;
        C821150W3a param = c821150W3a;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(p1, "p1");
        try {
            Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), String.valueOf(param.LIZIZ()), (Class<Object>) HotSearchLiveItem.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            HotSearchLiveItem item = (HotSearchLiveItem) objFromJson;
            String strLIZ = param.LIZ();
            if (Intrinsics.areEqual(strLIZ, "cell_show")) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (!item.isPlaceHolder()) {
                    Pair[] pairArr = new Pair[8];
                    User user = item.getUser();
                    if (user != null) {
                        idString2 = user.getIdString();
                    } else {
                        idString2 = null;
                    }
                    pairArr[0] = TuplesKt.to("anchor_id", idString2);
                    Room room = item.getRoom();
                    if (room != null) {
                        idStr2 = room.getIdStr();
                    } else {
                        idStr2 = null;
                    }
                    pairArr[1] = TuplesKt.to("room_id", idStr2);
                    User user2 = item.getUser();
                    if (user2 != null) {
                        requestId = user2.getRequestId();
                    } else {
                        requestId = null;
                    }
                    pairArr[2] = TuplesKt.to("request_id", requestId);
                    Room room2 = item.getRoom();
                    if (room2 != null) {
                        string = Integer.valueOf(room2.visibilityRange).toString();
                    } else {
                        string = null;
                    }
                    pairArr[3] = TuplesKt.to("visibility_range", string);
                    pairArr[4] = TuplesKt.to("enter_from_merge", "live_search_section");
                    pairArr[5] = TuplesKt.to("enter_method", "more_list");
                    pairArr[6] = TuplesKt.to("request_page", "more_list");
                    pairArr[7] = TuplesKt.to("action_type", "click");
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
                    Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                    Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
                    if (!(!mapCreateReportParams.isEmpty())) {
                        PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                        mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
                    }
                    for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                        if (entry.getValue() != null) {
                            mapMutableMapOf.put(entry.getKey(), String.valueOf(entry.getValue()));
                        }
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapMutableMapOf.size()));
                    for (Map.Entry entry2 : mapMutableMapOf.entrySet()) {
                        Object key = entry2.getKey();
                        Object value = entry2.getValue();
                        if (value == null) {
                            value = "";
                        }
                        linkedHashMap.put(key, value);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", linkedHashMap, "com.ss.android.ugc.aweme.hotsearch.RankingLiveListActivity", "com.ss.android.ugc.aweme.hotsearch.RankingLiveListActivity$OverallRankListTrackerMethod", "mobShow", "(Lcom/ss/android/ugc/aweme/hotsearch/HotSearchLiveItem;)V", "0");
                    if (item.isAdLiveItem()) {
                        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
                        c19810812WhLIZ.LJFF(item.getAwemeRawAd());
                        c19810812WhLIZ.LIZ = "search_liverank_ad";
                        c19810812WhLIZ.LIZIZ = "show";
                        c19810812WhLIZ.LJIIIZ("rank_link");
                        Pair[] pairArr2 = new Pair[2];
                        User user3 = item.getUser();
                        if (user3 != null) {
                            idString3 = user3.getIdString();
                        } else {
                            idString3 = null;
                        }
                        pairArr2[0] = TuplesKt.to("anchor_id", idString3);
                        Room room3 = item.getRoom();
                        if (room3 != null) {
                            idStr3 = room3.getIdStr();
                        } else {
                            idStr3 = null;
                        }
                        pairArr2[1] = TuplesKt.to("room_id", idStr3);
                        c19810812WhLIZ.LIZIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr2)));
                        c19810812WhLIZ.LJIIJ(null);
                        return;
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(strLIZ, "cell_click")) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.isAdLiveItem()) {
                    C19810812Wh c19810812WhLIZ2 = C19810912Wi.LIZ();
                    c19810812WhLIZ2.LJFF(item.getAwemeRawAd());
                    c19810812WhLIZ2.LIZ = "search_liverank_ad";
                    c19810812WhLIZ2.LIZIZ = "click";
                    c19810812WhLIZ2.LJIIIZ("rank_link");
                    Pair[] pairArr3 = new Pair[2];
                    User user4 = item.getUser();
                    if (user4 != null) {
                        idString = user4.getIdString();
                    } else {
                        idString = null;
                    }
                    pairArr3[0] = TuplesKt.to("anchor_id", idString);
                    Room room4 = item.getRoom();
                    if (room4 != null) {
                        idStr = room4.getIdStr();
                    } else {
                        idStr = null;
                    }
                    pairArr3[1] = TuplesKt.to("room_id", idStr);
                    c19810812WhLIZ2.LIZIZ(new JSONObject(MapsKt__MapsKt.mapOf(pairArr3)));
                    c19810812WhLIZ2.LJIIJ(null);
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot1.ran6", "inv1", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
    }
}
