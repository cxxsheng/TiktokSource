package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerCancelContent;
import com.bytedance.android.livesdk.link.model.ILinkerCloseContent;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchSceneContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiAnchorExtraBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfoKt;
import com.bytedance.android.livesdk.link.model.dps.ILatestBanRecord;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20939316q4 extends C20899216jb {
    public static long h;
    public static final /* synthetic */ int i = 0;
    public boolean e;
    public final List<String> f;
    public long g;

    public final C20899316jc LJIJI() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.a0();
        }
        return null;
    }

    public final void LJJJJJL() {
        String string;
        IPKLinkBizDataService iPKLinkBizDataServiceM;
        C20924716ni c20924716niVv;
        IBaseUser iBaseUser;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 == null || (iPKLinkBizDataServiceM = interfaceC20901816k1.m()) == null || (c20924716niVv = iPKLinkBizDataServiceM.Vv()) == null || (iBaseUser = c20924716niVv.LIZJ) == null || (string = iBaseUser.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("pk_guest_user", string);
        LIZ(linkedHashMap);
        LJFF(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch_to_pk_state_error: ");
        sb.append(linkedHashMap);
        C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
    }

    public final void LJIJ(ExtraResponse<ILatestBanRecord, Extra> resp) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "log_id", resp.logId);
        C20881316gi.LIZLLL(jSONObject, "resp", C0PH7.LIZ(resp.LIZJ));
        LJJJJJ("get_ban_record_success", jSONObject, false);
    }

    public final void LJJIIZI(ILinkerMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        LJIIL(msg, jSONObject);
        ILinkerInviteContent invite = msg.getInvite();
        if (invite != null) {
            String str = invite.get_fromUid();
            if (str == null) {
                str = "";
            }
            C20881316gi.LIZLLL(jSONObject, "from_user", str);
            C20881316gi.LIZJ(jSONObject, "from_room", invite.getFromRoomId());
        }
        LJJJJJ("receive_apply_msg", jSONObject, false);
    }

    public final void LJJIJ(ILinkerMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        ILinkerCancelContent cancel = msg.getCancel();
        if (cancel != null) {
            C20881316gi.LIZIZ(jSONObject, "invite_source", cancel.getInviteSource());
        }
        LJIIL(msg, jSONObject);
        LJJJJJ("receive_cancel_msg", jSONObject, false);
    }

    public final void LJJIJIIJIL(ILinkerMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(msg.getMessageId()));
        linkedHashMap.put("msg_scene", Long.valueOf(msg.getScene()));
        linkedHashMap.put("msg_linker_id", Long.valueOf(msg.getLinkerId()));
        ILinkerCloseContent close = msg.getClose();
        if (close != null) {
            linkedHashMap.put("source", Integer.valueOf(close.getSource()));
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, Integer.valueOf(close.getReason()));
        }
        if (LJIIJ()) {
            LIZ(linkedHashMap);
            LJJJJIZL("receive_linker_close_msg", linkedHashMap);
            return;
        }
        LIZLLL(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive_linker_close_msg ");
        sb.append(linkedHashMap);
        C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
    }

    public final void LJJIJIIJI(ILinkerMessage msg) {
        String strSimpleString;
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        ILinkerInviteContent invite = msg.getInvite();
        if (invite != null) {
            String str = invite.get_fromUid();
            if (str == null) {
                str = "";
            }
            C20881316gi.LIZLLL(jSONObject, "from_user", str);
            C20881316gi.LIZJ(jSONObject, "from_room", invite.getFromRoomId());
            C20881316gi.LIZIZ(jSONObject, "invite_source", invite.getInviteSource());
            C20881316gi.LIZLLL(jSONObject, "multi_channel_info", C263050ACm.LIZ(invite.getMultiChannelInfo()));
            IPreRtcInfo preRtcInfo = invite.getPreRtcInfo();
            List list = null;
            if (preRtcInfo != null) {
                strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo);
            } else {
                strSimpleString = null;
            }
            C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
            if (invite.getInviterUsers() != null && (!r0.isEmpty())) {
                List<IAnchorLinkUser> listLIZIZ = C0AXF.LIZIZ(invite);
                if (listLIZIZ != null) {
                    list = CollectionsKt___CollectionsKt.toList(listLIZIZ);
                }
                C20881316gi.LIZLLL(jSONObject, "inviterUsers", C20964416u7.LJIIIZ(list));
            }
        }
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(msg);
        if (iBattleLinkerInviteMessageExtraLIZ != null) {
            C20881316gi.LIZJ(jSONObject, "invite_type", iBattleLinkerInviteMessageExtraLIZ.getInviteType());
            C20881316gi.LIZJ(jSONObject, "match_type", iBattleLinkerInviteMessageExtraLIZ.getMatchType());
        }
        LJIIL(msg, jSONObject);
        LIZJ(jSONObject);
        LJJJJJ("receive_invite_msg", jSONObject, false);
    }

    public final void LJJIJIL(ILinkerMessage msg) {
        List list;
        List<IAnchorLinkUser> linkUsers;
        String strLIZ;
        String strSimpleString;
        String strLIZJ;
        List list2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(msg.getMessageId()));
        linkedHashMap.put("msg_scene", Long.valueOf(msg.getScene()));
        linkedHashMap.put("msg_linker_id", Long.valueOf(msg.getLinkerId()));
        ILinkerLeaveContent iLinkerLeaveContentLIZJ = C20887516hi.LIZJ(msg);
        if (iLinkerLeaveContentLIZJ != null) {
            IMultiChannelInfo multiChannelInfo = iLinkerLeaveContentLIZJ.getMultiChannelInfo();
            String str = "";
            if (multiChannelInfo == null || (strLIZ = C263050ACm.LIZ(multiChannelInfo)) == null) {
                strLIZ = "";
            }
            linkedHashMap.put("multi_channel_info", strLIZ);
            IPreRtcInfo preRtcInfo = iLinkerLeaveContentLIZJ.getPreRtcInfo();
            if (preRtcInfo == null || (strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo)) == null) {
                strSimpleString = "";
            }
            linkedHashMap.put("pre_rtc_info", strSimpleString);
            linkedHashMap.put("list_version", Long.valueOf(iLinkerLeaveContentLIZJ.getVersion()));
            String userIdStr = iLinkerLeaveContentLIZJ.getUserIdStr();
            if (userIdStr != null) {
                str = userIdStr;
            }
            linkedHashMap.put("leave_uid", str);
            List<IAnchorLinkUser> linkUsers2 = iLinkerLeaveContentLIZJ.getLinkUsers();
            if (linkUsers2 == null || (list2 = CollectionsKt___CollectionsKt.toList(linkUsers2)) == null || (strLIZJ = C0AYM.LIZJ(list2)) == null) {
                strLIZJ = "null";
            }
            linkedHashMap.put("list_user", strLIZJ);
        }
        ILinkerLeaveContent iLinkerLeaveContentLIZJ2 = C20887516hi.LIZJ(msg);
        if (iLinkerLeaveContentLIZJ2 != null && (linkUsers = iLinkerLeaveContentLIZJ2.getLinkUsers()) != null) {
            list = CollectionsKt___CollectionsKt.toList(linkUsers);
        } else {
            list = null;
        }
        LJJIIJZLJL(list, linkedHashMap);
        if (LJIIJ()) {
            LIZ(linkedHashMap);
            LJJJJIZL("receive_linker_leave_msg", linkedHashMap);
            return;
        }
        LIZLLL(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive_linker_leave_msg ");
        sb.append(linkedHashMap);
        C20878916gK.LJIIIIZZ("ttlive_anchor_link", StringBuilderCache.release(sb));
    }

    public final void LJJIJL(ILinkerMessage msg) {
        ISwitchSceneData switchSceneData;
        String strLIZ;
        String idString;
        String strSimpleString;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(msg.getMessageId()));
        linkedHashMap.put("msg_scene", Long.valueOf(msg.getScene()));
        ILinkerSwitchSceneContent switchSceneContent = msg.getSwitchSceneContent();
        if (switchSceneContent != null && (switchSceneData = switchSceneContent.getSwitchSceneData()) != null) {
            linkedHashMap.put("to_linker_id", Long.valueOf(switchSceneData.getToLinkerId()));
            linkedHashMap.put("to_scene", Integer.valueOf(switchSceneData.getToScene()));
            linkedHashMap.put("ui_layout", Integer.valueOf(switchSceneData.getDefaultUILayout()));
            IMultiAnchorExtraBridge multiAnchorExtra = switchSceneData.getMultiAnchorExtra();
            if (multiAnchorExtra != null) {
                linkedHashMap.put("multi_anchor_extra", C0PH7.LIZ(multiAnchorExtra));
            }
            IMultiChannelInfo multiChannelInfo = switchSceneData.getMultiChannelInfo();
            String str = "null";
            if (multiChannelInfo == null || (strLIZ = C263050ACm.LIZ(multiChannelInfo)) == null) {
                strLIZ = "null";
            }
            linkedHashMap.put("multi_channel_info", strLIZ);
            IPreRtcInfo preRtcInfo = switchSceneData.getPreRtcInfo();
            if (preRtcInfo != null && (strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo)) != null) {
                str = strSimpleString;
            }
            linkedHashMap.put("pre_rtc_info", str);
            IAnchorLayoutInfo layoutInfo = switchSceneData.getLayoutInfo();
            if (layoutInfo != null) {
                linkedHashMap.put("layout_info", C0PH7.LIZ(layoutInfo));
            }
            linkedHashMap.put("multi_channel_version", Long.valueOf(switchSceneData.getVersion()));
            List<IAnchorLinkUser> linkedUsers = switchSceneData.getLinkedUsers();
            ArrayList arrayList = null;
            if (linkedUsers != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedUsers, 10));
                Iterator<T> it = linkedUsers.iterator();
                while (it.hasNext()) {
                    IBaseUser user = ((IPkLinkUserInfo) it.next()).getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    arrayList2.add(idString);
                }
                arrayList = arrayList2;
            }
            linkedHashMap.put("switch_link_users", String.valueOf(arrayList));
        }
        LIZ(linkedHashMap);
        LJJJJIZL("receive_linker_switch_scene_msg", linkedHashMap);
    }

    public final void LJJIJLIJ(ILinkerMessage msg) {
        String interactIdStr;
        String strLIZ;
        String strSimpleString;
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        ILinkerReplyContent reply = msg.getReply();
        if (reply != null) {
            C20881316gi.LIZJ(jSONObject, "reply_status", reply.getReplyStatus());
            ILinkMicInfo fromLinkmicInfo = reply.getFromLinkmicInfo();
            String strLIZLLL = null;
            if (fromLinkmicInfo != null) {
                interactIdStr = fromLinkmicInfo.getInteractIdStr();
            } else {
                interactIdStr = null;
            }
            C20881316gi.LIZLLL(jSONObject, "interact_id", interactIdStr);
            String fromUid = reply.getFromUid();
            String str = "";
            if (fromUid == null) {
                fromUid = "";
            }
            C20881316gi.LIZLLL(jSONObject, "from_user", fromUid);
            C20881316gi.LIZJ(jSONObject, "from_room", reply.getFromRoomId());
            C20881316gi.LIZJ(jSONObject, "match_type", reply.getMatchType());
            String toUid = reply.getToUid();
            if (toUid != null) {
                str = toUid;
            }
            C20881316gi.LIZLLL(jSONObject, "to_user", str);
            IMultiChannelInfo multiChannelInfo = reply.getMultiChannelInfo();
            if (multiChannelInfo != null) {
                strLIZ = C263050ACm.LIZ(multiChannelInfo);
            } else {
                strLIZ = null;
            }
            C20881316gi.LIZLLL(jSONObject, "multi_channel_info", strLIZ);
            IPreRtcInfo preRtcInfo = reply.getPreRtcInfo();
            if (preRtcInfo == null || (strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo)) == null) {
                strSimpleString = "null";
            }
            C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
            C20881316gi.LIZLLL(jSONObject, "ui_layout", C0PH7.LIZ(reply.getLayoutInfo()));
            List<IAnchorLinkUser> linkUsers = reply.getLinkUsers();
            if (linkUsers != null) {
                strLIZLLL = C0AYM.LIZLLL(linkUsers);
            }
            C20881316gi.LIZLLL(jSONObject, "link_users", strLIZLLL);
            C20881316gi.LIZJ(jSONObject, "version", reply.getVersion());
            C20881316gi.LIZIZ(jSONObject, "msg_multi_pk_mode", reply.getMultiPkMode());
        }
        LJIIL(msg, jSONObject);
        LIZJ(jSONObject);
        LJJJJJ("receive_reply_msg", jSONObject, false);
    }

    public final void LJIILIIL(int i2, IRoom targetRoom) {
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "req_scene", i2);
        C20881316gi.LIZJ(jSONObject, "target_room", targetRoom.getId());
        LJJJJJ("anchor_apply_success", jSONObject, false);
    }

    public final void LJJJJIZL(String event, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJJJ(event, new JSONObject(params), false);
    }

    public static void LJIIL(ILinkerMessage msg, JSONObject extra) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C20881316gi.LIZLLL(extra, "msg_id", String.valueOf(msg.getMessageId()));
        C20881316gi.LIZJ(extra, "msg_scene", msg.getScene());
        C20881316gi.LIZJ(extra, "msg_linker_id", msg.getLinkerId());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e A[PHI: r4
      0x002e: PHI (r4v1 com.bytedance.android.livesdk.link.model.IAnchorLinkUser) = 
      (r4v0 com.bytedance.android.livesdk.link.model.IAnchorLinkUser)
      (r4v3 com.bytedance.android.livesdk.link.model.IAnchorLinkUser)
     binds: [B:3:0x0002, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIIJZLJL(java.util.List r6, java.util.Map r7) {
        /*
            r5 = 1
            r4 = 0
            if (r6 == 0) goto L2e
            java.util.Iterator r3 = r6.iterator()
        L8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L30
            java.lang.Object r2 = r3.next()
            com.bytedance.android.livesdk.link.model.IAnchorLinkUser r2 = (com.bytedance.android.livesdk.link.model.IAnchorLinkUser) r2
            com.bytedance.android.livesdk.link.model.IListUserContent r0 = X.C267190ASk.LIZJ(r2)
            if (r0 == 0) goto L8
            com.bytedance.android.livesdk.link.model.IListUserLinkmicContent r0 = X.C267210ASm.LIZ(r0)
            if (r0 == 0) goto L8
            int r1 = r0.getAnchorAuthRole()
            com.bytedance.android.livesdk.link.model.IListUserLinkmicContent$IAnchorAuthRole r0 = com.bytedance.android.livesdk.link.model.IListUserLinkmicContent.IAnchorAuthRole.AnchorAuthRoleOrganizer
            int r0 = r0.ordinal()
            if (r1 != r0) goto L8
            r4 = r2
            goto L8
        L2e:
            r5 = 0
            goto L32
        L30:
            if (r4 == 0) goto L2e
        L32:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r5)
            java.lang.String r0 = "has_organizer"
            r7.put(r0, r1)
            if (r4 == 0) goto L49
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getUser()
            if (r0 == 0) goto L49
            java.lang.String r1 = r0.getIdString()
            if (r1 != 0) goto L4b
        L49:
            java.lang.String r1 = ""
        L4b:
            java.lang.String r0 = "organizer_id"
            r7.put(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20939316q4.LJJIIJZLJL(java.util.List, java.util.Map):void");
    }

    public final void LJIILJJIL(ILinkerMessage msg, String reason) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(msg.getMessageId()));
        linkedHashMap.put("msg_linker_id", Long.valueOf(msg.getLinkerId()));
        ILinkerInviteContent invite = msg.getInvite();
        if (invite != null) {
            String str = invite.get_fromUid();
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("invite_from_user", str);
            linkedHashMap.put("invite_from_room", Long.valueOf(invite.getFromRoomId()));
        }
        linkedHashMap.put("error_msg", reason);
        LJFF(linkedHashMap);
        LIZ(linkedHashMap);
        LJJJJIZL("auto_reject_link_apply", linkedHashMap);
        C20899316jc c20899316jcLJIJI = LJIJI();
        if (c20899316jcLJIJI != null) {
            C20899316jc.LJI(c20899316jcLJIJI, "auto_reject_link_apply", 0, null, 0, 0, null, null, null, 254);
        }
    }

    public C20939316q4(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, C20900616jp c20900616jp) {
        super(interfaceC20896516jA, interfaceC1487320ohL, c20900616jp);
        this.f = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"show_in_link_invite_dialog", "show_link_list_dialog", "show_multi_pk_mode_panel", "multi_anchor_link_widget_create"});
    }

    public final void LJJJI(long j, String event, Map params) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJIL(j, event, new JSONObject(params));
    }

    public final void LJJIII(String str, boolean z, Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null) {
            linkedHashMap.put("req_src", str);
        }
        LJFF(linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptLeaveWhenMultiInviting: isPk=");
        sb.append(z);
        sb.append(' ');
        sb.append(linkedHashMap);
        C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
    }

    public final void LJJIIJ(int i2, int i3, long j) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("invite_scene", Integer.valueOf(i2));
        linkedHashMap.put("invite_source", Integer.valueOf(i3));
        linkedHashMap.put("to_room_id", Long.valueOf(j));
        LIZ(linkedHashMap);
        LJFF(linkedHashMap);
        LJJJJIZL("invite_timeout", linkedHashMap);
    }

    public final void LJIIZILJ(int i2, long j, String panelType) throws JSONException {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panelType);
        sb.append('_');
        sb.append(i2);
        C20881316gi.LIZLLL(jSONObject, "panel_type", StringBuilderCache.release(sb));
        LIZJ(jSONObject);
        LJJJIL(j, "fetch_recommend_list_success", jSONObject);
        C20899316jc c20899316jcLJIJI = LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LJ("battle/rivals/recommend", new C20899416jd(0, 0, 0, 0, null, i2, 0, panelType, null, null, null, 3935), j);
        }
    }

    public final void LJJJIL(long j, String event, JSONObject params) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LJI(params);
        C20881316gi.LIZLLL(params, "event", event);
        C20881316gi.LIZJ(params, "duration", j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(event);
        sb.append(" duration=");
        sb.append(j);
        sb.append(" params=");
        sb.append(params);
        C20878916gK.LIZ("ttlive_anchor_link", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", j);
        LJJIFFI(params.optInt("error_code"), event, params.optString("error_msg"), params, jSONObject, jSONObject2);
    }

    public final void LJJJJJ(String event, JSONObject params, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (z) {
            LIZJ(params);
        }
        LJI(params);
        C20881316gi.LIZLLL(params, "event", event);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(event);
        sb.append(" params=");
        sb.append(params);
        C20878916gK.LIZ("ttlive_anchor_link", StringBuilderCache.release(sb));
        LJJIFFI(params.optInt("error_code"), event, params.optString("error_msg"), params, null, null);
    }

    public final void LJIJJ(ILinkerMessage msg, String source, Long l) {
        String interactIdStr;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        ILinkerReplyContent reply = msg.getReply();
        if (reply != null) {
            C20881316gi.LIZJ(jSONObject, "reply_status", reply.getReplyStatus());
            ILinkMicInfo fromLinkmicInfo = reply.getFromLinkmicInfo();
            if (fromLinkmicInfo != null) {
                interactIdStr = fromLinkmicInfo.getInteractIdStr();
            } else {
                interactIdStr = null;
            }
            C20881316gi.LIZLLL(jSONObject, "interact_id", interactIdStr);
            String fromUid = reply.getFromUid();
            String str = "";
            if (fromUid == null) {
                fromUid = "";
            }
            C20881316gi.LIZLLL(jSONObject, "from_user", fromUid);
            C20881316gi.LIZJ(jSONObject, "from_room", reply.getFromRoomId());
            String toUid = reply.getToUid();
            if (toUid != null) {
                str = toUid;
            }
            C20881316gi.LIZLLL(jSONObject, "to_user", str);
            C20881316gi.LIZIZ(jSONObject, "msg_multi_pk_mode", reply.getMultiPkMode());
        }
        if (l != null) {
            C20881316gi.LIZJ(jSONObject, "cur_channel_id", l.longValue());
        }
        C20881316gi.LIZLLL(jSONObject, "error_msg", source);
        C20881316gi.LIZIZ(jSONObject, "error_code", source.length());
        LJIIL(msg, jSONObject);
        LIZJ(jSONObject);
        LJJJJJ("multi_ignore_reply_msg", jSONObject, false);
        C20899316jc c20899316jcLJIJI = LJIJI();
        if (c20899316jcLJIJI != null) {
            C20899316jc.LJI(c20899316jcLJIJI, "multi_ignore_reply_msg", 0, source, 0, 0, null, null, null, 250);
        }
    }

    public final void LJIILL(int i2, long j, long j2, long j3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZJ(jSONObject, "req_channel_id", j);
        C20881316gi.LIZJ(jSONObject, "to_room_id", j2);
        C20881316gi.LIZIZ(jSONObject, "cancel_type", i2);
        LIZJ(jSONObject);
        LJJJIL(j3, "anchor_cancel_invite_success", jSONObject);
    }

    public final void LJJJJ(String event, long j, Throwable th, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        LJJJJI(event, th, new JSONObject(params), Long.valueOf(j));
    }

    public final void LJIJJLI(int i2, C20986916xk params, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "req_scene", i2);
        C20881316gi.LIZLLL(jSONObject, "invite_params", params.toString());
        C20881316gi.LIZIZ(jSONObject, "match_type", params.LJ);
        C20881316gi.LIZIZ(jSONObject, "invite_source", params.LJIILIIL);
        C20881316gi.LIZIZ(jSONObject, "invite_type", params.LIZLLL);
        LIZJ(jSONObject);
        LJJJJI("anchor_invite_failed", th, jSONObject, Long.valueOf(j));
    }

    public final void LJJ(int i2, long j, long j2, Throwable th) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_channel_id", Long.valueOf(j));
        linkedHashMap.put("match_type", Integer.valueOf(i2));
        LIZ(linkedHashMap);
        LJJJJ("anchor_join_channel_failed", j2, th, linkedHashMap);
    }

    public final void LJIILLIIL(long j, int i2, String panelType, Throwable th) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "panel_type", panelType);
        C20881316gi.LIZIZ(jSONObject, "tab_type", i2);
        LIZJ(jSONObject);
        LJJJJI("fetch_recommend_list_failed", th, jSONObject, Long.valueOf(j));
        C20899316jc c20899316jcLJIJI = LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LIZJ("battle/rivals/recommend", new C20899416jd(0, 0, 0, 0, null, i2, 0, panelType, null, null, null, 3935), th, j);
        }
    }

    public final void LJJIL(int i2, C20941516qQ replyParams, long j, Throwable th) {
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "req_scene", i2);
        C20881316gi.LIZLLL(jSONObject, "reply_params", replyParams.toString());
        C20881316gi.LIZIZ(jSONObject, "invite_type", replyParams.LIZIZ);
        C20881316gi.LIZIZ(jSONObject, "invite_source", replyParams.LIZJ);
        C20881316gi.LIZIZ(jSONObject, "match_type", replyParams.LIZ);
        C20881316gi.LIZLLL(jSONObject, "req_from", replyParams.LJII);
        LIZJ(jSONObject);
        LJJJJI("anchor_reply_failed", th, jSONObject, Long.valueOf(j));
    }

    public final void LJJIZ(int i2, C20941516qQ replyParams, ILinkReplyResult replyResult, long j) throws JSONException {
        String strLIZ;
        String strSimpleString;
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "reply_params", replyParams.toString());
        C20881316gi.LIZIZ(jSONObject, "invite_type", replyParams.LIZIZ);
        C20881316gi.LIZIZ(jSONObject, "invite_source", replyParams.LIZJ);
        C20881316gi.LIZIZ(jSONObject, "match_type", replyParams.LIZ);
        C20881316gi.LIZLLL(jSONObject, "req_from", replyParams.LJII);
        C20881316gi.LIZIZ(jSONObject, "reply_status", i2);
        C20881316gi.LIZLLL(jSONObject, "reply_link_id", replyResult.getLinkMicIdStr());
        IMultiChannelInfo iMultiChannelInfoLIZJ = C267520ATr.LIZJ(replyResult);
        String strLIZLLL = null;
        if (iMultiChannelInfoLIZJ != null) {
            strLIZ = C263050ACm.LIZ(iMultiChannelInfoLIZJ);
        } else {
            strLIZ = null;
        }
        C20881316gi.LIZLLL(jSONObject, "multi_channel_info", strLIZ);
        IPreRtcInfo preRtcInfo = replyResult.getPreRtcInfo();
        if (preRtcInfo != null) {
            strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo);
        } else {
            strSimpleString = null;
        }
        C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
        List<IAnchorLinkUser> linkUsers = replyResult.getLinkUsers();
        if (linkUsers != null) {
            strLIZLLL = C0AYM.LIZLLL(linkUsers);
        }
        C20881316gi.LIZLLL(jSONObject, "link_users", strLIZLLL);
        LIZJ(jSONObject);
        LJJJIL(j, "anchor_reply_success", jSONObject);
    }

    public final void LJJJJI(String event, Throwable th, JSONObject params, Long l) {
        int errorCode;
        String errorMsg;
        ApiServerException apiServerException;
        ApiException apiException;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        if (th != null) {
            C20899216jb.LJIIJJI(th, params);
        }
        LJI(params);
        LIZJ(params);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("event: ");
        sb.append(event);
        sb.append(" duration=");
        sb.append(l);
        sb.append(" params=");
        sb.append(params);
        C20878916gK.LIZIZ("ttlive_anchor_link", StringBuilderCache.release(sb), null);
        if (l != null) {
            C20881316gi.LIZJ(params, "duration", l.longValue());
        }
        boolean z = th instanceof ApiServerException;
        if (z && (apiException = (ApiException) th) != null) {
            errorCode = apiException.getErrorCode();
        } else {
            errorCode = -1;
        }
        if (!z || (apiServerException = (ApiServerException) th) == null || (errorMsg = apiServerException.getErrorMsg()) == null) {
            errorMsg = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", l);
        LJJIFFI(errorCode, event, errorMsg, params, null, jSONObject);
    }

    public final void LJJI(int i2, int i3, int i4, long j, String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "panel_type", panelType);
        C20881316gi.LIZIZ(jSONObject, "match_type", i2);
        C20881316gi.LIZIZ(jSONObject, "invite_source", i3);
        C20881316gi.LIZIZ(jSONObject, "invite_type", i4);
        C20881316gi.LIZJ(jSONObject, "invite_room_id", j);
        LIZJ(jSONObject);
        LJJJJJ("linking_invite", jSONObject, false);
    }

    public final void LJJJ(String linkMicIdInfo, String linkUserStr, String reqSrc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(linkMicIdInfo, "linkMicIdInfo");
        Intrinsics.checkNotNullParameter(linkUserStr, "linkUserStr");
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link_mic_info", linkMicIdInfo);
        linkedHashMap.put("link_user", linkUserStr);
        linkedHashMap.put("use_backup", Boolean.valueOf(z));
        linkedHashMap.put("manual_mute_remote", Boolean.valueOf(z2));
        linkedHashMap.put("req_src", reqSrc);
        LIZ(linkedHashMap);
        LJJJJIZL("select_target_remote_stream", linkedHashMap);
    }

    public final void LJJIIZ(int i2, long j, long j2, String reqSrc, Throwable th) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_channel_id", Long.valueOf(j));
        linkedHashMap.put("req_from", reqSrc);
        linkedHashMap.put("req_scene", Integer.valueOf(i2));
        LIZ(linkedHashMap);
        if (Intrinsics.areEqual(reqSrc, "show_in_link_invite_dialog")) {
            LJJJJ("link_invite_panel_query_list_failed", j2, th, linkedHashMap);
        } else if (Intrinsics.areEqual(reqSrc, "request_failed_retry")) {
            LJJJJ("retry_query_list_failed", j2, th, linkedHashMap);
        }
        LJJJJ("query_list_failed", j2, th, linkedHashMap);
        C20899316jc c20899316jcLJIJI = LJIJI();
        if (c20899316jcLJIJI != null) {
            c20899316jcLJIJI.LIZJ("linkmic/list", new C20899416jd(0, 0, 0, i2, reqSrc, 0, 0, null, Long.valueOf(j), null, null, 3559), th, j2);
        }
    }

    public final void LJJIFFI(int i2, String event, String str, JSONObject extra, JSONObject jSONObject, JSONObject jSONObject2) {
        LiveTracingMonitorKt.EventModule eventModule;
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        C20902216k5 c20902216k5A2;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(extra, "extra");
        HashMap map = new HashMap();
        InterfaceC20901816k1 interfaceC20901816k1 = this.d;
        if (interfaceC20901816k1 != null && (c20902216k5A2 = interfaceC20901816k1.A2()) != null && c20902216k5A2.LJFF()) {
            eventModule = LiveTracingMonitorKt.EventModule.PK;
        } else {
            eventModule = LiveTracingMonitorKt.EventModule.MULTI_LINKER;
        }
        map.put("android_event_key", event);
        InterfaceC20901816k1 interfaceC20901816k12 = this.d;
        if (interfaceC20901816k12 != null && (interfaceC20945216r1LLFII = interfaceC20901816k12.LLFII()) != null) {
            interfaceC20945216r1LLFII.LIZJ(event, eventModule, i2, str, map, extra, jSONObject, jSONObject2);
        }
    }

    public final void LJIL(int i2, IRoom iRoom, ILinkInviteResult inviteResult, int i3, long j, C20986916xk inviteParams, long j2) throws JSONException {
        long id;
        String strLIZ;
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        Intrinsics.checkNotNullParameter(inviteParams, "inviteParams");
        JSONObject jSONObject = new JSONObject();
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        C20881316gi.LIZJ(jSONObject, "target_room", id);
        C20881316gi.LIZIZ(jSONObject, "invite_type", i3);
        C20881316gi.LIZIZ(jSONObject, "match_type", inviteParams.LJ);
        C20881316gi.LIZIZ(jSONObject, "invite_source", inviteParams.LJIILIIL);
        C20881316gi.LIZIZ(jSONObject, "req_scene", i2);
        C20881316gi.LIZJ(jSONObject, "invite_channel_id", inviteResult.getChannelId());
        IMultiChannelInfo multiChannelInfo = inviteResult.getMultiChannelInfo();
        String strSimpleString = null;
        if (multiChannelInfo != null) {
            strLIZ = C263050ACm.LIZ(multiChannelInfo);
        } else {
            strLIZ = null;
        }
        C20881316gi.LIZLLL(jSONObject, "multi_channel_info", strLIZ);
        IPreRtcInfo preRtcInfo = inviteResult.getPreRtcInfo();
        if (preRtcInfo != null) {
            strSimpleString = IPreRtcInfoKt.simpleString(preRtcInfo);
        }
        C20881316gi.LIZLLL(jSONObject, "pre_rtc_info", strSimpleString);
        LIZJ(jSONObject);
        if (j2 == 0) {
            new LinkedHashMap().put("extra_str", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        LJJJIL(j, "anchor_invite_success", jSONObject);
    }
}
