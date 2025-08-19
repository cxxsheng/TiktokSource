package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine.PkBaseStateMachine;
import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16o0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20926516o0 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InterfaceC20901816k1 LIZ;

    public final C20924616nh LIZJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.A();
        }
        return null;
    }

    public C20926516o0(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(HashMap<String, String> map) {
        InterfaceC20912116lg interfaceC20912116lgU1;
        String string;
        String str;
        String string2;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null) {
            PlayMode playMode = (PlayMode) interfaceC20912116lgU1.getTeamMode().getValue();
            String str2 = "";
            if (playMode == null || (string = playMode.toString()) == null) {
                string = "";
            }
            map.put("pk_mode", string);
            AbstractC20930516oe value = interfaceC20912116lgU1.n61().getValue();
            if (value == null || (str = value.LIZJ) == null) {
                str = "";
            }
            map.put("pk_state", str);
            map.put("pk_id", String.valueOf(interfaceC20912116lgU1.LJJJJLL()));
            InterfaceC20910516lQ battleSettings = interfaceC20912116lgU1.getBattleSettings();
            if (battleSettings != null && (string2 = Long.valueOf(battleSettings.getDuration()).toString()) != null) {
                str2 = string2;
            }
            map.put("pk_duration", str2);
        }
    }

    public static void LIZ(HashMap map, C20926616o1 c20926616o1) {
        String pointTag;
        C20916116mK c20916116mK = c20926616o1.LIZ;
        map.put("invite_type", String.valueOf(c20916116mK.LIZ.getType()));
        map.put("invite_duration", String.valueOf(c20916116mK.LIZIZ));
        map.put("invite_multiPkMode", String.valueOf(c20916116mK.LIZJ));
        map.put("invite_isOnceMore", String.valueOf(c20916116mK.LIZLLL));
        map.put("invite_decideDuration", String.valueOf(c20916116mK.LJ));
        IClientAttachedInfo iClientAttachedInfo = c20916116mK.LJFF;
        if (iClientAttachedInfo == null || (pointTag = iClientAttachedInfo.getPointTag()) == null) {
            pointTag = "";
        }
        map.put("invite_pageSource", pointTag);
        map.put("invite_battle_play_mode", c20926616o1.LIZJ);
    }

    public static void LJIIIIZZ(C20926516o0 c20926516o0, String str, Map map) {
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        LiveTracingMonitorKt.EventModule eventModule;
        Integer num = 1;
        JSONObject jSONObject = new JSONObject(new HashMap(map));
        HashMap map2 = new HashMap();
        map2.put("android_event_key", str);
        InterfaceC20901816k1 interfaceC20901816k1 = c20926516o0.LIZ;
        if (interfaceC20901816k1 != null && (interfaceC20945216r1LLFII = interfaceC20901816k1.LLFII()) != null) {
            if (num != null && num.intValue() == 1) {
                eventModule = LiveTracingMonitorKt.EventModule.PK;
            } else {
                eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
            }
            interfaceC20945216r1LLFII.LIZJ(str, eventModule, 0, null, map2, jSONObject, null, null);
        }
    }

    public final void LIZLLL(int i, long j, long j2, Throwable th) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        LIZIZ(map);
        map.put("channel_id", String.valueOf(j));
        if (th == null) {
            C20924616nh c20924616nhLIZJ = LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/end_punish", j2, 0, i, map, 4);
                return;
            }
            return;
        }
        C20924616nh c20924616nhLIZJ2 = LIZJ();
        if (c20924616nhLIZJ2 == null) {
            return;
        }
        C20924616nh.LJIIZILJ(c20924616nhLIZJ2, "linkmic/battle/end_punish", th, j2, 0, i, map, 8);
    }

    public final void LJII(int i, int i2, long j, String str, Throwable th) {
        HashMap<String, String> map = new HashMap<>();
        LIZIZ(map);
        map.put("inviteUid", String.valueOf(str));
        map.put("reply_status", String.valueOf(i));
        if (th == null) {
            C20924616nh c20924616nhLIZJ = LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/reply", j, 0, i2, map, 4);
                return;
            }
            return;
        }
        C20924616nh c20924616nhLIZJ2 = LIZJ();
        if (c20924616nhLIZJ2 == null) {
            return;
        }
        C20924616nh.LJIIZILJ(c20924616nhLIZJ2, "linkmic/battle/reply", th, j, 0, i2, map, 8);
    }

    public final void LJ(long j, PkBaseStateMachine.Source stateSource, Throwable th, long j2, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(stateSource, "stateSource");
        HashMap<String, String> map = new HashMap<>();
        LIZIZ(map);
        map.put("channel_id", String.valueOf(j));
        map.put("state_source", stateSource.getReqSrc());
        if (th == null) {
            C20924616nh c20924616nhLIZJ = LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/finish", j2, 0, i, map, 4);
                return;
            }
            return;
        }
        C20924616nh c20924616nhLIZJ2 = LIZJ();
        if (c20924616nhLIZJ2 == null) {
            return;
        }
        C20924616nh.LJIIZILJ(c20924616nhLIZJ2, "linkmic/battle/finish", th, j2, 0, i, map, 8);
    }

    public final void LJI(long j, String inviteeList, JSONObject jSONObject, long j2, int i, Throwable th) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        HashMap<String, String> map = new HashMap<>();
        LIZIZ(map);
        map.put("channel_id", String.valueOf(j));
        map.put("invitee_list", inviteeList);
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        map.put(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (th == null) {
            C20924616nh c20924616nhLIZJ = LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/open", j2, 0, i, map, 4);
                return;
            }
            return;
        }
        C20924616nh c20924616nhLIZJ2 = LIZJ();
        if (c20924616nhLIZJ2 == null) {
            return;
        }
        C20924616nh.LJIIZILJ(c20924616nhLIZJ2, "linkmic/battle/open", th, j2, 0, i, map, 8);
    }

    public final void LJFF(long j, String inviteeList, C20926716o2 battleOpenParams, long j2, int i, Throwable th) throws JSONException {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Intrinsics.checkNotNullParameter(battleOpenParams, "battleOpenParams");
        HashMap<String, String> map = new HashMap<>();
        LIZIZ(map);
        map.put("channel_id", String.valueOf(j));
        map.put("invitee_list", inviteeList);
        C20927116o6 c20927116o6 = battleOpenParams.LIZ;
        map.put("open_duration", String.valueOf(c20927116o6.LIZ));
        PlayMode playMode = c20927116o6.LIZJ;
        String str = "";
        if (playMode == null || (string = playMode.toString()) == null) {
            string = "";
        }
        map.put("open_playMode", string);
        map.put("open_inviteType", String.valueOf(c20927116o6.LIZLLL.getType()));
        List<String> list = c20927116o6.LJI;
        if (list != null && (string2 = list.toString()) != null) {
            str = string2;
        }
        map.put("open_selectAnchorIds", str);
        map.put("open_anchorListSize", String.valueOf(c20927116o6.LJII));
        map.put("open_battle_play_mode", battleOpenParams.LIZJ);
        if (th == null) {
            C20924616nh c20924616nhLIZJ = LIZJ();
            if (c20924616nhLIZJ != null) {
                C20924616nh.LJIJ(c20924616nhLIZJ, "linkmic/battle/open", j2, 0, i, map, 4);
                return;
            }
            return;
        }
        C20924616nh c20924616nhLIZJ2 = LIZJ();
        if (c20924616nhLIZJ2 == null) {
            return;
        }
        C20924616nh.LJIIZILJ(c20924616nhLIZJ2, "linkmic/battle/open", th, j2, 0, i, map, 8);
    }
}
