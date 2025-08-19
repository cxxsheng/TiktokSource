package com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji;

import X.C07KC;
import X.C0BSD;
import X.C0C0L;
import X.C0C0M;
import X.C0C14;
import X.C0C15;
import X.C0C16;
import X.C0C19;
import X.C0C1C;
import X.C0C1D;
import X.C0C1E;
import X.C0C1F;
import X.C0C1G;
import X.C0C1H;
import X.C0C1I;
import X.C0C1J;
import X.C0C1L;
import X.C0C1T;
import X.C0C62;
import X.C0CC3;
import X.C0CCM;
import X.C0CF1;
import X.C0Q6W;
import X.C0Q6X;
import X.C1621630sBy;
import X.C1823006yH;
import X.C274780Aj3;
import X.C297850BfA;
import X.C307100Bu5;
import X.C307110Bu6;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308710Bwg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309740ByL;
import X.C309770ByO;
import X.C309780ByP;
import X.C310600Bzj;
import X.C310770C0a;
import X.C310780C0b;
import X.C311020C0z;
import X.C311270C1y;
import X.C311420C2n;
import X.C313670CBe;
import X.C313870CBy;
import X.C648770PQa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC304590Bq2;
import X.InterfaceC311070C1e;
import X.InterfaceC311130C1k;
import X.InterfaceC312270C5u;
import X.InterfaceC313970CCi;
import X.InterfaceC314030CCo;
import X.InterfaceC648780PQb;
import Y.ACListenerS535S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridgeKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.model.ChorusGuestStatus;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvHostConfig;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS88S1200000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvRoomInteractEmojiPanel extends InteractEmojiPanel implements InterfaceC313970CCi {
    public static final C311270C1y Companion = new Object() { // from class: X.0C1y
    };
    public final C0CCM cameraManager;
    public final C0C1T mFunctionFilterProvider;

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    public int getEmojiCategories() {
        return 1;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC304590Bq2 muteManager = getMuteManager();
        if (muteManager != null) {
            muteManager.LJII(this);
        }
    }

    private final boolean isRealtimeChorusFixedGuest() {
        if (getUserInfo().getChorusGuestStatus() > ChorusGuestStatus.STATUS_UNKNOWN.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean canGuestOpenCamera() {
        String idString;
        C0CCM c0ccm = this.cameraManager;
        if (c0ccm == null) {
            return false;
        }
        IBaseUser targetUser = getTargetUser();
        if (targetUser == null || (idString = targetUser.getIdString()) == null) {
            idString = "";
        }
        if (!c0ccm.LJIIIZ(idString)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC304590Bq2 muteManager = getMuteManager();
        if (muteManager != null) {
            muteManager.LIZ(this);
        }
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            hideEmojiPanel();
        } else {
            showEmojiPanel();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void setKtvHost() {
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null && (!ILinkPlayerInfoBridgeKt.isKtvHost(getUserInfo()))) {
            setMcStatus(targetUser.getIdString(), LinkApi.UpdateMcAction.SET_KTV_HOST);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void unsetKtvHost() {
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null && ILinkPlayerInfoBridgeKt.isKtvHost(getUserInfo())) {
            setMcStatus(targetUser.getIdString(), LinkApi.UpdateMcAction.UNSET_KTV_HOST);
        }
    }

    private final InterfaceC304590Bq2 getMuteManager() {
        if (C310600Bzj.LIZ()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ != null) {
                return c0cf1LIZ.muteManager();
            }
            return null;
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null) {
            return interfaceC314030CCoLIZ.muteManager();
        }
        return null;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    public ILinkUserInfoCenter<ILinkPlayerInfoBridge> getLinkUserInfoCenter() {
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return null;
            }
            return c0cf1LIZ.getLinkUserInfoCenter();
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return null;
        }
        return interfaceC314030CCoLIZ.getLinkUserInfoCenter();
    }

    public final boolean isNotShortVideo() {
        boolean z;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(0L, getDataCenter());
        if (c0c62LJIIIIZZ != null && (interfaceC1702406epLJJ = c0c62LJIIIIZZ.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZIZ(value)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void cameraOperation() {
        String idString;
        IBaseUser targetUser;
        String idString2;
        String strLJFF = C309430Bxq.LJFF();
        IBaseUser targetUser2 = getTargetUser();
        String idString3 = null;
        if (targetUser2 != null) {
            idString3 = targetUser2.getIdString();
        }
        boolean zAreEqual = Intrinsics.areEqual(strLJFF, idString3);
        boolean zLJII = false;
        if (!zAreEqual && (targetUser = getTargetUser()) != null && (idString2 = targetUser.getIdString()) != null && idString2.length() != 0) {
            dismiss();
            return;
        }
        C0CCM c0ccm = this.cameraManager;
        if (c0ccm != null) {
            String interactId = getUserInfo().getInteractId();
            if (interactId == null) {
                interactId = "";
            }
            zLJII = c0ccm.LJII(interactId);
        }
        IBaseUser targetUser3 = getTargetUser();
        if (targetUser3 != null && (idString = targetUser3.getIdString()) != null) {
            if (zLJII) {
                C0CCM c0ccm2 = this.cameraManager;
                if (c0ccm2 != null) {
                    c0ccm2.LJ(idString);
                }
            } else {
                C0CCM c0ccm3 = this.cameraManager;
                if (c0ccm3 != null) {
                    c0ccm3.LIZIZ(idString);
                }
            }
            TalkRoomLogUtils.LJJIIZI(idString, !zLJII);
        }
        dismiss();
    }

    public final boolean enableShowKtvGroupItem() {
        boolean z;
        Object next;
        InterfaceC312270C5u value;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        if (c0c62LJFF == null) {
            return false;
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJFF.LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZ(value)) {
            z = true;
        } else {
            z = false;
        }
        if (z && isAnchor()) {
            List<? extends ILinkmicSetting> value2 = IInteractService.linkMicSettings.getValue();
            if (value2 != null) {
                Iterator<T> it = value2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ILinkmicSetting) next).getKey() == 56) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) next;
                if (iLinkmicSetting != null && iLinkmicSetting.getValue() == 1) {
                    return true;
                }
            }
            ALogger.i("KtvRoomInteractEmojiPanel", "not in group");
            return false;
        }
        ALogger.i("KtvRoomInteractEmojiPanel", "not in ktv room");
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void setRealtimeChorusHost() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRealtimeChorusHost, chorusGuestStatus: ");
        sb.append(getUserInfo().getChorusGuestStatus());
        ALogger.i("KtvRoomInteractEmojiPanel", StringBuilderCache.release(sb));
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null && getUserInfo().getChorusGuestStatus() == ChorusGuestStatus.STATUS_NORMAL.getValue()) {
            logRealtimeChorusSetHostOrGuest("set_host", "guest");
            C311420C2n.c.getClass();
            InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
            if (interfaceC648780PQbLIZJ != null) {
                interfaceC648780PQbLIZJ.d4(ChorusGuestStatus.STATUS_HOST.getValue(), targetUser.getIdString(), new ALambdaS837S0100000_6(this, 208));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void setRealtimeChorusPermanentGuest() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRealtimeChorusPermanentGuest, chorusGuestStatus: ");
        sb.append(getUserInfo().getChorusGuestStatus());
        ALogger.i("KtvRoomInteractEmojiPanel", StringBuilderCache.release(sb));
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null) {
            long chorusGuestStatus = getUserInfo().getChorusGuestStatus();
            ChorusGuestStatus chorusGuestStatus2 = ChorusGuestStatus.STATUS_NORMAL;
            if (chorusGuestStatus != chorusGuestStatus2.getValue()) {
                if (getUserInfo().getChorusGuestStatus() == ChorusGuestStatus.STATUS_HOST.getValue()) {
                    str = "host";
                } else {
                    str = "user";
                }
                logRealtimeChorusSetHostOrGuest("set_guest", str);
                C311420C2n.c.getClass();
                InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
                if (interfaceC648780PQbLIZJ != null) {
                    interfaceC648780PQbLIZJ.d4(chorusGuestStatus2.getValue(), targetUser.getIdString(), new ALambdaS837S0100000_6(this, 209));
                }
            }
        }
    }

    private final List<C0C1L> collectPanelItems() {
        ArrayList arrayList = new ArrayList();
        addSetPerformerItemIfNeed(arrayList);
        arrayList.add(new C0C16(this));
        arrayList.add(new C309770ByO(this));
        arrayList.add(new C309780ByP(this));
        arrayList.add(new C0C15(this));
        arrayList.add(new C0C1E(this));
        C311420C2n.c.getClass();
        if (!C648770PQa.LJI()) {
            C0CCM c0ccm = this.cameraManager;
            if (c0ccm != null) {
                String interactId = getUserInfo().getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                arrayList.add(new C311020C0z(this, c0ccm.LJII(interactId)));
            }
            arrayList.add(new C0C14(this));
            addKtvHostOptionToPanelItemsIfNeed(arrayList);
            addKtvGroupToPanelItemsIfNeed(arrayList);
        } else {
            addRealtimeChorusHostOrGuestItem(arrayList);
        }
        arrayList.add(new C0C1D(this));
        arrayList.add(new C0C1F(this));
        arrayList.add(new C0C1C(this));
        arrayList.add(new C0C1G(this));
        arrayList.add(new C0C19(this));
        addLinkmicEntranceCommonItem(arrayList);
        addLinkmicEntranceLynxItem(arrayList);
        return arrayList;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void disconnect() {
        String nickName;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        if (!isAnchor() && !C309430Bxq.LJJJJLI()) {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.DISCONNECT;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
            return;
        }
        Object[] objArr = new Object[1];
        IBaseUser targetUser = getTargetUser();
        String strLJJIII3 = null;
        if (targetUser != null) {
            nickName = targetUser.getNickName();
        } else {
            nickName = null;
        }
        objArr[0] = LinkPlayerInfo.getUserNameWithCut(nickName);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        ACListenerS535S0100000_6 aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 70);
        if (C309430Bxq.LJIJI()) {
            if (!C310600Bzj.LIZ()) {
                strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2bc);
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZ = 5;
            c297850BfA.LJIIJ = false;
            c297850BfA.LIZJ = strLJJIIJ;
            c297850BfA.LIZLLL = strLJJIII3;
            builder.LIZJ(0, strLJJIII, aCListenerS535S0100000_6);
            builder.LIZJ(1, strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0C1o
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialog, int i) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    dialog.dismiss();
                }
            });
            builder.LJII();
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = strLJJIIJ;
        Intrinsics.checkNotNull(strLJJIII);
        c07kc.LIZ(strLJJIII, aCListenerS535S0100000_6);
        Intrinsics.checkNotNull(strLJJIII2);
        c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0C1p
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialog, int i) {
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                dialog.dismiss();
            }
        });
        c07kc.LIZJ();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void inviteToKtvGroup() {
        IRoom value;
        String ownerUserIdString;
        String string;
        InterfaceC1162204Zt<IRoom> room;
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null) {
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).inviteToKtvGroup(getRoom().getRoomId(), targetUser.getIdString());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            linkedHashMap.put("live_type", "voice_live");
            String str = "";
            if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                ownerUserIdString = "";
            }
            linkedHashMap.put("anchor_id", ownerUserIdString);
            if (value != null && (string = Long.valueOf(value.getRoomId()).toString()) != null) {
                str = string;
            }
            linkedHashMap.put("room_id", str);
            linkedHashMap.put("function_type", "ktv");
            linkedHashMap.put("to_user_id", targetUser.getIdString());
            MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_friends_group_join_invite_icon_click", linkedHashMap, C274780Aj3.class, IRoom.class);
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void silence() {
        InterfaceC304590Bq2 muteManager;
        Long lValueOf;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        if (!isAnchor() && !C309430Bxq.LJJJJLI()) {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.SILENCE;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
            return;
        }
        showProgressDialog(R.string.__res_0x7f11a41e);
        if (isCrossRoom()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            Long lBl1 = null;
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            } else {
                lValueOf = null;
            }
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZ() != null) {
                lBl1 = LinkRoomFightContext.bl1();
            }
            if (lValueOf != null && lBl1 != null) {
                muteOtherRoom(lValueOf.longValue(), lBl1.longValue(), true, getMDisposable(), new ALambdaS943S0100000_6(this, 12));
                return;
            }
            return;
        }
        IBaseUser targetUser = getTargetUser();
        if (targetUser == null || (muteManager = getMuteManager()) == null) {
            return;
        }
        muteManager.LJIIIIZZ(targetUser.getIdString());
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void unSilence() {
        InterfaceC304590Bq2 muteManager;
        Long lValueOf;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        if (!isAnchor() && !C309430Bxq.LJJJJLI()) {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.UNSILENCE;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
            return;
        }
        showProgressDialog(R.string.__res_0x7f11a421);
        Long lBl1 = null;
        if (isCrossRoom()) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            } else {
                lValueOf = null;
            }
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZ() != null) {
                lBl1 = LinkRoomFightContext.bl1();
            }
            if (lValueOf != null && lBl1 != null) {
                muteOtherRoom(lValueOf.longValue(), lBl1.longValue(), false, getMDisposable(), new ALambdaS943S0100000_6(this, 13));
                return;
            }
            return;
        }
        IBaseUser targetUser = getTargetUser();
        if (targetUser == null || (muteManager = getMuteManager()) == null) {
            return;
        }
        muteManager.LJI(targetUser.getIdString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00df  */
    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isTargetUserOnline() {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel.isTargetUserOnline():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<X.C0C1L> getPanelItems() {
        /*
            Method dump skipped, instructions count: 598
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel.getPanelItems():java.util.List");
    }

    private final void addKtvGroupToPanelItemsIfNeed(List<C0C1L> list) {
        if (enableShowKtvGroupItem()) {
            list.add(new C0C1H(this));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0BA9
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IRoom value;
                String ownerUserIdString;
                String string;
                String idString;
                InterfaceC1162204Zt<IRoom> room;
                if (this.a.enableShowKtvGroupItem()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                    if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null) {
                        value = room.getValue();
                    } else {
                        value = null;
                    }
                    linkedHashMap.put("live_type", "voice_live");
                    String str = "";
                    if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                        ownerUserIdString = "";
                    }
                    linkedHashMap.put("anchor_id", ownerUserIdString);
                    if (value == null || (string = Long.valueOf(value.getRoomId()).toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("room_id", string);
                    linkedHashMap.put("function_type", "ktv");
                    IBaseUser targetUser = this.a.getTargetUser();
                    if (targetUser != null && (idString = targetUser.getIdString()) != null) {
                        str = idString;
                    }
                    linkedHashMap.put("to_user_id", str);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_ktv_friends_group_join_invite_icon_show", linkedHashMap, C274780Aj3.class, IRoom.class);
                }
            }
        });
    }

    @Override // X.InterfaceC313970CCi
    public void onMuteSuccess(String targetUserId) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b256, getUserSimpleNameById(targetUserId, 10)));
        hideProgressDialog();
        dismiss();
    }

    @Override // X.InterfaceC313970CCi
    public void onUnMuteSuccess(String targetUserId) {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b25d, getUserSimpleNameById(targetUserId, 10)));
        hideProgressDialog();
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void updatePerformer(boolean z) {
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String idString;
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (room = interfaceC1591810rPsLJ.getRoom()) != null && (value = room.getValue()) != null) {
            long roomId = value.getRoomId();
            IBaseUser user = getUserInfo().getUser();
            if (user != null && (idString = user.getIdString()) != null) {
                C307130Bu8.e.getClass();
                InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
                if (interfaceC311130C1kLIZLLL != null) {
                    interfaceC311130C1kLIZLLL.U7(roomId, idString, z);
                }
                dismiss();
            }
        }
    }

    private final void addKtvHostOptionToPanelItemsIfNeed(List<C0C1L> list) {
        InterfaceC312270C5u value;
        IUserAttr userAttr;
        KtvHostConfig value2 = null;
        C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(0L, getDataCenter());
        if (c0c62LJIIIIZZ == null) {
            return;
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJIIIIZZ.LJJ();
        boolean z = true;
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZ(value) && isAnchor() && !C310600Bzj.LIZ()) {
            InterfaceC1162204Zt<KtvHostConfig> interfaceC1162204ZtLJFF = c0c62LJIIIIZZ.LJFF();
            if (interfaceC1162204ZtLJFF != null) {
                value2 = interfaceC1162204ZtLJFF.getValue();
            }
            IBaseUser targetUser = getTargetUser();
            if (targetUser == null || (userAttr = targetUser.getUserAttr()) == null || !userAttr.isAdmin()) {
                z = false;
            }
            if (ILinkPlayerInfoBridgeKt.isKtvHost(getUserInfo())) {
                list.add(new C0C1J(this));
            } else {
                if (!z || value2 == null || value2.LIZ >= value2.LIZIZ) {
                    return;
                }
                list.add(new C0C1I(this));
            }
        }
    }

    private final void addRealtimeChorusHostOrGuestItem(List<C0C1L> list) {
        if ((isAnchor() || ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) && C310600Bzj.LIZ() && isRealtimeChorusFixedGuest()) {
            if (getUserInfo().getChorusGuestStatus() == ChorusGuestStatus.STATUS_NORMAL.getValue()) {
                list.add(new C0C1L(this) { // from class: X.0C18
                    @Override // X.C0C1L
                    public final int LIZLLL() {
                        return R.drawable.__res_0x7f086cf4;
                    }

                    @Override // X.C0C1L
                    public final String LJIIIZ() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a42d);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                    }

                    @Override // X.C0C1L
                    public final void LJIIJ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.LIZ.setRealtimeChorusHost();
                    }
                });
            } else {
                list.add(new C0C1L(this) { // from class: X.0C17
                    @Override // X.C0C1L
                    public final int LIZLLL() {
                        return R.drawable.__res_0x7f086b82;
                    }

                    @Override // X.C0C1L
                    public final String LJIIIZ() {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a42c);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "action");
                    }

                    @Override // X.C0C1L
                    public final void LJIIJ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        this.LIZ.setRealtimeChorusPermanentGuest();
                    }
                });
            }
        }
    }

    private final void addSetPerformerItemIfNeed(List<C0C1L> list) {
        C307130Bu8.e.getClass();
        if (!C307120Bu7.LJII() || C309430Bxq.LJ() == 9) {
            return;
        }
        if (getUserInfo().getThemedCompetitionRole() != ThemedCompetitionRole.PERFORMER.getValue() && getUserInfo().getThemedCompetitionRole() != ThemedCompetitionRole.CONTESTANT.getValue()) {
            return;
        }
        if (isAnchor() || C307120Bu7.LJFF()) {
            list.add(0, new C309740ByL(this, getUserInfo().getThemedCompetitionRole()));
            if (!getLogPerformerSettingShow()) {
                C307110Bu6 c307110Bu6 = C307100Bu5.LIZ;
                C307100Bu5.LIZIZ(getUserInfo().getThemedCompetitionRole(), isAnchor());
                setLogPerformerSettingShow(true);
            }
        }
    }

    private final void addLinkmicEntranceCommonItem(List<C0C1L> list) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        LinkUserInfoCenterV2 linkUserInfoCenterV2;
        List<ILinkmicInteractEntrance> list2;
        String idString;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter2;
        List<IButtonInfo> buttons;
        String idString2;
        String toast;
        String idString3;
        LinkUserInfoCenterV2 linkUserInfoCenterV22;
        List<IButtonInfo> buttons2;
        String idString4;
        String toast2;
        String idString5;
        Map<String, List<ILinkmicInteractEntrance>> map;
        String idString6;
        if (!C0Q6X.LIZJ() && C0Q6W.LJJIJL()) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            List<ILinkmicInteractEntrance> list3 = null;
            if (iInteractService != null) {
                linkUserInfoCenter = iInteractService.getLinkUserInfoCenter();
            } else {
                linkUserInfoCenter = null;
            }
            if (linkUserInfoCenter instanceof LinkUserInfoCenterV2) {
                linkUserInfoCenterV2 = (LinkUserInfoCenterV2) linkUserInfoCenter;
            } else {
                linkUserInfoCenterV2 = null;
            }
            if (linkUserInfoCenterV2 != null && (map = linkUserInfoCenterV2.H) != null) {
                IBaseUser targetUser = getTargetUser();
                if (targetUser == null || (idString6 = targetUser.getIdString()) == null) {
                    idString6 = "";
                }
                list2 = (List) ((LinkedHashMap) map).get(idString6);
            } else {
                list2 = null;
            }
            List<ILinkmicInteractEntrance> listLIZ = C310770C0a.LIZ(list2);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IBaseUser targetUser2 = getTargetUser();
            if (targetUser2 == null || (idString = targetUser2.getIdString()) == null) {
                idString = "";
            }
            List<C310780C0b> listLIZIZ = C310770C0a.LIZIZ(context, this, listLIZ, idString);
            C310770C0a.LIZLLL(listLIZIZ);
            if (list2 != null) {
                for (ILinkmicInteractEntrance iLinkmicInteractEntrance : list2) {
                    if ((iLinkmicInteractEntrance instanceof ILinkmicInteractEntrance) && (buttons2 = iLinkmicInteractEntrance.getButtons()) != null && (!buttons2.isEmpty()) && iLinkmicInteractEntrance.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_UNKONWN.getValue() && iLinkmicInteractEntrance.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_SHUTDOWN.getValue()) {
                        if (!getMLoggedEntry().contains(Long.valueOf(iLinkmicInteractEntrance.getEntranceId()))) {
                            getMLoggedEntry().add(Long.valueOf(iLinkmicInteractEntrance.getEntranceId()));
                            String source = iLinkmicInteractEntrance.getSource();
                            if (source == null) {
                                source = "";
                            }
                            List<IButtonInfo> buttons3 = iLinkmicInteractEntrance.getButtons();
                            Intrinsics.checkNotNull(buttons3);
                            IButtonInfo iButtonInfo = buttons3.get(0);
                            if (iButtonInfo == null || (toast2 = iButtonInfo.getToast()) == null) {
                                toast2 = "";
                            }
                            IBaseUser targetUser3 = getTargetUser();
                            if (targetUser3 == null || (idString5 = targetUser3.getIdString()) == null) {
                                idString5 = "";
                            }
                            C1823006yH.LIZ("others", source, toast2, idString5);
                        }
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        getRoom().getRoomId();
                        IBaseUser targetUser4 = getTargetUser();
                        if (targetUser4 == null || (idString4 = targetUser4.getIdString()) == null) {
                            idString4 = "";
                        }
                        list.add(new C0C0M(this, context2, idString4, iLinkmicInteractEntrance));
                    }
                }
            }
            if (!((ArrayList) listLIZIZ).isEmpty()) {
                list.addAll(0, listLIZIZ);
            }
            if (list2 == null || list2.isEmpty()) {
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null) {
                    linkUserInfoCenter2 = iInteractService2.getLinkUserInfoCenter();
                } else {
                    linkUserInfoCenter2 = null;
                }
                if ((linkUserInfoCenter2 instanceof LinkUserInfoCenterV2) && (linkUserInfoCenterV22 = (LinkUserInfoCenterV2) linkUserInfoCenter2) != null) {
                    list3 = linkUserInfoCenterV22.G;
                }
                C310770C0a.LIZ(list3);
                if (list3 != null) {
                    for (ILinkmicInteractEntrance iLinkmicInteractEntrance2 : list3) {
                        if ((iLinkmicInteractEntrance2 instanceof ILinkmicInteractEntrance) && (buttons = iLinkmicInteractEntrance2.getButtons()) != null && (!buttons.isEmpty()) && iLinkmicInteractEntrance2.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_UNKONWN.getValue() && iLinkmicInteractEntrance2.getStatus() != ILinkmicInteractEntrance.LinkmicEntranceStatus.ENTRANCE_STATUS_SHUTDOWN.getValue()) {
                            if (!getMLoggedEntry().contains(Long.valueOf(iLinkmicInteractEntrance2.getEntranceId()))) {
                                getMLoggedEntry().add(Long.valueOf(iLinkmicInteractEntrance2.getEntranceId()));
                                String source2 = iLinkmicInteractEntrance2.getSource();
                                if (source2 == null) {
                                    source2 = "";
                                }
                                List<IButtonInfo> buttons4 = iLinkmicInteractEntrance2.getButtons();
                                Intrinsics.checkNotNull(buttons4);
                                IButtonInfo iButtonInfo2 = buttons4.get(0);
                                if (iButtonInfo2 == null || (toast = iButtonInfo2.getToast()) == null) {
                                    toast = "";
                                }
                                IBaseUser targetUser5 = getTargetUser();
                                if (targetUser5 == null || (idString3 = targetUser5.getIdString()) == null) {
                                    idString3 = "";
                                }
                                C1823006yH.LIZ("others", source2, toast, idString3);
                            }
                            Context context3 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            getRoom().getRoomId();
                            IBaseUser targetUser6 = getTargetUser();
                            if (targetUser6 == null || (idString2 = targetUser6.getIdString()) == null) {
                                idString2 = "";
                            }
                            list.add(new C0C0M(this, context3, idString2, iLinkmicInteractEntrance2));
                        }
                    }
                }
            }
        }
    }

    private final void setMcStatus(String str, LinkApi.UpdateMcAction updateMcAction) {
        getPresenter().LJJJZ(updateMcAction, str, new ALambdaS88S1200000_6(this, str, updateMcAction, 2));
    }

    @Override // X.InterfaceC313970CCi
    public void onMuteFailed(String targetUserId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        hideProgressDialog();
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a233);
    }

    @Override // X.InterfaceC313970CCi
    public void onUnMuteFailed(String targetUserId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        hideProgressDialog();
        if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 4004468) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th, R.string.__res_0x7f11a235);
    }

    private final void logRealtimeChorusSetHostOrGuest(String str, String str2) {
        String idString;
        String str3;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("action_type", str);
        IBaseUser targetUser = getTargetUser();
        if (targetUser == null || (idString = targetUser.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("to_user_id", idString);
        linkedHashMap.put("user_type", str2);
        if (isAnchor()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("is_anchor", str3);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chorus_guestlink_icon_click", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0C1T] */
    public KtvRoomInteractEmojiPanel(Context context, DataCenter dataCenter, LinkPlayerInfo linkPlayerInfo) {
        C0CCM c0ccmCameraManager;
        super(context, dataCenter, linkPlayerInfo);
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ != null) {
            c0ccmCameraManager = interfaceC314030CCoLIZ.cameraManager();
        } else {
            c0ccmCameraManager = null;
        }
        this.cameraManager = c0ccmCameraManager;
        this.mFunctionFilterProvider = new InterfaceC311070C1e() { // from class: X.0C1T
            @Override // X.InterfaceC311070C1e
            public final boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC311070C1e
            public final boolean LIZ() {
                return this.LIZ.canGuestOpenCamera();
            }

            @Override // X.InterfaceC311070C1e
            public final boolean LIZIZ() {
                return this.LIZ.isNotShortVideo();
            }

            @Override // X.InterfaceC311070C1e
            public final boolean isMute() {
                return this.LIZ.isSilence();
            }

            @Override // X.InterfaceC311070C1e
            public final boolean isFollowed() {
                IBaseUser targetUser = this.LIZ.getTargetUser();
                if (targetUser == null || !targetUser.isFollowing()) {
                    return false;
                }
                return true;
            }
        };
    }
}
