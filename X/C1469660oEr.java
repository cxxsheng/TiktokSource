package X;

import android.text.TextUtils;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.api.utils.OpenPlatformHostInfoPresenter;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469660oEr {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (!TextUtils.isEmpty(Mob.CC.getValue("is_other_channel", C2359291HGy.LIZLLL().getFilter(LiveAdLog.class)))) {
            return Mob.CC.getValue("is_other_channel", C2359291HGy.LIZLLL().getFilter(LiveAdLog.class));
        }
        return LIZLLL("is_other_channel");
    }

    public static String LIZJ() {
        String str;
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str2 = "";
        if (!(filter instanceof C274770Aj2)) {
            return "";
        }
        AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
        if (!abstractC1816306xC.LIZ.containsKey("enter_from")) {
            str = "";
        } else {
            str = abstractC1816306xC.LIZ.get("enter_from");
        }
        if (abstractC1816306xC.LIZ.containsKey("source")) {
            str2 = abstractC1816306xC.LIZ.get("source");
        }
        Map<String, String> map = abstractC1816306xC.LIZ;
        LogValueMapUtil.dataMapping(str, str2, map);
        if (OpenPlatformHostInfoPresenter.LIZ() && map.containsKey("enter_from_ad_type") && !TextUtils.isEmpty(map.get("enter_from_ad_type"))) {
            return map.get("enter_from_ad_type");
        }
        return map.get("enter_from_merge");
    }

    public static Map LIZIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        JSONObject jSONObject;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object obj;
        String str = ProfileManager.VERSION;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String logExtra = LiveAdLog.inst().getLogExtra();
        Intrinsics.checkNotNull(logExtra);
        boolean z9 = false;
        if (logExtra.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = null;
        if (!z) {
            logExtra = null;
        }
        if (logExtra != null) {
            linkedHashMap.put("launch_from", "ad");
            linkedHashMap.put(Scene.SCENE_SERVICE, LaunchParamConstant$Scene.LIZLLL);
            String strLIZ = LIZ();
            if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!(!z2)) {
                strLIZ = null;
            }
            if (strLIZ == null) {
                strLIZ = "natural";
            }
            linkedHashMap.put("is_ad_channel", strLIZ);
            String adId = LiveAdLog.inst().getAdId();
            Intrinsics.checkNotNull(adId);
            if (adId.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                adId = null;
            }
            if (adId != null) {
                linkedHashMap.put("aid", adId);
                linkedHashMap.put("ad_id", adId);
            }
            String creativeId = LiveAdLog.inst().getCreativeId();
            Intrinsics.checkNotNull(creativeId);
            if (creativeId.length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z4) {
                creativeId = null;
            }
            if (creativeId != null) {
                linkedHashMap.put("cid", creativeId);
            }
            linkedHashMap.put("log_extra", logExtra);
            try {
                jSONObject = new JSONObject(logExtra);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.liv701", "glivadlp", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = null;
            }
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("project_id");
                if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!(!z5)) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    linkedHashMap.put("project_id", strOptString);
                }
                String strOptString2 = jSONObject.optString("promotion_id");
                if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2)) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (!(!z6)) {
                    strOptString2 = null;
                }
                if (strOptString2 != null) {
                    linkedHashMap.put("promotion_id", strOptString2);
                }
                String strOptString3 = jSONObject.optString("clickid");
                if (strOptString3 != null && !StringsKt__StringsKt.isBlank(strOptString3)) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (!(!z7)) {
                    strOptString3 = null;
                }
                if (strOptString3 != null) {
                    linkedHashMap.put("clickid", strOptString3);
                }
                Object objOpt = jSONObject.opt("is_double_stock");
                if (objOpt instanceof Boolean) {
                    if (!((Boolean) objOpt).booleanValue()) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_double_stock", obj);
                } else if (objOpt instanceof Integer) {
                    linkedHashMap.put("is_double_stock", String.valueOf(((Number) objOpt).intValue()));
                } else if (objOpt instanceof String) {
                    linkedHashMap.put("is_double_stock", objOpt);
                }
                linkedHashMap.put("is_soft_ad", String.valueOf(jSONObject.optInt("is_soft_ad")));
                String strOptString4 = jSONObject.optString("rit");
                String strOptString5 = jSONObject.optString("orit");
                if (!TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString5)) {
                    if (Intrinsics.areEqual(strOptString4, strOptString5)) {
                        str = "0";
                    }
                    linkedHashMap.put("is_blind_ad", str);
                }
                Intrinsics.checkNotNull(strOptString4);
                if (strOptString4.length() > 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (!z8) {
                    strOptString4 = null;
                }
                if (strOptString4 != null) {
                    linkedHashMap.put("rit", strOptString4);
                }
                Intrinsics.checkNotNull(strOptString5);
                if (strOptString5.length() > 0) {
                    z9 = true;
                }
                if (z9) {
                    str2 = strOptString5;
                }
                if (str2 != null) {
                    linkedHashMap.put("orit", str2);
                }
            }
        }
        return linkedHashMap;
    }

    public static String LIZLLL(String str) {
        String value = Mob.CC.getValue(str, C2359291HGy.LIZLLL().getFilter(C274780Aj3.class));
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static void LJFF(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter instanceof C274770Aj2) {
            C274770Aj2 c274770Aj2 = (C274770Aj2) filter;
            String commonParams = c274770Aj2.getCommonParams("conversation_id");
            if (commonParams != null) {
                map.put("conversation_id", commonParams);
            }
            String commonParams2 = c274770Aj2.getCommonParams("from_user_id");
            if (commonParams2 != null) {
                map.put("from_uid", commonParams2);
            }
            String commonParams3 = c274770Aj2.getCommonParams("group_chat_owner_id");
            if (commonParams3 != null) {
                map.put("group_chat_owner_id", commonParams3);
            }
            String commonParams4 = c274770Aj2.getCommonParams("chat_type");
            if (commonParams4 != null) {
                map.put("chat_type", commonParams4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.android.livesdkapi.depend.model.live.Room r7, java.util.Map r8) {
        /*
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r7 == 0) goto L23
            java.lang.String r1 = r7.getIdStr()
            if (r1 == 0) goto L12
            java.lang.String r0 = "room_id"
            r8.put(r0, r1)
        L12:
            java.lang.String r1 = r7.getRequestId()
            if (r1 == 0) goto L1d
            java.lang.String r0 = "request_id"
            r8.put(r0, r1)
        L1d:
            java.lang.String r1 = r7.getOwnerUserIdString()
            if (r1 != 0) goto L33
        L23:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            java.lang.String r1 = r0.getCurrentUserIdStr()
        L33:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "anchor_id"
            r8.put(r0, r1)
            java.lang.String r5 = "1"
            java.lang.String r6 = "0"
            if (r7 == 0) goto L53
            com.bytedance.android.live.base.model.user.User r0 = r7.getOwner()
            if (r0 == 0) goto L53
            boolean r0 = r0.isFollowing()
            if (r0 == 0) goto Lc9
            r1 = r5
        L4e:
            java.lang.String r0 = "follow_status"
            r8.put(r0, r1)
        L53:
            X.04YG r4 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r2 = 0
            r1 = 3
            r0 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r4, r0, r2, r1)
            if (r0 == 0) goto L77
            X.04Zt r0 = r0.LJI()
            if (r0 == 0) goto L77
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L72
            r5 = r6
        L72:
            java.lang.String r0 = "if_clear_mode"
            r8.put(r0, r5)
        L77:
            java.lang.String r1 = LIZ()
            if (r1 != 0) goto L7f
            java.lang.String r1 = ""
        L7f:
            java.lang.String r0 = "is_other_channel"
            r8.put(r0, r1)
            java.lang.String r1 = LIZ()
            if (r1 == 0) goto L92
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L92
            if (r1 != 0) goto L94
        L92:
            java.lang.String r1 = "natural"
        L94:
            java.lang.String r0 = "is_ad_channel"
            r8.put(r0, r1)
            java.lang.String r3 = "enter_method"
            java.lang.String r1 = LIZLLL(r3)
            java.lang.String r0 = "live_enter_method"
            r8.put(r0, r1)
            java.lang.String r2 = "action_type"
            java.lang.String r1 = LIZLLL(r2)
            java.lang.String r0 = "live_action_type"
            r8.put(r0, r1)
            java.lang.String r0 = LIZLLL(r3)
            r8.put(r3, r0)
            java.lang.String r0 = LIZLLL(r2)
            r8.put(r2, r0)
            java.lang.String r1 = LIZJ()
            if (r1 == 0) goto Lc8
            java.lang.String r0 = "enter_from_merge"
            r8.put(r0, r1)
        Lc8:
            return
        Lc9:
            r1 = r6
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1469660oEr.LJ(com.bytedance.android.livesdkapi.depend.model.live.Room, java.util.Map):void");
    }
}
