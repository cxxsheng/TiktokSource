package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0spf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1646240spf {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str, C0IQG logFilter) {
        String str2;
        Intrinsics.checkNotNullParameter(logFilter, "logFilter");
        Map<String, String> map = logFilter.getMap();
        if (map == null || (str2 = map.get(str)) == null) {
            return "";
        }
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static JSONObject LIZ(IRoom iRoom, DataCenter dataCenter, InterfaceC1645360soF interfaceC1645360soF, int i) throws JSONException {
        long liveRoomMode;
        String strLIZIZ;
        InterfaceC1646250spg interfaceC1646250spg;
        Map mapLIZJ;
        long j;
        String string;
        int i2;
        int diamondCount;
        Object objLJFF;
        boolean z;
        Object objLJFF2;
        boolean z2;
        String anchorId;
        String string2;
        InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
        Bundle value;
        String strValueOf;
        Object objLJFF3;
        List<IBaseUser> listLJII;
        Object objCreateFailure;
        Map<String, Object> map;
        boolean z3;
        JSONObject jSONObjectVH = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).VH(dataCenter);
        String strJL0 = ((C17O1) C658270Pl8.LIZ(C17O1.class)).JL0(dataCenter);
        InterfaceC1148830ftO interfaceC1148830ftO = null;
        if (strJL0 != null) {
            if (!C1639930sfU.LIZ(strJL0)) {
                strJL0 = null;
            }
            if (strJL0 != null) {
                jSONObjectVH.put("multi_stream_log_pb", strJL0);
            }
        }
        String str = "";
        boolean z4 = true;
        if (DouPlusUtil.LIZJ(dataCenter)) {
            JSONObject jSONObject = new JSONObject();
            String str2 = DouPlusUtil.LJ(dataCenter).get("log_extra");
            if (str2 == null) {
                str2 = "";
            }
            Set of = SetsKt__SetsKt.setOf((Object[]) new String[]{"req_id", "rit", "orit"});
            try {
                if (str2.length() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    str2 = "{}";
                }
                objCreateFailure = new JSONObject(str2);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.sen11.ext30", "gedouplu1l", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
            if (jSONObject2 != null && (map = JsonExtKt.toMap(jSONObject2)) != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    if (of.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    jSONObject.put((String) entry2.getKey(), entry2.getValue().toString());
                }
                String str3 = DouPlusUtil.LJ(dataCenter).get("value");
                if (str3 == null) {
                    str3 = "";
                }
                jSONObject.put("value", str3);
                jSONObject.put("is_ad_event", ProfileManager.VERSION);
                jSONObject.put("category", "umeng");
                jSONObject.put("event_source", "ad.promotionorder.extfaas");
                jSONObject.put("os", "android");
            }
            jSONObjectVH.put("douplus_info", jSONObject);
        }
        if (interfaceC1645360soF != null) {
            boolean zLJIILLIIL = GiftUtilsKt.LJIILLIIL();
            if (zLJIILLIIL) {
                i2 = 1;
            } else {
                i2 = -1;
            }
            jSONObjectVH.put("is_vs", i2);
            ILiteGiftProtocol iLiteGiftProtocol = interfaceC1645360soF.LIZIZ().LIZ;
            if (iLiteGiftProtocol != null) {
                diamondCount = iLiteGiftProtocol.getDiamondCount();
            } else {
                diamondCount = 0;
            }
            int size = diamondCount * i;
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647370srU.class);
            } else {
                objLJFF = null;
            }
            C1647370srU c1647370srU = (C1647370srU) objLJFF;
            if (c1647370srU != null && c1647370srU.LJIIIIZZ()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ2, C1647370srU.class);
                } else {
                    objLJFF3 = null;
                }
                C1647370srU c1647370srU2 = (C1647370srU) objLJFF3;
                if (c1647370srU2 != null) {
                    listLJII = c1647370srU2.LJII();
                } else {
                    listLJII = null;
                }
                if (listLJII != null) {
                    size *= listLJII.size();
                }
            }
            jSONObjectVH.put("diamond", size);
            GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ3 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ3, C1647370srU.class);
            } else {
                objLJFF2 = null;
            }
            C1647370srU c1647370srU3 = (C1647370srU) objLJFF2;
            if (c1647370srU3 != null && c1647370srU3.LJIIIIZZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                jSONObjectVH.put("to_user_type", "all_mic");
            } else {
                if (iRoom != null) {
                    anchorId = iRoom.getAnchorId();
                } else {
                    anchorId = null;
                }
                if (!Intrinsics.areEqual(anchorId, interfaceC1645360soF.LJFF().LJI()) && !zLJIILLIIL) {
                    jSONObjectVH.put("to_user_type", "guest");
                } else {
                    jSONObjectVH.put("to_user_type", "anchor");
                }
            }
            C1645340soD c1645340soDLJFF = interfaceC1645360soF.LJFF();
            if (!TextUtils.isEmpty(c1645340soDLJFF.LJI)) {
                string2 = c1645340soDLJFF.LJI;
            } else {
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null && (value = interfaceC1162704ZyNl1.getValue()) != null) {
                    string2 = value.getString("gift_source");
                } else {
                    string2 = null;
                }
            }
            if (TextUtils.isEmpty(string2)) {
                strValueOf = "gift_tab";
            } else {
                strValueOf = String.valueOf(string2);
            }
            jSONObjectVH.put("gift_source", strValueOf);
            if (TextUtils.equals("gift_tab", strValueOf)) {
                jSONObjectVH.put("is_search", interfaceC1645360soF.LJFF().LJJJJIZL ? 1 : 0);
                jSONObjectVH.put("page_type", interfaceC1645360soF.LJFF().LJJ);
            }
            jSONObjectVH.put("gift_source_method", "gift_source_method_unknown");
        }
        if (iRoom != null) {
            liveRoomMode = iRoom.getLiveRoomMode();
        } else {
            liveRoomMode = -1;
        }
        jSONObjectVH.put("live_room_mode", liveRoomMode);
        String strChangeMode2String = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).changeMode2String(C20866216eH.LIZ());
        if (strChangeMode2String != null && strChangeMode2String.length() != 0) {
            z4 = false;
        }
        if (z4) {
            strChangeMode2String = "send_gift_scene_unknown";
        }
        jSONObjectVH.put("send_gift_scene", strChangeMode2String);
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null) {
            Bundle value2 = giftContextLIZIZ2.nl1().getValue();
            if (value2 != null && (string = value2.getString("gift_show_from")) != null) {
                str = string;
            }
            if (!TextUtils.isEmpty(str)) {
                if (!Intrinsics.areEqual("hourly", str) && !Intrinsics.areEqual("regional", str)) {
                    if (Intrinsics.areEqual("bottom_tab", str)) {
                        str = "icon";
                    }
                } else {
                    str = "hour_rank";
                }
                jSONObjectVH.put("gift_show_from", str);
            } else {
                jSONObjectVH.put("gift_show_from", "icon");
            }
            if (value2 != null) {
                j = value2.getLong("guest_link_channel_id");
            } else {
                j = 0;
            }
            if (j != 0) {
                jSONObjectVH.put("guest_link_channel_id", j);
            }
        }
        jSONObjectVH.put("gift_show_method", "gift_show_method_unknown");
        InterfaceC20878216gD interfaceC20878216gD = (InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class);
        LogCommon logCommon = LogCommon.LIVE_AD_LOG;
        C17N9 c17n9LJLJJLL = interfaceC20878216gD.LJLJJLL(logCommon);
        Object objLIZIZ = "null";
        if (c17n9LJLJJLL == null) {
            strLIZIZ = "null";
        } else {
            strLIZIZ = LIZIZ("is_other_channel", c17n9LJLJJLL);
        }
        if (!TextUtils.isEmpty(strLIZIZ)) {
            C17N9 c17n9LJLJJLL2 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(logCommon);
            if (c17n9LJLJJLL2 != null) {
                objLIZIZ = LIZIZ("is_other_channel", c17n9LJLJJLL2);
            }
        } else {
            C17N9 c17n9LJLJJLL3 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
            if (c17n9LJLJJLL3 != null) {
                objLIZIZ = LIZIZ("is_other_channel", c17n9LJLJJLL3);
            }
        }
        jSONObjectVH.put("is_other_channel", objLIZIZ);
        C17N9 c17n9LJLJJLL4 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
        if (c17n9LJLJJLL4 instanceof InterfaceC1646250spg) {
            interfaceC1646250spg = (InterfaceC1646250spg) c17n9LJLJJLL4;
        } else {
            interfaceC1646250spg = null;
        }
        if (interfaceC1646250spg != null) {
            jSONObjectVH.put("homepage_hot_scene", interfaceC1646250spg.getCommonParams());
        }
        JSONObject jSONObject3 = new JSONObject();
        C17N9 c17n9LJLJJLL5 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.LIVE_SEARCH_LOG);
        if (c17n9LJLJJLL5 instanceof InterfaceC1148830ftO) {
            interfaceC1148830ftO = (InterfaceC1148830ftO) c17n9LJLJJLL5;
        }
        if (interfaceC1148830ftO != null && (mapLIZJ = interfaceC1148830ftO.LIZJ()) != null) {
            Object obj = mapLIZJ.get("search_id");
            if (obj != null) {
                jSONObject3.put("sid", obj);
            }
            Object obj2 = mapLIZJ.get("search_result_id");
            if (obj2 != null) {
                jSONObject3.put("srid", obj2);
            }
            Object obj3 = mapLIZJ.get("list_item_id");
            if (obj3 != null) {
                jSONObject3.put("liid", obj3);
            }
            Object obj4 = mapLIZJ.get("search_third_item_id");
            if (obj4 != null) {
                jSONObject3.put("stiid", obj4);
            }
        }
        jSONObjectVH.put("live_enter_search_attr", jSONObject3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        C17N9 c17n9LJLJJLL6 = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.ROOM);
        if (c17n9LJLJJLL6 != null) {
            c17n9LJLJJLL6.LIZ(linkedHashMap2);
        }
        Object obj5 = linkedHashMap2.get("request_id");
        if (obj5 != null) {
            jSONObjectVH.put("request_id", obj5);
        }
        return jSONObjectVH;
    }
}
