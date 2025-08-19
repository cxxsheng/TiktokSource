package com.bytedance.android.live.liveinteract.videotalk.utils.panel;

import X.C07KC;
import X.C07Y1;
import X.C0A2M;
import X.C0AOC;
import X.C0BSO;
import X.C0C0L;
import X.C0C1L;
import X.C0C23;
import X.C0C24;
import X.C0C25;
import X.C0C26;
import X.C0C27;
import X.C0C2Q;
import X.C0C2X;
import X.C0C2Z;
import X.C0C3E;
import X.C0C77;
import X.C0C7H;
import X.C0CB2;
import X.C0CB7;
import X.C0CGH;
import X.C0CHC;
import X.C1295704vQ;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C183P;
import X.C270180Abd;
import X.C274780Aj3;
import X.C292570BSa;
import X.C293120BUd;
import X.C294320BYt;
import X.C295710Bbi;
import X.C297630Beo;
import X.C297820Bf7;
import X.C302750Bn4;
import X.C308300Bw1;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C310040Byp;
import X.C310650Bzo;
import X.C310700Bzt;
import X.C311320C2d;
import X.C313420CAf;
import X.C313810CBs;
import X.C442650HHg;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC297550Beg;
import X.InterfaceC304590Bq2;
import X.InterfaceC309910Byc;
import X.InterfaceC310990C0w;
import X.InterfaceC311380C2j;
import X.InterfaceC313970CCi;
import X.InterfaceC314510CEk;
import Y.ACListenerS535S0100000_6;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryType;
import com.bytedance.android.live.effect.base.sharedpref.IEffectPluginProperty;
import com.bytedance.android.live.effect.base.sharedpref.IEffectPluginPropertyService;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.AdjustGuestPositionFunctionPanel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.EditLinkmicPositionDialog;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.videotalk.dialog.InteractBeautyPreviewDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.EmojiCustomizedRandomResource;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatMuteManager;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS0S1300100_5;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS3S1200100_6;
import kotlin.jvm.internal.ALambdaS4S1000100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public final class MultiLinkLynxEmojiPanelActionHandler implements InterfaceC310990C0w, InterfaceC313970CCi {
    public static ILinkPlayerInfoBridge b;
    public static long f;
    public static long g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static final MultiLinkLynxEmojiPanelActionHandler a = new MultiLinkLynxEmojiPanelActionHandler();
    public static String c = "seat";
    public static boolean d = true;
    public static int e = -1;

    @Override // X.InterfaceC310990C0w
    public final void addLinkTime() {
    }

    @Override // X.InterfaceC310990C0w
    public final void cameraOperation() {
    }

    @Override // X.InterfaceC310990C0w
    public final void disconnect() {
    }

    @Override // X.InterfaceC310990C0w
    public final void follow() {
    }

    @Override // X.InterfaceC310990C0w
    public final void inviteToKtvGroup() {
    }

    @Override // X.C0CDK
    public final boolean isDialogShowing() {
        return true;
    }

    @Override // X.InterfaceC310990C0w
    public final void openOrderSongSingImagePanel() {
    }

    @Override // X.InterfaceC310990C0w
    public final void sendGift() {
    }

    @Override // X.InterfaceC310990C0w
    public final void setKtvHost() {
    }

    @Override // X.InterfaceC310990C0w
    public final void setRealtimeChorusHost() {
    }

    @Override // X.InterfaceC310990C0w
    public final void setRealtimeChorusPermanentGuest() {
    }

    @Override // X.InterfaceC310990C0w
    public final void showEnlargeCPositionDialog(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public final void showPairDialog() {
    }

    @Override // X.InterfaceC310990C0w
    public final void showProfile() {
    }

    @Override // X.InterfaceC310990C0w
    public final void silence() {
    }

    @Override // X.InterfaceC310990C0w
    public final void switchCamera(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public final void unFollow() {
    }

    @Override // X.InterfaceC310990C0w
    public final void unSilence() {
    }

    @Override // X.InterfaceC310990C0w
    public final void unsetKtvHost() {
    }

    @Override // X.InterfaceC310990C0w
    public final void updatePerformer(boolean z) {
    }

    @Override // X.InterfaceC310990C0w
    public final void updateTeamFightCamp(int i2, int i3, long j2, String str) {
    }

    @Override // X.InterfaceC310990C0w
    public final void doDigitAvatarRecognition() {
        LIZIZ(null);
    }

    @Override // X.InterfaceC310990C0w
    public final void openKtvSingModePanel() {
        LJIIJ(null);
    }

    public static InterfaceC304590Bq2 LIZJ() {
        Object objMuteManager;
        if (C309430Bxq.LJIJI()) {
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                objMuteManager = iKtvService.muteManager();
            } else {
                objMuteManager = null;
            }
            if (!(objMuteManager instanceof InterfaceC304590Bq2)) {
                return null;
            }
            return (InterfaceC304590Bq2) objMuteManager;
        }
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ == null) {
            return null;
        }
        return iVoiceChatAdminServiceLIZ.muteManager();
    }

    @Override // X.C0CDK
    public final void dismissDialog() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        c = "seat";
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("source", "");
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.X3("interact_emoji_panel", jsonObject, "dismiss_interact_emoji_panel", false);
        }
    }

    @Override // X.InterfaceC310990C0w
    public final void openContributionList() {
        IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            if (activityLIZLLL != null) {
                C308300Bw1 c308300Bw1 = C308300Bw1.LIZ;
                HashMap map = new HashMap();
                c308300Bw1.getClass();
                C308300Bw1.LIZ(activityLIZLLL, currentUser, currentRoom, false, map);
                a.dismissDialog();
            }
        }
    }

    @Override // X.InterfaceC310990C0w
    public final void fastMatch() {
        ChatMatchViewModel chatMatchViewModel;
        if (OrientationUtils.LJIIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119b7a);
            return;
        }
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL != null && (chatMatchViewModel = (ChatMatchViewModel) C183P.LJ(ChatMatchViewModel.class, "ChatMatchWidget")) != null) {
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                new C302750Bn4(currentRoom).LIZLLL(0, false);
            }
            if (Intrinsics.areEqual(chatMatchViewModel.e.getValue(), Boolean.TRUE)) {
                chatMatchViewModel.dl1(false);
                a.dismissDialog();
                return;
            }
            C07KC c07kc = new C07KC(activityLIZLLL);
            c07kc.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119bc6);
            c07kc.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
            c07kc.LIZJ = new DialogInterface.OnClickListener() { // from class: X.0C1r
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                }
            };
            c07kc.LJFF = C1621630sBy.LJJIII(R.string.__res_0x7f119bc8);
            c07kc.LJ = new ACListenerS535S0100000_6(chatMatchViewModel, 46);
            c07kc.LIZJ();
        }
    }

    @Override // X.InterfaceC310990C0w
    public final void report() {
        IRoom value;
        IBaseUser user;
        dismissDialog();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        IBaseUser user2 = null;
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IMiddlewareReportService iMiddlewareReportService = (IMiddlewareReportService) ServiceManager.LJIIJ(IMiddlewareReportService.class);
        ReportConstant$BusinessSource reportConstant$BusinessSource = ReportConstant$BusinessSource.NewProfile;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        if (iLinkPlayerInfoBridge != null) {
            user = iLinkPlayerInfoBridge.getUser();
        } else {
            user = null;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = b;
        if (iLinkPlayerInfoBridge2 != null) {
            user2 = iLinkPlayerInfoBridge2.getUser();
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(user2);
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        iMiddlewareReportService.reportWithUserProfileEvent(reportConstant$BusinessSource, user, value, userProfileEvent);
    }

    public static Pair LIZLLL() {
        String idString;
        String ownerUserIdString;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk1;
        ILinkScreenCastInfo value;
        IRoom value2;
        IBaseUser user;
        InterfaceC1162704Zy<ILinkScreenCastInfo> interfaceC1162704ZyZk12;
        if (!C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 32)) {
            return null;
        }
        if (C309430Bxq.LJIIL()) {
            C0C24.d.getClass();
            C0C24 c0c24LIZ = C0C26.LIZ();
            if (c0c24LIZ == null || (interfaceC1162704ZyZk12 = c0c24LIZ.Zk1()) == null) {
                return null;
            }
            value = interfaceC1162704ZyZk12.getValue();
        } else {
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
            if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value2 = room.getValue()) != null) {
                ownerUserIdString = value2.getOwnerUserIdString();
            } else {
                ownerUserIdString = null;
            }
            if (!Intrinsics.areEqual(idString, ownerUserIdString)) {
                return null;
            }
            C0C25.c.getClass();
            C0C25 c0c25LIZ = C0C27.LIZ();
            if (c0c25LIZ == null || (interfaceC1162704ZyZk1 = c0c25LIZ.Zk1()) == null) {
                return null;
            }
            value = interfaceC1162704ZyZk1.getValue();
        }
        if (value == null) {
            return null;
        }
        int itemType = value.getItemType();
        LinkScreenCastType linkScreenCastType = LinkScreenCastType.CAST_TYPE_GAME;
        if (itemType != linkScreenCastType.getTypeValue()) {
            linkScreenCastType = LinkScreenCastType.CAST_TYPE_MINI_APP;
            if (itemType != linkScreenCastType.getTypeValue()) {
                linkScreenCastType = LinkScreenCastType.CAST_TYPE_UNKNOWN;
            }
        }
        String appId = value.getAppId();
        if (appId == null) {
            appId = "";
        }
        C0C23 c0c23LIZ = C0CHC.LIZ(linkScreenCastType, appId);
        if (c0c23LIZ == null) {
            return null;
        }
        return new Pair(linkScreenCastType, c0c23LIZ);
    }

    @Override // X.C0CDK
    public final void showDialog() {
        String idString;
        IBaseUser user;
        if (System.currentTimeMillis() - f < C295710Bbi.LIZ.getValue().LIZLLL) {
            return;
        }
        f = System.currentTimeMillis();
        C0BSO c0bso = C0BSO.LIZ;
        C07Y1 c07y1 = new C07Y1(c0bso.getValue().LIZJ);
        c07y1.LIZIZ("url", c0bso.getValue().LIZIZ);
        C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        if (iLinkPlayerInfoBridge == null || (user = iLinkPlayerInfoBridge.getUser()) == null || (idString = user.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("target_user_id", idString);
        linkedHashMap.put("request_page", c);
        linkedHashMap.put("hide_toolbar", String.valueOf(d));
        linkedHashMap.put("open_time", String.valueOf(System.currentTimeMillis()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
        }
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(C442650HHg.LIZ(), c07y1.LIZJ());
    }

    @Override // X.C0CEO
    public final void setVideoOtherPanelTargetPosition(int i2) {
        e = i2;
    }

    public final void LIZIZ(DataCenter dataCenter) {
        ActivityUtil.LIZ.getClass();
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(ActivityUtil.LIZLLL());
        if (fragmentActivityLIZIZ == null) {
            return;
        }
        C0CGH.LIZ(fragmentActivityLIZIZ, fragmentActivityLIZIZ.getSupportFragmentManager(), dataCenter, true, null);
        dismissDialog();
    }

    public final void LJIIIIZZ(Throwable th) {
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
            return;
        }
        ActivityUtil.LIZ.getClass();
        Activity activityLIZLLL = ActivityUtil.LIZLLL();
        if (activityLIZLLL != null) {
            ExceptionUtils.handleException(activityLIZLLL, th);
        }
        dismissDialog();
    }

    @Override // X.InterfaceC310990C0w
    public final void cPosition(boolean z) {
        IBaseUser user;
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (idString = user.getIdString()) != null) {
            LIZ(idString, z);
        }
    }

    public final void LJIIJ(DataCenter dataCenter) {
        C310700Bzt.LIZIZ(C309430Bxq.LJIIL());
        ActivityUtil.LIZ.getClass();
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(ActivityUtil.LIZLLL());
        if (fragmentActivityLIZIZ != null && dataCenter != null) {
            IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
            FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            iKtvService.showKtvSingModeSettingDialog(supportFragmentManager, dataCenter);
        }
        dismissDialog();
    }

    @Override // X.InterfaceC313970CCi
    public final void onMuteSuccess(String targetUserId) {
        IBaseUser user;
        String nickName;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = LIZJ();
        if (interfaceC304590Bq2LIZJ != null) {
            interfaceC304590Bq2LIZJ.LJII(this);
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (nickName = user.getNickName()) != null) {
            if (nickName.length() > 10) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = nickName.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                nickName = StringBuilderCache.release(sb);
            }
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b256, nickName));
        }
    }

    @Override // X.InterfaceC313970CCi
    public final void onUnMuteSuccess(String targetUserId) {
        IBaseUser user;
        String nickName;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = LIZJ();
        if (interfaceC304590Bq2LIZJ != null) {
            interfaceC304590Bq2LIZJ.LJII(this);
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (nickName = user.getNickName()) != null) {
            if (nickName.length() > 10) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = nickName.substring(0, 10);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                nickName = StringBuilderCache.release(sb);
            }
            ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11b25d, nickName));
        }
    }

    @Override // X.InterfaceC310990C0w
    public final void showBeautyDialog(String str) {
        final VideoShowMode videoShowModeBl1;
        IEffectPluginProperty<Boolean> live_beauty_sticker_tab_dot_show = ((IEffectPluginPropertyService) ServiceManager.LJIIJ(IEffectPluginPropertyService.class)).getLIVE_BEAUTY_STICKER_TAB_DOT_SHOW();
        if (live_beauty_sticker_tab_dot_show != null) {
            live_beauty_sticker_tab_dot_show.setValue(LiveEffectContextFactoryType.LINK, Boolean.FALSE);
        }
        if (C309430Bxq.LJIIL()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.showBeautyDialog();
            }
        } else {
            dismissDialog();
            C311320C2d.q.getClass();
            C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
            if (c311320C2dLIZ == null || (videoShowModeBl1 = c311320C2dLIZ.bl1()) == null) {
                videoShowModeBl1 = VideoShowMode.AUDIO;
            }
            C0C77 c0c77 = new C0C77() { // from class: X.0C0r
                @Override // X.C0C77
                public final boolean LIZ() {
                    return false;
                }

                @Override // X.C0C77
                public final boolean LIZIZ() {
                    return false;
                }

                @Override // X.C0C77
                public final void LIZJ() {
                }

                @Override // X.C0C77
                public final String getCancelText() {
                    return "";
                }

                @Override // X.C0C77
                public final void onConfirm() {
                }

                @Override // X.C0C77
                public final String getConfirmText() {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a812);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    return strLJJIII;
                }

                @Override // X.C0C77
                public final C20993716yq getSurfaceView() {
                    InterfaceC313390CAc interfaceC313390CAcR3;
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ != null && (interfaceC313390CAcR3 = interfaceC309940ByfLIZ.R3()) != null) {
                        return new C20993716yq(interfaceC313390CAcR3);
                    }
                    return null;
                }

                @Override // X.C0C77
                public final void onCancel() {
                    C311320C2d.q.getClass();
                    C311320C2d c311320C2dLIZ2 = C310650Bzo.LIZ();
                    if (c311320C2dLIZ2 != null) {
                        c311320C2dLIZ2.ll1(videoShowModeBl1);
                    }
                }
            };
            InteractBeautyPreviewDialog.Companion.getClass();
            InteractBeautyPreviewDialog interactBeautyPreviewDialogLIZ = C0C2X.LIZ(c0c77, "link_interaction_panel_beauty");
            ActivityUtil.LIZ.getClass();
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(ActivityUtil.LIZLLL());
            if (fragmentActivityLIZIZ != null) {
                FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                interactBeautyPreviewDialogLIZ.show(supportFragmentManager, "InteractBeautyPreviewDialog");
            }
        }
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        HashMap map = new HashMap();
        int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(currentScene), null, map);
        TalkRoomLogUtils.LJLZ(map);
        TalkRoomLogUtils.LJLJLLL(currentScene, map);
        map.put("click_source", "emoji_panel");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_user_beauty_click", map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC310990C0w
    public final void switchShowMode(C0C1L panelItem, VideoShowMode selectMode) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        Intrinsics.checkNotNullParameter(selectMode, "selectMode");
    }

    @Override // X.InterfaceC313970CCi
    public final void onMuteFailed(String targetUserId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = LIZJ();
        if (interfaceC304590Bq2LIZJ != null) {
            interfaceC304590Bq2LIZJ.LJII(this);
        }
        ExceptionUtils.handleException(C442650HHg.LIZ(), th, R.string.__res_0x7f11a233);
    }

    public final void LIZ(String str, boolean z) {
        Room currentRoom;
        if (C0C7H.LJIIJ().LJIIL() && (currentRoom = C309360Bxj.LJIIJ().getCurrentRoom()) != null) {
            long roomId = currentRoom.getRoomId();
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            if (activityLIZLLL == null) {
                return;
            }
            C310040Byp.LIZIZ(activityLIZLLL, roomId, z, str);
            dismissDialog();
        }
    }

    @Override // X.InterfaceC313970CCi
    public final void onUnMuteFailed(String targetUserId, Throwable th) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = LIZJ();
        if (interfaceC304590Bq2LIZJ != null) {
            interfaceC304590Bq2LIZJ.LJII(this);
        }
        if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 4004468) {
            return;
        }
        ExceptionUtils.handleException(C442650HHg.LIZ(), th, R.string.__res_0x7f11a235);
    }

    public final void LJIIIZ(DataCenter dataCenter, C0A2M c0a2m) {
        IMessageManager iMessageManager;
        String idString;
        String idString2;
        ILinkMicDynamicEmojiMessage iLinkMicDynamicEmojiMessage = c0a2m.LIZ;
        String ownerUserIdString = null;
        if ((iLinkMicDynamicEmojiMessage instanceof ILinkMicDynamicEmojiMessage) && iLinkMicDynamicEmojiMessage != null) {
            if (dataCenter != null) {
                iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            } else {
                iMessageManager = null;
            }
            iLinkMicDynamicEmojiMessage.setCurrUserIsAnchor(C309430Bxq.LJIIL());
            if (iMessageManager != null) {
                iMessageManager.insertMessage(iLinkMicDynamicEmojiMessage);
            }
            boolean zLJIIL = C309430Bxq.LJIIL();
            String str = c;
            int iLJ = C309430Bxq.LJ();
            ITalkRoomDynamicEmojiFlex dynamicEmojiFlex = iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex();
            IBaseUser toUser = iLinkMicDynamicEmojiMessage.getToUser();
            if (toUser != null) {
                idString = toUser.getIdString();
            } else {
                idString = null;
            }
            IBaseUser toUser2 = iLinkMicDynamicEmojiMessage.getToUser();
            if (toUser2 != null) {
                idString2 = toUser2.getIdString();
            } else {
                idString2 = null;
            }
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                ownerUserIdString = currentRoom.getOwnerUserIdString();
            }
            TalkRoomLogUtils.LJIIJJI(zLJIIL, str, iLJ, dynamicEmojiFlex, idString, Boolean.valueOf(Intrinsics.areEqual(idString2, ownerUserIdString)));
            C0CB7.LJLJJI(c0a2m.LIZ.getMessageId(), iLinkMicDynamicEmojiMessage.getDynamicEmojiFlex());
            dismissDialog();
        }
    }

    public final void LJ(int i2, String str) {
        String idString;
        String ownerUserIdString;
        String idString2;
        IBaseUser user;
        IRoom value;
        int i3 = i2;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        if (iLinkPlayerInfoBridge == null) {
            return;
        }
        boolean zIsTalkRoomAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        boolean zSupportAdminEditMicName = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().supportAdminEditMicName();
        IBaseUser user2 = iLinkPlayerInfoBridge.getUser();
        String idString3 = null;
        if (user2 != null) {
            idString = user2.getIdString();
        } else {
            idString = null;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(idString, ownerUserIdString);
        if (C297820Bf7.LIZ()) {
            if (C309430Bxq.LJIIL() || zIsTalkRoomAdmin || zSupportAdminEditMicName) {
                ActivityUtil.LIZ.getClass();
                Activity activityLIZLLL = ActivityUtil.LIZLLL();
                if (activityLIZLLL == null) {
                    return;
                }
                String strLJJJJZI = C309430Bxq.LJJJJZI();
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = b;
                if (iLinkPlayerInfoBridge2 != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                    idString2 = user.getIdString();
                } else {
                    idString2 = null;
                }
                if (Intrinsics.areEqual(strLJJJJZI, idString2)) {
                    if (!TextUtils.isEmpty(str)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new EditLinkmicPositionDialog(activityLIZLLL, C309430Bxq.LJIIL(), i3, C309360Bxj.LJIIJ().getCurrentRoom(), true, Boolean.FALSE, Boolean.valueOf(zAreEqual)));
                        int userPosition = iLinkPlayerInfoBridge.getUserPosition();
                        C294320BYt.LIZJ(userPosition, true, C294320BYt.LJFF(userPosition), zIsTalkRoomAdmin);
                        dismissDialog();
                        return;
                    }
                    IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                    if (iInteractService != null && iInteractService.isLinkCasting()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a0dc);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionFunctionPanel(activityLIZLLL, C309360Bxj.LJIIJ().getCurrentRoom(), i3, iLinkPlayerInfoBridge.isEnlarged(), zAreEqual, i3, null));
                    C294320BYt.LIZ("order", true, true, zIsTalkRoomAdmin, iLinkPlayerInfoBridge.getUserPosition());
                    dismissDialog();
                    return;
                }
                if (!TextUtils.isEmpty(str)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new EditLinkmicPositionDialog(activityLIZLLL, C309430Bxq.LJIIL(), iLinkPlayerInfoBridge.getUserPosition(), C309360Bxj.LJIIJ().getCurrentRoom(), true, Boolean.valueOf(iLinkPlayerInfoBridge.isEnlarged()), Boolean.valueOf(zAreEqual)));
                    int userPosition2 = iLinkPlayerInfoBridge.getUserPosition();
                    C294320BYt.LIZJ(userPosition2, true, C294320BYt.LJFF(userPosition2), zIsTalkRoomAdmin);
                    dismissDialog();
                    return;
                }
                Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                int userPosition3 = iLinkPlayerInfoBridge.getUserPosition();
                boolean zIsEnlarged = iLinkPlayerInfoBridge.isEnlarged();
                if ((C309430Bxq.LJJIJIL() && !C309430Bxq.LJIIZILJ()) || (C309430Bxq.LJIILL() && !LinkMicPlayMode.isEqualOnVoice(C309360Bxj.LJIIJ().getCurrentRoom()))) {
                    i3--;
                }
                IBaseUser user3 = iLinkPlayerInfoBridge.getUser();
                if (user3 != null) {
                    idString3 = user3.getIdString();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AdjustGuestPositionFunctionPanel(activityLIZLLL, currentRoom, userPosition3, zIsEnlarged, zAreEqual, i3, idString3));
                dismissDialog();
                int userPosition4 = iLinkPlayerInfoBridge.getUserPosition();
                C294320BYt.LIZJ(userPosition4, true, C294320BYt.LJFF(userPosition4), zIsTalkRoomAdmin);
            }
        }
    }

    public static void LJI(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, String requestPage, boolean z) {
        int userPosition;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        h = false;
        i = false;
        j = false;
        if (iLinkPlayerInfoBridge != null) {
            userPosition = iLinkPlayerInfoBridge.getUserPosition();
        } else {
            userPosition = e;
        }
        e = userPosition;
        b = iLinkPlayerInfoBridge;
        c = requestPage;
        d = !z;
        C293120BUd.LIZ("emoji_panel");
    }

    @Override // X.InterfaceC310990C0w
    public final void openProgramPanel(LinkScreenCastType castType, String appId, String appName) {
        Intrinsics.checkNotNullParameter(castType, "castType");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        C0CHC.LIZIZ(castType, appId);
        C0C2Q.LJ(castType.getTypeValue(), appId, appName, true);
        if (castType.getTypeValue() == LinkScreenCastType.CAST_TYPE_MINI_APP.getTypeValue()) {
            C0C2Q.LIZLLL(appId, true);
        }
        dismissDialog();
    }

    public final void LJII(DataCenter dataCenter, TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji, String str) {
        String idString;
        String idString2;
        String idString3;
        IBaseUser user;
        IBaseUser user2;
        String str2;
        InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> interfaceC1616790s4AFl1;
        IBaseUser user3;
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = b;
        String str3 = null;
        if (iLinkPlayerInfoBridge != null && (user3 = iLinkPlayerInfoBridge.getUser()) != null) {
            idString = user3.getIdString();
        } else {
            idString = null;
        }
        long roomId = 0;
        if (Intrinsics.areEqual(strLJJJJZI, idString)) {
            if (!h && System.currentTimeMillis() - g >= 1000) {
                ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex = (ITalkRoomDynamicEmojiFlex) ModelUtilsKt.LIZ(ITalkRoomDynamicEmojiFlex.class, talkRoomBaseDynamicEmoji);
                if (iTalkRoomDynamicEmojiFlex != null) {
                    ActivityUtil.LIZ.getClass();
                    Activity activityLIZLLL = ActivityUtil.LIZLLL();
                    if (activityLIZLLL != null) {
                        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                        TalkRoomLogUtils.LJIIIIZZ(iTalkRoomDynamicEmojiFlex, c, C309430Bxq.LJIIL(), true);
                        if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 7) {
                            TalkRoomLogUtils.LLIIJI("emoji_panel_oneself", null);
                        }
                        C0AOC emojiPermission = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
                        if (emojiPermission != null) {
                            str2 = emojiPermission.schemaJumpUrl;
                        } else {
                            str2 = null;
                        }
                        if (!TextUtils.isEmpty(str2)) {
                            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class);
                            C0AOC emojiPermission2 = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
                            if (emojiPermission2 != null) {
                                str3 = emojiPermission2.schemaJumpUrl;
                            }
                            iBaseLiveActionHandler.handle(activityLIZLLL, str3);
                            dismissDialog();
                        } else {
                            C0AOC emojiPermission3 = iTalkRoomDynamicEmojiFlex.getEmojiPermission();
                            if (emojiPermission3 != null && emojiPermission3.hasPermission && System.currentTimeMillis() - g < 1000) {
                                ToastUtil.centerToast(R.string.__res_0x7f11b0ac);
                            } else if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 2) {
                                C311320C2d.q.getClass();
                                C311320C2d c311320C2dLIZ = C310650Bzo.LIZ();
                                if (c311320C2dLIZ != null && (interfaceC1616790s4AFl1 = c311320C2dLIZ.fl1()) != null) {
                                    interfaceC1616790s4AFl1.LIZ(iTalkRoomDynamicEmojiFlex);
                                }
                                dismissDialog();
                            } else if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() == 4) {
                                InterfaceC311380C2j.LJJJJJL.getClass();
                                InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                                if (interfaceC311380C2jLIZ != null) {
                                    interfaceC311380C2jLIZ.q6(String.valueOf(iTalkRoomDynamicEmojiFlex.getEmojiId()));
                                }
                                dismissDialog();
                            } else if (iTalkRoomDynamicEmojiFlex.getEmojiCategory() != 6 || !iTalkRoomDynamicEmojiFlex.getDisable()) {
                                Ref.LongRef longRef = new Ref.LongRef();
                                EmojiCustomizedRandomResource customizedRandomResource = talkRoomBaseDynamicEmoji.getCustomizedRandomResource();
                                if (customizedRandomResource != null && customizedRandomResource.getType() > 0) {
                                    if (talkRoomBaseDynamicEmoji.disable) {
                                        ToastUtil.centerToast("已有随机表情正在进行，此随机表情暂不可发");
                                        return;
                                    } else if (customizedRandomResource.getStatus() == 1) {
                                        longRef.element = 1L;
                                    }
                                }
                                h = true;
                                g = System.currentTimeMillis();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                                if (c0c3eLIZ != null) {
                                    LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                                    Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                                    if (currentRoom != null) {
                                        roomId = currentRoom.getRoomId();
                                    }
                                    Observable<C12M5<C0A2M>> observableSendTalkRoomEmoji = linkApi.sendTalkRoomEmoji(roomId, talkRoomBaseDynamicEmoji.emojiId, longRef.element);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    c0c3eLIZ.ch(observableSendTalkRoomEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S1300100_5(talkRoomBaseDynamicEmoji, jCurrentTimeMillis, dataCenter, str, longRef, 2), CameraPositionSearchWaitTime.DEFAULT), new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(talkRoomBaseDynamicEmoji, jCurrentTimeMillis, 30), CameraPositionSearchWaitTime.DEFAULT)));
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                ALogger.i("LynxEmojiPanelHandler", "handleMySelfEmojiClickFilter not ready");
                return;
            }
            return;
        }
        if (!h && System.currentTimeMillis() - g >= 1000) {
            h = true;
            g = System.currentTimeMillis();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
            if (c0c3eLIZ2 != null) {
                LinkApi linkApi2 = (LinkApi) LiveClient.get().getService(LinkApi.class);
                Room currentRoom2 = C309360Bxj.LJIIJ().getCurrentRoom();
                if (currentRoom2 != null) {
                    roomId = currentRoom2.getRoomId();
                }
                long j2 = talkRoomBaseDynamicEmoji.emojiId;
                int iLJ = C309430Bxq.LJ();
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = b;
                if (iLinkPlayerInfoBridge2 == null || (user2 = iLinkPlayerInfoBridge2.getUser()) == null || (idString2 = user2.getIdString()) == null) {
                    idString2 = "0";
                }
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = b;
                if (iLinkPlayerInfoBridge3 == null || (user = iLinkPlayerInfoBridge3.getUser()) == null || (idString3 = user.getIdString()) == null) {
                    idString3 = "";
                }
                Observable<C12M5<C0A2M>> observableSendTalkRoomInteractEmoji = linkApi2.sendTalkRoomInteractEmoji(roomId, j2, iLJ, 2, idString2, idString3);
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                c0c3eLIZ2.ch(observableSendTalkRoomInteractEmoji.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS3S1200100_6(talkRoomBaseDynamicEmoji, jCurrentTimeMillis2, dataCenter, str, 9), CameraPositionSearchWaitTime.DEFAULT), new AConsumerS94S0100000_6((Function1) new ALambdaS34S0100100_5(talkRoomBaseDynamicEmoji, jCurrentTimeMillis2, 31), CameraPositionSearchWaitTime.DEFAULT)));
            }
        }
    }

    public final void LJFF(int i2, boolean z, boolean z2, boolean z3, String str, String str2) {
        Single singleUnSilenceLinkRoom;
        IRoom value;
        String str3;
        VoiceChatMuteManager voiceChatMuteManager;
        String str4;
        VoiceChatMuteManager voiceChatMuteManager2;
        boolean zCanSilenceSelf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLinkLynxPanelMuteAction muteType=");
        sb.append(i2);
        sb.append(" muteEnable=");
        sb.append(z);
        sb.append(" isMuteSelf=");
        sb.append(z2);
        sb.append(" isMuteOtherRoom=");
        sb.append(z3);
        sb.append(" targetUserId=");
        sb.append(str);
        sb.append(" targetRoomId=");
        sb.append(str2);
        ALogger.d("LynxEmojiPanelHandler", StringBuilderCache.release(sb));
        String str5 = "0";
        String str6 = "";
        Long lValueOf = null;
        if (z2) {
            long roomId = 0;
            if (z) {
                C0C3E c0c3eLIZ = C292570BSa.LIZ();
                if (c0c3eLIZ != null && c0c3eLIZ.Qg()) {
                    if (C309430Bxq.LJIJI()) {
                        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                        if (iKtvService != null) {
                            zCanSilenceSelf = iKtvService.canSilenceSelf();
                        } else {
                            return;
                        }
                    } else {
                        IVoiceChatAdminService.Companion.getClass();
                        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
                        if (iVoiceChatAdminServiceLIZ == null) {
                            return;
                        } else {
                            zCanSilenceSelf = iVoiceChatAdminServiceLIZ.canSilenceSelf();
                        }
                    }
                    if (!zCanSilenceSelf) {
                        return;
                    }
                }
                if (!i) {
                    i = true;
                    InterfaceC304590Bq2 interfaceC304590Bq2LIZJ = LIZJ();
                    if ((interfaceC304590Bq2LIZJ instanceof VoiceChatMuteManager) && (voiceChatMuteManager2 = (VoiceChatMuteManager) interfaceC304590Bq2LIZJ) != null) {
                        voiceChatMuteManager2.n = System.currentTimeMillis();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (str == null) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    InteractLinkFullLinkMonitor.LJJJJIZL(str4);
                    C0C3E c0c3eLIZ2 = C292570BSa.LIZ();
                    if (c0c3eLIZ2 != null) {
                        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
                        if (currentRoom != null) {
                            roomId = currentRoom.getRoomId();
                        }
                        if (str != null) {
                            str5 = str;
                            str6 = str;
                        }
                        c0c3eLIZ2.ch(linkApi.silence(roomId, str5, str6).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(137), 18)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(str, jCurrentTimeMillis, 3), CameraPositionSearchWaitTime.DEFAULT), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(str, jCurrentTimeMillis, 4), CameraPositionSearchWaitTime.DEFAULT)));
                        return;
                    }
                    return;
                }
                return;
            }
            if (j) {
                return;
            }
            j = true;
            InterfaceC304590Bq2 interfaceC304590Bq2LIZJ2 = LIZJ();
            if ((interfaceC304590Bq2LIZJ2 instanceof VoiceChatMuteManager) && (voiceChatMuteManager = (VoiceChatMuteManager) interfaceC304590Bq2LIZJ2) != null) {
                voiceChatMuteManager.n = System.currentTimeMillis();
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            InteractLinkFullLinkMonitor.LJJLIIIJJIZ(str3);
            C0C3E c0c3eLIZ3 = C292570BSa.LIZ();
            if (c0c3eLIZ3 == null) {
                return;
            }
            LinkApi linkApi2 = (LinkApi) LiveClient.get().getService(LinkApi.class);
            Room currentRoom2 = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom2 != null) {
                roomId = currentRoom2.getRoomId();
            }
            if (str != null) {
                str5 = str;
                str6 = str;
            }
            c0c3eLIZ3.ch(linkApi2.unSilence(roomId, str5, str6).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(138), 18)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(str, jCurrentTimeMillis2, 5), CameraPositionSearchWaitTime.DEFAULT), new AConsumerS94S0100000_6((Function1) new ALambdaS4S1000100_6(str, jCurrentTimeMillis2, 6), CameraPositionSearchWaitTime.DEFAULT)));
            return;
        }
        if (z3) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null && (value = room.getValue()) != null) {
                lValueOf = Long.valueOf(value.getRoomId());
            }
            if (str2 == null) {
                str2 = "0";
            }
            long j2 = KtExtFunsKt.parseLong(str2);
            if (lValueOf == null) {
                return;
            }
            long jLongValue = lValueOf.longValue();
            if (z) {
                singleUnSilenceLinkRoom = ((LinkApi) LiveClient.get().getService(LinkApi.class)).silenceLinkRoom(jLongValue, j2, 2);
            } else {
                singleUnSilenceLinkRoom = ((LinkApi) LiveClient.get().getService(LinkApi.class)).unSilenceLinkRoom(jLongValue, j2, 1);
            }
            C0C3E c0c3eLIZ4 = C292570BSa.LIZ();
            if (c0c3eLIZ4 == null) {
                return;
            }
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            c0c3eLIZ4.ch(singleUnSilenceLinkRoom.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(136), CameraPositionSearchWaitTime.DEFAULT), new AConsumerS94S0100000_6((Function1) new ALambdaS17S0010000_6(z, 6), CameraPositionSearchWaitTime.DEFAULT)));
            return;
        }
        if (z) {
            if (!C309430Bxq.LJIIL() && !C309430Bxq.LJJJJLI()) {
                C0C0L c0c0l = InteractEmojiPanel.Companion;
                TalkRoomOperate talkRoomOperate = TalkRoomOperate.SILENCE;
                c0c0l.getClass();
                C0C0L.LIZ(talkRoomOperate);
                return;
            }
            C0C3E c0c3eLIZ5 = C292570BSa.LIZ();
            if (c0c3eLIZ5 != null && c0c3eLIZ5.oh()) {
                if (C309430Bxq.LJIIL()) {
                    InterfaceC309910Byc.n2.getClass();
                    InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                    if (interfaceC309910BycLIZ == null) {
                        return;
                    }
                    if (str == null) {
                        str = "";
                    }
                    interfaceC309910BycLIZ.Xe(str, false, null);
                    return;
                }
                if (!C309430Bxq.LJJJJLI()) {
                    return;
                }
                InterfaceC297550Beg.U3.getClass();
                InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
                if (interfaceC297550BegLIZ == null) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                interfaceC297550BegLIZ.kd(str, null);
                return;
            }
            C0C3E c0c3eLIZ6 = C292570BSa.LIZ();
            if (c0c3eLIZ6 == null || !c0c3eLIZ6.Qg()) {
                return;
            }
            InterfaceC304590Bq2 interfaceC304590Bq2LIZJ3 = LIZJ();
            if (interfaceC304590Bq2LIZJ3 != null) {
                interfaceC304590Bq2LIZJ3.LIZ(this);
            }
            InterfaceC304590Bq2 interfaceC304590Bq2LIZJ4 = LIZJ();
            if (interfaceC304590Bq2LIZJ4 == null) {
                return;
            }
            if (str == null) {
                str = "";
            }
            interfaceC304590Bq2LIZJ4.LJIIIIZZ(str);
            return;
        }
        if (!C309430Bxq.LJIIL() && !C309430Bxq.LJJJJLI()) {
            C0C0L c0c0l2 = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate2 = TalkRoomOperate.UNSILENCE;
            c0c0l2.getClass();
            C0C0L.LIZ(talkRoomOperate2);
            return;
        }
        C0C3E c0c3eLIZ7 = C292570BSa.LIZ();
        if (c0c3eLIZ7 != null && c0c3eLIZ7.oh()) {
            if (C309430Bxq.LJIIL()) {
                InterfaceC309910Byc.n2.getClass();
                InterfaceC309910Byc interfaceC309910BycLIZ2 = C313420CAf.LIZ();
                if (interfaceC309910BycLIZ2 == null) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                interfaceC309910BycLIZ2.X(str, false, null);
                return;
            }
            if (!C309430Bxq.LJJJJLI()) {
                return;
            }
            InterfaceC297550Beg.U3.getClass();
            InterfaceC297550Beg interfaceC297550BegLIZ2 = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ2 == null) {
                return;
            }
            if (str == null) {
                str = "";
            }
            interfaceC297550BegLIZ2.R2(str, null);
            return;
        }
        C0C3E c0c3eLIZ8 = C292570BSa.LIZ();
        if (c0c3eLIZ8 == null || !c0c3eLIZ8.Qg()) {
            return;
        }
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ5 = LIZJ();
        if (interfaceC304590Bq2LIZJ5 != null) {
            interfaceC304590Bq2LIZJ5.LIZ(this);
        }
        InterfaceC304590Bq2 interfaceC304590Bq2LIZJ6 = LIZJ();
        if (interfaceC304590Bq2LIZJ6 == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        interfaceC304590Bq2LIZJ6.LJI(str, new C0CB2() { // from class: X.0BqB
            @Override // X.C0CB2
            public final void onSuccess() {
            }

            @Override // X.C0CB2
            public final void onError(Throwable th) {
                if (th instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) th;
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(apiServerException.getPrompt())) {
                        ToastUtil.centerToast(apiServerException.getPrompt());
                    }
                }
            }
        });
    }
}
