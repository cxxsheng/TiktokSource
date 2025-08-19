package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.voicechat.dialog.TalkOnlineGuestClickOptionDialog;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7S, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7S {
    public static final ILinkUserInfoCenter<ILinkPlayerInfoBridge> LIZIZ() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        InterfaceC297550Beg.U3.getClass();
        InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
        if (interfaceC297550BegLIZ == null || (linkUserInfoCenter2 = interfaceC297550BegLIZ.getLinkUserInfoCenter()) == null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ == null || (linkUserInfoCenter = interfaceC309910BycLIZ.getLinkUserInfoCenter()) == null) {
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ == null) {
                    return null;
                }
                return interfaceC309940ByfLIZ.getLinkUserInfoCenter();
            }
            return linkUserInfoCenter;
        }
        return linkUserInfoCenter2;
    }

    public static final boolean LIZ(boolean z) {
        boolean z2;
        boolean z3 = C0BST.LIZ;
        if (C309430Bxq.LJ() == 10) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (z) {
                if (((Number) C0Q6W.LJLJL.getValue(null, C0Q6W.LIZ[83])).intValue() == 1) {
                    return true;
                }
                return false;
            }
            if (((Number) C0Q6W.LJLJLJ.getValue(null, C0Q6W.LIZ[84])).intValue() == 1) {
                return true;
            }
            return false;
        }
        if (C309430Bxq.LJ() == 4) {
            int i = C295830Bbu.LIZIZ;
            if (i == 2 || i == 3) {
                return true;
            }
            return false;
        }
        if (z) {
            return C0Q6W.LJJIIZ();
        }
        return ((Boolean) C0Q6W.LJLL.getValue(null, C0Q6W.LIZ[86])).booleanValue();
    }

    public static final void LJ(int i, boolean z) {
        if (C309430Bxq.LJJJJLI()) {
            IVoiceChatAdminService.Companion.getClass();
            IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
            if (iVoiceChatAdminServiceLIZ != null) {
                iVoiceChatAdminServiceLIZ.showInviteAndPermitDialog(z, "seat", i);
                return;
            }
            InterfaceC297550Beg.U3.getClass();
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ == null) {
                return;
            }
            interfaceC297550BegLIZ.LJJJLZIJ(0, "seat", i, null);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.showInviteDialog(z, "seat", i);
            return;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ == null) {
            return;
        }
        interfaceC309940ByfLIZ.Y0("seat", i, null);
    }

    public static final void LJFF(Context context, final IRoom room, final int i, final boolean z, Boolean bool, Boolean bool2, final Function1 updateLinkedPosition) {
        final boolean z2 = true;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(updateLinkedPosition, "updateLinkedPosition");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TalkOnlineGuestClickOptionDialog(context, bool, bool2, new Function1<TalkOnlineGuestClickOptionDialog.Option, Unit>() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.util.InviteFriendsUtilKt$showInviteFriendsDialog$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.live.liveinteract.voicechat.dialog.TalkOnlineGuestClickOptionDialog.Option r10) {
                /*
                    r9 = this;
                    com.bytedance.android.live.liveinteract.voicechat.dialog.TalkOnlineGuestClickOptionDialog$Option r10 = (com.bytedance.android.live.liveinteract.voicechat.dialog.TalkOnlineGuestClickOptionDialog.Option) r10
                    r3 = -1
                    if (r10 == 0) goto L66
                    int[] r1 = X.C1236704lu.LIZ
                    int r0 = r10.ordinal()
                    r0 = r1[r0]
                    r8 = 1
                    if (r0 == r8) goto L78
                    r5 = 2
                    if (r0 != r5) goto L66
                    boolean r7 = r5
                    int r1 = X.C309430Bxq.LJ()
                    r0 = 10
                    r4 = 0
                    if (r1 != r0) goto L76
                    r6 = 1
                L1f:
                    r0 = 3
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    if (r7 == 0) goto L73
                    java.lang.String r1 = "voice_live"
                L26:
                    java.lang.String r0 = "live_type"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r2[r4] = r0
                    kotlin.Pair r0 = X.C294310BYs.LIZ(r8)
                    r2[r8] = r0
                    X.0Bdo r0 = X.InterfaceC295540BbR.S3
                    r0.getClass()
                    X.0BbR r0 = X.C297010Bdo.LIZ()
                    java.lang.String r1 = "function_type"
                    if (r0 != 0) goto L6c
                    X.0Buy r0 = X.InterfaceC307050Bu0.T3
                    r0.getClass()
                    X.0Bu0 r0 = X.C307650Buy.LIZ()
                    if (r0 != 0) goto L6c
                    if (r6 == 0) goto L69
                    java.lang.String r0 = "watch"
                L50:
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                L54:
                    r2[r5] = r0
                    java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r2)
                    java.lang.Object[] r1 = new java.lang.Object[r4]
                    java.lang.String r0 = "anchor_audience_connection_invite_click"
                    X.C294310BYs.LJFF(r0, r2, r1)
                    boolean r0 = r6
                    X.C0C7S.LJ(r3, r0)
                L66:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L69:
                    java.lang.String r0 = "radio"
                    goto L50
                L6c:
                    java.lang.String r0 = "audience"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                    goto L54
                L73:
                    java.lang.String r1 = "video_live"
                    goto L26
                L76:
                    r6 = 0
                    goto L1f
                L78:
                    kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r2
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3
                    boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode.isEqualOnVoice(r0)
                    if (r0 != 0) goto L9a
                    boolean r0 = X.C309430Bxq.LJJIJIIJIL()
                    if (r0 != 0) goto L9a
                    boolean r0 = X.C309430Bxq.LJIILIIL()
                    if (r0 != 0) goto L9a
                    int r0 = r4
                    int r0 = r0 + 1
                L92:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.invoke(r0)
                    goto L66
                L9a:
                    int r0 = r4
                    goto L92
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.util.InviteFriendsUtilKt$showInviteFriendsDialog$1.invoke(java.lang.Object):java.lang.Object");
            }
        }));
    }

    public static final void LIZJ(IMiddlewareHostSocial.InviteFriendsConfig inviteFriendsConfig, String inviterNickname, IRoom iRoom, boolean z, boolean z2, boolean z3, boolean z4, String str, String str2) {
        boolean z5;
        String strLJJIII;
        String nickName;
        String strLJJIII2;
        String strLJJIII3;
        String str3;
        LiveMode streamType;
        String requestId;
        IMiddlewareHostSocial.InviteFriendsConfig.RoomType roomType;
        String log_pb;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(inviteFriendsConfig, "<this>");
        Intrinsics.checkNotNullParameter(inviterNickname, "inviterNickname");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 4) {
            z5 = true;
        } else {
            z5 = false;
        }
        TeamFightContext.j.getClass();
        boolean zLJIIIIZZ = C306630BtK.LJIIIIZZ();
        inviteFriendsConfig.setTitlePart1(inviterNickname);
        if (z3) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cd0);
        } else if (zLJIIIIZZ) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d5);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cd1);
        }
        inviteFriendsConfig.setTitlePart2(strLJJIII);
        Object[] objArr = new Object[1];
        if (iRoom == null || (owner = iRoom.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            nickName = "Unknown";
        }
        objArr[0] = nickName;
        inviteFriendsConfig.setSubtitlePart1(C1621630sBy.LJJIIJ(R.string.__res_0x7f119cce, objArr));
        inviteFriendsConfig.setSubtitlePart2(C1621630sBy.LJJIII(R.string.__res_0x7f119ccf));
        if (z3) {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ccc);
        } else if (zLJIIIIZZ) {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b0d5);
        } else {
            strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ccd);
        }
        inviteFriendsConfig.setHint(strLJJIII2);
        if (z3) {
            strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119cca);
        } else {
            strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119ccb);
        }
        inviteFriendsConfig.setJoinBtnTextEnabled(strLJJIII3);
        inviteFriendsConfig.setJoinBtnTextDisabled(C1621630sBy.LJJIII(R.string.__res_0x7f119cd3));
        inviteFriendsConfig.setInviteBtnTextEnabled(C1621630sBy.LJJIII(R.string.__res_0x7f11a221));
        inviteFriendsConfig.setInviteBtnTextDisabled(C1621630sBy.LJJIII(R.string.__res_0x7f11a225));
        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119af5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
        inviteFriendsConfig.setPanelTitle(strLJJIII4);
        inviteFriendsConfig.setRoom(iRoom);
        String str4 = "audience";
        if (z3) {
            str3 = "ktv";
        } else if (z5) {
            str3 = "audience";
        } else {
            str3 = "radio";
        }
        inviteFriendsConfig.setFunctionType(str3);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).filter(linkedHashMap);
        MiddlewareLiveLogger.inst().getFilter(IRoom.class).filter(linkedHashMap);
        Long lValueOf = null;
        if (iRoom != null) {
            streamType = iRoom.getStreamType();
        } else {
            streamType = null;
        }
        inviteFriendsConfig.setLiveType(C0C7G.LIZ(streamType));
        inviteFriendsConfig.setEnterFrom("live_detail");
        String str5 = (String) linkedHashMap.get("enter_from_merge");
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        inviteFriendsConfig.setEnterFromMerge(str5);
        String str7 = (String) linkedHashMap.get("enter_method");
        if (str7 == null) {
            str7 = "";
        }
        inviteFriendsConfig.setEnterMethod(str7);
        String str8 = (String) linkedHashMap.get("action_type");
        if (str8 == null) {
            str8 = "";
        }
        inviteFriendsConfig.setActionType(str8);
        String str9 = (String) linkedHashMap.get("video_id");
        if (str9 == null) {
            str9 = "";
        }
        inviteFriendsConfig.setVideoId(str9);
        if (iRoom == null || (requestId = iRoom.getRequestId()) == null) {
            requestId = "";
        }
        inviteFriendsConfig.setRequestId(requestId);
        if (iRoom != null && (log_pb = iRoom.getLog_pb()) != null) {
            str6 = log_pb;
        }
        inviteFriendsConfig.setLogPb(str6);
        inviteFriendsConfig.setShowInnerPush(Boolean.valueOf(z4));
        String str10 = "anchor";
        if (z2) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                str4 = "anchor";
            } else {
                str4 = "link_user";
            }
        }
        inviteFriendsConfig.setUserType(str4);
        if (z3) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.KTV;
        } else if (z) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VOICE_CHAT;
        } else if (z5) {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.AUDIENCE;
        } else {
            roomType = IMiddlewareHostSocial.InviteFriendsConfig.RoomType.VIDEO_CHAT;
        }
        inviteFriendsConfig.setRoomType(roomType);
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme("sslocal").authority("webcast_room").appendQueryParameter("enter_from_merge", "chat").appendQueryParameter("enter_method", "live_cover");
        if (iRoom != null) {
            lValueOf = Long.valueOf(iRoom.getId());
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("room_id", String.valueOf(lValueOf)).appendQueryParameter("auto_link_mic", "true").appendQueryParameter("action", str).appendQueryParameter("is_strong_reach", "true");
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("from_user_id", currentUserIdStr).appendQueryParameter("from_sec_uid", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser().getSecUid());
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            if (!C309430Bxq.LJJJJLI()) {
                str10 = "link_user";
            } else {
                str10 = "admin";
            }
        }
        builderAppendQueryParameter3.appendQueryParameter("from_user_type", str10);
        if (str2 != null && str2.length() != 0) {
            builder.appendQueryParameter("apply_source", str2);
        }
        inviteFriendsConfig.setSchema(builder.build().toString());
    }
}
