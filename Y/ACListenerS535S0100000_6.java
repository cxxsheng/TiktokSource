package Y;

import X.AbstractBinderC1450780nkP;
import X.C069R;
import X.C06AV;
import X.C0BEA;
import X.C0BKK;
import X.C0BTM;
import X.C0BZ8;
import X.C0BZN;
import X.C0C0L;
import X.C0C1Y;
import X.C0C5J;
import X.C0C62;
import X.C0C7G;
import X.C0C7K;
import X.C0CC3;
import X.C0CF1;
import X.C1295704vQ;
import X.C1298460jmj;
import X.C1391410mCe;
import X.C1444670naY;
import X.C1450740nkL;
import X.C1634230sWI;
import X.C1713006gX;
import X.C2359291HGy;
import X.C267220ASn;
import X.C274780Aj3;
import X.C285730B1s;
import X.C289910BHu;
import X.C293450BVk;
import X.C294390BZa;
import X.C294400BZb;
import X.C294560BZr;
import X.C297010Bdo;
import X.C297320BeJ;
import X.C297630Beo;
import X.C300290Bj6;
import X.C301360Bkp;
import X.C302690Bmy;
import X.C304340Bpd;
import X.C304610Bq4;
import X.C304780BqL;
import X.C304880BqV;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C311330C2e;
import X.C311420C2n;
import X.C312110C5e;
import X.C312800C7v;
import X.C313420CAf;
import X.C313810CBs;
import X.C313830CBu;
import X.C313870CBy;
import X.C316590CMk;
import X.C648770PQa;
import X.InterfaceC1162204Zt;
import X.InterfaceC1450420njp;
import X.InterfaceC287750B9m;
import X.InterfaceC290620BKn;
import X.InterfaceC290630BKo;
import X.InterfaceC292990BTq;
import X.InterfaceC294550BZq;
import X.InterfaceC295540BbR;
import X.InterfaceC297550Beg;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC312260C5t;
import X.InterfaceC314030CCo;
import X.InterfaceC316670CMs;
import X.InterfaceC918970Zue;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Switch;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgBrowseMirrorFragment;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgMirrorFragment;
import com.bytedance.android.live.broadcast.cover.AutoCoverChooserFragment;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastWindowDialog;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.widget.PreviewLiveInfoLocationWidget;
import com.bytedance.android.live.broadcast.widget.PreviewLocationWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.OpenPanelType;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.interact.audience.dialog.InteractAudienceAnchorKickOutDialog;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.liveinteract.revenue.guestlink.GuestLinkWidget;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkIntegrationPanelDailog;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog;
import com.bytedance.android.live.liveinteract.videotalk.emoji.BaseDynamicEmojiDialog;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.SelfDisciplineContext;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.dialog.SelfDisciplineManagerDialogV2;
import com.bytedance.android.live.liveinteract.videotalk.utils.panel.MultiLinkLynxEmojiPanelActionHandler;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.dialog.LinkInRoomGuestManageDialog;
import com.bytedance.android.live.liveinteract.voicechat.emoji.InteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VideoTalkInteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.emoji.VoiceChatInteractEmojiPanel;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.util.VoiceInteractSceneUtil;
import com.bytedance.android.live.livepkaudience.base.PkGuestLinkManager;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractEmojiPanel;
import com.bytedance.android.live.livepkaudience.emoji.LinkPKGameInteractPanel;
import com.bytedance.android.live.livepkaudience.widget.LinkPkInteractAudienceGuestWidget;
import com.bytedance.android.live.multilink.voicechat.impl.widget.MultiLinkVoiceChatRoomGuestWidget;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.impl.interceptor.DSLimitInterceptor;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.emoji.KtvRoomInteractEmojiPanel;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.widget.KtvRoomGuestWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.guest.RealTimeChorusGuestWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.share.LivePosterApiService;
import com.bytedance.android.livesdk.share.ShareTicketFragment;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdk.widget.crop.CustomEmojiCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftCropFragment;
import com.bytedance.android.livesdk.widget.crop.CustomVipGiftNPCropFragment;
import com.bytedance.android.livesdk.widget.crop.PinchImageView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryLast;
import com.ss.android.ugc.aweme.teen.search.model.TeenSearchHistoryManager;
import com.ss.android.ugc.aweme.teen.search.ui.adapter.TeenSearchHistoryLastDelegate;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackMob$mobDraftFeedbackPopupClick$1;
import com.ss.android.ugc.vcd.migration.AuthHotsoonFragment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes52.dex */
public class ACListenerS535S0100000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$47(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((LinkInRoomGuestManageDialog) aCListenerS535S0100000_6.l0).lambda$wannaDisconnect$2(dialogInterface, i);
    }

    public static final void onClick$48(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((LinkInRoomGuestManageDialog) aCListenerS535S0100000_6.l0).lambda$wannaDisconnect$3(dialogInterface, i);
    }

    public static final void onClick$49(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((LinkInRoomGuestManageDialog) aCListenerS535S0100000_6.l0).lambda$wannaDisconnect$4(dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws JSONException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
            case 15:
                onClick$15(this, dialogInterface, i);
                break;
            case 16:
                onClick$16(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, dialogInterface, i);
                break;
            case 18:
                onClick$18(this, dialogInterface, i);
                break;
            case 19:
                onClick$19(this, dialogInterface, i);
                break;
            case 20:
                onClick$20(this, dialogInterface, i);
                break;
            case 21:
                onClick$21(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, dialogInterface, i);
                break;
            case 24:
                onClick$24(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, dialogInterface, i);
                break;
            case 26:
                onClick$26(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, dialogInterface, i);
                break;
            case 28:
                onClick$28(this, dialogInterface, i);
                break;
            case 29:
                onClick$29(this, dialogInterface, i);
                break;
            case 30:
                onClick$30(this, dialogInterface, i);
                break;
            case 31:
                onClick$31(this, dialogInterface, i);
                break;
            case 32:
                onClick$32(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, dialogInterface, i);
                break;
            case 40:
                onClick$40(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, dialogInterface, i);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, dialogInterface, i);
                break;
            case 48:
                onClick$48(this, dialogInterface, i);
                break;
            case 49:
                onClick$49(this, dialogInterface, i);
                break;
            case 50:
                onClick$50(this, dialogInterface, i);
                break;
            case 51:
                onClick$51(this, dialogInterface, i);
                break;
            case 52:
                onClick$52(this, dialogInterface, i);
                break;
            case 53:
                onClick$53(this, dialogInterface, i);
                break;
            case 54:
                onClick$54(this, dialogInterface, i);
                break;
            case 55:
                onClick$55(this, dialogInterface, i);
                break;
            case 56:
                onClick$56(this, dialogInterface, i);
                break;
            case 57:
                onClick$57(this, dialogInterface, i);
                break;
            case 58:
                onClick$58(this, dialogInterface, i);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, dialogInterface, i);
                break;
            case 60:
                onClick$60(this, dialogInterface, i);
                break;
            case 61:
                onClick$61(this, dialogInterface, i);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, dialogInterface, i);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, dialogInterface, i);
                break;
            case 64:
                onClick$64(this, dialogInterface, i);
                break;
            case 65:
                onClick$65(this, dialogInterface, i);
                break;
            case 66:
                onClick$66(this, dialogInterface, i);
                break;
            case 67:
                onClick$67(this, dialogInterface, i);
                break;
            case 68:
                onClick$68(this, dialogInterface, i);
                break;
            case 69:
                onClick$69(this, dialogInterface, i);
                break;
            case 70:
                onClick$70(this, dialogInterface, i);
                break;
            case 71:
                onClick$71(this, dialogInterface, i);
                break;
            case 72:
                onClick$72(this, dialogInterface, i);
                break;
            case 73:
                onClick$73(this, dialogInterface, i);
                break;
            case 74:
                onClick$74(this, dialogInterface, i);
                break;
            case 75:
                onClick$75(this, dialogInterface, i);
                break;
            case 76:
                onClick$76(this, dialogInterface, i);
                break;
            case 77:
                onClick$77(this, dialogInterface, i);
                break;
            case 78:
                onClick$78(this, dialogInterface, i);
                break;
            case 79:
                onClick$79(this, dialogInterface, i);
                break;
            case 80:
                onClick$80(this, dialogInterface, i);
                break;
            case 81:
                onClick$81(this, dialogInterface, i);
                break;
            case 82:
                onClick$82(this, dialogInterface, i);
                break;
            case 83:
                onClick$83(this, dialogInterface, i);
                break;
            case 84:
                onClick$84(this, dialogInterface, i);
                break;
            case 85:
                onClick$85(this, dialogInterface, i);
                break;
            case 86:
                onClick$86(this, dialogInterface, i);
                break;
            case 87:
                onClick$87(this, dialogInterface, i);
                break;
            case 88:
                onClick$88(this, dialogInterface, i);
                break;
            case 89:
                onClick$89(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS535S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C294400BZb) aCListenerS535S0100000_6.l0).EV();
    }

    public static final void onClick$1(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C294400BZb) aCListenerS535S0100000_6.l0).FV();
    }

    public static final void onClick$20(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((InteractAudienceGuestWidget) aCListenerS535S0100000_6.l0).gd("leave_normally");
    }

    public static final void onClick$27(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        LinkPanelUtilKt.LJJIIZ(((VideoTalkSettingFragment) aCListenerS535S0100000_6.l0).r, "cancel");
    }

    public static final void onClick$30(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        LinkPanelUtilKt.LJJIIZ(((VideoTalkSettingFragment) aCListenerS535S0100000_6.l0).r, "cancel");
    }

    public static final void onClick$44(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((InterfaceC287750B9m) aCListenerS535S0100000_6.l0).onFinish();
    }

    public static final void onClick$45(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C300290Bj6) aCListenerS535S0100000_6.l0).LIZ();
    }

    public static final void onClick$55(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        InterfaceC292990BTq interfaceC292990BTq = (InterfaceC292990BTq) aCListenerS535S0100000_6.l0;
        if (interfaceC292990BTq != null) {
            interfaceC292990BTq.LIZ();
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$59(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LinkPkInteractAudienceGuestWidget) aCListenerS535S0100000_6.l0).gd("leave_normally");
    }

    public static final void onClick$6(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        AutoCoverChooserFragment autoCoverChooserFragment = (AutoCoverChooserFragment) aCListenerS535S0100000_6.l0;
        autoCoverChooserFragment.isCheck = true;
        autoCoverChooserFragment.updateAutoCoverSwitchBg();
        dialogInterface.dismiss();
    }

    public static final void onClick$67(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((Function0) ((Ref.ObjectRef) aCListenerS535S0100000_6.l0).element).invoke();
    }

    public static final void onClick$68(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((SingleEmitter) aCListenerS535S0100000_6.l0).onSuccess(Boolean.TRUE);
        dialogInterface.dismiss();
    }

    public static final void onClick$69(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((SingleEmitter) aCListenerS535S0100000_6.l0).onSuccess(Boolean.FALSE);
        dialogInterface.dismiss();
    }

    public static final void onClick$78(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((SingleEmitter) aCListenerS535S0100000_6.l0).onSuccess(Boolean.TRUE);
    }

    public static final void onClick$79(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((SingleEmitter) aCListenerS535S0100000_6.l0).onSuccess(Boolean.FALSE);
    }

    public static final void onClick$81(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        FragmentActivity activity = ((MusicPlaylistBatchManagementFragment) aCListenerS535S0100000_6.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$82(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        InterfaceC290630BKo interfaceC290630BKo = ((C1391410mCe) aCListenerS535S0100000_6.l0).LJFF;
        if (interfaceC290630BKo != null) {
            interfaceC290630BKo.LIZ();
        }
    }

    public static final void onClick$83(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        InterfaceC290620BKn interfaceC290620BKn = ((C1391410mCe) aCListenerS535S0100000_6.l0).LJI;
        if (interfaceC290620BKn != null) {
            interfaceC290620BKn.LIZIZ();
        }
    }

    public static final void onClick$87(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((FragmentActivity) aCListenerS535S0100000_6.l0).finish();
    }

    public static final void onClick$89(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Function1 function1 = (Function1) aCListenerS535S0100000_6.l0;
        if (!(dialogInterface instanceof Dialog)) {
            dialogInterface = null;
        }
        function1.invoke(dialogInterface);
    }

    public static final void onClick$17(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.CHAT_CHANNEL_LINK_HAS_SHOW_LINK_TIPS;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        ((Function0) aCListenerS535S0100000_6.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$18(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicApplyFloatWindowManager) aCListenerS535S0100000_6.l0, 0L, null, false, 6, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$21(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        InteractAudienceGuestWidget interactAudienceGuestWidget = (InteractAudienceGuestWidget) aCListenerS535S0100000_6.l0;
        if (interactAudienceGuestWidget.context != null) {
            interactAudienceGuestWidget.gj(false);
        }
    }

    public static final void onClick$25(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudioTalkSettingFragment) aCListenerS535S0100000_6.l0).EV(), R.id.zm2)).setChecked(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$28(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aCListenerS535S0100000_6.l0).JV(), R.id.zm2)).setChecked(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$29(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((VideoTalkSettingFragment) aCListenerS535S0100000_6.l0).FV();
        ((VideoTalkSettingFragment) aCListenerS535S0100000_6.l0).PV(Boolean.FALSE);
        dialogInterface.dismiss();
    }

    public static final void onClick$32(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ALogger.i("GuestLinkWidget", "applyTalkRoom, onClick negative button");
        LiveDialog liveDialog = ((GuestLinkWidget) aCListenerS535S0100000_6.l0).i;
        if (liveDialog != null) {
            liveDialog.dismiss();
        }
    }

    public static final void onClick$33(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ALogger.i("GuestLinkWidget", "applyTalkRoom, onClick positive button");
        LiveDialog liveDialog = ((GuestLinkWidget) aCListenerS535S0100000_6.l0).i;
        if (liveDialog != null) {
            liveDialog.dismiss();
        }
        ((GuestLinkWidget) aCListenerS535S0100000_6.l0).getClass();
        GuestLinkWidget.Lg();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$34(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS535S0100000_6.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        ALogger.i("GuestLinkMainPageDialogForAudience", "click finishChannel, negative button");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$35(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS535S0100000_6.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        ALogger.i("GuestLinkMainPageDialogForLinker", "click finishChannel, negative button");
    }

    public static final void onClick$36(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Context context = (Context) aCListenerS535S0100000_6.l0;
        if (!C297320BeJ.LIZ()) {
            C297320BeJ.LIZIZ(context, "");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$54(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            interfaceC309820ByTLIZ.finishAudioTalk("link_icon");
        }
        dialogInterface.dismiss();
        Function0 function0 = (Function0) aCListenerS535S0100000_6.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$58(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        PkGuestLinkManager pkGuestLinkManagerBh = ((LinkPkInteractAudienceGuestWidget) aCListenerS535S0100000_6.l0).Bh();
        if (pkGuestLinkManagerBh != null) {
            pkGuestLinkManagerBh.LIZJ();
        }
    }

    public static final void onClick$60(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        LinkPkInteractAudienceGuestWidget linkPkInteractAudienceGuestWidget = (LinkPkInteractAudienceGuestWidget) aCListenerS535S0100000_6.l0;
        if (linkPkInteractAudienceGuestWidget.context != null) {
            linkPkInteractAudienceGuestWidget.Ti(false);
        }
    }

    public static final void onClick$61(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C0C5J c0c5j = (C0C5J) aCListenerS535S0100000_6.l0;
        c0c5j.dataCenter.lambda$put$1("data_room_video_talk_log_open_success_for_enter_from", "chat_room_alert");
        c0c5j.i.LJLJJI(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$64(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DataCenter dataCenter = ((MultiLinkVoiceChatRoomGuestWidget) aCListenerS535S0100000_6.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(9));
        }
    }

    public static final void onClick$7(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        if (((Ref.BooleanRef) aCListenerS535S0100000_6.l0).element) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.BROADCAST_VIDEO_WINDOW_TIPS_DIALOG_NOT_SHOW;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$71(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DataCenter dataCenter = ((KtvRoomGuestWidget) aCListenerS535S0100000_6.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(9));
        }
    }

    public static final void onClick$72(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        DataCenter dataCenter = ((RealTimeChorusGuestWidget) aCListenerS535S0100000_6.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(9));
        }
    }

    public static final void onClick$73(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Map mutableMap;
        dialogInterface.dismiss();
        Map<String, String> map = ((ShareTicketFragment) aCListenerS535S0100000_6.l0).f6908O;
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            mutableMap.put("button_type", "think");
        } else {
            mutableMap = null;
        }
        C285730B1s.LIZ("livesdk_paidlive_get_free_ticket_return_pop_click", mutableMap);
    }

    public static final void onClick$80(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        if (!((FragmentActivity) aCListenerS535S0100000_6.l0).isDestroyed() && !((FragmentActivity) aCListenerS535S0100000_6.l0).isFinishing()) {
            ((FragmentActivity) aCListenerS535S0100000_6.l0).finish();
        }
    }

    public static final void onClick$85(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        CreativeMonitorExperiment.LJII("draft_feedback_popup_click", new DraftFeedbackMob$mobDraftFeedbackPopupClick$1(((Set) aCListenerS535S0100000_6.l0).size(), false));
    }

    public static final void onClick$10(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C1450740nkL c1450740nkL = (C1450740nkL) aCListenerS535S0100000_6.l0;
        c1450740nkL.getClass();
        dialogInterface.dismiss();
        c1450740nkL.dataCenter.lambda$put$1("cmd_finish_broadcast_confirm_click", "");
        C304880BqV.LIZ(0, c1450740nkL.e, "illegal_review_close_live", "");
        C2359291HGy.LIZLLL().sendLog("livesdk_feedback_shield_alert_click_leave_confirm");
    }

    public static final void onClick$15(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        PreviewWidgetContext previewWidgetContextJg = ((C293450BVk) aCListenerS535S0100000_6.l0).Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        map.put("live_type", C1444670naY.LIZJ(value));
        map.put("button", "keep_on");
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_button_click", map, new Object[0]);
    }

    public static final void onClick$19(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LinkmicOnlineFloatWindowManager linkmicOnlineFloatWindowManager = (LinkmicOnlineFloatWindowManager) aCListenerS535S0100000_6.l0;
        linkmicOnlineFloatWindowManager.L = "manual";
        linkmicOnlineFloatWindowManager.LLLLJI();
        ((LinkmicOnlineFloatWindowManager) aCListenerS535S0100000_6.l0).LLJZIJLIL("small_window_close");
        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default((LinkmicOnlineFloatWindowManager) aCListenerS535S0100000_6.l0, 0L, null, false, 6, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        DataCenter dataCenter = (DataCenter) aCListenerS535S0100000_6.l0;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "chat_close_icon");
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
        }
    }

    public static final void onClick$23(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC295540BbR.S3.getClass();
        InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
        if (((C0BZ8) aCListenerS535S0100000_6.l0).l) {
            HashMap map = new HashMap();
            map.put("anchor_action_type", "close");
            MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor_switch", map, IRoom.class);
        }
        if (interfaceC295540BbRLIZ != null) {
            interfaceC295540BbRLIZ.finishInteract("stop_normally");
        }
    }

    public static final void onClick$24(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        String str;
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS535S0100000_6.l0;
        if (LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str = "party";
        } else {
            str = "radio";
        }
        audioTalkSettingFragment.CV(str, "cancel", map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change_popup_click", map, C274780Aj3.class, IRoom.class);
        dialogInterface.dismiss();
    }

    public static final void onClick$26(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        DataCenter dataCenter;
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aCListenerS535S0100000_6.l0;
        audioTalkSettingFragment.getClass();
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).finishAudioTalk("pre_apply") && (dataCenter = audioTalkSettingFragment.l) != null) {
            dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "audience_link_setting");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$3(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        DataCenter dataCenter = (DataCenter) aCListenerS535S0100000_6.l0;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "chat_close_icon");
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
        }
    }

    public static final void onClick$31(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        DataCenter dataCenter = ((C0BTM) aCListenerS535S0100000_6.l0).dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_voice_chat_room_close_page", "link_panel");
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ != null) {
                interfaceC309820ByTLIZ.finishAudioTalk("link_setting_panel");
            }
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                iKtvService.finishAudioTalk();
            }
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$38(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).getDataCenter().lambda$put$1("data_room_video_talk_log_over_for_over_path", "");
        ((Switch) ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).findViewById(R.id.zpk)).setChecked(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$39(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        IBaseUser user;
        String secUid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = ((VideoTalkRoomManageDialog) aCListenerS535S0100000_6.l0).mTargetUser;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (secUid = user.getSecUid()) != null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.Uc(user.getIdString(), secUid);
            }
        }
    }

    public static final void onClick$40(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        IBaseUser user;
        String secUid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = ((VideoTalkRoomManageDialog) aCListenerS535S0100000_6.l0).mTargetUser;
        if (iLinkPlayerInfoBridge != null && (user = iLinkPlayerInfoBridge.getUser()) != null && (secUid = user.getSecUid()) != null) {
            InterfaceC297550Beg.U3.getClass();
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ != null) {
                String idString = user.getIdString();
                if (idString == null) {
                    idString = "";
                }
                interfaceC297550BegLIZ.Z2(idString, secUid);
            }
        }
    }

    public static final void onClick$43(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) throws JSONException {
        dialogInterface.dismiss();
        TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJL(2);
        SelfDisciplineContext.i.getClass();
        C0C1Y c0c1yLJFF = C311330C2e.LJFF();
        if (c0c1yLJFF != null) {
            c0c1yLJFF.setSelfDisciplineStatus(2, "", null);
        }
        ((SelfDisciplineManagerDialogV2) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$46(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            ((ChatMatchViewModel) aCListenerS535S0100000_6.l0).fl1(0, currentRoom, false);
        }
        ((ChatMatchViewModel) aCListenerS535S0100000_6.l0).dl1(false);
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        MultiLinkLynxEmojiPanelActionHandler.a.dismissDialog();
    }

    public static final void onClick$50(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        String secUid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        IBaseUser user = ((VideoTalkInteractEmojiPanel) aCListenerS535S0100000_6.l0).getUserInfo().getUser();
        if (user != null && (secUid = user.getSecUid()) != null) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.Uc(user.getIdString(), secUid);
            }
        }
        ((VideoTalkInteractEmojiPanel) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$51(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        String secUid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        IBaseUser user = ((VideoTalkInteractEmojiPanel) aCListenerS535S0100000_6.l0).getUserInfo().getUser();
        if (user != null && (secUid = user.getSecUid()) != null) {
            InterfaceC297550Beg.U3.getClass();
            InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
            if (interfaceC297550BegLIZ != null) {
                interfaceC297550BegLIZ.Z2(user.getIdString(), secUid);
            }
        }
        ((VideoTalkInteractEmojiPanel) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$53(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C312110C5e c312110C5e = (C312110C5e) ((InterfaceC312260C5t) aCListenerS535S0100000_6.l0);
        c312110C5e.getClass();
        VoiceInteractSceneUtil.LIZ.LJIIIIZZ(c312110C5e.LIZ, ((FragmentActivity) c312110C5e.LIZIZ.context).getSupportFragmentManager(), c312110C5e.LIZIZ.context, null);
        dialogInterface.dismiss();
    }

    public static final void onClick$62(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C0C62 c0c62 = (C0C62) aCListenerS535S0100000_6.l0;
        if (c0c62 != null && c0c62.getOpenPanelType() != null) {
            c0c62.getOpenPanelType().setValue(Integer.valueOf(OpenPanelType.NONE.getValue()));
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$63(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C0C62 c0c62 = (C0C62) aCListenerS535S0100000_6.l0;
        dialogInterface.dismiss();
        if (c0c62 != null && c0c62.getOpenPanelType() != null) {
            c0c62.getOpenPanelType().setValue(Integer.valueOf(OpenPanelType.NONE.getValue()));
        }
    }

    public static final void onClick$65(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C2359291HGy.LIZLLL().sendLog("livesdk_face_verification_popup_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", "confirm")), C274780Aj3.class, Room.class);
        DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
        DSLimitInterceptor.LJII((Activity) aCListenerS535S0100000_6.l0, "recharge");
        dialogInterface.dismiss();
    }

    public static final void onClick$66(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C2359291HGy.LIZLLL().sendLog("livesdk_name_verification_popup_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_type", "confirm")), C274780Aj3.class, Room.class);
        DSLimitInterceptor dSLimitInterceptor = DSLimitInterceptor.LIZ;
        DSLimitInterceptor.LJII((Activity) aCListenerS535S0100000_6.l0, "consume_certifi");
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C304880BqV.LIZ(0, ((C304780BqL) aCListenerS535S0100000_6.l0).f1424t, "broadcast_window_close_live", "");
        ((IInteractService) ServiceManager.getService(IInteractService.class)).getAudioTalkService().P(((IInteractService) ServiceManager.getService(IInteractService.class)).getCurrentScene());
        dialogInterface.dismiss();
    }

    public static final void onClick$86(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        AuthHotsoonFragment authHotsoonFragment = (AuthHotsoonFragment) aCListenerS535S0100000_6.l0;
        Bundle arguments = authHotsoonFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putBoolean("import_followers", false);
        arguments.putInt("next_step", 2);
        FragmentActivity activity = authHotsoonFragment.getActivity();
        if (activity != null) {
            ((C0BEA) ViewModelProviders.of(activity).get(C0BEA.class)).a.postValue(arguments);
        }
    }

    public static final void onClick$88(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent();
        intent.putExtra("show_load_dialog", true);
        intent.putExtra(MiPushMessage.KEY_TITLE, ((Context) aCListenerS535S0100000_6.l0).getString(R.string.__res_0x7f1125cf));
        intent.putExtra("hide_nav_bar", true);
        intent.putExtra("hide_status_bar", true);
        intent.setData(Uri.parse(C304340Bpd.LIZ));
        AppBaseUtils.LIZJ((Context) aCListenerS535S0100000_6.l0, intent);
    }

    public static final void onClick$11(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        dialogInterface.dismiss();
        Pair[] pairArr = new Pair[2];
        PreviewWidgetContext previewWidgetContextIg = ((PreviewLiveInfoLocationWidget) aCListenerS535S0100000_6.l0).Ig();
        if (previewWidgetContextIg != null && (interfaceC1162204ZtGl1 = previewWidgetContextIg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C1444670naY.LIZJ(value));
        pairArr[1] = TuplesKt.to("button", "keep_on");
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_button_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public static final void onClick$12(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        dialogInterface.dismiss();
        ((PreviewLiveInfoLocationWidget) aCListenerS535S0100000_6.l0).wh(false);
        ((PreviewLiveInfoLocationWidget) aCListenerS535S0100000_6.l0).uh(false);
        ((PreviewLiveInfoLocationWidget) aCListenerS535S0100000_6.l0).xh(true);
        Pair[] pairArr = new Pair[2];
        PreviewWidgetContext previewWidgetContextIg = ((PreviewLiveInfoLocationWidget) aCListenerS535S0100000_6.l0).Ig();
        if (previewWidgetContextIg != null && (interfaceC1162204ZtGl1 = previewWidgetContextIg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C1444670naY.LIZJ(value));
        pairArr[1] = TuplesKt.to("button", "off");
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_button_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_END_LIVE_LOCATION_EXPOSURE_COUNT;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0);
    }

    public static final void onClick$13(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        dialogInterface.dismiss();
        Pair[] pairArr = new Pair[2];
        PreviewWidgetContext previewWidgetContextJg = ((PreviewLocationWidget) aCListenerS535S0100000_6.l0).Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C1444670naY.LIZJ(value));
        pairArr[1] = TuplesKt.to("button", "keep_on");
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_button_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public static final void onClick$14(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        dialogInterface.dismiss();
        ((PreviewLocationWidget) aCListenerS535S0100000_6.l0).getClass();
        ((PreviewLocationWidget) aCListenerS535S0100000_6.l0).zh(false);
        ((PreviewLocationWidget) aCListenerS535S0100000_6.l0).Hh(true);
        Pair[] pairArr = new Pair[2];
        PreviewWidgetContext previewWidgetContextJg = ((PreviewLocationWidget) aCListenerS535S0100000_6.l0).Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        pairArr[0] = TuplesKt.to("live_type", C1444670naY.LIZJ(value));
        pairArr[1] = TuplesKt.to("button", "off");
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_button_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        PluginProperty<Integer> pluginProperty = LivePluginProperties.LIVE_END_LIVE_LOCATION_EXPOSURE_COUNT;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0);
    }

    public static final void onClick$16(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        dialogInterface.dismiss();
        C293450BVk c293450BVk = (C293450BVk) aCListenerS535S0100000_6.l0;
        boolean z = !c293450BVk.r;
        c293450BVk.r = z;
        c293450BVk.zh(z);
        HashMap map = new HashMap();
        PreviewWidgetContext previewWidgetContextJg = ((C293450BVk) aCListenerS535S0100000_6.l0).Jg();
        if (previewWidgetContextJg != null && (interfaceC1162204ZtGl1 = previewWidgetContextJg.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        map.put("live_type", C1444670naY.LIZJ(value));
        map.put("button", "off");
        C2359291HGy.LIZLLL().sendLog("location_cancel_page_button_click", map, new Object[0]);
    }

    public static final void onClick$22(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (((InteractAudienceAnchorKickOutDialog) aCListenerS535S0100000_6.l0).isAnchor()) {
            InterfaceC295540BbR.S3.getClass();
            InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
            if (interfaceC295540BbRLIZ != null) {
                interfaceC295540BbRLIZ.kickOut(((InteractAudienceAnchorKickOutDialog) aCListenerS535S0100000_6.l0).getUser().getIdString(), ((InteractAudienceAnchorKickOutDialog) aCListenerS535S0100000_6.l0).getUser().getSecUid(), "");
                return;
            }
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            String secUid = ((InteractAudienceAnchorKickOutDialog) aCListenerS535S0100000_6.l0).getUser().getSecUid();
            if (secUid == null) {
                return;
            }
            InteractAudienceAnchorKickOutDialog interactAudienceAnchorKickOutDialog = (InteractAudienceAnchorKickOutDialog) aCListenerS535S0100000_6.l0;
            C0BZN.R3.getClass();
            C0BZN c0bznLIZ = C294390BZa.LIZ();
            if (c0bznLIZ == null) {
                return;
            }
            c0bznLIZ.kickOut(interactAudienceAnchorKickOutDialog.getUser().getIdString(), secUid, "");
            return;
        }
        ((InteractAudienceAnchorKickOutDialog) aCListenerS535S0100000_6.l0).showAdminExceptionToast(TalkRoomOperate.DISCONNECT);
    }

    public static final void onClick$37(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        ((Switch) ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).findViewById(R.id.zpk)).setChecked(false);
        ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).findViewById(R.id.i72).setVisibility(4);
        ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).findViewById(R.id.i3n).setVisibility(4);
        ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).getDataCenter().lambda$put$1("data_room_video_talk_log_over_for_over_path", "audience_link_setting");
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            interfaceC309910BycLIZ.finishVideoTalk("stop_normally");
        }
        ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).updateIntegrationSetting(false);
        dialogInterface.dismiss();
        ((VideoTalkIntegrationPanelDailog) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$4(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        dialogInterface.dismiss();
        if (C301360Bkp.LIZ.getValue().booleanValue()) {
            if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService2.stopBrowseMirror();
            }
        } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
            iBroadcastService.stopWirelessMirror("old");
        }
        FragmentActivity activity = ((BgBrowseMirrorFragment) aCListenerS535S0100000_6.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_end_confirm");
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_page_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_page", "cast_success")), new Object[0]);
    }

    public static final void onClick$41(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            String str = ((VideoTalkRoomManageDialog) aCListenerS535S0100000_6.l0).requestPage;
            if (Intrinsics.areEqual(str, "seat")) {
                i2 = 201;
            } else if (Intrinsics.areEqual(str, "bottom")) {
                i2 = 202;
            } else {
                i2 = CameraPositionSearchWaitTime.DEFAULT;
            }
            interfaceC309940ByfLIZ.S7(i2, true, true, null);
        }
        TalkRoomLogUtils.LJJIII(((VideoTalkRoomManageDialog) aCListenerS535S0100000_6.l0).requestPage, null);
    }

    public static final void onClick$42(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        if (C302690Bmy.LIZIZ()) {
            ((BaseDynamicEmojiDialog) aCListenerS535S0100000_6.l0).leaveChannelAndShowLinkResult();
        } else {
            C0C7K c0c7k = TalkRoomFeedbackDialog.Companion;
            int iLJ = C309430Bxq.LJ();
            boolean mIsAnchor = ((BaseDynamicEmojiDialog) aCListenerS535S0100000_6.l0).getMIsAnchor();
            String requestPage = ((BaseDynamicEmojiDialog) aCListenerS535S0100000_6.l0).getRequestPage();
            c0c7k.getClass();
            TalkRoomFeedbackDialog talkRoomFeedbackDialogLIZ = C0C7K.LIZ(iLJ, mIsAnchor, requestPage, null, null, null, false, null, null, null);
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(((BaseDynamicEmojiDialog) aCListenerS535S0100000_6.l0).getContext());
            Intrinsics.checkNotNull(fragmentActivityLIZIZ);
            FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            talkRoomFeedbackDialogLIZ.show(supportFragmentManager, TalkRoomFeedbackDialog.TAG);
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((BaseDynamicEmojiDialog) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$52(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((VoiceChatInteractEmojiPanel) aCListenerS535S0100000_6.l0).dismiss();
        if (!((VoiceChatInteractEmojiPanel) aCListenerS535S0100000_6.l0).isAnchor() && !C309430Bxq.LJJJJLI()) {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.DISCONNECT;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
            return;
        }
        IBaseUser targetUser = ((VoiceChatInteractEmojiPanel) aCListenerS535S0100000_6.l0).getTargetUser();
        if (targetUser == null) {
            return;
        }
        IVoiceChatAdminService.Companion.getClass();
        IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
        if (iVoiceChatAdminServiceLIZ == null) {
            return;
        }
        iVoiceChatAdminServiceLIZ.kickOut(targetUser);
    }

    public static final void onClick$56(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        IBaseUser user = ((LinkPKAudienceInteractEmojiPanel) aCListenerS535S0100000_6.l0).getUserInfo().getUser();
        if (user != null) {
            LinkPKAudienceInteractEmojiPanel linkPKAudienceInteractEmojiPanel = (LinkPKAudienceInteractEmojiPanel) aCListenerS535S0100000_6.l0;
            String secUid = user.getSecUid();
            if (secUid != null) {
                if (linkPKAudienceInteractEmojiPanel.isAnchor()) {
                    InterfaceC316670CMs.r2.getClass();
                    InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                    if (interfaceC316670CMsLIZ != null) {
                        interfaceC316670CMsLIZ.kickOut(user.getIdString(), secUid, "");
                    }
                } else if (C267220ASn.LIZLLL()) {
                    InterfaceC294550BZq.q2.getClass();
                    InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
                    if (interfaceC294550BZqLIZ != null) {
                        interfaceC294550BZqLIZ.kickOut(user.getIdString(), secUid, "");
                    }
                }
            }
        }
        ((LinkPKAudienceInteractEmojiPanel) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$57(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        IBaseUser user = ((LinkPKGameInteractPanel) aCListenerS535S0100000_6.l0).getUserInfo().getUser();
        if (user != null) {
            LinkPKGameInteractPanel linkPKGameInteractPanel = (LinkPKGameInteractPanel) aCListenerS535S0100000_6.l0;
            String secUid = user.getSecUid();
            if (secUid != null) {
                if (linkPKGameInteractPanel.isAnchor()) {
                    InterfaceC316670CMs.r2.getClass();
                    InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                    if (interfaceC316670CMsLIZ != null) {
                        interfaceC316670CMsLIZ.kickOut(user.getIdString(), secUid, "");
                    }
                } else if (C267220ASn.LIZLLL()) {
                    InterfaceC294550BZq.q2.getClass();
                    InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
                    if (interfaceC294550BZqLIZ != null) {
                        interfaceC294550BZqLIZ.kickOut(user.getIdString(), secUid, "");
                    }
                }
            }
        }
        ((LinkPKGameInteractPanel) aCListenerS535S0100000_6.l0).dismiss();
    }

    public static final void onClick$70(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((KtvRoomInteractEmojiPanel) aCListenerS535S0100000_6.l0).dismiss();
        if (!((KtvRoomInteractEmojiPanel) aCListenerS535S0100000_6.l0).isAnchor() && !C309430Bxq.LJJJJLI()) {
            C0C0L c0c0l = InteractEmojiPanel.Companion;
            TalkRoomOperate talkRoomOperate = TalkRoomOperate.DISCONNECT;
            c0c0l.getClass();
            C0C0L.LIZ(talkRoomOperate);
            return;
        }
        IBaseUser targetUser = ((KtvRoomInteractEmojiPanel) aCListenerS535S0100000_6.l0).getTargetUser();
        if (targetUser == null) {
            return;
        }
        C311420C2n.c.getClass();
        if (C648770PQa.LJI()) {
            C0CF1.LLLIIIIL.getClass();
            C0CF1 c0cf1LIZ = C0CC3.LIZ();
            if (c0cf1LIZ == null) {
                return;
            }
            c0cf1LIZ.kickOut(targetUser);
            return;
        }
        InterfaceC314030CCo.LJIIIZ.getClass();
        InterfaceC314030CCo interfaceC314030CCoLIZ = C313870CBy.LIZ();
        if (interfaceC314030CCoLIZ == null) {
            return;
        }
        interfaceC314030CCoLIZ.kickOut(targetUser);
    }

    public static final void onClick$75(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C06AV.LIZ(((CustomEmojiCropFragment) aCListenerS535S0100000_6.l0).mRequestPage, true);
        dialogInterface.dismiss();
        if (((CustomEmojiCropFragment) aCListenerS535S0100000_6.l0).isSavingFile()) {
            ToastUtil.centerToast("文件保存中，请耐心等待");
            return;
        }
        PinchImageView mCropImage = ((CustomEmojiCropFragment) aCListenerS535S0100000_6.l0).getMCropImage();
        if (mCropImage == null || mCropImage.getPinchMode() != 0) {
            return;
        }
        ((CustomEmojiCropFragment) aCListenerS535S0100000_6.l0).showSavingLoading();
        Task.callInBackground(new ACallableS393S0100000_6((CustomEmojiCropFragment) aCListenerS535S0100000_6.l0, 5)).continueWith(new AContinuationS693S0100000_49((CustomEmojiCropFragment) aCListenerS535S0100000_6.l0, 1), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onClick$76(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (((CustomVipGiftCropFragment) aCListenerS535S0100000_6.l0).isSavingFile()) {
            ToastUtil.centerToast("文件保存中，请耐心等待");
            return;
        }
        PinchImageView mCropImage = ((CustomVipGiftCropFragment) aCListenerS535S0100000_6.l0).getMCropImage();
        if (mCropImage == null || mCropImage.getPinchMode() != 0) {
            return;
        }
        ((CustomVipGiftCropFragment) aCListenerS535S0100000_6.l0).showSavingLoading();
        Task.callInBackground(new ACallableS393S0100000_6((CustomVipGiftCropFragment) aCListenerS535S0100000_6.l0, 7)).continueWith(new AContinuationS693S0100000_49((CustomVipGiftCropFragment) aCListenerS535S0100000_6.l0, 4), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onClick$77(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (((CustomVipGiftNPCropFragment) aCListenerS535S0100000_6.l0).isSavingFile()) {
            ToastUtil.centerToast("文件保存中，请耐心等待");
            return;
        }
        PinchImageView mCropImage = ((CustomVipGiftNPCropFragment) aCListenerS535S0100000_6.l0).getMCropImage();
        if (mCropImage == null || mCropImage.getPinchMode() != 0) {
            return;
        }
        ((CustomVipGiftNPCropFragment) aCListenerS535S0100000_6.l0).showSavingLoading();
        Task.callInBackground(new ACallableS393S0100000_6((CustomVipGiftNPCropFragment) aCListenerS535S0100000_6.l0, 8)).continueWith(new AContinuationS693S0100000_49((CustomVipGiftNPCropFragment) aCListenerS535S0100000_6.l0, 5), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onClick$84(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        C0BKK c0bkk = ((TeenSearchHistoryLastDelegate.TeenSearchHistoryLastViewHolder) aCListenerS535S0100000_6.l0).a;
        if (c0bkk != null) {
            TeenSearchHistoryManager.LIZ.getClass();
            ((ArrayList) TeenSearchHistoryManager.LIZJ).clear();
            TeenSearchHistoryManager.LIZJ();
            c0bkk.d = TeenSearchHistoryLast.TYPE_NULL;
            c0bkk.b.setValue(TuplesKt.to(TeenSearchHistoryManager.LIZIZ(), c0bkk.d));
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("action_type", "clear_all");
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("search_history", mapBuilder);
        }
    }

    public static final void onClick$5(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        IBroadcastService iBroadcastService;
        IBroadcastService iBroadcastService2;
        dialogInterface.dismiss();
        BgMirrorFragment bgMirrorFragment = (BgMirrorFragment) aCListenerS535S0100000_6.l0;
        if (bgMirrorFragment.k) {
            if (C301360Bkp.LIZ.getValue().booleanValue()) {
                if (LiveFlavorUtils.isDouyin && (iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                    iBroadcastService2.stopWirelessMirror("new");
                }
            } else if (LiveFlavorUtils.isDouyinOnly && (iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class)) != null) {
                iBroadcastService.stopWirelessMirror("old");
            }
        } else {
            AbstractBinderC1450780nkP abstractBinderC1450780nkP = bgMirrorFragment.j;
            if (abstractBinderC1450780nkP != null) {
                abstractBinderC1450780nkP.stopStream(1);
            }
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - ((BgMirrorFragment) aCListenerS535S0100000_6.l0).n);
            ((BgMirrorFragment) aCListenerS535S0100000_6.l0).getClass();
            BgMirrorFragment.xV("wireless_ondisconnect", "self_stop", "old", strValueOf);
        }
        FragmentActivity activity = ((BgMirrorFragment) aCListenerS535S0100000_6.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_end_confirm");
        C2359291HGy.LIZLLL().sendLog("livesdk_wireless_cast_screen_page_close", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("event_page", "cast_success")), new Object[0]);
    }

    public static final void onClick$74(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        Map mutableMap;
        String string;
        String string2;
        dialogInterface.dismiss();
        Map<String, String> map = ((ShareTicketFragment) aCListenerS535S0100000_6.l0).f6908O;
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            mutableMap.put("button_type", "return");
        } else {
            mutableMap = null;
        }
        C285730B1s.LIZ("livesdk_paidlive_get_free_ticket_return_pop_click", mutableMap);
        ShareTicketFragment shareTicketFragment = (ShareTicketFragment) aCListenerS535S0100000_6.l0;
        shareTicketFragment.getClass();
        C1713006gX.LIZLLL().getClass();
        LivePosterApiService livePosterApiService = (LivePosterApiService) LiveClient.get().getService(LivePosterApiService.class);
        if (livePosterApiService != null) {
            shareTicketFragment.HV(true);
            HashMap<String, String> map2 = new HashMap<>();
            Bundle arguments = shareTicketFragment.getArguments();
            String str = "";
            if (arguments == null || (string = arguments.getString("ticketId")) == null) {
                string = "";
            }
            map2.put("id", string);
            map2.put("id_type", ProfileManager.VERSION);
            map2.put("grab_type", shareTicketFragment.xV());
            map2.put("from_user_id", "0");
            Bundle arguments2 = shareTicketFragment.getArguments();
            if (arguments2 != null && (string2 = arguments2.getString("secUid")) != null) {
                str = string2;
            }
            map2.put("from_user_sec_id", str);
            ((InterfaceC918970Zue) livePosterApiService.returnPaidLiveTicket(map2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).as(C1634230sWI.LIZLLL(shareTicketFragment))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(shareTicketFragment, 646), 410), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(shareTicketFragment, 647), 410));
        }
    }

    public static final void onClick$9(ACListenerS535S0100000_6 aCListenerS535S0100000_6, DialogInterface dialogInterface, int i) {
        String str;
        C304780BqL c304780BqL = (C304780BqL) aCListenerS535S0100000_6.l0;
        c304780BqL.getClass();
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(c304780BqL.f1424t.getId()));
        map.put("anchor_id", c304780BqL.f1424t.getOwnerUserIdString());
        map.put("live_type", C0C7G.LIZ(c304780BqL.f1424t.getStreamType()));
        if (c304780BqL.f1424t.isMediaRoom()) {
            str = "media";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("room_layout", str);
        C069R.LIZ(map);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_close_mini_window_live_click", map, new Object[0]);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_BROADCAST_WINDOW_CLICK;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        if (c304780BqL.getContext() != null) {
            InterfaceC1450420njp interfaceC1450420njp = c304780BqL.r;
            if (interfaceC1450420njp != null && !interfaceC1450420njp.broadcastFloatWindowManager().LIZ()) {
                PluginProperty<Long> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_WINDOW_ENABLE_TIME;
                Long lValueOf = Long.valueOf(System.currentTimeMillis());
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, lValueOf);
                ToastUtil.centerToast(R.string.__res_0x7f1191a3);
                Disposable disposable = c304780BqL.o;
                if (disposable != null && !disposable.isDisposed()) {
                    c304780BqL.o.dispose();
                }
                c304780BqL.o = Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS94S0100000_6(c304780BqL, 12), new AConsumerS176S0000000_6(1));
                return;
            }
            LiveBroadcastWindowDialog liveBroadcastWindowDialog = new LiveBroadcastWindowDialog(c304780BqL.getContext());
            liveBroadcastWindowDialog.setCanceledOnTouchOutside(false);
            liveBroadcastWindowDialog.setCancelable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveBroadcastWindowDialog);
        }
    }
}
