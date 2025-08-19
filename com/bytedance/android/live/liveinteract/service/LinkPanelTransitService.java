package com.bytedance.android.live.liveinteract.service;

import X.C06XU;
import X.C0B3X;
import X.C0BSA;
import X.C0BVB;
import X.C0BYQ;
import X.C0BZN;
import X.C0C3E;
import X.C0C5M;
import X.C0C5O;
import X.C0C8B;
import X.C0CB7;
import X.C0CCE;
import X.C0CID;
import X.C1621630sBy;
import X.C270180Abd;
import X.C289910BHu;
import X.C292570BSa;
import X.C293000BTr;
import X.C294390BZa;
import X.C295180Bar;
import X.C297320BeJ;
import X.C297330BeK;
import X.C297430BeU;
import X.C297470BeY;
import X.C297630Beo;
import X.C302670Bmw;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307660Buz;
import X.C308500BwL;
import X.C308710Bwg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C312800C7v;
import X.C313420CAf;
import X.C313810CBs;
import X.C313820CBt;
import X.C442650HHg;
import X.C968270bCA;
import X.InterfaceC1702406ep;
import X.InterfaceC292650BSi;
import X.InterfaceC297550Beg;
import X.InterfaceC308310Bw2;
import X.InterfaceC308780Bwn;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC311130C1k;
import android.app.Application;
import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.videotalk.utils.TalkRoomIntegrationPlayMethodUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.BusinessTaskChain;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPanelTransitService implements C0B3X {
    public final void LJIIIZ() {
        if (OrientationUtils.LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b7a);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.tryAutoFastMatch();
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            interfaceC309940ByfLIZ.tryAutoFastMatch();
        }
        ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).tryAutoFastMatch();
    }

    public final boolean LIZJ() {
        List<Integer> list;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C307130Bu8.e.getClass();
        if (C307120Bu7.LJII()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0a8);
            return false;
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null && interfaceC309910BycLIZ.isLinkCasting()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0a7);
            return false;
        }
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            list = c0c5mLJJIII.LIZIZ;
        } else {
            list = null;
        }
        if (LinkMicPlayMode.haveCPositionPlayModeVideo(list)) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0a6);
            return false;
        }
        BusinessTaskChain.TaskChain taskChainPostTask = BusinessTaskChain.Companion.postTask("on_dynamic_mode_change_click", AFLambdaS358S0000000_6.get$arr$(114));
        if (taskChainPostTask != null && taskChainPostTask.process()) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ == null) {
            return;
        }
        if (c0c3eLIZ.LJLJJLL(32)) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                interfaceC309940ByfLIZ.cancelApply(null, true, null);
                return;
            }
            return;
        }
        if (C270180Abd.LIZ(c0c3eLIZ.LIZJ(), 2)) {
            C0BZN.R3.getClass();
            C0BZN c0bznLIZ = C294390BZa.LIZ();
            if (c0bznLIZ == null) {
                return;
            }
            c0bznLIZ.T4(null, true, true);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.cancelApply(null, true, null);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService == null) {
            return;
        }
        iKtvService.cancelApply(null, true, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r0
      0x002c: PHI (r0v7 com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService) = 
      (r0v6 com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService)
      (r0v12 com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService)
     binds: [B:6:0x001f, B:8:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C313120C9b r3) {
        /*
            r2 = this;
            java.lang.String r0 = "inviteAudienceParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0CAf r0 = X.InterfaceC309910Byc.n2
            r0.getClass()
            X.0Byc r0 = X.C313420CAf.LIZ()
            r1 = 1
            if (r0 == 0) goto L41
            r3.LJFF = r1
            r0.invite(r3)
        L16:
            X.0CBu r0 = X.InterfaceC309820ByT.LJJJJL
            r0.getClass()
            X.0ByT r0 = X.C313830CBu.LIZ()
            if (r0 != 0) goto L2c
            X.0CBs r0 = com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService.Companion
            r0.getClass()
            com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService r0 = X.C313810CBs.LIZ()
            if (r0 == 0) goto L31
        L2c:
            r3.LJFF = r1
            r0.invite(r3)
        L31:
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            if (r0 == 0) goto L40
            r3.LJFF = r1
            r0.invite(r3)
        L40:
            return
        L41:
            X.0Beo r0 = X.InterfaceC297550Beg.U3
            r0.getClass()
            X.0Beg r0 = X.C297630Beo.LIZ()
            if (r0 == 0) goto L16
            r3.LJFF = r1
            r0.invite(r3)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.service.LinkPanelTransitService.LJFF(X.0C9b):void");
    }

    public final boolean LJ(MotionEvent motionEvent) {
        List<Integer> list;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            BusinessTaskChain.TaskChain taskChainPostTask = BusinessTaskChain.Companion.postTask("on_dynamic_mode_change_click", AFLambdaS358S0000000_6.get$arr$(115));
            if (taskChainPostTask != null && taskChainPostTask.process()) {
                return true;
            }
            C307130Bu8.e.getClass();
            if (C307120Bu7.LJII()) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0a8);
                return true;
            }
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && interfaceC309910BycLIZ.isLinkCasting()) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0a7);
                return true;
            }
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                list = c0c5mLJJIII.LIZIZ;
            } else {
                list = null;
            }
            if (LinkMicPlayMode.haveCPositionPlayModeVideo(list)) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0a5);
                return true;
            }
            C306480Bt5.h.getClass();
            C0C5O c0c5oLJ = C306470Bt4.LJ();
            if (c0c5oLJ != null && !c0c5oLJ.LJIILJJIL(7)) {
                return true;
            }
            if (C0BVB.LIZ()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118e52));
                return true;
            }
            if (LinkPanelUtilKt.LJJIII()) {
                ToastUtil.centerToast(R.string.__res_0x7f11b0ee);
                return true;
            }
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZLLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f119faa);
                return true;
            }
        }
        return false;
    }

    public final void LJI(int i, boolean z) {
        LinkmicPositionItem.LinkmicPositionStatus linkmicPositionStatus;
        String str;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
        List<LinkmicPositionItem> listQ;
        Object next;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        LinkmicPositionItem.LinkmicPositionStatus linkmicPositionStatus2;
        if (C307660Buz.LIZLLL()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                if (z) {
                    linkmicPositionStatus2 = LinkmicPositionItem.LinkmicPositionStatus.LOCKED;
                } else {
                    linkmicPositionStatus2 = LinkmicPositionItem.LinkmicPositionStatus.NORMAL;
                }
                interfaceC309910BycLIZ.LLLLZLL(i, linkmicPositionStatus2.ordinal());
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                if (z) {
                    linkmicPositionStatus = LinkmicPositionItem.LinkmicPositionStatus.LOCKED;
                } else {
                    linkmicPositionStatus = LinkmicPositionItem.LinkmicPositionStatus.NORMAL;
                }
                interfaceC309940ByfLIZ.LLLLZLL(i, linkmicPositionStatus.ordinal());
            }
        }
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            C295180Bar.LJJIII(Integer.valueOf(c0c5mLJJIII.LIZ), null, map);
        }
        C295180Bar.LJJIJIL(map);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("button_type", str);
        map.put("seat_num", String.valueOf(i + 1));
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ2 != null && (linkUserInfoCenter = interfaceC309910BycLIZ2.getLinkUserInfoCenter()) != null && (listQ = linkUserInfoCenter.Q()) != null) {
            Iterator<T> it = listQ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    LinkmicPositionItem linkmicPositionItem = (LinkmicPositionItem) next;
                    if (linkmicPositionItem.getPosition() == linkmicPositionItem.getPosition()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkmicPositionItem linkmicPositionItem2 = (LinkmicPositionItem) next;
            if (linkmicPositionItem2 != null) {
                String activeName = linkmicPositionItem2.getActiveName();
                if (activeName == null) {
                    activeName = "";
                }
                map.put("seat_name", activeName);
            }
        }
        map.put("setting_page", "party_setting");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_lock_click", map, IRoom.class);
    }

    public final void LJII(IBaseUser targetUser, C0BYQ c0byq) {
        Intrinsics.checkNotNullParameter(targetUser, "targetUser");
        if (LinkPanelUtilKt.LJIIJJI()) {
            IVoiceChatAdminService.Companion.getClass();
            IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
            if (iVoiceChatAdminServiceLIZ != null) {
                iVoiceChatAdminServiceLIZ.accept(targetUser.getIdString(), targetUser.getSecUid());
            }
            IVoiceChatAdminService iVoiceChatAdminServiceLIZ2 = C313810CBs.LIZ();
            if (iVoiceChatAdminServiceLIZ2 != null) {
                iVoiceChatAdminServiceLIZ2.setPermitCallback(c0byq);
            }
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).accept(targetUser.getIdString(), targetUser.getSecUid());
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).setPermitCallback(c0byq);
            return;
        }
        if (C307660Buz.LIZLLL()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.LJJIJLIJ(targetUser);
            }
            InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ2 == null) {
                return;
            }
            interfaceC309910BycLIZ2.setPermitCallback(c0byq);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            InterfaceC297550Beg.U3.getClass();
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ != null) {
                interfaceC297550BegLIZ.LJJIJLIJ(targetUser);
            }
            InterfaceC297550Beg interfaceC297550BegLIZ2 = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ2 == null) {
                return;
            }
            interfaceC297550BegLIZ2.setPermitCallback(c0byq);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            ToastUtil.centerToast(R.string.__res_0x7f118dff);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
        }
        C0CB7.LJLLLL(TalkRoomOperate.PERMIT);
    }

    public final void LIZ(int i, String requestPage, String fromSource) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(fromSource, "fromSource");
        C0C3E c0c3eLIZ = C292570BSa.LIZ();
        if (c0c3eLIZ == null) {
            return;
        }
        if (C270180Abd.LIZ(c0c3eLIZ.LIZJ(), 32)) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                interfaceC309940ByfLIZ.yg(i, 112, fromSource, null, null);
                return;
            }
            return;
        }
        if (C270180Abd.LIZ(c0c3eLIZ.LIZJ(), 2)) {
            C0BZN.R3.getClass();
            C0BZN c0bznLIZ = C294390BZa.LIZ();
            if (c0bznLIZ == null) {
                return;
            }
            c0bznLIZ.LLLLZI(2, 101, fromSource, null);
            return;
        }
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.checkAndApply(i, "112", LinkApplyType.NORMAL.getValue(), fromSource);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService == null) {
            return;
        }
        iKtvService.checkAndApply(-1, "112", LinkApplyType.NORMAL.getValue(), fromSource);
    }

    public final void LJIIIIZZ(int i, long j, String secFromUserId, String fromUserIdString) {
        Intrinsics.checkNotNullParameter(secFromUserId, "secFromUserId");
        Intrinsics.checkNotNullParameter(fromUserIdString, "fromUserIdString");
        IVoiceChatGuestService.Companion.getClass();
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
        if (iVoiceChatGuestServiceLIZ != null) {
            iVoiceChatGuestServiceLIZ.checkAndReply(j, secFromUserId, fromUserIdString, i);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        if (iKtvService != null) {
            iKtvService.checkAndReply(j, secFromUserId, fromUserIdString, i);
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            interfaceC309940ByfLIZ.LLLLLLJ(j, secFromUserId, fromUserIdString, i, 2);
        }
    }

    public final void LIZIZ(Context context, DataCenter dataCenter, String source, ILinkmicInteractItem iLinkmicInteractItem) {
        int type;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        int gameDataType;
        String appId;
        IOpenPlatformInteractInfo interactInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(source, "source");
        if (iLinkmicInteractItem != null) {
            type = iLinkmicInteractItem.getType();
        } else {
            type = 0;
        }
        TalkRoomLogUtils.LJJLIIIJJIZ(type, "Link_panel", source);
        if (type != 2) {
            if (type != 3) {
                if (type != 5) {
                    if (type != 7) {
                        if (type != 15) {
                            String currentUserIdStr = null;
                            switch (type) {
                                case 10:
                                    if (C302670Bmw.LJ()) {
                                        return;
                                    }
                                    C302670Bmw.LIZLLL(context, source);
                                    break;
                                case 11:
                                    C307130Bu8.e.getClass();
                                    InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
                                    if (interfaceC311130C1kLIZLLL != null) {
                                        interfaceC311130C1kLIZLLL.k9(source);
                                        break;
                                    }
                                    break;
                                case 12:
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    linkedHashMap.put("request_page", "link_panel");
                                    linkedHashMap.put("function_type", TalkRoomLogUtils.LJFF());
                                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                                        currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                                    }
                                    linkedHashMap.put("user_id", String.valueOf(currentUserIdStr));
                                    linkedHashMap.put("user_type", "anchor");
                                    MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_icon_click", linkedHashMap, IRoom.class);
                                    Application applicationLIZ = C442650HHg.LIZ();
                                    Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                                    C297330BeK.LIZIZ(applicationLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "link_panel")));
                                    break;
                                case 13:
                                    Application applicationLIZ2 = C442650HHg.LIZ();
                                    Intrinsics.checkNotNullExpressionValue(applicationLIZ2, "getApplication(...)");
                                    C06XU.LIZ(applicationLIZ2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "link_playmode_panel")), true);
                                    break;
                                default:
                                    switch (type) {
                                        case 100:
                                            TalkRoomIntegrationPlayMethodUtils.LIZ(context, "room");
                                            break;
                                        case 101:
                                            TalkRoomIntegrationPlayMethodUtils.LIZ(context, "ktv");
                                            break;
                                        case 102:
                                            TalkRoomIntegrationPlayMethodUtils.LIZ(context, "chorus");
                                            break;
                                        case 103:
                                            TalkRoomIntegrationPlayMethodUtils.LIZ(context, "radio");
                                            break;
                                        default:
                                            if (iLinkmicInteractItem != null) {
                                                gameDataType = iLinkmicInteractItem.getGameDataType();
                                            } else {
                                                gameDataType = 0;
                                            }
                                            if (C309430Bxq.LJJIIJ(Integer.valueOf(gameDataType))) {
                                                RxBus rxBusLIZJ = RxBus.LIZJ();
                                                if (iLinkmicInteractItem != null && (interactInfo = iLinkmicInteractItem.getInteractInfo()) != null) {
                                                    appId = interactInfo.getAppId();
                                                } else {
                                                    appId = null;
                                                }
                                                rxBusLIZJ.LIZ(new C968270bCA(null, appId, null, 5));
                                                break;
                                            } else {
                                                return;
                                            }
                                            break;
                                    }
                            }
                        } else {
                            C293000BTr.LIZ(C442650HHg.LIZ(), source);
                        }
                    } else {
                        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService();
                        if (interfaceC308310Bw2LinkRoomFightService != null) {
                            interfaceC308310Bw2LinkRoomFightService.LJLLL(C297470BeY.LIZIZ, new C297430BeU(source));
                        }
                    }
                } else {
                    if (C297320BeJ.LIZ()) {
                        return;
                    }
                    InteractiveSongContext.x.getClass();
                    if (C0CID.LJFF()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a332);
                        return;
                    }
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().LIZ(context, source);
                }
            } else {
                dataCenter.lambda$put$1("cmd_video_talk_guest_battle_open_panel", "Link_panel");
            }
        } else {
            C308500BwL.LJI("link_panel", source);
            InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
            if (interfaceC308780BwnTeamFightService != null) {
                interfaceC308780BwnTeamFightService.LLJLLIL("link_panel");
            }
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.close();
        }
        if (iLinkmicInteractItem != null) {
            int iIntValue = Integer.valueOf(iLinkmicInteractItem.getType()).intValue();
            Set<Integer> set = C0BSA.LIZ;
            set.add(Integer.valueOf(iIntValue));
            PluginProperty<Set<Integer>> pluginProperty = LiveInfraPluginProperties.LIVE_INTERACT_PLAYMODE_RED_DOT_SETTING;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, set);
        }
    }

    public final void LJIIJ(Context context, DataCenter dataCenter, String source, ILinkmicInteractItem iLinkmicInteractItem, boolean z) {
        int type;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(source, "source");
        if (iLinkmicInteractItem != null) {
            type = iLinkmicInteractItem.getType();
        } else {
            type = 0;
        }
        if (TalkRoomIntegrationPlayMethodUtils.LIZIZ(context, dataCenter, type, "Link_panel", source, iLinkmicInteractItem)) {
            InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
            if (interfaceC292650BSiLIZ != null) {
                interfaceC292650BSiLIZ.close();
            }
            if (z && iLinkmicInteractItem != null) {
                int iIntValue = Integer.valueOf(iLinkmicInteractItem.getType()).intValue();
                Set<Integer> set = C0BSA.LIZ;
                set.add(Integer.valueOf(iIntValue));
                PluginProperty<Set<Integer>> pluginProperty = LiveInfraPluginProperties.LIVE_INTERACT_PLAYMODE_RED_DOT_SETTING;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, set);
            }
        }
    }
}
