package Y;

import X.AbstractC1638210sci;
import X.AbstractC1647960ssR;
import X.AbstractC1649500suv;
import X.AbstractC1652650t00;
import X.C040M;
import X.C05BK;
import X.C05BL;
import X.C05C7;
import X.C06AH;
import X.C06EP;
import X.C07F3;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1443580nYn;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1528105ro;
import X.C1579780r6T;
import X.C15979067i;
import X.C1598990rbS;
import X.C1609810rsu;
import X.C1609820rsv;
import X.C1609910rt4;
import X.C1621630sBy;
import X.C1626650sK4;
import X.C1626720sKB;
import X.C1626780sKH;
import X.C1636640saB;
import X.C1637760sbz;
import X.C1638430sd4;
import X.C1638440sd5;
import X.C1638450sd6;
import X.C1638460sd7;
import X.C1639210seK;
import X.C1639220seL;
import X.C1639230seM;
import X.C1639700sf7;
import X.C1640370sgC;
import X.C1640680sgh;
import X.C1644030sm6;
import X.C1644050sm8;
import X.C1644200smN;
import X.C1644220smP;
import X.C1644290smW;
import X.C1644650sn6;
import X.C1644670sn8;
import X.C1646440spz;
import X.C1646490sq4;
import X.C1647680srz;
import X.C1647950ssQ;
import X.C1648240sst;
import X.C1648570stQ;
import X.C1648600stT;
import X.C1648610stU;
import X.C1648810sto;
import X.C1648880stv;
import X.C1648910sty;
import X.C1649330sue;
import X.C1649570sv2;
import X.C1774606qT;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C20936016pX;
import X.C21198317qk;
import X.C2140208Jx;
import X.C2140908Ke;
import X.C2398081InT;
import X.C406290Fpg;
import X.C658270Pl8;
import X.InterfaceC15980067j;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1626810sKK;
import X.InterfaceC1638400sd1;
import X.InterfaceC1640540sgT;
import X.InterfaceC1641350shm;
import X.InterfaceC1642270sjG;
import X.InterfaceC1644080smB;
import X.InterfaceC1644390smg;
import X.InterfaceC1644660sn7;
import X.InterfaceC1645360soF;
import X.InterfaceC1647280srL;
import X.InterfaceC1648120ssh;
import X.InterfaceC1648860stt;
import X.InterfaceC1649560sv1;
import X.InterfaceC20867216eR;
import X.InterfaceC20905216kZ;
import X.InterfaceC20938116ps;
import X.ViewOnClickListenerC1648200ssp;
import X.ViewOnClickListenerC1648480stH;
import Y.AConsumerS89S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.profit.privilege.service.PrivilegeFuncService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.ceremony.view.CeremonyBorderWidget;
import com.bytedance.android.livesdk.ceremony.view.CeremonyPrizeNoticeWidget;
import com.bytedance.android.livesdk.ceremony.view.StaticBorderView;
import com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel;
import com.bytedance.android.livesdk.chatroom.InteractionWidgetPosTransformer;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_impl.message.BizAdMsgPanelViewManager;
import com.bytedance.android.livesdk.chatroom.vs_impl.widget.BusinessScreenBarWidget;
import com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog;
import com.bytedance.android.livesdk.gift.biggift.viewModel.BigGiftViewModel;
import com.bytedance.android.livesdk.gift.biggift.viewModel.CurrentState;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftComboView;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel;
import com.bytedance.android.livesdk.gift.fastgift.FastGiftViewV3;
import com.bytedance.android.livesdk.gift.fastgift.PopupGiftDialogFragment;
import com.bytedance.android.livesdk.gift.fastgift.di.FastGiftAnimationCreator;
import com.bytedance.android.livesdk.gift.fastgift.task.FastTaskGiftConfirmDialog;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.EXGaugeLevel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectedStatus;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget;
import com.bytedance.android.livesdk.gift.platform.business.tray.MatchRoomGiftTrayWidget;
import com.bytedance.android.livesdk.gift.platform.business.tray2.VSGiftMessageManager;
import com.bytedance.android.livesdk.gift.platform.core.GiftWidgetKt;
import com.bytedance.android.livesdk.gift.platform.core.manager.PropManager;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.panel.view.FormatGiftDialog;
import com.bytedance.android.livesdk.gift.vs.panel.view.VSGiftDialogFragmentNew;
import com.bytedance.android.livesdk.gift.vs.tray.view.VSGiftTrayWidget;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeDimension;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeScene;
import com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel;
import com.bytedance.android.livesdk.interactivity.barrage.widget.VSLandscapeCarnivalDanmakuWidget;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelInviteButtonWidget;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveAnnieXWidget;
import com.bytedance.android.livesdk.interactivity.interactive.episode.EpisodeInteractiveWidget;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.imagepicker.LikeEggImagePickerDialog;
import com.bytedance.android.livesdk.interactivity.zdanmaku.widget.LandscapeZDanmakuWidget;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.android.livesdk.message.model.ITaskRewardToastMessage;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.utils.landscape.LandscapeNewStyleUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.uicomponent.toast.UIToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.scene.Scene;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public class AObjectS169S0100000_32 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
            case 51:
                onChanged$51(this, obj);
                break;
            case 52:
                onChanged$52(this, obj);
                break;
            case 53:
                onChanged$53(this, obj);
                break;
            case 54:
                onChanged$54(this, obj);
                break;
            case 55:
                onChanged$55(this, obj);
                break;
            case 56:
                onChanged$56(this, obj);
                break;
            case 57:
                onChanged$57(this, obj);
                break;
            case 58:
                onChanged$58(this, obj);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onChanged$59(this, obj);
                break;
            case 60:
                onChanged$60(this, obj);
                break;
            case 61:
                onChanged$61(this, obj);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onChanged$62(this, obj);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onChanged$63(this, obj);
                break;
            case 64:
                onChanged$64(this, obj);
                break;
        }
    }

    public static final void onChanged$10(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((BusinessScreenBarWidget) aObjectS169S0100000_32.l0).Jg();
    }

    public static final void onChanged$51(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((C1598990rbS) aObjectS169S0100000_32.l0).LJIIJJI();
    }

    public static final void onChanged$9(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((BizAdMsgPanelViewManager) aObjectS169S0100000_32.l0).LJIIIIZZ();
    }

    public AObjectS169S0100000_32(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$21(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((C1647680srz) aObjectS169S0100000_32.l0).LIZ((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$22(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((C1647680srz) aObjectS169S0100000_32.l0).LIZ((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$23(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((C1647680srz) aObjectS169S0100000_32.l0).LIZ((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$24(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((C1647680srz) aObjectS169S0100000_32.l0).LIZ((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$31(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        BaseVideoGiftWidget baseVideoGiftWidget;
        IAssetMessage iAssetMessage = (IAssetMessage) obj;
        if (iAssetMessage != null && (baseVideoGiftWidget = ((GiftWidgetKt) aObjectS169S0100000_32.l0).g) != null) {
            baseVideoGiftWidget.Ih(iAssetMessage);
        }
    }

    public static final void onChanged$32(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        BaseVideoGiftWidget baseVideoGiftWidget;
        IAssetEffectUtilMessage iAssetEffectUtilMessage = (IAssetEffectUtilMessage) obj;
        if (iAssetEffectUtilMessage != null && (baseVideoGiftWidget = ((GiftWidgetKt) aObjectS169S0100000_32.l0).g) != null) {
            baseVideoGiftWidget.Jh(iAssetEffectUtilMessage);
        }
    }

    public static final void onChanged$33(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        InterfaceC1640540sgT interfaceC1640540sgT;
        IGiftMessage iGiftMessage = (IGiftMessage) obj;
        if (iGiftMessage != null && (interfaceC1640540sgT = ((GiftWidgetKt) aObjectS169S0100000_32.l0).h) != null) {
            interfaceC1640540sgT.L5(iGiftMessage);
        }
    }

    public static final void onChanged$34(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        GiftTrayWidget giftTrayWidget;
        IGiftMessage iGiftMessage = (IGiftMessage) obj;
        if (iGiftMessage != null && (giftTrayWidget = ((GiftWidgetKt) aObjectS169S0100000_32.l0).i) != null) {
            giftTrayWidget.L5(iGiftMessage);
        }
    }

    public static final void onChanged$35(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        BaseVideoGiftWidget baseVideoGiftWidget;
        IGiftMessage iGiftMessage = (IGiftMessage) obj;
        if (iGiftMessage != null && (baseVideoGiftWidget = ((GiftWidgetKt) aObjectS169S0100000_32.l0).g) != null) {
            baseVideoGiftWidget.Mh(iGiftMessage);
        }
    }

    public static final void onChanged$36(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        BaseVideoGiftWidget baseVideoGiftWidget;
        ILightGiftMessage iLightGiftMessage = (ILightGiftMessage) obj;
        if (iLightGiftMessage != null && (baseVideoGiftWidget = ((GiftWidgetKt) aObjectS169S0100000_32.l0).g) != null) {
            baseVideoGiftWidget.Kh(iLightGiftMessage);
        }
    }

    public static final void onChanged$37(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1639700sf7 c1639700sf7 = (C1639700sf7) obj;
        BaseVideoGiftWidget baseVideoGiftWidget = ((GiftWidgetKt) aObjectS169S0100000_32.l0).g;
        if (baseVideoGiftWidget != null) {
            baseVideoGiftWidget.Hh(c1639700sf7);
        }
    }

    public static final void onChanged$39(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((FormatGiftDialog) aObjectS169S0100000_32.l0).handleState((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$4(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((CeremonyPrizeNoticeWidget) aObjectS169S0100000_32.l0).Lg((C1626720sKB) obj);
    }

    public static final void onChanged$40(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((FormatGiftDialog) aObjectS169S0100000_32.l0).handleState((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$41(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((FormatGiftDialog) aObjectS169S0100000_32.l0).handleState((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$42(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((ViewOnClickListenerC1648480stH) aObjectS169S0100000_32.l0).Jg((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$43(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((ViewOnClickListenerC1648480stH) aObjectS169S0100000_32.l0).Jg((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$44(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((ViewOnClickListenerC1648480stH) aObjectS169S0100000_32.l0).Jg((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$45(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((VSGiftDialogFragmentNew) aObjectS169S0100000_32.l0).handleState((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$46(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((VSGiftDialogFragmentNew) aObjectS169S0100000_32.l0).handleState((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$47(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((VSGiftDialogFragmentNew) aObjectS169S0100000_32.l0).handleState((InterfaceC1648120ssh) obj);
    }

    public static final void onChanged$53(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ChatChannelInviteButtonWidget chatChannelInviteButtonWidget = (ChatChannelInviteButtonWidget) aObjectS169S0100000_32.l0;
        chatChannelInviteButtonWidget.Kg(chatChannelInviteButtonWidget.contentView);
    }

    public static final void onChanged$61(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ArrayList<String> arrayList = (ArrayList) obj;
        LikeEggImagePickerDialog likeEggImagePickerDialog = (LikeEggImagePickerDialog) aObjectS169S0100000_32.l0;
        likeEggImagePickerDialog.isImageLoading = false;
        if (arrayList != null) {
            likeEggImagePickerDialog.updateImages(arrayList);
        }
    }

    public static final void onChanged$0(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS169S0100000_32.l0;
        if (obj != null) {
            observableEmitter.onNext(new C1579780r6T(obj));
        } else {
            observableEmitter.onNext(C1443580nYn.LIZ);
        }
    }

    public static final void onChanged$14(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        if (obj != null) {
            ((FastGiftViewV3) aObjectS169S0100000_32.l0).LJII(false, Intrinsics.areEqual(obj, Boolean.TRUE));
        }
    }

    public static final void onChanged$17(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        boolean zBooleanValue;
        Boolean bool = (Boolean) obj;
        FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aObjectS169S0100000_32.l0;
        int i = 0;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        View viewLIZ = fastGiftViewV3.LIZ(R.id.kog);
        if (viewLIZ != null) {
            if (!zBooleanValue) {
                i = 8;
            }
            viewLIZ.setVisibility(i);
        }
    }

    public static final void onChanged$26(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ((GiftReceiverRepoService) aObjectS169S0100000_32.l0).LJJIJLIJ(2, ((GiftReceiverRepoService) aObjectS169S0100000_32.l0).LJJIIZI((IBaseUser) obj));
    }

    public static final void onChanged$28(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1640370sgC c1640370sgC;
        if (((Boolean) obj).booleanValue()) {
            VideoGiftView videoGiftView = ((BaseVideoGiftWidget) aObjectS169S0100000_32.l0).e;
            if (videoGiftView != null && (c1640370sgC = videoGiftView.h) != null) {
                c1640370sgC.LIZ();
            }
            ((BaseVideoGiftWidget) aObjectS169S0100000_32.l0).l = false;
        }
    }

    public static final void onChanged$30(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        boolean zAreEqual;
        KVData kVData = (KVData) obj;
        MatchRoomGiftTrayWidget matchRoomGiftTrayWidget = (MatchRoomGiftTrayWidget) aObjectS169S0100000_32.l0;
        if (kVData != null) {
            zAreEqual = Intrinsics.areEqual(kVData.getData(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        matchRoomGiftTrayWidget.s = zAreEqual;
        ((MatchRoomGiftTrayWidget) aObjectS169S0100000_32.l0).vh();
    }

    public static final void onChanged$60(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        Object data;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            data = kVData.getData();
        } else {
            data = null;
        }
        if (data instanceof C06EP) {
            ((PinContainerHighlightProcessor) aObjectS169S0100000_32.l0).LJJIII((C06EP) data);
        }
    }

    public static final void onChanged$7(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1528105ro c1528105ro = (C1528105ro) ((KVData) obj).getData();
        if (c1528105ro != null) {
            ((InteractionWidgetPosTransformer) aObjectS169S0100000_32.l0).LIZ.tp(c1528105ro.LIZ);
        }
    }

    public static final void onChanged$1(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        PrivilegeFuncService privilegeFuncService = (PrivilegeFuncService) aObjectS169S0100000_32.l0;
        ITaskRewardToastMessage iTaskRewardToastMessage = (ITaskRewardToastMessage) obj;
        Intrinsics.checkNotNull(iTaskRewardToastMessage);
        privilegeFuncService.getClass();
        if (iTaskRewardToastMessage.getData() != null) {
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(iTaskRewardToastMessage);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "anyToJSONObject(...)");
            c17ai.sendEventToAllJsBridges("webcast.saas_coin.task_msg", jSONObjectAnyToJSONObject);
        }
    }

    public static final void onChanged$12(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        Map<String, ? extends Object> map = (Map) obj;
        if (map.isEmpty()) {
            ((BigGiftComboDialog) aObjectS169S0100000_32.l0).closeComboTray();
            return;
        }
        FrameLayout frameLayout = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboTrayView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboTrayView");
            frameLayout = null;
        }
        if (frameLayout.getVisibility() == 8) {
            ((BigGiftComboDialog) aObjectS169S0100000_32.l0).openComboTray();
        }
        BigGiftComboDialog bigGiftComboDialog = (BigGiftComboDialog) aObjectS169S0100000_32.l0;
        Intrinsics.checkNotNull(map);
        bigGiftComboDialog.updateLynxRenderData(map);
    }

    public static final void onChanged$2(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        final C1626650sK4 c1626650sK4 = (C1626650sK4) obj;
        CeremonyBorderWidget ceremonyBorderWidget = (CeremonyBorderWidget) aObjectS169S0100000_32.l0;
        C1626780sKH c1626780sKH = ceremonyBorderWidget.f;
        if (c1626780sKH != null) {
            c1626780sKH.LIZLLL();
        }
        Disposable disposable = ceremonyBorderWidget.e;
        if (disposable != null) {
            disposable.dispose();
        }
        if (c1626650sK4 != null) {
            final StaticBorderView staticBorderViewIg = ceremonyBorderWidget.Ig();
            staticBorderViewIg.getClass();
            ImageLoader.LJIIL((SimpleDraweeView) staticBorderViewIg.LIZ(R.id.c_j), c1626650sK4.LIZ.top, null, 300, -1, -1, null, new ImageLoadListenerAdapter() { // from class: X.0sKA
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                    final float fLJJI = C1621630sBy.LJJI() / i;
                    ViewGroup.LayoutParams layoutParams = staticBorderViewIg.LIZ(R.id.c_j).getLayoutParams();
                    layoutParams.width = C1621630sBy.LJJI();
                    layoutParams.height = (int) (i2 * fLJJI);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(staticBorderViewIg.LIZ(R.id.c_j), layoutParams);
                    final StaticBorderView staticBorderView = staticBorderViewIg;
                    final C1626650sK4 c1626650sK42 = c1626650sK4;
                    staticBorderView.getClass();
                    RoomBorderInfo.StaticBorderInfo staticBorderInfo = c1626650sK42.LIZ;
                    final HSImageView hSImageView = (HSImageView) staticBorderView.LIZ(R.id.c_h);
                    staticBorderView.LIZ(R.id.onk);
                    final ImageModel left = staticBorderInfo.left;
                    Intrinsics.checkNotNullExpressionValue(left, "left");
                    Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.06yR
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Integer> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            final HSImageView hSImageView2 = hSImageView;
                            ImageModel imageModel = left;
                            final float f = fLJJI;
                            ImageLoader.LJIIL(hSImageView2, imageModel, null, 300, -1, -1, null, new ImageLoadListenerAdapter() { // from class: X.06yQ
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                                    it.onError(new Throwable());
                                }

                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel2, int i3, int i4, boolean z2) {
                                    ViewGroup.LayoutParams layoutParams2 = hSImageView2.getLayoutParams();
                                    float f2 = f;
                                    layoutParams2.width = (int) (i3 * f2);
                                    layoutParams2.height = (int) (i4 * f2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams2);
                                    it.onComplete();
                                }
                            }, false, false, false);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    final HSImageView hSImageView2 = (HSImageView) staticBorderView.LIZ(R.id.c_i);
                    staticBorderView.LIZ(R.id.v_o_res_0x7f0a9195);
                    final ImageModel right = staticBorderInfo.right;
                    Intrinsics.checkNotNullExpressionValue(right, "right");
                    Observable observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.06yR
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Integer> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            final HSImageView hSImageView22 = hSImageView2;
                            ImageModel imageModel = right;
                            final float f = fLJJI;
                            ImageLoader.LJIIL(hSImageView22, imageModel, null, 300, -1, -1, null, new ImageLoadListenerAdapter() { // from class: X.06yQ
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                                    it.onError(new Throwable());
                                }

                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel2, int i3, int i4, boolean z2) {
                                    ViewGroup.LayoutParams layoutParams2 = hSImageView22.getLayoutParams();
                                    float f2 = f;
                                    layoutParams2.width = (int) (i3 * f2);
                                    layoutParams2.height = (int) (i4 * f2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView22, layoutParams2);
                                    it.onComplete();
                                }
                            }, false, false, false);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                    final HSImageView hSImageView3 = (HSImageView) staticBorderView.LIZ(R.id.c_g);
                    staticBorderView.LIZ(R.id.b5o);
                    final ImageModel bottom = staticBorderInfo.bottom;
                    Intrinsics.checkNotNullExpressionValue(bottom, "bottom");
                    Observable observableCreate3 = Observable.create(new ObservableOnSubscribe() { // from class: X.06yR
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(final ObservableEmitter<Integer> it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            final HSImageView hSImageView22 = hSImageView3;
                            ImageModel imageModel = bottom;
                            final float f = fLJJI;
                            ImageLoader.LJIIL(hSImageView22, imageModel, null, 300, -1, -1, null, new ImageLoadListenerAdapter() { // from class: X.06yQ
                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                                    it.onError(new Throwable());
                                }

                                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                                public final void onLoadSuccess(IImageModel iImageModel2, int i3, int i4, boolean z2) {
                                    ViewGroup.LayoutParams layoutParams2 = hSImageView22.getLayoutParams();
                                    float f2 = f;
                                    layoutParams2.width = (int) (i3 * f2);
                                    layoutParams2.height = (int) (i4 * f2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView22, layoutParams2);
                                    it.onComplete();
                                }
                            }, false, false, false);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
                    Disposable disposable2 = staticBorderView.c;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    staticBorderView.c = Observable.merge(observableCreate, observableCreate2, observableCreate3).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(AFLambdaS390S0000000_32.get$arr$(97), 1), new AConsumerS89S0100000_1(new ALambdaS916S0100000_32(staticBorderView, 151), 1), new Action() { // from class: com.bytedance.android.livesdk.ceremony.view.StaticBorderView$loadOthers$3
                        @Override // io.reactivex.functions.Action
                        public final void run() {
                            staticBorderView.setAlpha(1.0f);
                            staticBorderView.setShow(true);
                            Disposable disposable3 = staticBorderView.b;
                            if (disposable3 != null) {
                                disposable3.dispose();
                            }
                            staticBorderView.b = Observable.timer(c1626650sK42.LIZIZ, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS89S0100000_1(new ALambdaS885S0100000_1(staticBorderView, 12), 1));
                        }
                    });
                }
            }, false, false, false);
        }
    }

    public static final void onChanged$29(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            GiftTrayWidget giftTrayWidget = (GiftTrayWidget) aObjectS169S0100000_32.l0;
            if (bool.booleanValue()) {
                AbstractC1638210sci abstractC1638210sci = giftTrayWidget.c;
                if (abstractC1638210sci != null) {
                    abstractC1638210sci.setAlpha(0.7f);
                    return;
                }
                return;
            }
            AbstractC1638210sci abstractC1638210sci2 = giftTrayWidget.c;
            if (abstractC1638210sci2 == null) {
                return;
            }
            abstractC1638210sci2.setAlpha(1.0f);
        }
    }

    public static final void onChanged$5(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1626720sKB c1626720sKB = (C1626720sKB) obj;
        CeremonyPrizeNoticeWidget ceremonyPrizeNoticeWidget = (CeremonyPrizeNoticeWidget) aObjectS169S0100000_32.l0;
        C1626780sKH c1626780sKH = ceremonyPrizeNoticeWidget.e;
        if (c1626780sKH != null && c1626720sKB != null) {
            FrameLayout frameLayout = (FrameLayout) ceremonyPrizeNoticeWidget.b.getValue();
            Intrinsics.checkNotNullExpressionValue(frameLayout, "access$getPrizeNoticeVideoView(...)");
            ceremonyPrizeNoticeWidget.th(c1626780sKH, frameLayout, c1626720sKB, true, c1626720sKB.e);
        }
    }

    public static final void onChanged$52(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        View view;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            float f = 1.0f;
            if (C07F3.LIZLLL().LIZLLL) {
                if (C06AH.LIZ().LIZLLL() && (view = ((VSLandscapeCarnivalDanmakuWidget) aObjectS169S0100000_32.l0).contentView) != null) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            VSLandscapeCarnivalDanmakuWidget vSLandscapeCarnivalDanmakuWidget = (VSLandscapeCarnivalDanmakuWidget) aObjectS169S0100000_32.l0;
            if (bool.booleanValue()) {
                f = 0.2f;
            }
            View view2 = vSLandscapeCarnivalDanmakuWidget.contentView;
            if (view2 == null) {
                return;
            }
            view2.setAlpha(f);
        }
    }

    public static final void onChanged$62(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        float f;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            if (!C07F3.LIZLLL().LIZLLL) {
                if (bool.booleanValue()) {
                    if (LandscapeNewStyleUtils.LIZIZ()) {
                        f = 0.3f;
                    } else {
                        f = 0.6f;
                    }
                } else if (LandscapeNewStyleUtils.LIZIZ()) {
                    f = 0.7f;
                } else {
                    f = 1.0f;
                }
                ((LandscapeZDanmakuWidget) aObjectS169S0100000_32.l0).vh(f);
            }
        }
    }

    public static final void onChanged$13(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        PopupGiftDialogFragment popupGiftDialogFragment;
        FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aObjectS169S0100000_32.l0;
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && fastGiftViewV3 != null) {
            PopupGiftDialogFragment popupGiftDialogFragment2 = fastGiftViewV3.f6458m;
            if (popupGiftDialogFragment2 != null && popupGiftDialogFragment2.isShowing()) {
                PopupGiftDialogFragment popupGiftDialogFragment3 = fastGiftViewV3.f6458m;
                if (popupGiftDialogFragment3 != null) {
                    popupGiftDialogFragment3.dismissAllowingStateLoss();
                }
                fastGiftViewV3.f6458m = null;
            }
            C1644220smP c1644220smP = PopupGiftDialogFragment.Companion;
            FastGiftViewModel vm = fastGiftViewV3.w;
            c1644220smP.getClass();
            Intrinsics.checkNotNullParameter(vm, "vm");
            PopupGiftDialogFragment popupGiftDialogFragment4 = new PopupGiftDialogFragment();
            popupGiftDialogFragment4.setViewModel(vm);
            fastGiftViewV3.f6458m = popupGiftDialogFragment4;
            Context context = fastGiftViewV3.getContext();
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && (popupGiftDialogFragment = fastGiftViewV3.f6458m) != null) {
                popupGiftDialogFragment.show(supportFragmentManager, "PopupGiftDialogFragment");
            }
        }
    }

    public static final void onChanged$16(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        Long l;
        IRoom iRoom;
        if (((Boolean) obj).booleanValue()) {
            FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aObjectS169S0100000_32.l0;
            fastGiftViewV3.getClass();
            if (C1644030sm6.LIZ() && (l = fastGiftViewV3.f6459t) != null) {
                long jLongValue = l.longValue();
                DataCenter dataCenter = fastGiftViewV3.x;
                if (dataCenter != null) {
                    iRoom = (IRoom) dataCenter.get("data_room", (String) null);
                } else {
                    iRoom = null;
                }
                boolean z = false;
                if (!fastGiftViewV3.w.Zk1() && (iRoom == null || !iRoom.isMediaRoom())) {
                    z = true;
                }
                fastGiftViewV3.LJFF(jLongValue, iRoom, z);
                fastGiftViewV3.f6459t = null;
            }
        }
    }

    public static final void onChanged$25(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        List<InterfaceC1648860stt> listLIZ;
        List<InterfaceC1648860stt> listLIZ2;
        InterfaceC1648120ssh interfaceC1648120ssh = (InterfaceC1648120ssh) obj;
        ((C1648810sto) aObjectS169S0100000_32.l0).getClass();
        if (interfaceC1648120ssh instanceof C2398081InT) {
            C2398081InT c2398081InT = (C2398081InT) interfaceC1648120ssh;
            if (c2398081InT.LIZIZ != null) {
                InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
                if (interfaceC1641350shmLIZJ != null && (listLIZ2 = interfaceC1641350shmLIZJ.LIZ()) != null) {
                    for (InterfaceC1648860stt interfaceC1648860stt : listLIZ2) {
                        if (interfaceC1648860stt != null) {
                            interfaceC1648860stt.LJIIIIZZ(c2398081InT.LIZIZ, SelectedStatus.CLICK, null);
                        }
                    }
                    return;
                }
                return;
            }
            InterfaceC1641350shm interfaceC1641350shmLIZJ2 = C1644670sn8.LIZJ(false);
            if (interfaceC1641350shmLIZJ2 != null && (listLIZ = interfaceC1641350shmLIZJ2.LIZ()) != null) {
                for (InterfaceC1648860stt interfaceC1648860stt2 : listLIZ) {
                    if (interfaceC1648860stt2 != null) {
                        interfaceC1648860stt2.LJIIIIZZ(c2398081InT.LIZ, SelectedStatus.CLICK, null);
                    }
                }
            }
        }
    }

    public static final void onChanged$38(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) throws JSONException {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_link_state")) {
            InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
            Integer num = (Integer) ((C1644650sn6) aObjectS169S0100000_32.l0).a.get("data_link_state", (String) 0);
            Intrinsics.checkNotNull(num);
            int iLJIIIZ = interfaceC1644660sn7DO0.LJIIIZ(num.intValue());
            if (((C1644650sn6) aObjectS169S0100000_32.l0).c != iLJIIIZ) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", "live_gift_common_interactive_scene_change");
                jSONObject.put("roomScene", C1644650sn6.LIZIZ());
                jSONObject.put("interactiveScene", iLJIIIZ);
                ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
            }
            ((C1644650sn6) aObjectS169S0100000_32.l0).c = iLJIIIZ;
        }
    }

    public static final void onChanged$50(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        VSGiftTrayWidget vSGiftTrayWidget = (VSGiftTrayWidget) aObjectS169S0100000_32.l0;
        vSGiftTrayWidget.getClass();
        if (Intrinsics.areEqual(obj, C1639220seL.LIZ)) {
            C1637760sbz c1637760sbz = vSGiftTrayWidget.c;
            if (c1637760sbz != null) {
                c1637760sbz.LIZLLL();
                c1637760sbz.i = null;
                c1637760sbz.j = null;
                Disposable disposable = c1637760sbz.e;
                if (disposable != null) {
                    disposable.dispose();
                }
                c1637760sbz.e = null;
                c1637760sbz.f = true;
                c1637760sbz.getGiftIconAnimationView().LIZJ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(vSGiftTrayWidget.Ig(), c1637760sbz);
            }
            vSGiftTrayWidget.c = null;
            Disposable disposable2 = vSGiftTrayWidget.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            vSGiftTrayWidget.g = Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(CameraPositionSearchWaitTime.DEFAULT), 251));
        } else {
            Disposable disposable3 = vSGiftTrayWidget.g;
            if (disposable3 != null) {
                disposable3.dispose();
            }
        }
        vSGiftTrayWidget.Jg().getClass();
        Lazy<VSGiftMessageManager> lazy = VSGiftMessageManager.LJ;
        C1638440sd5.LIZ().LIZJ(1);
    }

    public static final void onChanged$54(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DataCenter dataCenter = ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            return;
        }
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper = ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).b;
        if (liveInteractiveAnnieXHelper != null) {
            liveInteractiveAnnieXHelper.r = zBooleanValue;
        }
        if (zBooleanValue) {
            if (liveInteractiveAnnieXHelper == null || liveInteractiveAnnieXHelper.p != 1) {
                return;
            }
            C1636640saB.LIZ("setHybridComponentGone, cuz match LandDialog show");
            ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).b.LJIILJJIL(true);
            return;
        }
        if (zBooleanValue) {
            return;
        }
        C1636640saB.LIZ("setHybridComponentVisible, cuz match LandDialog hide");
        ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).th();
    }

    public static final void onChanged$55(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper;
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        Object data = t2.getData();
        DataCenter dataCenter = ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).dataCenter;
        if (dataCenter != null && !DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            return;
        }
        if (Intrinsics.areEqual(data, Boolean.FALSE) && (liveInteractiveAnnieXHelper = ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).b) != null && liveInteractiveAnnieXHelper.p == 1) {
            C1636640saB.LIZ("setHybridComponentGone, cuz match Tab change from Chat to other");
            LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper2 = ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).b;
            if (liveInteractiveAnnieXHelper2 == null) {
                return;
            }
            liveInteractiveAnnieXHelper2.LJIILJJIL(true);
            return;
        }
        if (!Intrinsics.areEqual(data, Boolean.TRUE)) {
            return;
        }
        C1636640saB.LIZ("setHybridComponentVisible, cuz match Tab change to Chat");
        ((EpisodeInteractiveAnnieXWidget) aObjectS169S0100000_32.l0).th();
    }

    public static final void onChanged$56(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        LiveInteractiveHelper liveInteractiveHelper;
        Boolean bool = (Boolean) obj;
        DataCenter dataCenter = ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).dataCenter;
        boolean zBooleanValue = false;
        if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            return;
        }
        LiveInteractiveHelper liveInteractiveHelper2 = ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).b;
        if (liveInteractiveHelper2 != null) {
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            liveInteractiveHelper2.p = zBooleanValue;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && (liveInteractiveHelper = ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).b) != null && liveInteractiveHelper.n == 1) {
            C1636640saB.LIZ("setHybridComponentGone, cuz match LandDialog show");
            ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).b.LJIILJJIL(true);
        } else {
            if (!Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return;
            }
            C1636640saB.LIZ("setHybridComponentVisible, cuz match LandDialog hide");
            ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).th();
        }
    }

    public static final void onChanged$57(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        LiveInteractiveHelper liveInteractiveHelper;
        KVData t2 = (KVData) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        Object data = t2.getData();
        DataCenter dataCenter = ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).dataCenter;
        if (dataCenter != null && !DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            return;
        }
        if (Intrinsics.areEqual(data, Boolean.FALSE) && (liveInteractiveHelper = ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).b) != null && liveInteractiveHelper.n == 1) {
            C1636640saB.LIZ("setHybridComponentGone, cuz match Tab change from Chat to other");
            LiveInteractiveHelper liveInteractiveHelper2 = ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).b;
            if (liveInteractiveHelper2 == null) {
                return;
            }
            liveInteractiveHelper2.LJIILJJIL(true);
            return;
        }
        if (!Intrinsics.areEqual(data, Boolean.TRUE)) {
            return;
        }
        C1636640saB.LIZ("setHybridComponentVisible, cuz match Tab change to Chat");
        ((EpisodeInteractiveWidget) aObjectS169S0100000_32.l0).th();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel$PlatformFlowLikeDegradeLevel[]] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel$Default] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel$PlatformFlowLikeDegradeLevel] */
    public static final void onChanged$58(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ?? r4;
        Integer num = (Integer) obj;
        if (num.intValue() <= ((DiggWidget) aObjectS169S0100000_32.l0).L0.flowLikeDegradeFactorMaxValue) {
            C1609810rsu c1609810rsu = DegradeSceneLevel.PlatformFlowLikeDegradeLevel.Companion;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            c1609810rsu.getClass();
            ?? Values = DegradeSceneLevel.PlatformFlowLikeDegradeLevel.values();
            int length = Values.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    r4 = Values[i];
                    if (r4.getLevel() == iIntValue) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    r4 = DegradeSceneLevel.Default.NONE;
                    break;
                }
            }
            InterfaceC1602690rhQ interfaceC1602690rhQ = ((DiggWidget) aObjectS169S0100000_32.l0).M;
            if (interfaceC1602690rhQ != null) {
                interfaceC1602690rhQ.LIZ(new C1609910rt4(DegradeScene.STRATEGY_PLATFORM_FLOW_LIKE_DEGRADE, r4, DegradeDimension.ROOM), MapsKt__MapsKt.emptyMap());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel$PlatformTapLikeDegradeLevel[]] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel$Default] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel] */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel$PlatformTapLikeDegradeLevel] */
    public static final void onChanged$59(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        ?? r4;
        Integer num = (Integer) obj;
        if (num.intValue() <= ((DiggWidget) aObjectS169S0100000_32.l0).L0.tapLikeDegradeFactorMaxValue) {
            C1609820rsv c1609820rsv = DegradeSceneLevel.PlatformTapLikeDegradeLevel.Companion;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            c1609820rsv.getClass();
            ?? Values = DegradeSceneLevel.PlatformTapLikeDegradeLevel.values();
            int length = Values.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    r4 = Values[i];
                    if (r4.getLevel() == iIntValue) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    r4 = DegradeSceneLevel.Default.NONE;
                    break;
                }
            }
            InterfaceC1602690rhQ interfaceC1602690rhQ = ((DiggWidget) aObjectS169S0100000_32.l0).M;
            if (interfaceC1602690rhQ != null) {
                interfaceC1602690rhQ.LIZ(new C1609910rt4(DegradeScene.STRATEGY_PLATFORM_TAP_LIKE_DEGRADE, r4, DegradeDimension.ROOM), MapsKt__MapsKt.emptyMap());
            }
        }
    }

    public static final void onChanged$11(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        InterfaceC1649560sv1 interfaceC1649560sv1;
        C1648880stv c1648880stv = (C1648880stv) obj;
        if (c1648880stv != null) {
            if (c1648880stv.LIZ == CurrentState.Combo) {
                View view = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mDummy;
                AbstractC1649500suv abstractC1649500suv = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mDummy");
                    view = null;
                }
                UtilityKotlinExtentionsKt.LJIL(view);
                AbstractC1649500suv abstractC1649500suv2 = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboView;
                if (abstractC1649500suv2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    abstractC1649500suv2 = null;
                }
                UtilityKotlinExtentionsKt.LJIL(abstractC1649500suv2);
                AbstractC1649500suv abstractC1649500suv3 = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboView;
                if (abstractC1649500suv3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    abstractC1649500suv3 = null;
                }
                abstractC1649500suv3.setComboCount(c1648880stv.LIZIZ);
                ViewParent viewParent = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboView;
                if (viewParent == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    viewParent = null;
                }
                if ((viewParent instanceof InterfaceC1649560sv1) && (interfaceC1649560sv1 = (InterfaceC1649560sv1) viewParent) != null) {
                    BigGiftViewModel viewModel = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).getViewModel();
                    EXGaugeLevel currentEXGaugeLevel = interfaceC1649560sv1.getCurrentEXGaugeLevel();
                    viewModel.getClass();
                    Intrinsics.checkNotNullParameter(currentEXGaugeLevel, "currentEXGaugeLevel");
                    InterfaceC1645360soF interfaceC1645360soF = viewModel.f;
                    if (interfaceC1645360soF == null || !interfaceC1645360soF.isDisposed()) {
                        NextLiveData<Map<String, Object>> nextLiveData = viewModel.j;
                        Map<String, Object> mapLIZ = BigGiftViewModel.LIZ(null, null, null, null);
                        mapLIZ.put("event", "on_combo");
                        mapLIZ.put("combo_status", Integer.valueOf(currentEXGaugeLevel.getValue()));
                        nextLiveData.setValue(mapLIZ);
                    }
                }
                AbstractC1649500suv abstractC1649500suv4 = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboView;
                if (abstractC1649500suv4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    abstractC1649500suv4 = null;
                }
                final BigGiftComboDialog bigGiftComboDialog = (BigGiftComboDialog) aObjectS169S0100000_32.l0;
                abstractC1649500suv4.LIZIZ(c1648880stv.LIZJ, c1648880stv.LIZIZ, new Runnable() { // from class: X.0suz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayout = bigGiftComboDialog.mComboTrayView;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mComboTrayView");
                            frameLayout = null;
                        }
                        UtilityKotlinExtentionsKt.LJIJI(frameLayout);
                        bigGiftComboDialog.dismiss(BigGiftComboDialog.DismissType.NORMAL);
                    }
                });
                if (((BigGiftComboDialog) aObjectS169S0100000_32.l0).isSupportLongPressCombo()) {
                    AbstractC1649500suv abstractC1649500suv5 = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboView;
                    if (abstractC1649500suv5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    } else {
                        abstractC1649500suv = abstractC1649500suv5;
                    }
                    abstractC1649500suv.LJFF();
                } else {
                    AbstractC1649500suv abstractC1649500suv6 = ((BigGiftComboDialog) aObjectS169S0100000_32.l0).mComboView;
                    if (abstractC1649500suv6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    } else {
                        abstractC1649500suv = abstractC1649500suv6;
                    }
                    abstractC1649500suv.LJI();
                }
                ((BigGiftComboDialog) aObjectS169S0100000_32.l0).handleRepeatSendGift();
                C1648910sty c1648910sty = c1648880stv.LIZLLL;
                if (c1648910sty != null) {
                    ((BigGiftComboDialog) aObjectS169S0100000_32.l0).bindCustomGiftData(c1648910sty);
                }
            }
            if (c1648880stv.LIZ == CurrentState.DisMiss) {
                ((BigGiftComboDialog) aObjectS169S0100000_32.l0).dismiss(BigGiftComboDialog.DismissType.NORMAL);
            }
        }
    }

    public static final void onChanged$3(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        String str;
        C406290Fpg c406290Fpg = (C406290Fpg) obj;
        final CeremonyBorderWidget ceremonyBorderWidget = (CeremonyBorderWidget) aObjectS169S0100000_32.l0;
        ceremonyBorderWidget.Ig().setAlpha(0.0f);
        if (c406290Fpg != null && (str = c406290Fpg.LIZ) != null) {
            Disposable disposable = ceremonyBorderWidget.e;
            if (disposable != null && !disposable.isDisposed()) {
                C1626780sKH c1626780sKH = ceremonyBorderWidget.f;
                if (c1626780sKH != null) {
                    c1626780sKH.LIZLLL();
                }
                Disposable disposable2 = ceremonyBorderWidget.e;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
            }
            C1626780sKH c1626780sKH2 = ceremonyBorderWidget.f;
            if (c1626780sKH2 != null) {
                c1626780sKH2.LJFF = new InterfaceC1626810sKK() { // from class: X.0sKF
                    @Override // X.InterfaceC1626810sKK
                    public final void LIZ(int i, int i2) {
                    }

                    @Override // X.InterfaceC1626810sKK
                    public final void LIZIZ(float f, float f2, float f3, float f4) {
                    }

                    @Override // X.InterfaceC1626810sKK
                    public final boolean needContinueLoop() {
                        return true;
                    }

                    @Override // X.InterfaceC1626810sKK
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC1626810sKK
                    public final void onEnd() {
                        C1626780sKH c1626780sKH3 = ceremonyBorderWidget.f;
                        if (c1626780sKH3 != null) {
                            c1626780sKH3.LIZ();
                        }
                    }

                    @Override // X.InterfaceC1626810sKK
                    public final void onStop() {
                        C1626780sKH c1626780sKH3 = ceremonyBorderWidget.f;
                        if (c1626780sKH3 != null) {
                            c1626780sKH3.LIZ();
                        }
                    }
                };
                Context context = ceremonyBorderWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                Object value = ceremonyBorderWidget.c.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                c1626780sKH2.LIZJ(context, (FrameLayout) value, str, true, null, false, 0L, "default");
            }
            ceremonyBorderWidget.e = Observable.timer(c406290Fpg.LIZIZ + 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(ceremonyBorderWidget, 149), 109), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(96), 109));
        }
    }

    public static final void onChanged$6(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1626720sKB value;
        long j;
        long j2;
        long j3;
        C1626720sKB c1626720sKB = (C1626720sKB) obj;
        CeremonyViewModel ceremonyViewModel = ((CeremonyPrizeNoticeWidget) aObjectS169S0100000_32.l0).a;
        if (ceremonyViewModel != null) {
            value = ceremonyViewModel.f6246m.getValue();
        } else {
            value = null;
        }
        ((CeremonyPrizeNoticeWidget) aObjectS169S0100000_32.l0).getClass();
        if (CeremonyPrizeNoticeWidget.Kg(value, c1626720sKB)) {
            if (value != null) {
                j = value.e;
            } else {
                j = 0;
            }
            if (c1626720sKB != null) {
                j2 = c1626720sKB.e;
            } else {
                j2 = 0;
            }
            if (j < j2) {
                if (value != null) {
                    if (c1626720sKB != null) {
                        j3 = c1626720sKB.e;
                    } else {
                        j3 = 0;
                    }
                    value.e = j3;
                }
                CeremonyViewModel ceremonyViewModel2 = ((CeremonyPrizeNoticeWidget) aObjectS169S0100000_32.l0).a;
                if (ceremonyViewModel2 != null) {
                    ceremonyViewModel2.k.poll();
                    while (ceremonyViewModel2.k.peek() != null) {
                        C1626720sKB c1626720sKBPeek = ceremonyViewModel2.k.peek();
                        Intrinsics.checkNotNull(c1626720sKBPeek);
                        if (c1626720sKBPeek.e <= 0) {
                            break;
                        }
                        C1626720sKB c1626720sKBPeek2 = ceremonyViewModel2.k.peek();
                        Intrinsics.checkNotNull(c1626720sKBPeek2);
                        if (c1626720sKBPeek2.e >= TimeUtil.LIZJ() / 1000) {
                            break;
                        }
                        C1626720sKB c1626720sKBPeek3 = ceremonyViewModel2.k.peek();
                        Intrinsics.checkNotNull(c1626720sKBPeek3);
                        if (!ceremonyViewModel2.cl1(c1626720sKBPeek3.k)) {
                            break;
                        } else {
                            ceremonyViewModel2.k.poll();
                        }
                    }
                    ceremonyViewModel2.l.setValue(ceremonyViewModel2.k.peek());
                }
            }
        }
    }

    public static final void onChanged$63(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C17MI lynxCard;
        C17NE<?> c17neM8;
        if (((Boolean) C1646440spz.LJJJJJL.getValue(null, C1646440spz.LIZ[46])).booleanValue()) {
            C2140908Ke c2140908Ke = ((C1640680sgh) aObjectS169S0100000_32.l0).LIZLLL;
            if (c2140908Ke != null && (lynxCard = c2140908Ke.getLynxCard()) != null && (c17neM8 = lynxCard.m8()) != null) {
                c17neM8.sendJsEvent("H5_webcastNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "live_gift_interactive_scene_change"), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(((C1640680sgh) aObjectS169S0100000_32.l0).LJIIJJI))));
            }
        } else {
            ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "live_gift_interactive_scene_change"), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(((C1640680sgh) aObjectS169S0100000_32.l0).LJIIJJI))));
        }
        C1640680sgh c1640680sgh = (C1640680sgh) aObjectS169S0100000_32.l0;
        c1640680sgh.getClass();
        c1640680sgh.LJIIJJI = C1640680sgh.LIZIZ();
    }

    public static final void onChanged$64(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C17MI lynxCard;
        C17NE<?> c17neM8;
        if (((Boolean) C1646440spz.LJJJJJL.getValue(null, C1646440spz.LIZ[46])).booleanValue()) {
            C2140908Ke c2140908Ke = ((C1640680sgh) aObjectS169S0100000_32.l0).LIZLLL;
            if (c2140908Ke != null && (lynxCard = c2140908Ke.getLynxCard()) != null && (c17neM8 = lynxCard.m8()) != null) {
                c17neM8.sendJsEvent("H5_webcastNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "live_gift_interactive_scene_change"), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(((C1640680sgh) aObjectS169S0100000_32.l0).LJIIJJI))));
            }
        } else {
            ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", MapsKt__MapsKt.mapOf(TuplesKt.to("eventName", "live_gift_interactive_scene_change"), TuplesKt.to(Scene.SCENE_SERVICE, String.valueOf(((C1640680sgh) aObjectS169S0100000_32.l0).LJIIJJI))));
        }
        C1640680sgh c1640680sgh = (C1640680sgh) aObjectS169S0100000_32.l0;
        c1640680sgh.getClass();
        c1640680sgh.LJIIJJI = C1640680sgh.LIZIZ();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$8(Y.AObjectS169S0100000_32 r6, java.lang.Object r7) {
        /*
            com.bytedance.ies.sdk.widgets.KVData r7 = (com.bytedance.ies.sdk.widgets.KVData) r7
            r4 = 0
            if (r7 == 0) goto L13
            java.lang.String r1 = r7.getKey()
            if (r1 == 0) goto L13
            int r0 = r1.hashCode()
            r3 = 0
            switch(r0) {
                case -1357019912: goto L2f;
                case 1060055221: goto L38;
                case 1099626493: goto L59;
                case 1718710183: goto L76;
                default: goto L13;
            }
        L13:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mKVChange"
            r1.append(r0)
            if (r7 == 0) goto L22
            java.lang.String r4 = r7.getKey()
        L22:
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "tag_banner_TOP"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            return
        L2f:
            java.lang.String r0 = "data_pre_show_keyboard"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L40
            goto L13
        L38:
            java.lang.String r0 = "data_keyboard_status"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L13
        L40:
            java.lang.Object r2 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r2 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r2
            X.0s0n r1 = new X.0s0n
            java.lang.Object r0 = r7.getData()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L52
            boolean r3 = r0.booleanValue()
        L52:
            r1.<init>(r3)
            r2.LIZ(r1)
            goto L13
        L59:
            java.lang.String r0 = "cmd_send_H5_roomStatusChange"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L13
            java.lang.Object r3 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r3 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r3
            X.0s0b r2 = new X.0s0b
            java.lang.Object r1 = r7.getData()
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.String r0 = "H5_roomStatusChange"
            r2.<init>(r0, r1)
            r3.LIZ(r2)
            goto L13
        L76:
            java.lang.String r5 = "data_predictor_banner_can_show"
            boolean r0 = r1.equals(r5)
            if (r0 == 0) goto L13
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r0
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.LIZLLL
            r2 = 1
            if (r1 == 0) goto Lb4
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r1.get(r5, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lb4
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lb4
            java.lang.Object r1 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r1 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r1
            X.0s0m r0 = new X.0s0m
            r0.<init>(r3)
            r1.LIZ(r0)
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r0
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.LIZLLL
            if (r2 == 0) goto L13
            java.lang.String r1 = "data_predictor_entrance_can_show"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.lambda$put$1(r1, r0)
            goto L13
        Lb4:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r0 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r0
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto Lcc
            java.lang.Object r1 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r1 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r1
            X.0s0m r0 = new X.0s0m
            r0.<init>(r2)
            r1.LIZ(r0)
            goto L13
        Lcc:
            java.lang.Object r1 = r6.l0
            com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter r1 = (com.bytedance.android.livesdk.chatroom.viewmodule.activity.banner.presenter.TopRightBannerPresenter) r1
            X.0s0m r0 = new X.0s0m
            r0.<init>(r3)
            r1.LIZ(r0)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS169S0100000_32.onChanged$8(Y.AObjectS169S0100000_32, java.lang.Object):void");
    }

    public static final void onChanged$18(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C05BL c05bl;
        String name;
        int diamondCount;
        final int diamondCount2;
        final String str;
        C1644200smN c1644200smN;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            final FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aObjectS169S0100000_32.l0;
            if (fastGiftViewV3.j) {
                final int diamondCount3 = 0;
                if (fastGiftViewV3.w.al1() != null) {
                    Dialog dialog = fastGiftViewV3.l;
                    if (dialog != null && dialog.isShowing()) {
                        return;
                    }
                    IGift iGiftAl1 = fastGiftViewV3.w.al1();
                    C1644050sm8 c1644050sm8 = fastGiftViewV3.w.f6455m;
                    String str2 = null;
                    if (c1644050sm8 != null && (c1644200smN = c1644050sm8.LIZLLL) != null) {
                        c05bl = c1644200smN.LIZIZ;
                        if (c05bl != null) {
                            str2 = c05bl.LIZ;
                        }
                    } else {
                        c05bl = null;
                    }
                    final long id = 0;
                    if (!TextUtils.isEmpty(str2)) {
                        if (iGiftAl1 != null) {
                            id = iGiftAl1.getId();
                            diamondCount3 = iGiftAl1.getDiamondCount();
                        }
                        Context context = fastGiftViewV3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new FastTaskGiftConfirmDialog(context, c05bl, new C05BK() { // from class: X.0smc
                            @Override // X.C05BK
                            public final void cancel() {
                                C1644290smW.LIZIZ(diamondCount3, id, "gift_coin_task", "cancel");
                            }

                            @Override // X.C05BK
                            public final void LIZ() {
                                fastGiftViewV3.w.gl1();
                                fastGiftViewV3.w.ll1(Boolean.TRUE);
                                C1644290smW.LIZIZ(diamondCount3, id, "gift_coin_task", "confirm");
                            }
                        }));
                        C1644290smW.LIZJ(diamondCount3, id, "gift_coin_task");
                        return;
                    }
                    Object[] objArr = new Object[3];
                    if (iGiftAl1 == null || (name = iGiftAl1.getName()) == null) {
                        name = "";
                    }
                    objArr[0] = name;
                    if (iGiftAl1 != null) {
                        diamondCount = iGiftAl1.getDiamondCount();
                    } else {
                        diamondCount = 0;
                    }
                    objArr[1] = Integer.valueOf(diamondCount);
                    objArr[2] = LiveCoinConfigUtils.INSTANCE.getCurrency();
                    String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a131, objArr);
                    C1644290smW.LIZ();
                    if (iGiftAl1 != null) {
                        id = iGiftAl1.getId();
                    }
                    if (iGiftAl1 != null) {
                        diamondCount2 = iGiftAl1.getDiamondCount();
                    } else {
                        diamondCount2 = 0;
                    }
                    if (fastGiftViewV3.w.el1()) {
                        str = "money_change";
                    } else {
                        str = "gift_change";
                    }
                    C1644290smW.LIZJ(diamondCount2, id, str);
                    C2140208Jx c2140208Jx = new C2140208Jx(fastGiftViewV3.getContext());
                    c2140208Jx.setTitle(strLJJIIJ);
                    C1774606qT.LIZIZ().LIZ();
                    InterfaceC1644390smg interfaceC1644390smg = (InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class);
                    Context context2 = fastGiftViewV3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    C1649570sv2 c1649570sv2Uv = interfaceC1644390smg.Uv(6, context2);
                    c1649570sv2Uv.LIZLLL(c2140208Jx);
                    c1649570sv2Uv.LIZ(0, R.string.__res_0x7f11a138, new DialogInterface.OnClickListener() { // from class: X.0smb
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            fastGiftViewV3.w.gl1();
                            dialogInterface.dismiss();
                            fastGiftViewV3.w.ll1(Boolean.TRUE);
                            C1644290smW.LIZIZ(diamondCount2, id, str, "confirm");
                        }
                    });
                    c1649570sv2Uv.LIZ(1, R.string.__res_0x7f11a12f, new DialogInterface.OnClickListener() { // from class: X.0smd
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                            C1644290smW.LIZIZ(diamondCount2, id, str, "cancel");
                        }
                    });
                    c1649570sv2Uv.LJI(new DialogInterface.OnDismissListener() { // from class: X.0sme
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            C1774606qT.LIZIZ().LIZLLL();
                        }
                    });
                    fastGiftViewV3.l = c1649570sv2Uv.LJIIIZ();
                }
            }
        }
    }

    public static final void onChanged$19(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        String name;
        int diamondCount;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aObjectS169S0100000_32.l0;
            if (fastGiftViewV3.j && fastGiftViewV3.w.al1() != null) {
                Dialog dialog = fastGiftViewV3.l;
                if (dialog != null && dialog.isShowing()) {
                    return;
                }
                C1644290smW.LIZ();
                IGift iGiftAl1 = fastGiftViewV3.w.al1();
                fastGiftViewV3.w.getClass();
                final String componentType = FastGiftViewModel.fl1();
                Intrinsics.checkNotNullParameter(componentType, "componentType");
                HashMap map = new HashMap();
                map.put("component_type", componentType);
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.ROOM);
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_convenient_popup_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    Object[] objArr = new Object[3];
                    if (iGiftAl1 == null || (name = iGiftAl1.getName()) == null) {
                        name = "";
                    }
                    objArr[0] = name;
                    if (iGiftAl1 != null) {
                        diamondCount = iGiftAl1.getDiamondCount();
                    } else {
                        diamondCount = 0;
                    }
                    objArr[1] = Integer.valueOf(diamondCount);
                    objArr[2] = LiveCoinConfigUtils.INSTANCE.getCurrency();
                    String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a131, objArr);
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a133);
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a137);
                    final C05C7 c05c7 = new C05C7(fastGiftViewV3.getContext());
                    c05c7.a.setText(strLJJIII);
                    c05c7.b.setText(strLJJIIJ);
                    c05c7.c.setText(strLJJIII2);
                    C1774606qT.LIZIZ().LIZ();
                    InterfaceC1644390smg interfaceC1644390smg = (InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class);
                    Context context = fastGiftViewV3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1649570sv2 c1649570sv2Uv = interfaceC1644390smg.Uv(6, context);
                    c1649570sv2Uv.LIZLLL(c05c7);
                    c1649570sv2Uv.LIZ(0, R.string.__res_0x7f11a138, new ACListenerS62S1200000_32(c05c7, fastGiftViewV3, componentType, 0));
                    c1649570sv2Uv.LIZ(1, R.string.__res_0x7f11a12f, new DialogInterface.OnClickListener() { // from class: X.0sma
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            String str;
                            dialogInterface.dismiss();
                            String str2 = componentType;
                            if (c05c7.d.isChecked()) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            C1644290smW.LIZLLL(str2, "cancel", str);
                        }
                    });
                    c1649570sv2Uv.LJI(new DialogInterface.OnDismissListener() { // from class: X.0smf
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            C1774606qT.LIZIZ().LIZLLL();
                        }
                    });
                    fastGiftViewV3.l = c1649570sv2Uv.LJIIIZ();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.ArrayList] */
    public static final void onChanged$27(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_online_changed_list")) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Object data = kVData.getData();
            T arrayList = data;
            if (data == null) {
                arrayList = new ArrayList();
            }
            objectRef.element = arrayList;
            InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
            Integer num = (Integer) ((GiftReceiverRepoService) aObjectS169S0100000_32.l0).b.get("data_link_state", (String) 0);
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            interfaceC1644660sn7DO0.LIZ();
            if (interfaceC1644660sn7DO0.LIZIZ(iIntValue, 4)) {
                InterfaceC20905216kZ interfaceC20905216kZ = ((GiftReceiverRepoService) aObjectS169S0100000_32.l0).f;
                Iterable iterable = (Iterable) objectRef.element;
                ?? arrayList2 = new ArrayList();
                for (Object obj2 : iterable) {
                    if (!interfaceC20905216kZ.sd0(((ILinkPlayerInfoBridge) obj2).getInteractId())) {
                        arrayList2.add(obj2);
                    }
                }
                objectRef.element = arrayList2;
            }
            GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) aObjectS169S0100000_32.l0;
            giftReceiverRepoService.LJJIJLIJ(1, giftReceiverRepoService.LIZJ((List) objectRef.element));
            if (((InterfaceC1642270sjG) C658270Pl8.LIZ(InterfaceC1642270sjG.class)).isMicRoom(((GiftReceiverRepoService) aObjectS169S0100000_32.l0).c.k6())) {
                GiftReceiverRepoService giftReceiverRepoService2 = (GiftReceiverRepoService) aObjectS169S0100000_32.l0;
                giftReceiverRepoService2.LJJIJLIJ(5, giftReceiverRepoService2.LJIILL((List) objectRef.element));
                return;
            }
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (Intrinsics.areEqual(key2, "data_link_state")) {
            InterfaceC1644660sn7 interfaceC1644660sn7DO02 = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0();
            Integer num2 = (Integer) ((GiftReceiverRepoService) aObjectS169S0100000_32.l0).b.get("data_link_state", (String) 0);
            Intrinsics.checkNotNull(num2);
            int iIntValue2 = num2.intValue();
            interfaceC1644660sn7DO02.LJFF();
            if (interfaceC1644660sn7DO02.LIZIZ(iIntValue2, 64)) {
                ((GiftReceiverRepoService) aObjectS169S0100000_32.l0).LJIJJ();
                return;
            }
            int iIntValue3 = num2.intValue();
            interfaceC1644660sn7DO02.LIZ();
            if (!interfaceC1644660sn7DO02.LIZIZ(iIntValue3, 4)) {
                return;
            }
            GiftReceiverRepoService giftReceiverRepoService3 = (GiftReceiverRepoService) aObjectS169S0100000_32.l0;
            InterfaceC1647280srL pkService = giftReceiverRepoService3.e.getPkService();
            pkService.LJIIL(giftReceiverRepoService3.l);
            pkService.LJIILJJIL(giftReceiverRepoService3.l);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$48(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1647950ssQ c1647950ssQ;
        InterfaceC1648120ssh interfaceC1648120ssh = (InterfaceC1648120ssh) obj;
        ViewOnClickListenerC1648200ssp viewOnClickListenerC1648200ssp = (ViewOnClickListenerC1648200ssp) aObjectS169S0100000_32.l0;
        viewOnClickListenerC1648200ssp.getClass();
        if (interfaceC1648120ssh != null) {
            if ((interfaceC1648120ssh instanceof C1648600stT) || (interfaceC1648120ssh instanceof C1648610stU)) {
                viewOnClickListenerC1648200ssp.onTabSelected();
                AbstractC1647960ssR abstractC1647960ssR = (AbstractC1647960ssR) interfaceC1648120ssh;
                if ((abstractC1647960ssR instanceof C1648600stT) && (c1647950ssQ = ((C1648600stT) abstractC1647960ssR).LIZ) != null && c1647950ssQ.LIZJ != null && !viewOnClickListenerC1648200ssp.n) {
                    viewOnClickListenerC1648200ssp.n = true;
                    int iIntValue = ((Number) C1646490sq4.LIZLLL.getValue(null, C1646490sq4.LIZ[2])).intValue();
                    if (iIntValue != 0) {
                        if (iIntValue == 1 || iIntValue == 4) {
                            if (PropManager.LIZIZ().LIZ(PropManager.ExpirePropShowType.TOAST)) {
                                UIToastUtil.showTextToast$default(UIToastUtil.LIZ, viewOnClickListenerC1648200ssp.context, R.string.__res_0x7f11a3f6, 0, false, false, 16, (Object) null);
                            }
                            if (PropManager.LIZIZ().LIZ(PropManager.ExpirePropShowType.RED_DOT)) {
                                Iterator it = ((ArrayList) viewOnClickListenerC1648200ssp.k).iterator();
                                while (it.hasNext()) {
                                    C1648240sst c1648240sst = (C1648240sst) it.next();
                                    if (c1648240sst.LIZIZ == 5) {
                                        c1648240sst.LIZJ = true;
                                        viewOnClickListenerC1648200ssp.f3535m = true;
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        PropManager propManagerLIZIZ = PropManager.LIZIZ();
                        propManagerLIZIZ.getClass();
                        if ((System.currentTimeMillis() / 86400000) - (((Number) C1649330sue.LJJLIIIJLJLI.getValue(null, C1649330sue.LIZ[64])).longValue() / 86400000) >= 1) {
                            Iterator it2 = ((ArrayList) propManagerLIZIZ.LIZ).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                IProp iProp = (IProp) it2.next();
                                if (iProp.getNextExpire() > 0 && iProp.getNextExpire() - ((System.currentTimeMillis() / 1000) + iProp.getNowTimeDiff()) < PropManager.LIZLLL) {
                                    C1649330sue.LJJLIIIJLJLI.setValue(null, C1649330sue.LIZ[64], Long.valueOf(System.currentTimeMillis()));
                                    C21198317qk.LIZ(R.string.__res_0x7f11a3f5, 0);
                                    break;
                                }
                            }
                        }
                    }
                    PropManager propManagerLIZIZ2 = PropManager.LIZIZ();
                    propManagerLIZIZ2.getClass();
                    HashSet<Long> hashSetLJIJJLI = C1649330sue.LJIJJLI();
                    Iterator it3 = ((ArrayList) propManagerLIZIZ2.LIZ).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            IProp iProp2 = (IProp) it3.next();
                            if (iProp2.getReddotTip() && !hashSetLJIJJLI.contains(Long.valueOf(iProp2.getId()))) {
                                break;
                            }
                        } else if (C1649330sue.LJJ()) {
                            break;
                        }
                    }
                    Iterator it4 = ((ArrayList) viewOnClickListenerC1648200ssp.k).iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            break;
                        }
                        C1648240sst c1648240sst2 = (C1648240sst) it4.next();
                        if (c1648240sst2.LIZIZ == 5) {
                            c1648240sst2.LIZJ = true;
                            viewOnClickListenerC1648200ssp.f3535m = true;
                            break;
                        }
                    }
                }
            }
            if (interfaceC1648120ssh instanceof C1648570stQ) {
                viewOnClickListenerC1648200ssp.onTabSelected();
            }
            if (interfaceC1648120ssh instanceof AbstractC1652650t00) {
                viewOnClickListenerC1648200ssp.Lg();
            }
        }
    }

    public static final void onChanged$49(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        C1637760sbz c1637760sbz;
        NormalGiftMessage normalGiftMessage = (NormalGiftMessage) obj;
        VSGiftTrayWidget vSGiftTrayWidget = (VSGiftTrayWidget) aObjectS169S0100000_32.l0;
        vSGiftTrayWidget.getClass();
        if (normalGiftMessage != null) {
            boolean z = true;
            if (!normalGiftMessage.p && ((Boolean) vSGiftTrayWidget.d.getValue()).booleanValue() && !GiftUtilsKt.LJIIZILJ()) {
                T value = vSGiftTrayWidget.Jg().d.getValue();
                if (Intrinsics.areEqual(value, C1639220seL.LIZ)) {
                    vSGiftTrayWidget.Jg().Yk1(C1638460sd7.LIZ);
                    C1637760sbz c1637760sbz2 = vSGiftTrayWidget.c;
                    if (c1637760sbz2 == null) {
                        Context context = vSGiftTrayWidget.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        vSGiftTrayWidget.c = new C1637760sbz(context);
                    } else {
                        c1637760sbz2.LIZJ();
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(vSGiftTrayWidget.Ig(), vSGiftTrayWidget.c);
                    int type = normalGiftMessage.w.getType();
                    C1637760sbz c1637760sbz3 = vSGiftTrayWidget.c;
                    if (c1637760sbz3 != null) {
                        if (type == 2 || type == 4) {
                            z = false;
                        }
                        c1637760sbz3.setShowCombo(z);
                    }
                    C1637760sbz c1637760sbz4 = vSGiftTrayWidget.c;
                    if (c1637760sbz4 != null) {
                        c1637760sbz4.setGiftMessage(normalGiftMessage);
                    }
                    C1637760sbz c1637760sbz5 = vSGiftTrayWidget.c;
                    if (c1637760sbz5 != null) {
                        c1637760sbz5.h.LIZLLL(-vSGiftTrayWidget.Ig().getWidth(), 0, c1637760sbz5);
                    }
                    vSGiftTrayWidget.Ig().addView(vSGiftTrayWidget.c);
                    float fLIZJ = C1621630sBy.LIZJ(70.0f);
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1638400sd1 interfaceC1638400sd1 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
                    if (interfaceC1638400sd1 != null) {
                        interfaceC1638400sd1.US(fLIZJ);
                    }
                    C1637760sbz c1637760sbz6 = vSGiftTrayWidget.c;
                    if (c1637760sbz6 != null) {
                        C1638430sd4 c1638430sd4 = vSGiftTrayWidget.i;
                        c1637760sbz6.f = false;
                        c1637760sbz6.i = c1638430sd4;
                        Animator animatorLIZIZ = c1637760sbz6.h.LIZIZ(c1637760sbz6, c1637760sbz6.y);
                        c1637760sbz6.b = animatorLIZIZ;
                        if (animatorLIZIZ != null) {
                            animatorLIZIZ.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if ((!Intrinsics.areEqual(value, C1639230seM.LIZ) && !Intrinsics.areEqual(value, C1639210seK.LIZ)) || (c1637760sbz = vSGiftTrayWidget.c) == null || !C1638450sd6.LIZ(c1637760sbz.d, normalGiftMessage)) {
                    return;
                }
                vSGiftTrayWidget.Jg().Yk1(C1638460sd7.LIZ);
                C1637760sbz c1637760sbz7 = vSGiftTrayWidget.c;
                if (c1637760sbz7 == null) {
                    return;
                }
                c1637760sbz7.LIZIZ(normalGiftMessage.f6519m);
                return;
            }
            vSGiftTrayWidget.Jg().getClass();
            Lazy<VSGiftMessageManager> lazy = VSGiftMessageManager.LJ;
            C1638440sd5.LIZ().LIZJ(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0263 A[PHI: r15
      0x0263: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v4 java.lang.String) binds: [B:16:0x0030, B:18:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$15(Y.AObjectS169S0100000_32 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS169S0100000_32.onChanged$15(Y.AObjectS169S0100000_32, java.lang.Object):void");
    }

    public static final void onChanged$20(AObjectS169S0100000_32 aObjectS169S0100000_32, Object obj) {
        int iIntValue;
        boolean repeat;
        ObjectAnimator objectAnimator;
        Disposable disposable;
        Integer num = (Integer) obj;
        final FastGiftViewV3 fastGiftViewV3 = (FastGiftViewV3) aObjectS169S0100000_32.l0;
        if (num != null && (iIntValue = num.intValue()) != 0) {
            IGift iGiftAl1 = fastGiftViewV3.w.al1();
            if (iGiftAl1 != null) {
                repeat = iGiftAl1.getRepeat();
            } else {
                repeat = false;
            }
            if (!repeat) {
                if (fastGiftViewV3.d == null) {
                    final AFLambdaS330S0000000_32 onAnimationEnd = AFLambdaS330S0000000_32.get$arr$(BuildConfig.VERSION_CODE);
                    Lazy lazy = FastGiftAnimationCreator.LIZ;
                    Intrinsics.checkNotNullParameter(onAnimationEnd, "onAnimationEnd");
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fastGiftViewV3, "scaleX", 1.0f, 1.3f, 1.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(fastGiftViewV3, "scaleY", 1.0f, 1.3f, 1.0f);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.setInterpolator(new LinearInterpolator());
                    animatorSet.setDuration(300L);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new C040M() { // from class: X.0ZSh
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C040M, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            onAnimationEnd.invoke();
                        }
                    });
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    fastGiftViewV3.d = animatorSet;
                }
                AnimatorSet animatorSet2 = fastGiftViewV3.d;
                if (animatorSet2 != null) {
                    animatorSet2.cancel();
                }
                AnimatorSet animatorSet3 = fastGiftViewV3.d;
                if (animatorSet3 != null) {
                    animatorSet3.start();
                    return;
                }
                return;
            }
            if (!fastGiftViewV3.v) {
                fastGiftViewV3.v = true;
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1644080smB interfaceC1644080smB = (InterfaceC1644080smB) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1644080smB.class);
                if (interfaceC1644080smB != null) {
                    interfaceC1644080smB.ld(fastGiftViewV3);
                }
                fastGiftViewV3.n.setVisibility(0);
            }
            ObjectAnimator objectAnimator2 = fastGiftViewV3.c;
            if (objectAnimator2 == null) {
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(fastGiftViewV3.LIZ(R.id.gcv), "progress", 360.0f, 0.0f);
                fastGiftViewV3.c = objectAnimatorOfFloat3;
                if (objectAnimatorOfFloat3 != null) {
                    objectAnimatorOfFloat3.setDuration(fastGiftViewV3.u * 1000);
                }
                ObjectAnimator objectAnimator3 = fastGiftViewV3.c;
                if (objectAnimator3 != null) {
                    TimonTransmit.android_animation_Animator_addListener(objectAnimator3, new C040M() { // from class: X.0smL
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C040M, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View viewLIZ = fastGiftViewV3.LIZ(R.id.gcv);
                            if (viewLIZ != null) {
                                viewLIZ.setVisibility(8);
                            }
                        }
                    });
                }
            } else if (objectAnimator2.isRunning() && (objectAnimator = fastGiftViewV3.c) != null) {
                objectAnimator.cancel();
            }
            View viewLIZ = fastGiftViewV3.LIZ(R.id.gcv);
            if (viewLIZ != null) {
                viewLIZ.setVisibility(0);
            }
            ObjectAnimator objectAnimator4 = fastGiftViewV3.c;
            if (objectAnimator4 != null) {
                objectAnimator4.start();
            }
            if (iIntValue == 1) {
                if (fastGiftViewV3.f == null) {
                    View target = fastGiftViewV3.LIZ(R.id.iay);
                    Lazy lazy2 = FastGiftAnimationCreator.LIZ;
                    Intrinsics.checkNotNullParameter(target, "target");
                    AnimatorSet animatorSet4 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(target, "scaleX", 1.0f, 1.24f);
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(target, "scaleY", 1.0f, 1.24f);
                    objectAnimatorOfFloat4.setDuration(100L);
                    objectAnimatorOfFloat5.setDuration(100L);
                    animatorSet4.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                    fastGiftViewV3.f = animatorSet4;
                }
                AnimatorSet animatorSet5 = fastGiftViewV3.f;
                if (animatorSet5 != null) {
                    animatorSet5.cancel();
                }
                AnimatorSet animatorSet6 = fastGiftViewV3.f;
                if (animatorSet6 != null) {
                    animatorSet6.start();
                }
            } else {
                if (fastGiftViewV3.e == null) {
                    View target2 = fastGiftViewV3.LIZ(R.id.iay);
                    Lazy lazy3 = FastGiftAnimationCreator.LIZ;
                    Intrinsics.checkNotNullParameter(target2, "target");
                    AnimatorSet animatorSet7 = new AnimatorSet();
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(target2, "scaleX", 1.24f, 1.16f);
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(target2, "scaleY", 1.24f, 1.16f);
                    objectAnimatorOfFloat6.setDuration(50L);
                    objectAnimatorOfFloat7.setDuration(50L);
                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(target2, "scaleX", 1.16f, 1.24f);
                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(target2, "scaleY", 1.16f, 1.24f);
                    objectAnimatorOfFloat8.setDuration(100L);
                    objectAnimatorOfFloat9.setDuration(100L);
                    animatorSet7.play(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7).before(objectAnimatorOfFloat8).before(objectAnimatorOfFloat9);
                    fastGiftViewV3.e = animatorSet7;
                }
                AnimatorSet animatorSet8 = fastGiftViewV3.e;
                if (animatorSet8 != null) {
                    animatorSet8.cancel();
                }
                AnimatorSet animatorSet9 = fastGiftViewV3.e;
                if (animatorSet9 != null) {
                    animatorSet9.start();
                }
            }
            if (fastGiftViewV3.h == null) {
                FastGiftComboView target3 = fastGiftViewV3.n;
                Lazy lazy4 = FastGiftAnimationCreator.LIZ;
                Intrinsics.checkNotNullParameter(target3, "target");
                Lazy lazy5 = FastGiftAnimationCreator.LIZJ;
                ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(target3, "translationY", ((Number) FastGiftAnimationCreator.LIZ.getValue()).floatValue(), ((Number) lazy5.getValue()).floatValue());
                Lazy lazy6 = FastGiftAnimationCreator.LIZIZ;
                ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(target3, "translationY", ((Number) lazy5.getValue()).floatValue(), ((Number) lazy6.getValue()).floatValue());
                ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(target3, "translationY", ((Number) lazy6.getValue()).floatValue(), -0.0f);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                objectAnimatorOfFloat10.setDuration(100L);
                objectAnimatorOfFloat11.setDuration(150L);
                valueAnimatorOfFloat.setDuration(550L);
                objectAnimatorOfFloat12.setDuration(200L);
                AnimatorSet animatorSet10 = new AnimatorSet();
                animatorSet10.playSequentially(objectAnimatorOfFloat10, objectAnimatorOfFloat11, valueAnimatorOfFloat, objectAnimatorOfFloat12);
                fastGiftViewV3.h = animatorSet10;
            }
            AnimatorSet animatorSet11 = fastGiftViewV3.h;
            if (animatorSet11 != null) {
                animatorSet11.cancel();
            }
            ((TextView) fastGiftViewV3.n.LIZ(R.id.d83)).setText(String.valueOf(iIntValue));
            AnimatorSet animatorSet12 = fastGiftViewV3.h;
            if (animatorSet12 != null) {
                animatorSet12.start();
            }
            if (fastGiftViewV3.i == null) {
                FastGiftComboView target4 = fastGiftViewV3.n;
                Lazy lazy7 = FastGiftAnimationCreator.LIZ;
                Intrinsics.checkNotNullParameter(target4, "target");
                ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat(target4, "alpha", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat14 = ObjectAnimator.ofFloat(target4, "alpha", 1.0f, 0.0f);
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                objectAnimatorOfFloat13.setDuration(100L);
                objectAnimatorOfFloat14.setDuration(200L);
                valueAnimatorOfFloat2.setDuration(700L);
                AnimatorSet animatorSet13 = new AnimatorSet();
                animatorSet13.playSequentially(objectAnimatorOfFloat13, valueAnimatorOfFloat2, objectAnimatorOfFloat14);
                fastGiftViewV3.i = animatorSet13;
            }
            AnimatorSet animatorSet14 = fastGiftViewV3.i;
            if (animatorSet14 != null) {
                animatorSet14.cancel();
            }
            AnimatorSet animatorSet15 = fastGiftViewV3.i;
            if (animatorSet15 != null) {
                animatorSet15.start();
            }
            Disposable disposable2 = fastGiftViewV3.B;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = fastGiftViewV3.B) != null) {
                disposable.dispose();
            }
            fastGiftViewV3.B = Observable.timer(fastGiftViewV3.u, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(fastGiftViewV3, 281), 183));
            return;
        }
        fastGiftViewV3.getClass();
    }
}
