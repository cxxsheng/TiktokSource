package com.bytedance.android.live.liveinteract.revenue.linkroomfight.ui;

import X.AbstractC664820Pvh;
import X.AbstractC665900PxR;
import X.C0C3E;
import X.C0C58;
import X.C0C5M;
import X.C0C7H;
import X.C0C8B;
import X.C0C8C;
import X.C0CCE;
import X.C0CCV;
import X.C0CFM;
import X.C0CHK;
import X.C0CHZ;
import X.C0CI3;
import X.C0CI5;
import X.C0CI6;
import X.C0Q70;
import X.C0Q7C;
import X.C292570BSa;
import X.C302690Bmy;
import X.C308540BwP;
import X.C308710Bwg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310890C0m;
import X.C311630C3i;
import X.C311770C3w;
import X.C312290C5w;
import X.C312800C7v;
import X.C313420CAf;
import X.C313810CBs;
import X.C313820CBt;
import X.C641740OzZ;
import X.C663070Pss;
import X.C664450Pv6;
import X.C664550PvG;
import X.C666250Py0;
import X.C666830Pyw;
import X.C668340Q3h;
import X.C668640Q4l;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC292650BSi;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC312270C5u;
import X.InterfaceC639450Ovs;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.Path;
import android.opengl.GLSurfaceView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.LinkRoomFightWindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.PublicStreamClientMixStrategy;
import com.bytedance.android.live.liveinteract.plantform.utils.PublicStreamPlayState;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.dialog.CrossRoomLinkmicOperationDialog;
import com.bytedance.android.live.liveinteract.videotalk.ui.SmoothLeaveRoomManager;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.LIVE_ROOM_BATTLE_VOICE_WAVE_MIX_FIX;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class MultiLinkLinkRoomFightWindowManager extends CommonMultiLinkWindowManager {
    public final C0CHK S;
    public final boolean T;

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJLL() {
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void E() {
        ALogger.i("link_room_fight", "sendPlayViewActionAfterUpdateFullMode");
        LJLIIL();
        LJIJJLI();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final C0Q70 LJIJI() {
        if (this.T) {
            return null;
        }
        return super.LJIJI();
    }

    public final void LJLIIL() {
        InterfaceC1162704Zy interfaceC1162704Zy;
        Disposable disposableLIZIZ;
        LinkRoomFightContext.i.getClass();
        LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
        if (linkRoomFightContextLIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) linkRoomFightContextLIZ.f.LIZ(linkRoomFightContextLIZ, LinkRoomFightContext.j[3])) != null && (disposableLIZIZ = DataContextExtensionKt.LIZIZ(interfaceC1162704Zy, new MultiLinkLinkRoomFightWindowManager$initViewManager$1(this))) != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.n);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void P() {
        ILinkMicTeamFightInfo value;
        InterfaceC1162204Zt<ILinkMicTeamFightInfo> interfaceC1162204ZtZk1;
        super.P();
        if (!this.w) {
            LinkRoomFightContext.i.getClass();
            LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
            if (linkRoomFightContextLIZ != null && (interfaceC1162204ZtZk1 = linkRoomFightContextLIZ.Zk1()) != null) {
                value = interfaceC1162204ZtZk1.getValue();
            } else {
                value = null;
            }
            C308540BwP.LJFF(value);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void q() {
        ILinkMicTeamFightInfo value;
        InterfaceC1162204Zt<ILinkMicTeamFightInfo> interfaceC1162204ZtZk1;
        LJJLJLI();
        if (!this.w) {
            LinkRoomFightContext.i.getClass();
            LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
            if (linkRoomFightContextLIZ != null && (interfaceC1162204ZtZk1 = linkRoomFightContextLIZ.Zk1()) != null) {
                value = interfaceC1162204ZtZk1.getValue();
            } else {
                value = null;
            }
            C308540BwP.LJ(value, null);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final WindowListHelper LJJLIIIJILLIZJL() {
        int size;
        IRoom value;
        List<C666830Pyw> listLJIIIIZZ = this.c.LJIIIIZZ();
        int size2 = 0;
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        List<C668640Q4l> listLJIIJJI = this.c.LJIIJJI();
        if (listLJIIJJI != null) {
            size2 = listLJIIJJI.size();
        }
        C666250Py0 c666250Py0 = new C666250Py0(size + size2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        return new LinkRoomFightWindowListHelper(value, this.w, this.c, c666250Py0, this.e, this.S);
    }

    public final void LJL() {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        BaseLiveBackground baseLiveBackgroundM;
        C664550PvG c664550PvG;
        Path path;
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            Path path2 = new Path();
            int i = 0;
            for (Object obj : value) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj;
                if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null) {
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge = c664550PvG.LJIIJ.LIZ;
                    if (iLinkPlayerInfoBridge.getUser() != null && C309430Bxq.LJIJ(Integer.valueOf(iLinkPlayerInfoBridge.getLinkType()))) {
                        C0Q7C c0q7c = this.l;
                        if (c0q7c != null) {
                            path = c0q7c.LIZ(0.0f, 0.0f, i);
                        } else {
                            path = new Path();
                        }
                        path2.addPath(path);
                    }
                }
                i = i2;
            }
            C0C3E c0c3eLIZ = C292570BSa.LIZ();
            if (c0c3eLIZ != null && (baseLiveBackgroundM = c0c3eLIZ.m()) != null) {
                baseLiveBackgroundM.LJII(path2);
            }
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void end() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII;
        int i = 0;
        if (this.T) {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ();
            if (interfaceC1702406epLJJ != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value2.LJJIII()) != null) {
                i = c312290C5wLJJIII.LIZIZ;
            }
        } else {
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                i = c0c5mLJJIII.LIZJ;
            }
        }
        if (!C311630C3i.LJ(i)) {
            this.S.LIZIZ.N().clear();
        }
        super.end();
        RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, X.InterfaceC1891990zE2
    public final boolean Qb(int i) {
        return D6(i);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, X.InterfaceC1891990zE2
    public final boolean D6(int i) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        AbstractC664820Pvh abstractC664820Pvh;
        WindowListHelper windowListHelper = this.q;
        if (windowListHelper != null && (behaviorSubject = windowListHelper.LJ) != null && (value = behaviorSubject.getValue()) != null && (abstractC664820Pvh = (AbstractC664820Pvh) CollectionsKt___CollectionsKt.getOrNull(value, i)) != null && abstractC664820Pvh.LJIIIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI(X.C663620Ptl r6) {
        /*
            r5 = this;
            java.lang.String r0 = "itemData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r5.w
            if (r0 == 0) goto L4c
            int r3 = r6.LJIIJ
            java.lang.Integer r0 = X.C309430Bxq.LJI()
            r2 = 0
            if (r0 == 0) goto L60
            int r1 = r0.intValue()
            r0 = 51
            if (r1 != r0) goto L60
            int r4 = r3 % 2
            int r0 = r3 / 4
            int r0 = r0 * 2
            int r4 = r4 + r0
        L21:
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L5e
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L5e
            boolean r1 = r0.isLiveTypeAudio()
            r0 = 1
            if (r1 != r0) goto L5e
        L3a:
            java.lang.String r3 = "seat"
            if (r0 == 0) goto L4d
            X.0CBs r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService r0 = X.C313810CBs.LIZ()
            if (r0 == 0) goto L4c
            r0.showInviteAndPermitDialog(r2, r3, r4)
        L4c:
            return
        L4d:
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r2 = X.C313420CAf.LIZ()
            if (r2 == 0) goto L4c
            r1 = 0
            r0 = 0
            r2.LJJJLZIJ(r0, r3, r4, r1)
            return
        L5e:
            r0 = 0
            goto L3a
        L60:
            int r4 = r3 % 6
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.linkroomfight.ui.MultiLinkLinkRoomFightWindowManager.LJJLI(X.0Ptl):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJIIZI(C663070Pss itemData) {
        int iIntValue;
        int iIntValue2;
        int i;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Integer numValueOf = Integer.valueOf(itemData.LIZIZ());
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (C311770C3w.LIZ(iIntValue, numValueOf)) {
            int iLIZIZ = itemData.LIZIZ();
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null) {
                iIntValue2 = numLJI2.intValue();
            } else {
                iIntValue2 = 0;
            }
            if (iIntValue2 == 51) {
                i = (iLIZIZ % 2) + ((iLIZIZ / 4) * 2);
            } else {
                i = iLIZIZ % 6;
            }
            if (this.w) {
                if (this.T) {
                    IVoiceChatAdminService.Companion.getClass();
                    IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
                    if (iVoiceChatAdminServiceLIZ != null) {
                        iVoiceChatAdminServiceLIZ.showInviteAndPermitDialog(false, "seat", i);
                        return;
                    }
                    return;
                }
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ == null) {
                    return;
                }
                interfaceC309910BycLIZ.LJJJLZIJ(0, "seat", i, null);
                return;
            }
            Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
            if (num == null) {
                return;
            }
            if (num.intValue() == 0) {
                if (this.T) {
                    IVoiceChatGuestService.Companion.getClass();
                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                    if (iVoiceChatGuestServiceLIZ == null) {
                        return;
                    }
                    iVoiceChatGuestServiceLIZ.checkAndApply(i, String.valueOf(101), LinkApplyType.NORMAL.getValue(), "voice_empty_stub_click");
                    return;
                }
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ == null) {
                    return;
                }
                interfaceC309940ByfLIZ.yg(i, 101, "video_empty_stub_click", null, null);
                return;
            }
            if (num.intValue() == 1) {
                Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                if (currentRoom == null || !C302690Bmy.LIZ(currentRoom)) {
                    return;
                }
                if (this.T) {
                    InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
                    if (interfaceC292650BSiLIZ == null) {
                        return;
                    }
                    interfaceC292650BSiLIZ.ns(this.a, currentRoom, null, "seat", i);
                    return;
                }
                InterfaceC309940Byf.o2.getClass();
                InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
                if (interfaceC309940ByfLIZ2 == null) {
                    return;
                }
                interfaceC309940ByfLIZ2.Hd(null);
                return;
            }
            if (num.intValue() != 2) {
                return;
            }
            LJJLIIIJL(i);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    public final void LJJLIIJ(C664550PvG itemData) {
        int iIntValue;
        String idString;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Integer numValueOf = Integer.valueOf(itemData.LIZ);
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (C311770C3w.LIZ(iIntValue, numValueOf)) {
            super.LJJLIIJ(itemData);
            return;
        }
        boolean zLJIIL = C0C7H.LJIIJ().LJIIL();
        if ((this.w || ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) && zLJIIL) {
            C308540BwP.LIZLLL(itemData.LJIIJ.LIZ, "head");
            C310890C0m c310890C0m = new C310890C0m(this.a, this.f, itemData.LJIIJ.LIZ);
            c310890C0m.LJ = "seat";
            c310890C0m.LIZLLL = true;
            c310890C0m.LIZ().showDialog();
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin() && !C0C7H.LJIIJ().LJIIL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CrossRoomLinkmicOperationDialog(this.a, itemData.LJIIJ.LIZ, true));
            return;
        }
        if (zLJIIL) {
            C310890C0m c310890C0m2 = new C310890C0m(this.a, this.f, itemData.LJIIJ.LIZ);
            c310890C0m2.LJ = "seat";
            c310890C0m2.LIZLLL = true;
            c310890C0m2.LIZ().showDialog();
            return;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        UserProfileEvent userProfileEvent = new UserProfileEvent(itemData.LJIIJ.LIZ.getUser());
        userProfileEvent.setClickUserPosition("linked_audience_multiaudience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience_mutiaudience");
        rxBusLIZJ.LIZ(userProfileEvent);
        C308540BwP.LIZLLL(itemData.LJIIJ.LIZ, "head");
        ILinkPlayerInfoBridge userInfo = itemData.LJIIJ.LIZ;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IBaseUser user = userInfo.getUser();
        if (user != null && (idString = user.getIdString()) != null) {
            linkedHashMap.put("guest_id", idString);
        }
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LJJZZI(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_grouppk_others_live_icon_show", linkedHashMap, IRoom.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.InterfaceC666120Pxn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIL(X.C664550PvG r10) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.linkroomfight.ui.MultiLinkLinkRoomFightWindowManager.LJJLIL(X.0PvG):void");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJJJJZ(int i, int i2) {
        super.LJJJJZ(i, i2);
        LJL();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final void LJIJJ(boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initPlayModeViewManager isFromFastMode: ");
        sb.append(z);
        sb.append(" context:");
        LinkRoomFightContext.i.getClass();
        sb.append(C308710Bwg.LIZ());
        ALogger.i("link_room_fight", StringBuilderCache.release(sb));
        Disposable disposableLIZIZ = SmoothLeaveRoomManager.LIZIZ(this.b, this.f);
        if (disposableLIZIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZIZ, this.n);
        }
        if (C668340Q3h.LJIIL()) {
            super.LJIJJ(z, false);
        }
        if (!z || C308710Bwg.LIZ() != null) {
            LJLIIL();
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, X.C0QHG
    public final EmojiSoundManager V0(String fromUid, String toUid) {
        boolean z;
        String idString;
        IRoomLinkerContentBridge value;
        Intrinsics.checkNotNullParameter(fromUid, "fromUid");
        Intrinsics.checkNotNullParameter(toUid, "toUid");
        Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry = C0C58.LJIIL().LJIILL;
        boolean z2 = true;
        if (entry != null && (value = entry.getValue()) != null && value.getRoomLinkSilenceStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        Iterator<T> it = this.S.LJJLJLI().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            C0CI6 c0ci6 = (C0CI6) next;
            IBaseUser user = c0ci6.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, fromUid) && !C311770C3w.LIZIZ(c0ci6.LIZ)) {
                if (next == null) {
                    break;
                }
            }
        }
        z2 = false;
        if (z && z2) {
            return null;
        }
        return super.V0(fromUid, toUid);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void v(Pair livePlayerVideoSize, Pair livePlayerLayoutSize, boolean z) {
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        Intrinsics.checkNotNullParameter(livePlayerLayoutSize, "livePlayerLayoutSize");
        super.v(livePlayerVideoSize, livePlayerLayoutSize, z);
        C664450Pv6 c664450Pv6 = this.f5925O;
        C0CHK linkRoomFightDataMergeCenter = this.S;
        c664450Pv6.getClass();
        Intrinsics.checkNotNullParameter(linkRoomFightDataMergeCenter, "linkRoomFightDataMergeCenter");
        c664450Pv6.LJ = linkRoomFightDataMergeCenter;
        RxUtilKt.LIZIZ(RxUtilKt.LJ(this.e.LJI).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 341), 164)), this.n);
        AbstractC665900PxR abstractC665900PxR = this.f5922m;
        if (abstractC665900PxR != null) {
            TimonTransmit.android_view_View_post(abstractC665900PxR, new Runnable() { // from class: X.0CEJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C0CFL.LIZJ()) {
                        C0CFN c0cfn = C0CFL.LIZLLL;
                        LiveNtpUtil.currentTimeMillis();
                        c0cfn.getClass();
                        C0CFL.LIZJ.onNext(Unit.INSTANCE);
                    }
                }
            });
        }
        RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager
    public final int LJJIJIIJIL(List<C641740OzZ> list, Map<String, Integer> posMap, Map<String, ? extends Object> map) {
        C0CI6 c0ci6;
        String str;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(posMap, "posMap");
        boolean z = false;
        if (this.g.ma() == PublicStreamPlayState.Playing.ordinal() && LIVE_ROOM_BATTLE_VOICE_WAVE_MIX_FIX.INSTANCE.getValue().booleanValue()) {
            List<C0CI6> value = this.S.LJI.getValue();
            LinkedHashMap linkedHashMap = null;
            if (value != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10)), 16));
                for (Object obj : value) {
                    C0CI3 c0ci3 = ((C0CI6) obj).LIZIZ;
                    if (c0ci3 != null) {
                        str = c0ci3.LIZ;
                    } else {
                        str = null;
                    }
                    linkedHashMap2.put(str, obj);
                }
                linkedHashMap = linkedHashMap2;
            }
            for (C641740OzZ c641740OzZ : list) {
                if (linkedHashMap != null && (c0ci6 = (C0CI6) linkedHashMap.get(c641740OzZ.LIZIZ)) != null && C0CI5.LIZ(c0ci6)) {
                    c641740OzZ.LJIIIIZZ = true;
                }
            }
        }
        if (this.g.c6() == PublicStreamClientMixStrategy.Using.ordinal()) {
            z = true;
        }
        return super.LJJIJIIJIL(list, posMap, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mcu_client_mix", Boolean.valueOf(z))));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkLinkRoomFightWindowManager(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, C0CHK linkRoomFightDataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, boolean z, C0C8C c0c8c) {
        super(context, containerView, layoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interactEmojiLayout, renderContainer, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(linkRoomFightDataMergeCenter, "linkRoomFightDataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
        this.S = linkRoomFightDataMergeCenter;
        this.T = z;
    }
}
