package com.bytedance.android.live.liveinteract.voicechat.emoji;

import X.C07KC;
import X.C0BSD;
import X.C0BSG;
import X.C0BVB;
import X.C0C07;
import X.C0C0L;
import X.C0C0M;
import X.C0C1H;
import X.C0C1I;
import X.C0C1J;
import X.C0C1L;
import X.C0C1P;
import X.C0C62;
import X.C0Q6W;
import X.C0Q6X;
import X.C1472005il;
import X.C1621630sBy;
import X.C1823006yH;
import X.C274780Aj3;
import X.C297850BfA;
import X.C306630BtK;
import X.C306940Btp;
import X.C307100Bu5;
import X.C307110Bu6;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308510BwM;
import X.C308710Bwg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C309720ByJ;
import X.C309730ByK;
import X.C309740ByL;
import X.C309900Byb;
import X.C310040Byp;
import X.C310240Bz9;
import X.C310600Bzj;
import X.C310770C0a;
import X.C310780C0b;
import X.C311260C1x;
import X.C311630C3i;
import X.C313810CBs;
import X.C313830CBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC287750B9m;
import X.InterfaceC304590Bq2;
import X.InterfaceC306620BtJ;
import X.InterfaceC309660ByD;
import X.InterfaceC309820ByT;
import X.InterfaceC311070C1e;
import X.InterfaceC311130C1k;
import X.InterfaceC312270C5u;
import X.InterfaceC313970CCi;
import X.RunnableC309630ByA;
import Y.ACListenerS535S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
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
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.videotalk.utils.EnlargeCPositionHelper;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvHostConfig;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS88S1200000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VoiceChatInteractEmojiPanel extends InteractEmojiPanel implements InterfaceC313970CCi {
    public static final C311260C1x Companion = new Object() { // from class: X.0C1x
    };
    public final CompositeDisposable composeDispose;
    public boolean isTimerShowing;
    public final C309900Byb mCountDownTimerCallback;
    public final C0C1P mFunctionFilterProvider;
    public int mSelfRemainingTime;
    public final InterfaceC304590Bq2 muteManager;

    public final boolean canGuestOpenCamera() {
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    public int getEmojiCategories() {
        return 1;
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

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void cameraOperation() {
        IBaseUser targetUser;
        String idString;
        String strLJFF = C309430Bxq.LJFF();
        IBaseUser targetUser2 = getTargetUser();
        String idString2 = null;
        if (targetUser2 != null) {
            idString2 = targetUser2.getIdString();
        }
        if (!Intrinsics.areEqual(strLJFF, idString2) && (targetUser = getTargetUser()) != null && (idString = targetUser.getIdString()) != null && idString.length() != 0) {
            dismiss();
        } else {
            dismiss();
        }
    }

    public final boolean canOpenPaidLink() {
        if ((!C0C07.LJJIIZI.LIZ().booleanValue() && !C0BSG.LIZ()) || getUserInfo().getExpectLeaveTime() <= 0) {
            return false;
        }
        return true;
    }

    public final boolean isNotShortVideo() {
        boolean z;
        InterfaceC312270C5u value;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJIIIIZZ(0L, getDataCenter()).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZIZ(value)) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC304590Bq2 interfaceC304590Bq2 = this.muteManager;
        if (interfaceC304590Bq2 != null) {
            interfaceC304590Bq2.LIZ(this);
        }
        if (C310600Bzj.LIZ()) {
            hideEmojiPanel();
        } else {
            showEmojiPanel();
        }
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_link_interaction_dialog_show", Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.isTimerShowing) {
            RunnableC309630ByA runnableC309630ByA = RunnableC309630ByA.a;
            RunnableC309630ByA.LIZIZ(this.mCountDownTimerCallback);
            this.isTimerShowing = false;
        }
        InterfaceC304590Bq2 interfaceC304590Bq2 = this.muteManager;
        if (interfaceC304590Bq2 != null) {
            interfaceC304590Bq2.LJII(this);
        }
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_link_interaction_dialog_show", Boolean.FALSE);
        }
        this.composeDispose.dispose();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void addLinkTime() {
        String idString;
        String idString2;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String str = C0Q6W.LJIILIIL().addTimeSchema;
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null && (idString = targetUser.getIdString()) != null) {
            if (!TextUtils.isEmpty(str)) {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("to_user_id", idString), TuplesKt.to("live_type", "voice_live"));
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, mapMutableMapOf);
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(getContext(), C1472005il.LIZIZ(str, mapMutableMapOf));
            }
            IBaseUser targetUser2 = getTargetUser();
            if (targetUser2 == null || (idString2 = targetUser2.getIdString()) == null) {
                idString2 = "";
            }
            C306940Btp.LIZ(idString2);
            dismiss();
        }
    }

    public final boolean enableShowKtvGroupItem() {
        boolean z;
        InterfaceC312270C5u value;
        Object obj = null;
        C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(0L, getDataCenter());
        if (c0c62LJIIIIZZ == null) {
            return false;
        }
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJIIIIZZ.LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZ(value)) {
            z = true;
        } else {
            z = false;
        }
        if (z && isAnchor() && !C310600Bzj.LIZ()) {
            List<? extends ILinkmicSetting> value2 = IInteractService.linkMicSettings.getValue();
            if (value2 != null) {
                Iterator<T> it = value2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((ILinkmicSetting) next).getKey() == 56) {
                        obj = next;
                        break;
                    }
                }
                ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) obj;
                if (iLinkmicSetting != null && iLinkmicSetting.getValue() == 1) {
                    return true;
                }
            }
            ALogger.i("VoiceChatInteractEmojiPanel", "not in group");
            return false;
        }
        ALogger.i("VoiceChatInteractEmojiPanel", "not in ktv room");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<X.C0C1L> collectPanelItems() {
        /*
            r3 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3.addTeamFightCampItemIfNeed(r2)
            r3.addSetPerformerItemIfNeed(r2)
            X.0C16 r0 = new X.0C16
            r0.<init>(r3)
            r2.add(r0)
            X.0ByO r0 = new X.0ByO
            r0.<init>(r3)
            r2.add(r0)
            X.0ByP r0 = new X.0ByP
            r0.<init>(r3)
            r2.add(r0)
            X.0C15 r0 = new X.0C15
            r0.<init>(r3)
            r2.add(r0)
            X.0C1E r0 = new X.0C1E
            r0.<init>(r3)
            r2.add(r0)
            X.0C14 r0 = new X.0C14
            r0.<init>(r3)
            r2.add(r0)
            r3.addEnlargeCPositionPanelItemIfNeed(r2)
            boolean r0 = r3.isAnchor()
            if (r0 != 0) goto L62
            boolean r0 = X.C309430Bxq.LJJJJLI()
            if (r0 == 0) goto L65
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r3.getTargetUser()
            if (r0 == 0) goto L9a
            java.lang.String r1 = r0.getIdString()
        L54:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r3.getRoom()
            java.lang.String r0 = r0.getOwnerUserIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L65
        L62:
            r3.addCPositionItemIfNeeded(r2)
        L65:
            X.0C1D r0 = new X.0C1D
            r0.<init>(r3)
            r2.add(r0)
            r3.addKtvGroupToPanelItemsIfNeed(r2)
            r3.addKtvHostOptionToPanelItemsIfNeed(r2)
            X.0C1F r0 = new X.0C1F
            r0.<init>(r3)
            r2.add(r0)
            X.0C1C r0 = new X.0C1C
            r0.<init>(r3)
            r2.add(r0)
            X.0C1G r0 = new X.0C1G
            r0.<init>(r3)
            r2.add(r0)
            X.0C19 r0 = new X.0C19
            r0.<init>(r3)
            r2.add(r0)
            r3.addLinkmicEntranceCommonItem(r2)
            r3.addLinkmicEntranceLynxItem(r2)
            return r2
        L9a:
            r1 = 0
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel.collectPanelItems():java.util.List");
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
        ILinkPlayerInfoBridge.Companion companion = ILinkPlayerInfoBridge.Companion;
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null) {
            nickName = targetUser.getNickName();
        } else {
            nickName = null;
        }
        objArr[0] = companion.getUserNameWithCut(nickName);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr);
        Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
        ACListenerS535S0100000_6 aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 52);
        if (C309430Bxq.LJIJI()) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZ = 5;
            c297850BfA.LJIIJ = false;
            c297850BfA.LIZJ = strLJJIIJ;
            builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11a2bc);
            builder.LIZJ(0, strLJJIII, aCListenerS535S0100000_6);
            builder.LIZJ(1, strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0C1m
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
        c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0C1n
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
        IBaseUser targetUser = getTargetUser();
        if (targetUser != null) {
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).inviteToKtvGroup(getRoom().getRoomId(), targetUser.getIdString());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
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

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isTargetUserOnline() {
        /*
            r6 = this;
            boolean r0 = r6.isCrossRoom()
            r5 = 1
            r4 = 0
            r3 = 0
            if (r0 == 0) goto L76
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.getUserInfo()
            boolean r0 = X.C311770C3w.LIZIZ(r0)
            if (r0 != 0) goto L76
            boolean r0 = r6.isAnchor()
            if (r0 == 0) goto L5f
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 == 0) goto L75
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto L75
            java.util.List r0 = r0.N()
        L2e:
            if (r0 == 0) goto L75
            java.util.Iterator r2 = r0.iterator()
        L34:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r0 = r2.next()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L5d
            java.lang.String r1 = r0.getIdString()
        L4a:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getTargetUser()
            if (r0 == 0) goto L5b
            java.lang.String r0 = r0.getIdString()
        L54:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L34
            return r5
        L5b:
            r0 = r3
            goto L54
        L5d:
            r1 = r3
            goto L4a
        L5f:
            X.0CBs r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService r0 = X.C313810CBs.LIZ()
            if (r0 == 0) goto L75
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto L75
            java.util.List r0 = r0.N()
            goto L2e
        L75:
            return r4
        L76:
            X.0CBs r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService r0 = X.C313810CBs.LIZ()
            if (r0 == 0) goto Lbd
            java.util.List r1 = r0.getOnlineUserList()
            if (r1 == 0) goto Lbd
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lbd
            java.util.Iterator r2 = r1.iterator()
        L91:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r2.next()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto Lba
            java.lang.String r1 = r0.getIdString()
        La7:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getTargetUser()
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getIdString()
        Lb1:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L91
            return r5
        Lb8:
            r0 = r3
            goto Lb1
        Lba:
            r1 = r3
            goto La7
        Lbc:
            return r4
        Lbd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel.isTargetUserOnline():boolean");
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void silence() {
        InterfaceC304590Bq2 interfaceC304590Bq2;
        Long lValueOf;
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
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            Long lBl1 = null;
            if (room != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            } else {
                lValueOf = null;
            }
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZ() != null) {
                lBl1 = LinkRoomFightContext.bl1();
            }
            if (lValueOf != null && lBl1 != null) {
                muteOtherRoom(lValueOf.longValue(), lBl1.longValue(), true, getMDisposable(), new ALambdaS943S0100000_6(this, 8));
                return;
            }
            return;
        }
        IBaseUser targetUser = getTargetUser();
        if (targetUser == null || (interfaceC304590Bq2 = this.muteManager) == null) {
            return;
        }
        interfaceC304590Bq2.LJIIIIZZ(targetUser.getIdString());
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void unSilence() {
        InterfaceC304590Bq2 interfaceC304590Bq2;
        Long lValueOf;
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
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            } else {
                lValueOf = null;
            }
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZ() != null) {
                lBl1 = LinkRoomFightContext.bl1();
            }
            if (lValueOf != null && lBl1 != null) {
                muteOtherRoom(lValueOf.longValue(), lBl1.longValue(), false, getMDisposable(), new ALambdaS943S0100000_6(this, 9));
                return;
            }
            return;
        }
        IBaseUser targetUser = getTargetUser();
        if (targetUser == null || (interfaceC304590Bq2 = this.muteManager) == null) {
            return;
        }
        interfaceC304590Bq2.LJI(targetUser.getIdString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<X.C0C1L> getPanelItems() {
        /*
            Method dump skipped, instructions count: 616
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel.getPanelItems():java.util.List");
    }

    private final void addKtvGroupToPanelItemsIfNeed(List<C0C1L> list) {
        if (enableShowKtvGroupItem()) {
            list.add(new C0C1H(this));
        }
    }

    public final int getRemainingTime(ILinkPlayerInfoBridge userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        long expectLeaveTime = userInfo.getExpectLeaveTime() - (System.currentTimeMillis() / 1000);
        if (expectLeaveTime <= 0) {
            expectLeaveTime = 0;
        }
        return (int) expectLeaveTime;
    }

    private final void addEnlargeCPositionPanelItemIfNeed(List<C0C1L> list) {
        String idString;
        boolean z;
        IBaseUser user;
        IRoom room = getRoom();
        boolean zIsAnchor = isAnchor();
        ILinkPlayerInfoBridge userInfo = getUserInfo();
        if (userInfo == null || (user = userInfo.getUser()) == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        if (!EnlargeCPositionHelper.LIZ(room, idString, zIsAnchor)) {
            return;
        }
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null && numLJI.intValue() == 27) {
            z = true;
        } else {
            z = false;
        }
        list.add(new C309730ByK(this, z));
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void cPosition(boolean z) {
        IBaseUser user = getUserInfo().getUser();
        if (user == null) {
            return;
        }
        long roomId = getRoom().getRoomId();
        String idString = user.getIdString();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C310040Byp.LIZIZ(context, roomId, z, idString);
        dismiss();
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
    public void showEnlargeCPositionDialog(boolean z) {
        String idString;
        IBaseUser user;
        if (getContext() == null) {
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IRoom room = getRoom();
        ILinkPlayerInfoBridge userInfo = getUserInfo();
        if (userInfo == null || (user = userInfo.getUser()) == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        EnlargeCPositionHelper.LIZIZ(context, z, room, idString, this.composeDispose, new InterfaceC287750B9m() { // from class: X.0C1l
            @Override // X.InterfaceC287750B9m
            public final void onFinish() {
                this.LIZ.dismiss();
            }
        });
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void updatePerformer(boolean z) {
        IRoom value;
        String idString;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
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

    private final void addTeamFightCampItemIfNeed(List<C0C1L> list) {
        String idString;
        String idString2;
        if (!C308510BwM.LJI(null)) {
            return;
        }
        IBaseUser user = getUserInfo().getUser();
        String str = "";
        if (user == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        int iLIZJ = C308510BwM.LIZJ(idString);
        if (isAnchor() || C309490Bxw.LJI()) {
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ() && iLIZJ != -1) {
                IBaseUser user2 = getUserInfo().getUser();
                if (user2 != null && (idString2 = user2.getIdString()) != null) {
                    str = idString2;
                }
                list.add(new C309720ByJ(this, str));
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        String strLIZ;
        super.onCreate(bundle);
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0BA8
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                IRoom value;
                String ownerUserIdString;
                String string;
                String idString;
                if (this.a.enableShowKtvGroupItem()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null) {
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
        if (isAnchor() && getUserInfo().getExpectLeaveTime() != 0) {
            if (C0C07.LJJIIZI.LIZ().booleanValue() || C0BSG.LIZ()) {
                this.mSelfRemainingTime = getRemainingTime(getUserInfo());
                TextView textView = (TextView) findViewById(R.id.xv9);
                int i = this.mSelfRemainingTime;
                if (i > 0) {
                    strLIZ = TimeUtil.LIZ(i);
                } else {
                    strLIZ = "--:--";
                }
                textView.setText(strLIZ);
                findViewById(R.id.xv9).setClickable(false);
                RunnableC309630ByA.a.LIZ(this.mCountDownTimerCallback);
                this.isTimerShowing = true;
            }
        }
    }

    private final void addCPositionItemIfNeeded(List<C0C1L> list) {
        String ownerUserIdString;
        String idString;
        Integer numLJI;
        IRoom value;
        ILinkPlayerInfoBridge userInfo = getUserInfo();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        if (C309430Bxq.LJ() == 5 && C309430Bxq.LJJIIZ(isAnchor(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminSetCPosition())) {
            IBaseUser user = userInfo.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, ownerUserIdString) && !LinkMicPlayMode.isEqualOnVoice(getRoom())) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if ((interfaceC309820ByTLIZ == null || interfaceC309820ByTLIZ.currentCPositionUser() == null) && ((numLJI = C309430Bxq.LJI()) == null || numLJI.intValue() != 21)) {
                    return;
                }
            }
            if (C0BVB.LIZ()) {
                return;
            }
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ()) {
                if (C308510BwM.LJI(null)) {
                    Integer numLJI2 = C309430Bxq.LJI();
                    if (numLJI2 != null && numLJI2.intValue() == 22) {
                        return;
                    }
                } else {
                    return;
                }
            }
            if (C309430Bxq.LJIILIIL() && !C311630C3i.LIZ(getRoom())) {
                return;
            }
            Integer numLJI3 = C309430Bxq.LJI();
            if (numLJI3 != null && numLJI3.intValue() == 24) {
                return;
            }
            Integer numLJI4 = C309430Bxq.LJI();
            if (numLJI4 != null && numLJI4.intValue() == 29) {
                return;
            }
            list.add(new C310240Bz9(this, !userInfo.isEnlarged()));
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
        Object idString6;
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
                    idString6 = 0;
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
        getPresenter().LJJJZ(updateMcAction, str, new ALambdaS88S1200000_6(this, str, updateMcAction, 0));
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

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Byb] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0C1P] */
    public VoiceChatInteractEmojiPanel(Context context, DataCenter dataCenter, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        InterfaceC304590Bq2 interfaceC304590Bq2MuteManager;
        super(context, dataCenter, iLinkPlayerInfoBridge);
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            interfaceC304590Bq2MuteManager = iVoiceChatAdminServiceLIZ.muteManager();
        } else {
            interfaceC304590Bq2MuteManager = null;
        }
        this.muteManager = interfaceC304590Bq2MuteManager;
        this.mCountDownTimerCallback = new InterfaceC309660ByD() { // from class: X.0Byb
            @Override // X.InterfaceC309660ByD
            public final void LIZJ() {
                String strLIZ;
                r1.mSelfRemainingTime--;
                TextView textView = (TextView) this.a.findViewById(R.id.xv9);
                int i = this.a.mSelfRemainingTime;
                if (i > 0) {
                    strLIZ = TimeUtil.LIZ(i);
                } else {
                    strLIZ = "--:--";
                }
                textView.setText(strLIZ);
            }
        };
        this.composeDispose = new CompositeDisposable();
        this.mFunctionFilterProvider = new InterfaceC311070C1e() { // from class: X.0C1P
            @Override // X.InterfaceC311070C1e
            public final boolean LIZ() {
                return this.LIZ.canGuestOpenCamera();
            }

            @Override // X.InterfaceC311070C1e
            public final boolean LIZIZ() {
                return this.LIZ.isNotShortVideo();
            }

            @Override // X.InterfaceC311070C1e
            public final boolean LIZJ() {
                return this.LIZ.canOpenPaidLink();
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

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void updateTeamFightCamp(int i, int i2, long j, String str) {
        TeamFightContext.j.getClass();
        InterfaceC306620BtJ interfaceC306620BtJLIZLLL = C306630BtK.LIZLLL();
        if (interfaceC306620BtJLIZLLL != null) {
            interfaceC306620BtJLIZLLL.updateTeamFightCamp(i, i2, j, str);
        }
        dismiss();
    }
}
