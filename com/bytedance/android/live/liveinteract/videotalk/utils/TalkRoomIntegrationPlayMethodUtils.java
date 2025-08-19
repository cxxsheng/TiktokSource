package com.bytedance.android.live.liveinteract.videotalk.utils;

import X.C06XU;
import X.C0C1Y;
import X.C0C3I;
import X.C0CID;
import X.C0Q6W;
import X.C293000BTr;
import X.C297320BeJ;
import X.C297330BeK;
import X.C297430BeU;
import X.C297460BeX;
import X.C297470BeY;
import X.C297510Bec;
import X.C302670Bmw;
import X.C306630BtK;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307460Buf;
import X.C309430Bxq;
import X.C311330C2e;
import X.C442650HHg;
import X.C968270bCA;
import X.InterfaceC307920BvP;
import X.InterfaceC308310Bw2;
import X.InterfaceC308780Bwn;
import X.InterfaceC311130C1k;
import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.utils.OpenPanelSource;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.chatroom.model.IOpenPlatformInteractInfo;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.BusinessTaskChain;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TalkRoomIntegrationPlayMethodUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str) {
        C0C3I audioTalkService;
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIILZL("link_setting_panel");
        TalkRoomLogUtils.LJFF = "link_setting_panel";
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (audioTalkService = iInteractService.getAudioTalkService()) != null) {
            audioTalkService.switchVoiceSceneWithCheck(context, str);
        }
    }

    public static boolean LIZIZ(Context context, DataCenter dataCenter, int i, String requestPage, String source, ILinkmicInteractItem iLinkmicInteractItem) {
        String str;
        int gameDataType;
        String appId;
        IOpenPlatformInteractInfo interactInfo;
        C307460Buf c307460BufLJIIJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!Intrinsics.areEqual(source, OpenPanelSource.LINK_PLAYMODE_PANEL.getValue())) {
            TalkRoomLogUtils.LJJLIIIJJIZ(i, requestPage, source);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        if (i != 15) {
                            if (i != 7) {
                                if (i != 8) {
                                    switch (i) {
                                        case 10:
                                            if (C302670Bmw.LJ()) {
                                                return false;
                                            }
                                            C302670Bmw.LIZLLL(context, source);
                                            return true;
                                        case 11:
                                            C307130Bu8.e.getClass();
                                            InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
                                            if (interfaceC311130C1kLIZLLL != null) {
                                                interfaceC311130C1kLIZLLL.k9(source);
                                            }
                                            return true;
                                        case 12:
                                            Application applicationLIZ = C442650HHg.LIZ();
                                            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                                            C297330BeK.LIZIZ(applicationLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "link_playmode_panel")));
                                            return true;
                                        case 13:
                                            Application applicationLIZ2 = C442650HHg.LIZ();
                                            Intrinsics.checkNotNullExpressionValue(applicationLIZ2, "getApplication(...)");
                                            C06XU.LIZ(applicationLIZ2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", "link_playmode_panel")), true);
                                            return true;
                                        default:
                                            switch (i) {
                                                case 100:
                                                    LIZ(context, "room");
                                                    return true;
                                                case 101:
                                                    LIZ(context, "ktv");
                                                    return true;
                                                case 102:
                                                    LIZ(context, "chorus");
                                                    return true;
                                                case 103:
                                                    LIZ(context, "radio");
                                                    return true;
                                            }
                                    }
                                }
                                InteractiveSongContext.x.getClass();
                                if (C0CID.LJFF()) {
                                    ToastUtil.centerToast(R.string.__res_0x7f11a4b2);
                                    return false;
                                }
                                SelfDisciplineContext.i.getClass();
                                C0C1Y c0c1yLJFF = C311330C2e.LJFF();
                                if (c0c1yLJFF != null) {
                                    c0c1yLJFF.showManagePanel(source);
                                }
                                return true;
                            }
                            InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService();
                            if (interfaceC308310Bw2LinkRoomFightService != null) {
                                interfaceC308310Bw2LinkRoomFightService.LJLLL(C297470BeY.LIZIZ, new C297430BeU(source));
                            }
                            return true;
                        }
                        C293000BTr.LIZ(C442650HHg.LIZ(), source);
                        return true;
                    }
                    InterfaceC307920BvP playModeService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getPlayModeService();
                    if (playModeService != null && (c307460BufLJIIJ = playModeService.LJIIJ(11, null)) != null && !c307460BufLJIIJ.LIZJ && c307460BufLJIIJ.LJ.length() > 0) {
                        ToastUtil.centerToast(c307460BufLJIIJ.LJ);
                        return false;
                    }
                    BusinessTaskChain.TaskChain taskChainPostTask = BusinessTaskChain.Companion.postTask("on_pay_link_try_open_check", AFLambdaS358S0000000_6.get$arr$(134));
                    if (taskChainPostTask != null && taskChainPostTask.process()) {
                        return false;
                    }
                    InteractiveSongContext.x.getClass();
                    if (C0CID.LJFF()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a332);
                        return false;
                    }
                    if (!C297320BeJ.LIZ()) {
                        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LIZ(context, source);
                    }
                    return true;
                }
                dataCenter.lambda$put$1("cmd_video_talk_guest_battle_open_panel", requestPage);
                return true;
            }
            InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
            if (interfaceC308780BwnTeamFightService != null) {
                interfaceC308780BwnTeamFightService.LJLLL(C297460BeX.LIZIZ, new C297510Bec("link_panel", source));
            }
            return true;
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0e6);
            return false;
        }
        if (C0Q6W.LJJJLL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119de2);
            return false;
        }
        boolean zIsMultipleKtvEnable = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isMultipleKtvEnable(dataCenter);
        boolean zIsKtvComponentV2Enable = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isKtvComponentV2Enable();
        if (zIsMultipleKtvEnable) {
            if (zIsKtvComponentV2Enable) {
                if (Intrinsics.areEqual(source, OpenPanelSource.LINK_SETTING_PANEL.getValue())) {
                    str = "link_setting_panel";
                } else if (Intrinsics.areEqual(source, OpenPanelSource.LINK_INTERACT_PANEL_TAB.getValue())) {
                    str = "link_interact_panel_tab";
                } else {
                    str = "";
                }
                TalkRoomLogUtils.LJJLIIIJL(str);
                IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
                Boolean bool = Boolean.TRUE;
                ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).sendKtvComponentV2Command(iKtvService.createKtvComponentCmd(1, bool, source, bool, str, null));
                return true;
            }
            dataCenter.lambda$put$1("cmd_open_ktv_component_with_link_check", new Pair(Boolean.TRUE, source));
            return true;
        }
        if (iLinkmicInteractItem != null) {
            gameDataType = iLinkmicInteractItem.getGameDataType();
        } else {
            gameDataType = 0;
        }
        if (!C309430Bxq.LJJIIJ(Integer.valueOf(gameDataType))) {
            return false;
        }
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (iLinkmicInteractItem != null && (interactInfo = iLinkmicInteractItem.getInteractInfo()) != null) {
            appId = interactInfo.getAppId();
        } else {
            appId = null;
        }
        rxBusLIZJ.LIZ(new C968270bCA(null, appId, null, 5));
        return true;
    }
}
