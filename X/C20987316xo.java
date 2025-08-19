package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IMultiChannelData;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkInviteResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkLeaveResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkReplyResultBridge;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.16xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20987316xo implements InterfaceC20988416xz {
    public static void LJIIJ(Map map, C1643180skj c1643180skj) {
        String string;
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null || (string = value.toString()) == null) {
                string = "";
            }
            c1635670sYc.LIZ(str, string);
        }
    }

    public final Observable<ExtraResponse<IAnchorApplyData, Extra>> LIZJ(C20987716xs params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(params.LIZLLL()).toString());
        c1635670sYc.LIZ("to_room_id", Long.valueOf(params.LJI()).toString());
        c1635670sYc.LIZ("apply_type", Long.valueOf(params.LIZ()).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Long.valueOf(params.LJ()).toString());
        c1635670sYc.LIZ("channel_id", Long.valueOf(params.LIZIZ()).toString());
        c1635670sYc.LIZ("client_attached_info", params.LIZJ());
        String strLJFF = params.LJFF();
        String strLJIILL = params.LJIILL();
        HashMap map2 = new HashMap();
        if (strLJFF == null) {
            strLJFF = "";
        }
        map2.put("sec_to_user_id", strLJFF);
        if (strLJIILL == null) {
            strLJIILL = "";
        }
        map2.put("to_user_id", strLJIILL);
        if (map != null) {
            map2.putAll(map);
        }
        LJIIJ(map2, c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/apply/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorApplyData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable<ExtraResponse<Object, Extra>> LIZLLL(C20962116tk params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(params.LIZIZ()).toString());
        c1635670sYc.LIZ("to_room_id", Long.valueOf(params.LJFF()).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Long.valueOf(params.LIZLLL()).toString());
        c1635670sYc.LIZ("cancel_type", Integer.valueOf(params.LIZ()).toString());
        String strLIZJ = params.LIZJ();
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        c1635670sYc.LIZ("request_source", strLIZJ);
        String strLJIILIIL = params.LJIILIIL();
        String strLJ = params.LJ();
        Pair[] pairArr = new Pair[2];
        if (strLJIILIIL == null) {
            strLJIILIIL = "";
        }
        pairArr[0] = TuplesKt.to("to_user_id", strLJIILIIL);
        if (strLJ != null) {
            str = strLJ;
        }
        pairArr[1] = TuplesKt.to("sec_to_user_id", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(map);
        LJIIJ(mapMutableMapOf, c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/cancel/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable<ExtraResponse<IAnchorPermitData, Extra>> LJIIIZ(C20988016xv params, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(params, "params");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(params.LIZIZ()).toString());
        c1635670sYc.LIZ("permit_status", Long.valueOf(params.LIZJ()).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(params.LIZLLL()).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Long.valueOf(params.LJ()).toString());
        String strLIZ = params.LIZ();
        String strLJFF = params.LJFF();
        Pair[] pairArr = new Pair[2];
        if (strLIZ == null) {
            strLIZ = "";
        }
        pairArr[0] = TuplesKt.to("apply_user_id", strLIZ);
        if (strLJFF == null) {
            strLJFF = "";
        }
        pairArr[1] = TuplesKt.to("sec_apply_user_id", strLJFF);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(map);
        LJIIJ(mapMutableMapOf, c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/permit/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorPermitData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable<ExtraResponse<ILinkInviteResultBridge, Extra>> LJI(C20987016xl params, Map<String, String> map) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(params, "params");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("to_room_id", Long.valueOf(params.LJJ()).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(params.LJIJI()).toString());
        c1635670sYc.LIZ("invite_type", Long.valueOf(params.LJIIJ()).toString());
        c1635670sYc.LIZ("match_type", params.LJIILJJIL());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Long.valueOf(params.LJIJJ()).toString());
        String strLJIL = params.LJIL();
        String str = "";
        if (strLJIL == null) {
            strLJIL = "";
        }
        c1635670sYc.LIZ("theme", strLJIL);
        c1635670sYc.LIZ("duration", Long.valueOf(params.LJII()).toString());
        String strLIZ = params.LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        c1635670sYc.LIZ("activity_name", strLIZ);
        c1635670sYc.LIZ("match_sub_type", Integer.valueOf(params.LJIILIIL()).toString());
        c1635670sYc.LIZ("invite_source", Integer.valueOf(params.LJIIIIZZ()).toString());
        c1635670sYc.LIZ("invitee_scene", Long.valueOf(params.LJIIJJI()).toString());
        c1635670sYc.LIZ("multi_pk_mode", Integer.valueOf(params.LJIILL()).toString());
        String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        c1635670sYc.LIZ("battle_config_setting", strLIZJ);
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        c1635670sYc.LIZ("battle_attached_info", strLIZIZ);
        c1635670sYc.LIZ("invite_status", Integer.valueOf(params.LJIIIZ()).toString());
        c1635670sYc.LIZ("client_attached_info", params.LJI());
        String strLJIILLIIL = params.LJIILLIIL();
        if (strLJIILLIIL == null) {
            strLJIILLIIL = "";
        }
        c1635670sYc.LIZ("open_game_app_id", strLJIILLIIL);
        if (params.LIZLLL() > 0) {
            c1635670sYc.LIZ("bitrate_kbps", Long.valueOf(params.LIZLLL()).toString());
        }
        if (params.LJIJ() > 0) {
            c1635670sYc.LIZ("resolution_width", Long.valueOf(params.LJIJ()).toString());
        }
        if (params.LJIIZILJ() > 0) {
            c1635670sYc.LIZ("resolution_height", Long.valueOf(params.LJIIZILJ()).toString());
        }
        c1635670sYc.LIZ("channel_id", Long.valueOf(params.LJFF()).toString());
        c1635670sYc.LIZ("biz_type", Integer.valueOf(params.LJ()).toString());
        String strValueOf = String.valueOf(params.LJJI());
        String strLJIJJLI = params.LJIJJLI();
        List<String> listLJIIL = params.LJIIL();
        HashMap map2 = new HashMap();
        if (strValueOf == null) {
            strValueOf = "";
        }
        map2.put("to_user_id", strValueOf);
        if (strLJIJJLI == null) {
            strLJIJJLI = "";
        }
        map2.put("sec_to_user_id", strLJIJJLI);
        if (listLJIIL != null && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLJIIL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
            str = strJoinToString$default;
        }
        map2.put("invitee_followed_user_ids", str);
        if (map != null) {
            map2.putAll(map);
        }
        if (!map2.isEmpty()) {
            LJIIJ(map2, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/invite/", TypesJVMKt.getJavaType(Reflection.typeOf(ILinkInviteResultBridge.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable<ExtraResponse<ILinkReplyResultBridge, Extra>> LJIIJJI(C20987216xn params, Map<String, String> map) {
        Map<String, String> mapEmptyMap = map;
        Intrinsics.checkNotNullParameter(params, "params");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(params.LIZJ()).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(params.LJIIJ()).toString());
        c1635670sYc.LIZ("reply_status", Long.valueOf(params.LJII()).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Long.valueOf(params.LJIIJJI()).toString());
        c1635670sYc.LIZ("multi_pk_mode", Integer.valueOf(params.LJFF()).toString());
        c1635670sYc.LIZ("switch_play_mode", Integer.valueOf(params.LJIILIIL()).toString());
        c1635670sYc.LIZ("match_type", Long.valueOf(params.LJ()).toString());
        String strLIZLLL = params.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        c1635670sYc.LIZ("client_attached_info", strLIZLLL);
        if (params.LJI().length() > 0) {
            c1635670sYc.LIZ("open_game_app_id", params.LJI());
        }
        if (params.LIZ() > 0) {
            c1635670sYc.LIZ("bitrate_kbps", Long.valueOf(params.LIZ()).toString());
        }
        if (params.LJIIIZ() > 0) {
            c1635670sYc.LIZ("resolution_width", Long.valueOf(params.LJIIIZ()).toString());
        }
        if (params.LJIIIIZZ() > 0) {
            c1635670sYc.LIZ("resolution_height", Long.valueOf(params.LJIIIIZZ()).toString());
        }
        c1635670sYc.LIZ("biz_type", Integer.valueOf(params.LIZIZ()).toString());
        String strLJIILJJIL = params.LJIILJJIL();
        String strLJIIL = params.LJIIL();
        Pair[] pairArr = new Pair[2];
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        pairArr[0] = TuplesKt.to("invite_user_id", strLJIILJJIL);
        if (strLJIIL != null) {
            str = strLJIIL;
        }
        pairArr[1] = TuplesKt.to("sec_invite_user_id", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapMutableMapOf.putAll(mapEmptyMap);
        LJIIJ(mapMutableMapOf, c1643180skj);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/reply/", TypesJVMKt.getJavaType(Reflection.typeOf(ILinkReplyResultBridge.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable<ExtraResponse<IMultiChannelData, Extra>> LJFF(long j, long j2, int i) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("request_source", Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/get_cross_room_rtc_info/", TypesJVMKt.getJavaType(Reflection.typeOf(IMultiChannelData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20988416xz
    public final Observable<ExtraResponse<Object, Extra>> sendSignalV3(long j, String str, int i) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        if (str == null) {
            str = "";
        }
        c1635670sYc.LIZ(MiPushMessage.KEY_CONTENT, str);
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/send_signal/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable LJII(long j, int i, int i2, int i3) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("is_from_audience", Integer.valueOf(i).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i2).toString());
        Long l = 0L;
        c1635670sYc.LIZ("resource_id", l.toString());
        c1635670sYc.LIZ("match_type", Integer.valueOf(i3).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/join_channel/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorJoinChannelResultBridge.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable LIZ(int i, long j, int i2, long j2, String str) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("request_source", str2);
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("leave_source", Integer.valueOf(i2).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/leave/", TypesJVMKt.getJavaType(Reflection.typeOf(ILinkLeaveResultBridge.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable<ExtraResponse<Object, Extra>> LJ(long j, int i, int i2, String str, String str2) {
        String str3 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("is_to_audience", Integer.valueOf(i).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i2).toString());
        if (str3 == null) {
            str3 = "";
        }
        c1635670sYc.LIZ("request_source", str3);
        c1635670sYc.LIZ("room_id", str2);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/finish/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable LIZIZ(long j, long j2, long j3, String linkmicId, String rtcInfo, String requestSource) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        Intrinsics.checkNotNullParameter(rtcInfo, "rtcInfo");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("linker_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("linkmic_id", linkmicId);
        c1635670sYc.LIZ("rtc_ext_info", rtcInfo);
        c1635670sYc.LIZ("mix_type", Long.valueOf(j3).toString());
        c1635670sYc.LIZ("request_source", requestSource);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/media_info_change_call_back/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable LJIIIIZZ(int i, long j, int i2, String str, String str2, String str3) {
        String str4 = str;
        String str5 = str3;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        c1635670sYc.LIZ("request_source", str5);
        c1635670sYc.LIZ("kick_out_source", Integer.valueOf(i2).toString());
        Pair[] pairArr = new Pair[2];
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("to_user_id", str4);
        if (str2 != null) {
            str6 = str2;
        }
        pairArr[1] = TuplesKt.to("sec_to_user_id", str6);
        Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        if (mapMapOf != null) {
            LJIIJ(mapMapOf, c1643180skj);
        }
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/kick_out/", TypesJVMKt.getJavaType(Reflection.typeOf(Object.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    public final Observable LJIIL(int i, String str, String str2, long j, long j2, int i2, int i3) {
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("room_id", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("from_scene", Integer.valueOf(i).toString());
        c1635670sYc.LIZ("to_scene", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("to_play_mode", Integer.valueOf(i3).toString());
        c1635670sYc.LIZ("battle_config_setting", String.valueOf(str));
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("open_game_app_id", str2);
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/switch_scene/", TypesJVMKt.getJavaType(Reflection.typeOf(ISwitchSceneData.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }

    @Override // X.InterfaceC20988416xz
    public final Observable<ExtraResponse<IAnchorLinkUserList, Extra>> getLinkAnchorList(long j, long j2, long j3, long j4, int i, boolean z, String str, long j5) {
        String str2 = str;
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("channel_id", Long.valueOf(j).toString());
        c1635670sYc.LIZ("link_status", Long.valueOf(j2).toString());
        c1635670sYc.LIZ("offset", Long.valueOf(j3).toString());
        c1635670sYc.LIZ("count", Long.valueOf(j4).toString());
        c1635670sYc.LIZ(Scene.SCENE_SERVICE, Integer.valueOf(i).toString());
        c1635670sYc.LIZ("use_local_cache", String.valueOf(z));
        if (str2 == null) {
            str2 = "";
        }
        c1635670sYc.LIZ("request_source", str2);
        c1635670sYc.LIZ("room_id", Long.valueOf(j5).toString());
        return ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/linkmic/list/", TypesJVMKt.getJavaType(Reflection.typeOf(IAnchorLinkUserList.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
    }
}
