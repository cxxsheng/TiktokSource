package com.bytedance.android.live.liveinteract.voicechat.emoji;

import X.AbstractC1443570nYm;
import X.C07KC;
import X.C0BP5;
import X.C0BST;
import X.C0BVB;
import X.C0C0L;
import X.C0C0M;
import X.C0C14;
import X.C0C15;
import X.C0C16;
import X.C0C19;
import X.C0C1A;
import X.C0C1C;
import X.C0C1D;
import X.C0C1E;
import X.C0C1F;
import X.C0C1G;
import X.C0C1L;
import X.C0C1Q;
import X.C0C1Y;
import X.C0C1Z;
import X.C0C23;
import X.C0C25;
import X.C0C27;
import X.C0C2Q;
import X.C0C34;
import X.C0C58;
import X.C0C5M;
import X.C0CCE;
import X.C0CHC;
import X.C0Q6W;
import X.C0Q6X;
import X.C1472005il;
import X.C1621630sBy;
import X.C1823006yH;
import X.C294890BaO;
import X.C297630Beo;
import X.C300510BjS;
import X.C306630BtK;
import X.C306940Btp;
import X.C307100Bu5;
import X.C307110Bu6;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C308300Bw1;
import X.C308510BwM;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309490Bxw;
import X.C309720ByJ;
import X.C309740ByL;
import X.C309770ByO;
import X.C309780ByP;
import X.C310040Byp;
import X.C310240Bz9;
import X.C310650Bzo;
import X.C310770C0a;
import X.C310780C0b;
import X.C310850C0i;
import X.C311250C1w;
import X.C311320C2d;
import X.C311330C2e;
import X.C311630C3i;
import X.C311770C3w;
import X.C312800C7v;
import X.C313420CAf;
import X.C313810CBs;
import X.C313830CBu;
import X.C651620PaP;
import X.C651630PaQ;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC297550Beg;
import X.InterfaceC306620BtJ;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311070C1e;
import X.InterfaceC311130C1k;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.ThemedCompetitionRole;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class VideoTalkInteractEmojiPanel extends InteractEmojiPanel {
    public static final C311250C1w Companion = new Object() { // from class: X.0C1w
    };
    public final C0C1Z mFunctionFilterProvider;

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void openContributionList() {
        C308300Bw1 c308300Bw1 = C308300Bw1.LIZ;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c308300Bw1.LIZIZ(context, getUserInfo(), getRoom(), false);
        dismiss();
    }

    public final boolean canOpenPaidLink() {
        if ((C294890BaO.LJIIJJI() || getUserInfo().getPaidCount() > 0) && getUserInfo().getExpectLeaveTime() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    public int getEmojiCategories() {
        Object value;
        InterfaceC1162304Zu interfaceC1162304Zu;
        C311320C2d.q.getClass();
        C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
        if (c311320C2dLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c311320C2dLIZ.l.LIZ(c311320C2dLIZ, C311320C2d.r[10])) != null) {
            value = interfaceC1162304Zu.getValue();
        } else {
            value = null;
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            return 3;
        }
        return 1;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        Observable<AbstractC1443570nYm<ILinkScreenCastInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onAttachedToWindow();
        C0C25.c.getClass();
        C0C25 c0c25LIZ = C0C27.LIZ();
        if (c0c25LIZ != null && (interfaceC1162704ZyZk1 = c0c25LIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162704ZyZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 426), 205))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getMDisposable());
        }
    }

    private final ILinkUserInfoCenter<ILinkPlayerInfoBridge> getCurLinkUserInfoCenter() {
        if (!getRoom().isLiveTypeAudio()) {
            if (isAnchor()) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ != null) {
                    return interfaceC309910BycLIZ.getLinkUserInfoCenter();
                }
                return null;
            }
            InterfaceC297550Beg.U3.getClass();
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ != null) {
                return interfaceC297550BegLIZ.getLinkUserInfoCenter();
            }
            return null;
        }
        if (isAnchor()) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                return interfaceC309820ByTLIZ.getLinkUserInfoCenter();
            }
            return null;
        }
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ != null) {
            return iVoiceChatAdminServiceLIZ.getLinkUserInfoCenter();
        }
        return null;
    }

    private final boolean isTargetEnlarged() {
        String idString;
        String idString2;
        String str = "";
        if (isAnchor()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                IBaseUser targetUser = getTargetUser();
                if (targetUser != null && (idString2 = targetUser.getIdString()) != null) {
                    str = idString2;
                }
                return interfaceC309910BycLIZ.userIsCPosition(str);
            }
            return false;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            IBaseUser targetUser2 = getTargetUser();
            if (targetUser2 != null && (idString = targetUser2.getIdString()) != null) {
                str = idString;
            }
            return interfaceC309940ByfLIZ.userIsCPosition(str);
        }
        return false;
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
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("to_user_id", idString), TuplesKt.to("live_type", "video_live"));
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

    private final List<C0C1L> collectPanelItems() {
        ILinkScreenCastInfo value;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        ArrayList arrayList = new ArrayList();
        addSetPerformerItemIfNeed(arrayList);
        C0C25.c.getClass();
        C0C25 c0c25LIZ = C0C27.LIZ();
        if (c0c25LIZ != null && (interfaceC1162704ZyZk1 = c0c25LIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk1.getValue();
        } else {
            value = null;
        }
        addCastEntranceItem(arrayList, value);
        arrayList.add(new C0C16(this));
        arrayList.add(new C309770ByO(this));
        arrayList.add(new C309780ByP(this));
        arrayList.add(new C0C15(this));
        arrayList.add(new C0C1E(this));
        addGuestCameraOperation(arrayList);
        arrayList.add(new C0C14(this));
        addCPositionItemIfNeeded(arrayList);
        arrayList.add(new C0C1D(this));
        arrayList.add(new C0C1F(this));
        arrayList.add(new C0C1C(this));
        arrayList.add(new C0C1G(this));
        arrayList.add(new C0C19(this));
        addContributionItemIfNeeded(arrayList);
        addLinkmicEntranceCommonItem(arrayList);
        addLinkmicEntranceLynxItem(arrayList);
        return arrayList;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void disconnect() {
        String nickName;
        ACListenerS535S0100000_6 aCListenerS535S0100000_6;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Object[] objArr = new Object[1];
        ILinkPlayerInfoBridge.Companion companion = ILinkPlayerInfoBridge.Companion;
        IBaseUser user = getUserInfo().getUser();
        if (user != null) {
            nickName = user.getNickName();
        } else {
            nickName = null;
        }
        objArr[0] = companion.getUserNameWithCut(nickName);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr);
        if (isAnchor()) {
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 50);
        } else if (C309430Bxq.LJJJJLI()) {
            aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 51);
        } else {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.DISCONNECT;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
            return;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = strLJJIIJ;
        Intrinsics.checkNotNull(strLJJIII2);
        c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0C1s
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        Intrinsics.checkNotNull(strLJJIII);
        c07kc.LIZ(strLJJIII, aCListenerS535S0100000_6);
        c07kc.LIZJ();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    public boolean isTargetUserOnline() {
        Collection onlineUserList;
        String idString;
        String idString2;
        Collection collectionN;
        String idString3;
        String idString4;
        if (isCrossRoom()) {
            ILinkUserInfoCenter<ILinkPlayerInfoBridge> curLinkUserInfoCenter = getCurLinkUserInfoCenter();
            if (curLinkUserInfoCenter != null && (collectionN = curLinkUserInfoCenter.N()) != null) {
                Iterator it = collectionN.iterator();
                while (it.hasNext()) {
                    IBaseUser user = ((ILinkPlayerInfoBridge) it.next()).getUser();
                    if (user != null) {
                        idString3 = user.getIdString();
                    } else {
                        idString3 = null;
                    }
                    IBaseUser targetUser = getTargetUser();
                    if (targetUser != null) {
                        idString4 = targetUser.getIdString();
                    } else {
                        idString4 = null;
                    }
                    if (Intrinsics.areEqual(idString3, idString4)) {
                        return true;
                    }
                }
            }
            return false;
        }
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> curLinkUserInfoCenter2 = getCurLinkUserInfoCenter();
        if (curLinkUserInfoCenter2 == null || (onlineUserList = curLinkUserInfoCenter2.getOnlineUserList()) == null || onlineUserList.isEmpty()) {
            return false;
        }
        Iterator it2 = onlineUserList.iterator();
        while (it2.hasNext()) {
            IBaseUser user2 = ((ILinkPlayerInfoBridge) it2.next()).getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            IBaseUser targetUser2 = getTargetUser();
            if (targetUser2 != null) {
                idString2 = targetUser2.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString, idString2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void silence() {
        String idString;
        String idString2;
        String idString3;
        String idString4;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        if (isCrossRoom()) {
            showProgressDialog(R.string.__res_0x7f11a41e);
        }
        String str = "";
        if (isAnchor()) {
            if (isCrossRoom()) {
                handleMuteOtherRoom(true);
            } else {
                IBaseUser user = getUserInfo().getUser();
                if (user != null && (idString3 = user.getIdString()) != null) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        interfaceC309910BycLIZ.Xe(idString3, false, null);
                    }
                }
            }
            String requestPage = getRequestPage();
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 != null && (idString4 = user2.getIdString()) != null) {
                str = idString4;
            }
            TalkRoomLogUtils.LJJII(null, requestPage, str, null);
        } else if (C309430Bxq.LJJJJLI()) {
            if (isCrossRoom()) {
                handleMuteOtherRoom(true);
            } else {
                IBaseUser user3 = getUserInfo().getUser();
                if (user3 != null && (idString = user3.getIdString()) != null) {
                    InterfaceC297550Beg.U3.getClass();
                    InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                    if (interfaceC297550BegLIZ != null) {
                        interfaceC297550BegLIZ.kd(idString, null);
                    }
                }
            }
            String requestPage2 = getRequestPage();
            IBaseUser user4 = getUserInfo().getUser();
            if (user4 != null && (idString2 = user4.getIdString()) != null) {
                str = idString2;
            }
            TalkRoomLogUtils.LJJII(null, requestPage2, str, null);
        } else {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.SILENCE;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void unSilence() {
        String idString;
        String idString2;
        String idString3;
        String idString4;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        if (isCrossRoom()) {
            showProgressDialog(R.string.__res_0x7f11a421);
        }
        String str = "";
        if (isAnchor()) {
            if (isCrossRoom()) {
                handleMuteOtherRoom(false);
            } else {
                IBaseUser user = getUserInfo().getUser();
                if (user != null && (idString3 = user.getIdString()) != null) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ != null) {
                        interfaceC309910BycLIZ.X(idString3, false, null);
                    }
                }
            }
            String requestPage = getRequestPage();
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 != null && (idString4 = user2.getIdString()) != null) {
                str = idString4;
            }
            TalkRoomLogUtils.LJJIFFI(requestPage, null, str);
        } else if (C309430Bxq.LJJJJLI()) {
            if (isCrossRoom()) {
                handleMuteOtherRoom(false);
            } else {
                IBaseUser user3 = getUserInfo().getUser();
                if (user3 != null && (idString = user3.getIdString()) != null) {
                    InterfaceC297550Beg.U3.getClass();
                    InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                    if (interfaceC297550BegLIZ != null) {
                        interfaceC297550BegLIZ.R2(idString, null);
                    }
                }
            }
            String requestPage2 = getRequestPage();
            IBaseUser user4 = getUserInfo().getUser();
            if (user4 != null && (idString2 = user4.getIdString()) != null) {
                str = idString2;
            }
            TalkRoomLogUtils.LJJIFFI(requestPage2, null, str);
        } else {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.UNSILENCE;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
        }
        dismiss();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0156  */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0C1C] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.0ByP] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0C1E] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0C15] */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.0C1C] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0C0w, com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, com.bytedance.android.live.liveinteract.voicechat.emoji.VideoTalkInteractEmojiPanel] */
    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<X.C0C1L> getPanelItems() {
        /*
            Method dump skipped, instructions count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.emoji.VideoTalkInteractEmojiPanel.getPanelItems():java.util.List");
    }

    private final void addContributionItemIfNeeded(List<C0C1L> list) {
        SelfDisciplineContext.i.getClass();
        C0C1Y c0c1yLJFF = C311330C2e.LJFF();
        if (c0c1yLJFF != null && c0c1yLJFF.canShowContributionPanelItem()) {
            list.add(new C0C1A(this));
        }
    }

    private final void handleMuteOtherRoom(boolean z) {
        Long lValueOf;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            lValueOf = Long.valueOf(value.getRoomId());
        } else {
            lValueOf = null;
        }
        long linkRoomId = getUserInfo().getLinkRoomId();
        if (lValueOf != null) {
            muteOtherRoom(lValueOf.longValue(), linkRoomId, z, getMDisposable(), new ALambdaS943S0100000_6(this, 7));
        }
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

    private final void addGuestCameraOperation(List<C0C1L> list) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (isCrossRoom()) {
            return;
        }
        final boolean zLIZLLL = false;
        if (C0BP5.LIZ(0, C309430Bxq.LJI())) {
            return;
        }
        if (VideoCameraABUtils.isSupportCamera(true, C0C58.LJIIL().LJJIIZ) || ((interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZ == 12)) {
            C0C1Q.LJJJJJ.getClass();
            C0C1Q c0c1qLIZ = C0C34.LIZ();
            String str = "";
            if (c0c1qLIZ != null) {
                String interactId = getUserInfo().getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                if (c0c1qLIZ.LIZJ(interactId) == 3) {
                    return;
                }
            }
            C0C1Q c0c1qLIZ2 = C0C34.LIZ();
            if (c0c1qLIZ2 != null) {
                String interactId2 = getUserInfo().getInteractId();
                if (interactId2 != null) {
                    str = interactId2;
                }
                zLIZLLL = c0c1qLIZ2.LIZLLL(str);
            }
            list.add(new C0C1L(this, zLIZLLL) { // from class: X.0C0s
                public final boolean LJFF;

                @Override // X.C0C1L
                public final int LIZLLL() {
                    if (!LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue()) {
                        return R.drawable.__res_0x7f086ce4;
                    }
                    if (this.LJFF) {
                        return R.drawable.__res_0x7f086ce3;
                    }
                    return R.drawable.__res_0x7f086ce5;
                }

                @Override // X.C0C1L
                public final String LJIIIZ() {
                    if (!LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue() && !this.LJFF) {
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b0b);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        return strLJJIII;
                    }
                    if (this.LJFF) {
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119b1a);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        return strLJJIII2;
                    }
                    String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119bea);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
                    return strLJJIII3;
                }

                @Override // X.C0C1L
                public final void LJIIJ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (!LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue()) {
                        ToastUtil.centerToast(R.string.__res_0x7f119aa3);
                        return;
                    }
                    InterfaceC310990C0w interfaceC310990C0w = this.LIZ;
                    if (interfaceC310990C0w != null) {
                        interfaceC310990C0w.switchCamera(!this.LJFF);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this);
                    Intrinsics.checkNotNullParameter(this, "action");
                    this.LJFF = zLIZLLL;
                }
            });
        }
    }

    private final void addSetPerformerItemIfNeed(List<C0C1L> list) {
        C307130Bu8.e.getClass();
        if (!C307120Bu7.LJII()) {
            return;
        }
        if (getUserInfo().getThemedCompetitionRole() != ThemedCompetitionRole.PERFORMER.getValue() && getUserInfo().getThemedCompetitionRole() != ThemedCompetitionRole.CONTESTANT.getValue()) {
            return;
        }
        if (isAnchor() || C307120Bu7.LJFF()) {
            list.add(new C309740ByL(this, getUserInfo().getThemedCompetitionRole()));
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

    private final void addCPositionItemIfNeeded(List<C0C1L> list) {
        Integer numValueOf;
        int i;
        String ownerUserIdString;
        String idString;
        IRoom value;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        C0CCE value3;
        C0C5M c0c5mLJJIII2;
        if ((!getMIsCrossRoom() || C311630C3i.LIZ(getRoom())) && C311770C3w.LIZIZ(getUserInfo())) {
            ILinkPlayerInfoBridge userInfo = getUserInfo();
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value3.LJJIII()) != null) {
                numValueOf = Integer.valueOf(c0c5mLJJIII2.LIZ);
            } else {
                numValueOf = null;
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ2 != null && (value2 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null) {
                i = c0c5mLJJIII.LIZJ;
            } else {
                i = 0;
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (C309430Bxq.LJJIIJZLJL(isAnchor(), ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminSetCPosition())) {
                if (numValueOf != null && numValueOf.intValue() == 8 && !C300510BjS.d.LIZJ()) {
                    IBaseUser user = userInfo.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                        return;
                    }
                }
                if (C0BVB.LIZ()) {
                    return;
                }
                C651630PaQ.f.getClass();
                if (C651620PaP.LJ()) {
                    return;
                }
                TeamFightContext.j.getClass();
                if (C306630BtK.LJIIIIZZ() && !C308510BwM.LJI(null)) {
                    return;
                }
                if ((C309430Bxq.LJJIJIIJIL() && !C311630C3i.LIZ(getRoom())) || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isPCLandscape(0, i)) {
                    return;
                }
                list.add(new C310240Bz9(this, !userInfo.isEnlarged()));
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

    @Override // com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel, X.InterfaceC310990C0w
    public void switchCamera(boolean z) {
        String idString;
        String idString2;
        String str;
        String idString3;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        C0C1Q.LJJJJJ.getClass();
        C0C1Q c0c1qLIZ = C0C34.LIZ();
        if (c0c1qLIZ != null) {
            IBaseUser user = getUserInfo().getUser();
            String str2 = "";
            if (user == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            String interactId = getUserInfo().getInteractId();
            if (interactId == null) {
                interactId = "";
            }
            c0c1qLIZ.LIZIZ(idString, !c0c1qLIZ.LIZLLL(interactId));
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJIIIIZZ(0L, getDataCenter()).LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(c0c5mLJJIII2.LIZ), null, map);
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJIIIIZZ(0L, getDataCenter()).LLIIZ();
            if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
                map.put("play_type", "video_friend");
            }
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            map.put("to_user_id", idString2);
            String interactId2 = getUserInfo().getInteractId();
            if (interactId2 == null) {
                interactId2 = "";
            }
            if (c0c1qLIZ.LIZLLL(interactId2)) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("button_type", str);
            IBaseUser user3 = getUserInfo().getUser();
            if (user3 != null && (idString3 = user3.getIdString()) != null) {
                str2 = idString3;
            }
            TalkRoomLogUtils.LLIIIJ(str2, map);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_user_camera_open_click", map, IRoom.class);
            dismiss();
        }
    }

    private final void addCastEntranceItem(List<C0C1L> list, ILinkScreenCastInfo iLinkScreenCastInfo) {
        String idString;
        if (!C0BST.LIZ && !isAnchor()) {
            IBaseUser targetUser = getTargetUser();
            if (targetUser != null) {
                idString = targetUser.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, getRoom().getOwnerUserIdString()) && iLinkScreenCastInfo != null) {
                int itemType = iLinkScreenCastInfo.getItemType();
                LinkScreenCastType linkScreenCastType = LinkScreenCastType.CAST_TYPE_GAME;
                if (itemType != linkScreenCastType.getTypeValue()) {
                    linkScreenCastType = LinkScreenCastType.CAST_TYPE_MINI_APP;
                    if (itemType != linkScreenCastType.getTypeValue()) {
                        linkScreenCastType = LinkScreenCastType.CAST_TYPE_UNKNOWN;
                    }
                }
                String appId = iLinkScreenCastInfo.getAppId();
                if (appId == null) {
                    appId = "";
                }
                C0C23 c0c23LIZ = C0CHC.LIZ(linkScreenCastType, appId);
                if (c0c23LIZ != null && list != null) {
                    if (list.size() > 0) {
                        if (list != null) {
                            list.add(0, new C310850C0i(linkScreenCastType, c0c23LIZ, this));
                        }
                    } else {
                        if (list == null) {
                            return;
                        }
                        list.add(new C310850C0i(linkScreenCastType, c0c23LIZ, this));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0C1Z] */
    public VideoTalkInteractEmojiPanel(Context context, DataCenter dataCenter, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        super(context, dataCenter, iLinkPlayerInfoBridge);
        this.mFunctionFilterProvider = new InterfaceC311070C1e() { // from class: X.0C1Z
            @Override // X.InterfaceC311070C1e
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC311070C1e
            public final boolean LIZIZ() {
                return true;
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
    public void openProgramPanel(LinkScreenCastType castType, String appId, String appName) {
        Intrinsics.checkNotNullParameter(castType, "castType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        super.openProgramPanel(castType, appId, appName);
        C0C2Q.LJ(castType.getTypeValue(), appId, appName, false);
        if (castType.getTypeValue() == LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue()) {
            C0C2Q.LIZLLL(appId, false);
        }
        dismiss();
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
