package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleMessageSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleFinishMessage;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20912616ll extends C20899216jb {
    public static long e;
    public static final /* synthetic */ int f = 0;

    public final C20898916jY LJIILLIIL() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.p2();
        }
        return null;
    }

    public final C20899316jc LJIJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.a0();
        }
        return null;
    }

    public final String LJIIZILJ() {
        long pkValueType;
        boolean z;
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC20910516lQ battleSettings;
        IBattleConfigSetting battleConfigSetting;
        IBattleSelfSettingRate selfSettingRate;
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        InterfaceC20912116lg interfaceC20912116lgU12 = null;
        if (interfaceC20901816k1 != null) {
            interfaceC20912116lgU12 = interfaceC20901816k1.U1();
        }
        if (interfaceC20912116lgU12 != null && (battleSettings = interfaceC20912116lgU12.getBattleSettings()) != null && (battleConfigSetting = battleSettings.getBattleConfigSetting()) != null && (selfSettingRate = battleConfigSetting.getSelfSettingRate()) != null) {
            pkValueType = selfSettingRate.getPkValueType();
        } else {
            pkValueType = 0;
        }
        if (pkValueType > 0) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (interfaceC20912116lgU1 = interfaceC20901816k12.U1()) != null && interfaceC20912116lgU1.LLLF()) {
            return "vote";
        }
        if (z) {
            return "customize_pk";
        }
        return "routine_pk";
    }

    public final void LJIJJ(String type) {
        int iLIZLLL;
        Comparable comparableValueOf;
        AbstractC20930516oe abstractC20930516oeLJ;
        long jLIZJ;
        String str;
        AbstractC20930516oe abstractC20930516oeLJ2;
        InterfaceC20912116lg interfaceC20912116lgLIZIZ;
        InterfaceC20910516lQ battleSettings;
        C20893516ig c20893516igU2;
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20893516igU2 = interfaceC20901816k1.u2()) != null) {
            iLIZLLL = c20893516igU2.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        linkedHashMap.put("match_type", Integer.valueOf(iLIZLLL));
        linkedHashMap.put("pk_mode", type);
        linkedHashMap.put("mode_type", LJIIZILJ());
        C20898916jY c20898916jYLJIILLIIL = LJIILLIIL();
        if (c20898916jYLJIILLIIL != null && (interfaceC20912116lgLIZIZ = c20898916jYLJIILLIIL.LIZIZ()) != null && (battleSettings = interfaceC20912116lgLIZIZ.getBattleSettings()) != null) {
            comparableValueOf = Long.valueOf(battleSettings.getDuration());
        } else {
            comparableValueOf = "null";
        }
        linkedHashMap.put("pk_duration", comparableValueOf);
        C20898916jY c20898916jYLJIILLIIL2 = LJIILLIIL();
        if (c20898916jYLJIILLIIL2 == null || (abstractC20930516oeLJ = c20898916jYLJIILLIIL2.LJ()) == null) {
            abstractC20930516oeLJ = "";
        }
        linkedHashMap.put("error_code", abstractC20930516oeLJ);
        linkedHashMap.put("error_msg", LJIIZILJ());
        C20898916jY c20898916jYLJIILLIIL3 = LJIILLIIL();
        if (c20898916jYLJIILLIIL3 != null) {
            jLIZJ = c20898916jYLJIILLIIL3.LIZJ();
        } else {
            jLIZJ = 0;
        }
        linkedHashMap.put("pk_id", Long.valueOf(jLIZJ));
        if (LJIIJ()) {
            C20899316jc c20899316jcLJIJ = LJIJ();
            if (c20899316jcLJIJ != null) {
                C20898916jY c20898916jYLJIILLIIL4 = LJIILLIIL();
                if (c20898916jYLJIILLIIL4 == null || (abstractC20930516oeLJ2 = c20898916jYLJIILLIIL4.LJ()) == null || (str = abstractC20930516oeLJ2.LIZJ) == null) {
                    str = "";
                }
                C20899316jc.LJI(c20899316jcLJIJ, "multi_pk_end", 0, str, 0, iLIZLLL, type, null, LJIIZILJ(), 74);
            }
            LJJI(this, "multi_pk_end", linkedHashMap, null, 12);
            return;
        }
        LIZLLL(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_pk_end ");
        sb.append(type);
        sb.append(" params=");
        sb.append(linkedHashMap);
        C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
    }

    public final void LJIJJLI(String type) {
        int iLIZLLL;
        Comparable comparableValueOf;
        long jLIZJ;
        InterfaceC20912116lg interfaceC20912116lgLIZIZ;
        InterfaceC20910516lQ battleSettings;
        C20893516ig c20893516igU2;
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20893516igU2 = interfaceC20901816k1.u2()) != null) {
            iLIZLLL = c20893516igU2.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        linkedHashMap.put("match_type", Integer.valueOf(iLIZLLL));
        linkedHashMap.put("pk_mode", type);
        linkedHashMap.put("mode_type", LJIIZILJ());
        C20898916jY c20898916jYLJIILLIIL = LJIILLIIL();
        if (c20898916jYLJIILLIIL != null && (interfaceC20912116lgLIZIZ = c20898916jYLJIILLIIL.LIZIZ()) != null && (battleSettings = interfaceC20912116lgLIZIZ.getBattleSettings()) != null) {
            comparableValueOf = Long.valueOf(battleSettings.getDuration());
        } else {
            comparableValueOf = "null";
        }
        linkedHashMap.put("pk_duration", comparableValueOf);
        C20898916jY c20898916jYLJIILLIIL2 = LJIILLIIL();
        if (c20898916jYLJIILLIIL2 != null) {
            jLIZJ = c20898916jYLJIILLIIL2.LIZJ();
        } else {
            jLIZJ = 0;
        }
        linkedHashMap.put("pk_id", Long.valueOf(jLIZJ));
        if (LJIIJ()) {
            C20899316jc c20899316jcLJIJ = LJIJ();
            if (c20899316jcLJIJ != null) {
                C20899316jc.LJI(c20899316jcLJIJ, "multi_pk_start", 0, LJIIZILJ(), 0, iLIZLLL, type, null, null, 202);
            }
            LJJI(this, "multi_pk_start", linkedHashMap, null, 12);
            return;
        }
        LIZLLL(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_pk_start ");
        sb.append(type);
        sb.append(" params=");
        sb.append(linkedHashMap);
        C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
    }

    public final void LJIL(ILinkMicBattleFinishMessage msg) {
        String str;
        PlayMode playModeLIZLLL;
        C20900116jk c20900116jkI;
        Long lValueOf;
        Long lValueOf2;
        long jLIZJ;
        C20900116jk c20900116jkI2;
        AbstractC20930516oe abstractC20930516oeLJ;
        String str2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(C1638940sdt.LIZ(msg)));
        int endReason = msg.getEndReason();
        String str3 = "";
        if (endReason == 0) {
            str = "TimeUp";
        } else if (1 == endReason) {
            str = "CutShort";
        } else if (2 == endReason) {
            str = "ModeWin";
        } else if (3 == endReason) {
            str = "StartPkGame";
        } else if (4 == endReason) {
            str = "InBattleRestart";
        } else if (5 == endReason) {
            str = "MultipleMatches3";
        } else if (6 == endReason) {
            str = "SecKill";
        } else if (7 == endReason) {
            str = "ScoreControl";
        } else if (8 == endReason) {
            str = "GuestRtcOffline";
        } else if (11 == endReason) {
            str = "RoomClose";
        } else if (12 == endReason) {
            str = "NormalToMultiple";
        } else if (13 == endReason) {
            str = "MultipleInvite";
        } else if (14 == endReason) {
            str = "ChangeMode";
        } else if (16 != endReason) {
            str = "";
        } else {
            str = "StartOpenGame";
        }
        linkedHashMap.put("end_reason", str);
        Map<String, IBattleUserInfo> battleUserInfoMap = msg.getBattleUserInfoMap();
        if (battleUserInfoMap != null) {
            linkedHashMap.put("pk_user_cnt", Integer.valueOf(battleUserInfoMap.size()));
            StringBuilder sb = new StringBuilder("{");
            for (Map.Entry entry : MapsKt__MapsKt.toMap(battleUserInfoMap).entrySet()) {
                sb.append((String) entry.getKey());
                sb.append(':');
                sb.append(C268160AWd.LIZ((IBattleUserInfo) entry.getValue()));
                sb.append(';');
            }
            sb.append('}');
            linkedHashMap.put("battle_user_info", sb.toString());
        }
        IBattleMessageSetting battleSetting = msg.getBattleSetting();
        if (battleSetting != null) {
            linkedHashMap.put("pk_id", Long.valueOf(battleSetting.getBattleId()));
            linkedHashMap.put("pk_channel_id", Long.valueOf(battleSetting.getChannelId()));
            linkedHashMap.put("pk_duration", Long.valueOf(battleSetting.getDuration()));
            linkedHashMap.put("pk_start_time", Long.valueOf(battleSetting.getStartTimeMs()));
            linkedHashMap.put("pk_punish_duration", Long.valueOf(battleSetting.getPunishDuration()));
            linkedHashMap.put("pk_punish_start_time", Long.valueOf(battleSetting.getPunishStartTimeMs()));
            linkedHashMap.put("battle_type", Integer.valueOf(battleSetting.getBattleType()));
        }
        C20898916jY c20898916jYLJIILLIIL = LJIILLIIL();
        if (c20898916jYLJIILLIIL != null) {
            playModeLIZLLL = c20898916jYLJIILLIIL.LIZLLL();
        } else {
            playModeLIZLLL = null;
        }
        linkedHashMap.put("pk_mode", String.valueOf(playModeLIZLLL));
        C20898916jY c20898916jYLJIILLIIL2 = LJIILLIIL();
        if (c20898916jYLJIILLIIL2 != null && (abstractC20930516oeLJ = c20898916jYLJIILLIIL2.LJ()) != null && (str2 = abstractC20930516oeLJ.LIZJ) != null) {
            str3 = str2;
        }
        linkedHashMap.put("pk_state", str3);
        if (msg.getEndReason() == 6 && LJIIJ()) {
            LJJI(this, "battle_finish_by_instant_kill", linkedHashMap, null, 12);
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20900116jkI2 = interfaceC20901816k1.i()) != null && c20900116jkI2.LJI() && msg.getEndReason() == 12) {
            LJJI(this, "unexpected_multi_pk_finish", linkedHashMap, null, 12);
        }
        if (LJIIJ()) {
            LJJI(this, "receive_battle_finish_msg", linkedHashMap, null, 12);
            InterfaceC20901816k1 interfaceC20901816k12 = this.d;
            if (interfaceC20901816k12 != null && (c20900116jkI = interfaceC20901816k12.i()) != null && c20900116jkI.LJI()) {
                IBattleMessageSetting battleSetting2 = msg.getBattleSetting();
                if (battleSetting2 != null) {
                    lValueOf = Long.valueOf(battleSetting2.getBattleId());
                } else {
                    lValueOf = null;
                }
                C20898916jY c20898916jYLJIILLIIL3 = LJIILLIIL();
                if (c20898916jYLJIILLIIL3 != null) {
                    lValueOf2 = Long.valueOf(c20898916jYLJIILLIIL3.LIZJ());
                } else {
                    lValueOf2 = null;
                }
                if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    C20898916jY c20898916jYLJIILLIIL4 = LJIILLIIL();
                    if (c20898916jYLJIILLIIL4 != null) {
                        jLIZJ = c20898916jYLJIILLIIL4.LIZJ();
                    } else {
                        jLIZJ = 0;
                    }
                    linkedHashMap.put("local_pk_id", Long.valueOf(jLIZJ));
                    LJJI(this, "battle_finish_msg_pk_id_mismatch", linkedHashMap, null, 12);
                    return;
                }
                return;
            }
            return;
        }
        LIZLLL(linkedHashMap);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receive_battle_finish_msg params=");
        sb2.append(linkedHashMap);
        C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb2));
    }

    public final void LJIILIIL(long j, Throwable th) throws JSONException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_channel_id", Long.valueOf(j));
        if (th != null) {
            LJJ(this, "change_pk_team_failed", th, linkedHashMap);
        } else {
            LJJI(this, "change_pk_team_success", linkedHashMap, null, 12);
        }
    }

    public C20912616ll(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        super(interfaceC20896516jA, interfaceC1487320ohL, c20900616jp);
    }

    public final void LJIIL(long j, String mode, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_channel_id", Long.valueOf(j));
        linkedHashMap.put("target_mode", mode);
        if (th != null) {
            LJJ(this, "change_pk_mode_failed", th, linkedHashMap);
        } else {
            LJJI(this, "change_pk_mode_success", linkedHashMap, null, 12);
        }
    }

    public static void LJJ(C20912616ll c20912616ll, String event, Throwable th, Map params) throws JSONException {
        Object objCreateFailure;
        int errorCode;
        String errorMsg;
        ApiServerException apiServerException;
        ApiException apiException;
        c20912616ll.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        c20912616ll.LJFF(params);
        try {
            objCreateFailure = new JSONObject(new HashMap(params));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.rev.im.mul1.ut.mul122", "senfaimo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (th != null) {
            C20899216jb.LJIIJJI(th, jSONObject);
        }
        C20878916gK.LIZIZ("ttlive_anchor_link_multi_pk", "event: " + event + " params=" + params, null);
        boolean z = th instanceof ApiServerException;
        if (z && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        if (!z || (apiServerException = (ApiServerException) th) == null || (errorMsg = apiServerException.getErrorMsg()) == null) {
            errorMsg = "";
        }
        LJIJI(c20912616ll, event, jSONObject, errorCode, errorMsg, null, null, null, 80);
    }

    public static void LJJI(C20912616ll c20912616ll, String event, Map params, HashMap map, int i) {
        HashMap map2 = map;
        if ((i & 8) != 0) {
            map2 = null;
        }
        c20912616ll.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        c20912616ll.LJFF(params);
        c20912616ll.LIZ(params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(event);
        sb.append(" params=");
        sb.append(params);
        C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
        LJIJI(c20912616ll, event, new JSONObject(new HashMap(params)), 0, null, null, null, map2, 52);
    }

    public static void LJJIFFI(C20912616ll c20912616ll, long j, ISwitchSceneData iSwitchSceneData, Throwable th, int i) throws JSONException {
        String strLIZ;
        Throwable th2 = th;
        if ((i & 4) != 0) {
            iSwitchSceneData = null;
        }
        if ((i & 8) != 0) {
            th2 = null;
        }
        c20912616ll.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iSwitchSceneData == null || (strLIZ = C0PH7.LIZ(iSwitchSceneData)) == null) {
            strLIZ = "";
        }
        linkedHashMap.put("data", strLIZ);
        linkedHashMap.put("to_scene", 1);
        if (th2 != null) {
            LJJ(c20912616ll, "switch_pk_scene_failed", th2, linkedHashMap);
            return;
        }
        linkedHashMap.put("duration", Long.valueOf(j));
        c20912616ll.LJFF(linkedHashMap);
        c20912616ll.LIZ(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append("switch_pk_scene_success");
        sb.append(" duration=");
        sb.append(j);
        sb.append(" params=");
        sb.append(linkedHashMap);
        C20878916gK.LJ("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject(new HashMap(linkedHashMap));
        jSONObject.put("event", "switch_pk_scene_success");
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("duration", j);
        LJIJI(c20912616ll, "switch_pk_scene_success", jSONObject, 0, null, jSONObject2, jSONObject3, null, 76);
    }

    public final void LJIILJJIL(int i, long j, ExtraResponse<IAnchorLinkUserList, Extra> extraResponse, String from, String reqSrc, Throwable th) {
        IAnchorLinkUserList iAnchorLinkUserList;
        String strLIZ;
        IAnchorLinkUserList iAnchorLinkUserList2;
        List<IAnchorLinkUser> linkUsers;
        String strLIZLLL;
        IBattleStatsMeta battleStatsMeta;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if (!LJIIJ() && C21000716zy.LIZ.LJI() && e % 10 != 0) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = null;
        if (extraResponse != null) {
            iAnchorLinkUserList = extraResponse.LIZJ;
        } else {
            iAnchorLinkUserList = null;
        }
        linkedHashMap.put("req_from", from);
        linkedHashMap.put("req_scene", Integer.valueOf(i));
        if (extraResponse != null) {
            str = extraResponse.logId;
        }
        linkedHashMap.put("log_id", String.valueOf(str));
        linkedHashMap.put("status_msg", reqSrc);
        String str2 = "";
        if (iAnchorLinkUserList == null || (battleStatsMeta = iAnchorLinkUserList.getBattleStatsMeta()) == null || (strLIZ = C20873416fR.LIZ(battleStatsMeta)) == null) {
            strLIZ = "";
        }
        linkedHashMap.put("battle_data", strLIZ);
        if (extraResponse != null && (iAnchorLinkUserList2 = extraResponse.LIZJ) != null && (linkUsers = iAnchorLinkUserList2.getLinkUsers()) != null && (strLIZLLL = C0AYM.LIZLLL(linkUsers)) != null) {
            str2 = strLIZLLL;
        }
        linkedHashMap.put("link_users", str2);
        LJII(linkedHashMap);
        if (!LJIIJ()) {
            LIZLLL(linkedHashMap);
        }
        if (th != null) {
            C20899316jc c20899316jcLJIJ = LJIJ();
            if (c20899316jcLJIJ != null) {
                c20899316jcLJIJ.LIZJ("linkmic/list", new C20899416jd(0, 0, 0, i, reqSrc, 0, 0, from, Long.valueOf(j), null, null, 3431), th, 0L);
            }
            LJJ(this, "get_battle_stats_failed", th, linkedHashMap);
            return;
        }
        if (iAnchorLinkUserList != null && iAnchorLinkUserList.getBattleStatsMeta() != null) {
            if (LJIIJ()) {
                C20899316jc c20899316jcLJIJ2 = LJIJ();
                if (c20899316jcLJIJ2 != null) {
                    c20899316jcLJIJ2.LJ("linkmic/list", new C20899416jd(0, 0, 0, i, reqSrc, 0, 0, from, Long.valueOf(j), null, null, 3431), 0L);
                }
                LJJI(this, "get_battle_stats_success", linkedHashMap, null, 12);
                return;
            }
            if (C21000716zy.LIZ.LJI()) {
                e++;
                C20899316jc c20899316jcLJIJ3 = LJIJ();
                if (c20899316jcLJIJ3 != null) {
                    c20899316jcLJIJ3.LJ("linkmic/list", new C20899416jd(0, 0, 0, i, reqSrc, 0, 0, from, Long.valueOf(j), null, null, 3431), 0L);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBattleStats success ");
            sb.append(from);
            sb.append(' ');
            sb.append(reqSrc);
            sb.append(' ');
            sb.append(linkedHashMap);
            C21223317um.LIZLLL("ttlive_anchor_link_multi_pk", StringBuilderCache.release(sb));
            return;
        }
        C20899316jc c20899316jcLJIJ4 = LJIJ();
        if (c20899316jcLJIJ4 != null) {
            c20899316jcLJIJ4.LIZJ("linkmic/list", new C20899416jd(0, 0, 0, i, reqSrc, 0, 0, from, Long.valueOf(j), null, null, 3431), new Throwable("battle stats is null"), 0L);
        }
        LJJ(this, "get_battle_stats_failed", new Throwable("battle stats is null"), linkedHashMap);
    }

    public static void LJIJI(C20912616ll c20912616ll, String event, JSONObject extra, int i, String str, JSONObject jSONObject, JSONObject jSONObject2, HashMap map, int i2) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        JSONObject jSONObject3 = jSONObject2;
        JSONObject jSONObject4 = jSONObject;
        String str2 = str;
        int i3 = i;
        if ((i2 & 4) != 0) {
            i3 = 0;
        }
        HashMap map2 = null;
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            jSONObject4 = null;
        }
        if ((i2 & 32) != 0) {
            jSONObject3 = null;
        }
        if ((i2 & 64) == 0) {
            map2 = map;
        }
        c20912616ll.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put("android_event_key", event);
        InterfaceC20901816k1 interfaceC20901816k1 = c20912616ll.d;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            interfaceC20945216r1LLFII.LIZJ(event, LiveTracingMonitorKt.EventModule.MULTI_LINKER, i3, str2, map2, extra, jSONObject4, jSONObject3);
        }
    }
}
