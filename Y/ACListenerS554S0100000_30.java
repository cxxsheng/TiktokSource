package Y;

import X.AbstractC1450760nkN;
import X.C1414030mn8;
import X.C1417120ms7;
import X.C1420660mxp;
import X.C1422580n0v;
import X.C1424990n4o;
import X.C1425000n4p;
import X.C1426810n7k;
import X.C1431040nEZ;
import X.C1431860nFt;
import X.C1434230nJi;
import X.C1434790nKc;
import X.C1434810nKe;
import X.C1435400nLb;
import X.C1450730nkK;
import X.C1451060nkr;
import X.C1451910nmE;
import X.C1452010nmO;
import X.C1454530nqS;
import X.C1456890nuG;
import X.C1456910nuI;
import X.C1457430nv8;
import X.C1461520o1j;
import X.C1462070o2c;
import X.C1464610o6i;
import X.C1465310o7q;
import X.C1468070oCI;
import X.C1468740oDN;
import X.C1474650oMu;
import X.C1486680ogJ;
import X.C17PT;
import X.C21063217Nz;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1417290msO;
import X.InterfaceC1430380nDV;
import X.InterfaceC1430390nDW;
import X.InterfaceC1436020nMb;
import X.InterfaceC1436650nNc;
import X.InterfaceC1437160nOR;
import X.InterfaceC1438780nR3;
import X.InterfaceC1460300nzl;
import X.InterfaceC644650PAe;
import X.InterfaceC676600QZb;
import Y.AConsumerS47S0400000_30;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.bridge.ShowModalResultModel;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGameMsgFloatWindow;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.AnchorSubInteractionFragment;
import com.bytedance.android.live.broadcast.dialog.LiveMessagePushDialog;
import com.bytedance.android.live.broadcast.jsb.UpdateReplaySettingMethod;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastStartLiveMonitor;
import com.bytedance.android.live.broadcast.widget.StartLiveWidget;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.openapi.PayMethod;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfRuntime;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameCardService;
import com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog;
import com.bytedance.android.live.broadcastgame.xplay.XplayPanelService;
import com.bytedance.android.live.browser.jsbridge.base.LiveUpdateReplaySettingResultModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustAdapter;
import com.bytedance.android.live.effect.avadjust.LiveColorAdjustFragment;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.base.BeautifyAdjustPercentBar;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyAdapter;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyListFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecLevelSlidingTab;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecondLevelFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyTemplateAdapter;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementActivityV2;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.panel.MiniGameFeaturePanelDialog;
import com.bytedance.android.live.openplatform.impl.minigameanchor.preview.PreviewMiniGameDialogFragment;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ACListenerS554S0100000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$13(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((LiveMessagePushDialog) aCListenerS554S0100000_30.l0).lambda$createPermissionDialog$0(dialogInterface, i);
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
        }
    }

    public ACListenerS554S0100000_30(int i) {
        this.$t = i;
        this.l0 = null;
    }

    public ACListenerS554S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((SingleSubject) aCListenerS554S0100000_30.l0).onSuccess(Boolean.FALSE);
    }

    public static final void onClick$1(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((SingleSubject) aCListenerS554S0100000_30.l0).onSuccess(Boolean.FALSE);
    }

    public static final void onClick$12(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((AnchorSubInteractionFragment) aCListenerS554S0100000_30.l0).mobConfirmPopClick("cancel");
    }

    public static final void onClick$16(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveSwitchButton) aCListenerS554S0100000_30.l0).setChecked(true);
    }

    public static final void onClick$17(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onCancel();
        dialogInterface.dismiss();
    }

    public static final void onClick$18(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onCancel();
        dialogInterface.dismiss();
    }

    public static final void onClick$19(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        C1451910nmE c1451910nmE = (C1451910nmE) aCListenerS554S0100000_30.l0;
        c1451910nmE.k.onClick(dialogInterface, i);
        c1451910nmE.LIZJ(false);
    }

    public static final void onClick$2(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((SingleSubject) aCListenerS554S0100000_30.l0).onSuccess(Boolean.TRUE);
    }

    public static final void onClick$20(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onConfirm();
        dialogInterface.dismiss();
    }

    public static final void onClick$21(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onCancel();
        dialogInterface.dismiss();
    }

    public static final void onClick$22(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        C1451910nmE c1451910nmE = (C1451910nmE) aCListenerS554S0100000_30.l0;
        c1451910nmE.k.onClick(dialogInterface, i);
        c1451910nmE.LIZJ(true);
    }

    public static final void onClick$23(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onConfirm();
        dialogInterface.dismiss();
    }

    public static final void onClick$26(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onConfirm();
        dialogInterface.dismiss();
    }

    public static final void onClick$27(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onCancel();
        dialogInterface.dismiss();
    }

    public static final void onClick$28(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1438780nR3) aCListenerS554S0100000_30.l0).onConfirm();
        dialogInterface.dismiss();
    }

    public static final void onClick$29(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$34(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$35(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$37(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$38(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$40(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) throws JSONException {
        dialogInterface.dismiss();
        ((JSONObject) aCListenerS554S0100000_30.l0).put("isCancel", 1);
    }

    public static final void onClick$41(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) throws JSONException {
        dialogInterface.dismiss();
        ((JSONObject) aCListenerS554S0100000_30.l0).put("isCancel", 0);
    }

    public static final void onClick$42(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) throws JSONException {
        ((C1426810n7k) aCListenerS554S0100000_30.l0).LJIIIIZZ(1);
        dialogInterface.dismiss();
    }

    public static final void onClick$43(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) throws JSONException {
        ((C1426810n7k) aCListenerS554S0100000_30.l0).LJIIIIZZ(0);
        dialogInterface.dismiss();
    }

    public static final void onClick$47(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C1414030mn8) aCListenerS554S0100000_30.l0).finishWithFailure();
    }

    public static final void onClick$52(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$53(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$60(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$61(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$62(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$63(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$64(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$70(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC1460300nzl interfaceC1460300nzl = (InterfaceC1460300nzl) aCListenerS554S0100000_30.l0;
        if (interfaceC1460300nzl != null) {
            interfaceC1460300nzl.onCancelClick();
        }
    }

    public static final void onClick$71(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC1460300nzl interfaceC1460300nzl = (InterfaceC1460300nzl) aCListenerS554S0100000_30.l0;
        if (interfaceC1460300nzl != null) {
            interfaceC1460300nzl.onCancelClick();
        }
    }

    public static final void onClick$72(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$74(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$75(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$76(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$77(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$78(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$79(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Function0 function0 = (Function0) aCListenerS554S0100000_30.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$80(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Function0 function0 = (Function0) aCListenerS554S0100000_30.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$81(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Function0 function0 = (Function0) aCListenerS554S0100000_30.l0;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$83(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$84(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$85(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$86(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
    }

    public static final void onClick$88(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((Function0) aCListenerS554S0100000_30.l0).invoke();
        dialogInterface.dismiss();
    }

    public static final void onClick$11(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((AnchorSubInteractionFragment) aCListenerS554S0100000_30.l0).closeLive();
        dialogInterface.dismiss();
        ((AnchorSubInteractionFragment) aCListenerS554S0100000_30.l0).mobConfirmPopClick("confirm");
    }

    public static final void onClick$14(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        UpdateReplaySettingMethod updateReplaySettingMethod = (UpdateReplaySettingMethod) aCListenerS554S0100000_30.l0;
        LiveUpdateReplaySettingResultModel liveUpdateReplaySettingResultModel = new LiveUpdateReplaySettingResultModel();
        liveUpdateReplaySettingResultModel.LIZ(LiveUpdateReplaySettingResultModel.Code.Failed);
        liveUpdateReplaySettingResultModel.LIZIZ("当前实时回放开关已经打开，用户选择暂不更改");
        updateReplaySettingMethod.finishWithResult(liveUpdateReplaySettingResultModel);
        dialog.dismiss();
    }

    public static final void onClick$25(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveData) ((StartLiveWidgetBase) aCListenerS554S0100000_30.l0).Nh().j.getValue()).postValue(1);
    }

    public static final void onClick$31(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ToastUtil.centerToast("性能测试已结束");
        ((OpenPlatformPerfRuntime) aCListenerS554S0100000_30.l0).LJ();
        ((OpenPlatformPerfRuntime) aCListenerS554S0100000_30.l0).LIZ().LIZ();
        dialogInterface.dismiss();
    }

    public static final void onClick$32(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((TrackMiniGameCardService) ((OPPluginMoreDialog) aCListenerS554S0100000_30.l0).pluginContext.getService(TrackMiniGameCardService.class)).LIZLLL(true);
        dialogInterface.dismiss();
    }

    public static final void onClick$33(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((TrackMiniGameCardService) ((OPPluginMoreDialog) aCListenerS554S0100000_30.l0).pluginContext.getService(TrackMiniGameCardService.class)).LIZJ(true);
    }

    public static final void onClick$39(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((IOpenPlatformAnchorService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).unmount();
        dialogInterface.dismiss();
        ((C1414030mn8) aCListenerS554S0100000_30.l0).finishWithSuccess();
        ToastUtil.centerToast(R.string.__res_0x7f11a86a);
    }

    public static final void onClick$44(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((C1456890nuG) aCListenerS554S0100000_30.l0).finishWithResult(new C1456910nuI("cancel"));
    }

    public static final void onClick$45(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((C1456890nuG) aCListenerS554S0100000_30.l0).finishWithResult(new C1456910nuI("cancel"));
    }

    public static final void onClick$46(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        ((C1456890nuG) aCListenerS554S0100000_30.l0).finishWithResult(new C1456910nuI("confirm"));
    }

    public static final void onClick$56(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ExplainCardSettingDialog explainCardSettingDialog = (ExplainCardSettingDialog) aCListenerS554S0100000_30.l0;
        explainCardSettingDialog.j = true;
        explainCardSettingDialog.Y3().il1();
        dialogInterface.dismiss();
        ((ExplainCardSettingDialog) aCListenerS554S0100000_30.l0).finish();
    }

    public static final void onClick$6(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ShowModalResultModel showModalResultModel = new ShowModalResultModel();
        showModalResultModel.LIZIZ(ShowModalResultModel.Code.Success);
        showModalResultModel.LIZ("cancel");
        ((C1422580n0v) aCListenerS554S0100000_30.l0).finishWithResult(showModalResultModel);
    }

    public static final void onClick$7(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ShowModalResultModel showModalResultModel = new ShowModalResultModel();
        showModalResultModel.LIZIZ(ShowModalResultModel.Code.Success);
        showModalResultModel.LIZ("confirm");
        ((C1422580n0v) aCListenerS554S0100000_30.l0).finishWithResult(showModalResultModel);
    }

    public static final void onClick$73(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ChangeStickerListener listener = ((ChangeStickerEvent) aCListenerS554S0100000_30.l0).getListener();
        if (listener != null) {
            listener.onResult(false, "");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$82(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((C1420660mxp) aCListenerS554S0100000_30.l0).getClass();
        dialogInterface.dismiss();
        C1420660mxp.LIZJ("click", "cancel");
    }

    public static final void onClick$87(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        Function0 function0;
        if (i == -1 && (function0 = (Function0) aCListenerS554S0100000_30.l0) != null) {
            function0.invoke();
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$9(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        C1451060nkr c1451060nkr = (C1451060nkr) aCListenerS554S0100000_30.l0;
        c1451060nkr.getClass();
        dialogInterface.dismiss();
        Disposable disposableLIZ = C1454530nqS.LIZ(c1451060nkr.c, new AObjectS509S0100000_30(c1451060nkr, 0));
        if (disposableLIZ != null) {
            c1451060nkr.h.add(disposableLIZ);
        }
    }

    public static final void onClick$10(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        LiveGameMsgFloatWindow liveGameMsgFloatWindow;
        C1457430nv8 c1457430nv8;
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS554S0100000_30.l0;
        int i2 = C1450730nkK.x1;
        c1450730nkK.getClass();
        dialogInterface.dismiss();
        AbstractC1450760nkN abstractC1450760nkN = c1450730nkK.W;
        if (abstractC1450760nkN != null && (abstractC1450760nkN instanceof C1452010nmO) && (liveGameMsgFloatWindow = ((C1452010nmO) abstractC1450760nkN).D) != null && (c1457430nv8 = liveGameMsgFloatWindow.i) != null) {
            c1457430nv8.LJI(4, null, false);
        }
    }

    public static final void onClick$3(final ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        HashMap map = new HashMap();
        map.put("button_type", "2");
        C21063217Nz.LIZ("livesdk_real_name_unfinished_remind_toast_click", map);
        ((InterfaceC1430390nDW) C1486680ogJ.LIZ(InterfaceC1430390nDW.class)).hQ((Activity) ((AConsumerS47S0400000_30) aCListenerS554S0100000_30.l0).l3, 42201, "", new InterfaceC1430380nDV() { // from class: X.0muT
            @Override // X.InterfaceC1430380nDV
            public final void LIZ() {
                AConsumerS47S0400000_30 aConsumerS47S0400000_30 = (AConsumerS47S0400000_30) this.LIZ.l0;
                ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
            }

            @Override // X.InterfaceC1430380nDV
            public final void onVerifyFail() {
                AConsumerS47S0400000_30 aConsumerS47S0400000_30 = (AConsumerS47S0400000_30) this.LIZ.l0;
                ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
            }

            @Override // X.InterfaceC1430380nDV
            public final void onVerifySuccess() {
                AConsumerS47S0400000_30 aConsumerS47S0400000_30 = (AConsumerS47S0400000_30) this.LIZ.l0;
                ((SingleSubject) aConsumerS47S0400000_30.l0).onSuccess((Map) aConsumerS47S0400000_30.l2);
            }
        }, "wallet_withdraw", "webcast_common", "", null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0mf1] */
    public static final void onClick$4(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((InterfaceC1417290msO) C1486680ogJ.LIZ(InterfaceC1417290msO.class)).id0(((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUserId(), (Activity) ((AConsumerS47S0400000_30) aCListenerS554S0100000_30.l0).l3, new Bundle(), new Object() { // from class: X.0mf1
        });
    }

    public static final void onClick$5(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        OpenPlatformContext openPlatformContextLIZ = ((C1461520o1j) aCListenerS554S0100000_30.l0).getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            String str = ((C1461520o1j) aCListenerS554S0100000_30.l0).b;
            if (str == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushClick(str, "settings", "cancel");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$54(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        ((C1417120ms7) aCListenerS554S0100000_30.l0).LIZJ.invoke();
        HashMap map = new HashMap();
        map.put("verify_type", "underage");
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_verify_popup_click", map, IRoom.class, new C274780Aj3());
        dialogInterface.dismiss();
    }

    public static final void onClick$55(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        C1468740oDN c1468740oDN;
        dialogInterface.dismiss();
        if (((Boolean) ((ExplainCardSettingDialog) aCListenerS554S0100000_30.l0).Y3().o.getValue()).booleanValue()) {
            OpenPlatformContext openPlatformContextLIZ = ((ExplainCardSettingDialog) aCListenerS554S0100000_30.l0).Y3().bl1().LIZ();
            if ((openPlatformContextLIZ instanceof C1468740oDN) && (c1468740oDN = (C1468740oDN) openPlatformContextLIZ) != null) {
                c1468740oDN.LJIILJJIL();
            }
        }
        ((ExplainCardSettingDialog) aCListenerS554S0100000_30.l0).finish();
    }

    public static final void onClick$59(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        String str;
        OpenPlatformContext openPlatformContextLIZ = ((PreviewShelfManagementActivity) aCListenerS554S0100000_30.l0).X3().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((PreviewShelfManagementActivity) aCListenerS554S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushClick(str, "direct_close", "cancel");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$65(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        OpenPlatformContext openPlatformContext = (OpenPlatformContext) aCListenerS554S0100000_30.l0;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            map.put("click_type", "cancel");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_remove_pop_click", map);
        }
    }

    public static final void onClick$67(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        OpenPlatformContext openPlatformContext = ((MiniGameFeaturePanelDialog) aCListenerS554S0100000_30.l0).openPlatformContext;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            map.put("click_type", "cancel");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_remove_pop_click", map);
        }
    }

    public static final void onClick$68(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        OpenPlatformContext openPlatformContext = ((PreviewMiniGameDialogFragment) aCListenerS554S0100000_30.l0).openPlatformContext;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            map.put("click_type", "exit");
            anchorMiniGameAppLogContextService.reportPreviewMgAppLog("livesdk_takepage_mg_remove_pop_click", map);
        }
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0nVZ
        });
    }

    public static final void onClick$69(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        OpenPlatformContext openPlatformContext = ((PreviewMiniGameDialogFragment) aCListenerS554S0100000_30.l0).openPlatformContext;
        if (openPlatformContext != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            map.put("click_type", "cancel");
            anchorMiniGameAppLogContextService.reportPreviewMgAppLog("livesdk_takepage_mg_remove_pop_click", map);
        }
    }

    public static final void onClick$8(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        C1452010nmO c1452010nmO = (C1452010nmO) aCListenerS554S0100000_30.l0;
        c1452010nmO.o = true;
        PermissionUtil.jumpOverlayPermissionPage(c1452010nmO.c);
        if (c1452010nmO.v.b.size() > 0) {
            c1452010nmO.u.postDelayed(new ARunnableS366S0100000_30(dialogInterface, 4), 1000L);
        } else {
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$24(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        LiveBroadcastStartLiveMonitor.LIZJ("SCREEN_SHOT");
        Intent intent = new Intent(((StartLiveWidget) aCListenerS554S0100000_30.l0).getContext(), (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(6));
        intent.addFlags(268435456);
        intent.putExtra("hotsoon.intent.extra.ROOM_CONTINUE", true);
        Context context = ((StartLiveWidget) aCListenerS554S0100000_30.l0).context;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
        ((StartLiveWidget) aCListenerS554S0100000_30.l0).Fh();
        C2359291HGy.LIZLLL().sendLog("screenshot_back_dialog_comfirm");
    }

    public static final void onClick$30(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) throws JSONException {
        PayMethod payMethod = (PayMethod) aCListenerS554S0100000_30.l0;
        OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.PAY_CANCEL;
        payMethod.LJIJJLI(openApiErrorInfo);
        dialogInterface.dismiss();
        C1465310o7q.LJFF("PayMethod", "cancel pay");
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) ((PayMethod) aCListenerS554S0100000_30.l0).b.getService(OpenPlatformMonitorService.class);
        ((PayMethod) aCListenerS554S0100000_30.l0).getClass();
        OpenPlatformMonitorService.LJIIIZ(openPlatformMonitorService, "payDiamonds", 1);
        C1431040nEZ.LIZIZ(((PayMethod) aCListenerS554S0100000_30.l0).b, 2, openApiErrorInfo, null, 0);
        C1474650oMu c1474650oMu = ((PayMethod) aCListenerS554S0100000_30.l0).h;
        String str = c1474650oMu.LJFF;
        String strValueOf = String.valueOf(c1474650oMu.LJ);
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        C1462070o2c.LJII(str, strValueOf, currentUserIdStr, "cancel");
    }

    public static final void onClick$36(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        IInteractService iInteractService;
        InterfaceC644650PAe linkMicGameTraceUtils;
        C1464610o6i c1464610o6i = ((XplayPanelService) aCListenerS554S0100000_30.l0).a;
        if (c1464610o6i.LIZLLL && c1464610o6i.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameTraceUtils = iInteractService.getLinkMicGameTraceUtils()) != null) {
            linkMicGameTraceUtils.LIZ(0, "onClickDanmuQuitButton", "", true);
        }
        ((XplayPanelService) aCListenerS554S0100000_30.l0).f.LIZ("stop from more dialog");
        dialogInterface.dismiss();
        HybridDialog hybridDialog = ((XplayPanelService) aCListenerS554S0100000_30.l0).q;
        if (hybridDialog != null) {
            hybridDialog.dismiss();
        }
    }

    public static final void onClick$57(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        OpenPlatformContext openPlatformContextLIZ;
        String str;
        if (((ShelfManagementActivity) aCListenerS554S0100000_30.l0).Y3().dl1() && (openPlatformContextLIZ = ((ShelfManagementActivity) aCListenerS554S0100000_30.l0).X3().LIZ()) != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((ShelfManagementActivity) aCListenerS554S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushClick(str, "all_delete", "cancel");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$58(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        OpenPlatformContext openPlatformContextLIZ;
        String str;
        if (((ShelfManagementActivityV2) aCListenerS554S0100000_30.l0).Y3().fl1() && (openPlatformContextLIZ = ((ShelfManagementActivityV2) aCListenerS554S0100000_30.l0).X3().LIZ()) != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = ((ShelfManagementActivityV2) aCListenerS554S0100000_30.l0).Y3().e;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportExitBindPushClick(str, "all_delete", "cancel");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$66(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        C1468070oCI c1468070oCI = ((MiniGameFeaturePanelDialog) aCListenerS554S0100000_30.l0).featurePanelViewModel;
        if (c1468070oCI != null) {
            OpenPlatformContext openPlatformContext = c1468070oCI.k;
            if (openPlatformContext == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openPlatformContext");
                openPlatformContext = null;
            }
            ((LiveMgMountContextService) openPlatformContext.LIZIZ(LiveMgMountContextService.class)).LJIJ(new ALambdaS914S0100000_30(c1468070oCI, 967));
        }
        dialogInterface.dismiss();
        OpenPlatformContext openPlatformContext2 = ((MiniGameFeaturePanelDialog) aCListenerS554S0100000_30.l0).openPlatformContext;
        if (openPlatformContext2 != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("screen_split_rate", "0.3");
            map.put("click_type", "exit");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_remove_pop_click", map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$15(Y.ACListenerS554S0100000_30 r11, android.content.DialogInterface r12, int r13) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS554S0100000_30.onClick$15(Y.ACListenerS554S0100000_30, android.content.DialogInterface, int):void");
    }

    public static final void onClick$48(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        String effectId;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        LiveColorAdjustFragment liveColorAdjustFragment = (LiveColorAdjustFragment) aCListenerS554S0100000_30.l0;
        liveColorAdjustFragment.getClass();
        List<String> list = LiveEffectContext.LJII;
        Iterator it = ((CopyOnWriteArrayList) C1435400nLb.LIZ(liveColorAdjustFragment.c).LIZIZ().LJIIZILJ().LIZJ).iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            C1434790nKc smallItemConfig = sticker.getSmallItemConfig();
            if (smallItemConfig != null) {
                List<String> list2 = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveColorAdjustFragment.c).LIZ().LLLZIL("live_adjustment", sticker, smallItemConfig.LJFF(), C1434810nKe.LIZJ(smallItemConfig.LIZ(), sticker), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
                String effectId2 = sticker.getEffectId();
                Sticker sticker2 = liveColorAdjustFragment.f;
                if (sticker2 != null) {
                    effectId = sticker2.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId2, effectId)) {
                    AdjustPercentBar adjustPercentBar = (AdjustPercentBar) liveColorAdjustFragment._$_findCachedViewById(R.id.d78);
                    C1434790nKc smallItemConfig2 = sticker.getSmallItemConfig();
                    Intrinsics.checkNotNull(smallItemConfig2);
                    adjustPercentBar.setPercent(smallItemConfig2.LIZ());
                }
            }
        }
        LiveColorAdjustAdapter liveColorAdjustAdapterUV = liveColorAdjustFragment.uV();
        if (((ArrayList) liveColorAdjustAdapterUV.c).size() > 0) {
            Effect effect = ((Sticker) ((ArrayList) liveColorAdjustAdapterUV.c).get(0)).getEffect();
            boolean z = true;
            if (effect == null || effect.getEffectType() != 1 || CollectionUtils.isEmpty(((Sticker) ((ArrayList) liveColorAdjustAdapterUV.c).get(0)).getSubStickers())) {
                z = false;
            }
            liveColorAdjustAdapterUV.d = 0;
            if (z) {
                liveColorAdjustAdapterUV.f.put(0, Boolean.TRUE);
                ((Sticker) ((ArrayList) liveColorAdjustAdapterUV.c).get(0)).getSubStickers();
            } else {
                InterfaceC1436650nNc interfaceC1436650nNc = liveColorAdjustAdapterUV.e;
                if (interfaceC1436650nNc != null) {
                    interfaceC1436650nNc.LIZ((Sticker) ((ArrayList) liveColorAdjustAdapterUV.c).get(0));
                }
            }
        }
        liveColorAdjustFragment.uV().notifyDataSetChanged();
        RecyclerView recyclerView = (RecyclerView) liveColorAdjustFragment._$_findCachedViewById(R.id.yl0);
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(600L);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        View view = liveColorAdjustFragment.k;
        if (view != null) {
            view.startAnimation(rotateAnimation);
        }
        LiveColorAdjustFragment.wV(liveColorAdjustFragment, "livesdk_sound_image_set_tab_color_detail_reset_click");
    }

    public static final void onClick$49(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        BeautifyAdjustPercentBar beautifyAdjustPercentBar;
        AdjustPercentBar adjustPercentBar;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        final LiveBodyBeautyListFragment liveBodyBeautyListFragment = (LiveBodyBeautyListFragment) aCListenerS554S0100000_30.l0;
        LiveBodyBeautyAdapter liveBodyBeautyAdapterVV = liveBodyBeautyListFragment.vV();
        boolean z = true;
        liveBodyBeautyAdapterVV.d = true;
        liveBodyBeautyAdapterVV.notifyItemChanged(0);
        List<String> list = LiveEffectContext.LJII;
        for (Sticker sticker : CollectionsKt___CollectionsKt.toList(C1435400nLb.LIZ(liveBodyBeautyListFragment.k).LIZIZ().LJIJ().LIZIZ)) {
            List<String> list2 = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveBodyBeautyListFragment.k).LIZ();
            C1434790nKc smallItemConfig = sticker.getSmallItemConfig();
            Intrinsics.checkNotNull(smallItemConfig);
            String strLJFF = smallItemConfig.LJFF();
            C1434790nKc smallItemConfig2 = sticker.getSmallItemConfig();
            Intrinsics.checkNotNull(smallItemConfig2);
            String effectId = null;
            iLiveEffectComposerManagerLIZ.LLLZIL("livebody", sticker, strLJFF, C1434810nKe.LIZJ(smallItemConfig2.LIZ(), sticker), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
            String effectId2 = sticker.getEffectId();
            Sticker sticker2 = liveBodyBeautyListFragment.d;
            if (sticker2 != null) {
                effectId = sticker2.getEffectId();
            }
            if (Intrinsics.areEqual(effectId2, effectId)) {
                if (liveBodyBeautyListFragment.xV() instanceof BeautifyAdjustPercentBar) {
                    View viewXV = liveBodyBeautyListFragment.xV();
                    if ((viewXV instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) viewXV) != null) {
                        C1434790nKc smallItemConfig3 = sticker.getSmallItemConfig();
                        Intrinsics.checkNotNull(smallItemConfig3);
                        beautifyAdjustPercentBar.setPercent(smallItemConfig3.LIZ());
                    }
                } else if (liveBodyBeautyListFragment.xV() instanceof AdjustPercentBar) {
                    View viewXV2 = liveBodyBeautyListFragment.xV();
                    if ((viewXV2 instanceof AdjustPercentBar) && (adjustPercentBar = (AdjustPercentBar) viewXV2) != null) {
                        C1434790nKc smallItemConfig4 = sticker.getSmallItemConfig();
                        Intrinsics.checkNotNull(smallItemConfig4);
                        adjustPercentBar.setPercent(smallItemConfig4.LIZ());
                    }
                }
            }
        }
        LiveBodyBeautyAdapter liveBodyBeautyAdapterVV2 = liveBodyBeautyListFragment.vV();
        if (((ArrayList) liveBodyBeautyAdapterVV2.f).size() > 0) {
            Effect effect = ((Sticker) ((ArrayList) liveBodyBeautyAdapterVV2.f).get(0)).getEffect();
            if (effect == null || effect.getEffectType() != 1 || CollectionUtils.isEmpty(((Sticker) ((ArrayList) liveBodyBeautyAdapterVV2.f).get(0)).getSubStickers())) {
                z = false;
            }
            liveBodyBeautyAdapterVV2.h = 0;
            if (z) {
                liveBodyBeautyAdapterVV2.j.put(0, Boolean.TRUE);
                ((Sticker) ((ArrayList) liveBodyBeautyAdapterVV2.f).get(0)).getSubStickers();
            } else {
                InterfaceC1436020nMb interfaceC1436020nMb = liveBodyBeautyAdapterVV2.i;
                if (interfaceC1436020nMb != null) {
                    interfaceC1436020nMb.LIZ((Sticker) ((ArrayList) liveBodyBeautyAdapterVV2.f).get(0));
                }
            }
        }
        liveBodyBeautyListFragment.vV().notifyDataSetChanged();
        RecyclerView recyclerView = (RecyclerView) liveBodyBeautyListFragment._$_findCachedViewById(R.id.yl0);
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(600L);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0nLa
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                liveBodyBeautyListFragment.uV();
            }
        });
        View view = liveBodyBeautyListFragment.s;
        if (view != null) {
            view.startAnimation(rotateAnimation);
        }
        HashMap map = new HashMap();
        map.put("is_reset", ProfileManager.VERSION);
        C1425000n4p.LIZIZ("livesdk_anchor_beautybody_reset_confirm", C1424990n4o.LIZ, map);
    }

    public static final void onClick$50(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        String effectId;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        LiveSmallItemBeautyFragment liveSmallItemBeautyFragment = (LiveSmallItemBeautyFragment) aCListenerS554S0100000_30.l0;
        LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapterUV = liveSmallItemBeautyFragment.uV();
        boolean z = true;
        liveSmallItemBeautyAdapterUV.d = true;
        liveSmallItemBeautyAdapterUV.notifyItemChanged(0);
        List<String> list = LiveEffectContext.LJII;
        List<Sticker> list2 = C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZIZ().LIZIZ().LIZJ;
        List<Sticker> list3 = C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZIZ().LIZIZ().LIZIZ;
        Iterator it = ((CopyOnWriteArrayList) list2).iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            if (sticker.isSubItem()) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list3;
                if (copyOnWriteArrayList.contains(sticker)) {
                    List<String> list4 = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZ().addCurrentSticker(C1431860nFt.LJIIIIZZ, sticker, "LiveSmallItemBeautyFragment_reset");
                } else if (!copyOnWriteArrayList.contains(sticker)) {
                    List<String> list5 = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZ().removeCurrentSticker(C1431860nFt.LJIIIIZZ, sticker, "LiveSmallItemBeautyFragment_reset");
                }
            }
            List<String> list6 = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveSmallItemBeautyFragment.k).LIZ();
            String str = C1431860nFt.LJIIIIZZ;
            C1434790nKc smallItemConfig = sticker.getSmallItemConfig();
            Intrinsics.checkNotNull(smallItemConfig);
            String strLJFF = smallItemConfig.LJFF();
            C1434790nKc smallItemConfig2 = sticker.getSmallItemConfig();
            Intrinsics.checkNotNull(smallItemConfig2);
            iLiveEffectComposerManagerLIZ.LLLZIL(str, sticker, strLJFF, C1434810nKe.LIZJ(smallItemConfig2.LIZ(), sticker), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
            String effectId2 = sticker.getEffectId();
            Sticker sticker2 = liveSmallItemBeautyFragment.d;
            if (sticker2 != null) {
                effectId = sticker2.getEffectId();
            } else {
                effectId = null;
            }
            if (Intrinsics.areEqual(effectId2, effectId)) {
                AdjustPercentBar adjustPercentBarWV = liveSmallItemBeautyFragment.wV();
                C1434790nKc smallItemConfig3 = sticker.getSmallItemConfig();
                Intrinsics.checkNotNull(smallItemConfig3);
                adjustPercentBarWV.setPercent(smallItemConfig3.LIZ());
            }
        }
        LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapterUV2 = liveSmallItemBeautyFragment.uV();
        if (((ArrayList) liveSmallItemBeautyAdapterUV2.f).size() > 0) {
            Effect effect = ((Sticker) ((ArrayList) liveSmallItemBeautyAdapterUV2.f).get(0)).getEffect();
            if (effect == null || effect.getEffectType() != 1 || CollectionUtils.isEmpty(((Sticker) ((ArrayList) liveSmallItemBeautyAdapterUV2.f).get(0)).getSubStickers())) {
                z = false;
            }
            liveSmallItemBeautyAdapterUV2.g = 0;
            if (z) {
                liveSmallItemBeautyAdapterUV2.i.put(0, Boolean.TRUE);
                ((Sticker) ((ArrayList) liveSmallItemBeautyAdapterUV2.f).get(0)).getSubStickers();
            } else {
                InterfaceC676600QZb interfaceC676600QZb = liveSmallItemBeautyAdapterUV2.h;
                if (interfaceC676600QZb != null) {
                    interfaceC676600QZb.LIZ((Sticker) ((ArrayList) liveSmallItemBeautyAdapterUV2.f).get(0));
                }
            }
        }
        liveSmallItemBeautyFragment.uV().notifyDataSetChanged();
        RecyclerView recyclerView = (RecyclerView) liveSmallItemBeautyFragment._$_findCachedViewById(R.id.yl0);
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(600L);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        View view = liveSmallItemBeautyFragment.q;
        if (view != null) {
            view.startAnimation(rotateAnimation);
        }
        liveSmallItemBeautyFragment.zV("live_beauty_reset_confirm");
    }

    public static final void onClick$51(ACListenerS554S0100000_30 aCListenerS554S0100000_30, DialogInterface dialogInterface, int i) {
        String effectId;
        BeautifyAdjustPercentBar beautifyAdjustPercentBar;
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        final LiveBeautySecondLevelFragment liveBeautySecondLevelFragment = (LiveBeautySecondLevelFragment) aCListenerS554S0100000_30.l0;
        LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV = liveBeautySecondLevelFragment.vV();
        boolean z = true;
        liveSmallItemBeautyTemplateAdapterVV.d = true;
        liveSmallItemBeautyTemplateAdapterVV.notifyItemChanged(0);
        List<String> list = LiveEffectContext.LJII;
        List<Sticker> list2 = C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZIZ().LIZIZ().LJFF;
        List<Sticker> list3 = C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZIZ().LIZIZ().LJI;
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            Sticker sticker = (Sticker) it.next();
            if (sticker.isSubItem()) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list3;
                if (copyOnWriteArrayList.contains(sticker)) {
                    List<String> list4 = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZ().addCurrentSticker(C1431860nFt.LJIIIIZZ, sticker, "LiveBeautySecondLevelFragment_reset");
                } else if (!copyOnWriteArrayList.contains(sticker)) {
                    List<String> list5 = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZ().removeCurrentSticker(C1431860nFt.LJIIIIZZ, sticker, "LiveBeautySecondLevelFragment_reset");
                }
            }
            List<String> list6 = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(liveBeautySecondLevelFragment.l).LIZ();
            String str = C1431860nFt.LJIIIIZZ;
            C1434790nKc smallItemConfig = sticker.getSmallItemConfig();
            Intrinsics.checkNotNull(smallItemConfig);
            String strLJFF = smallItemConfig.LJFF();
            C1434790nKc smallItemConfig2 = sticker.getSmallItemConfig();
            Intrinsics.checkNotNull(smallItemConfig2);
            String resourceId = null;
            iLiveEffectComposerManagerLIZ.LLLZIL(str, sticker, strLJFF, C1434810nKe.LIZJ(smallItemConfig2.LIZ(), sticker), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
            String effectId2 = sticker.getEffectId();
            Sticker sticker2 = liveBeautySecondLevelFragment.d;
            if (sticker2 != null) {
                effectId = sticker2.getEffectId();
            } else {
                effectId = null;
            }
            if (!Intrinsics.areEqual(effectId2, effectId)) {
                String resourceId2 = sticker.getResourceId();
                Sticker sticker3 = liveBeautySecondLevelFragment.d;
                if (sticker3 != null) {
                    resourceId = sticker3.getResourceId();
                }
                if (Intrinsics.areEqual(resourceId2, resourceId)) {
                }
            }
            View viewAV = liveBeautySecondLevelFragment.AV();
            if ((viewAV instanceof BeautifyAdjustPercentBar) && (beautifyAdjustPercentBar = (BeautifyAdjustPercentBar) viewAV) != null) {
                C1434790nKc smallItemConfig3 = sticker.getSmallItemConfig();
                Intrinsics.checkNotNull(smallItemConfig3);
                beautifyAdjustPercentBar.setPercent(smallItemConfig3.LIZ());
            }
        }
        LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapterVV2 = liveBeautySecondLevelFragment.vV();
        if (((ArrayList) liveSmallItemBeautyTemplateAdapterVV2.e).size() > 0) {
            Effect effect = ((Sticker) ((ArrayList) liveSmallItemBeautyTemplateAdapterVV2.e).get(0)).getEffect();
            if (effect == null || effect.getEffectType() != 1 || CollectionUtils.isEmpty(((Sticker) ((ArrayList) liveSmallItemBeautyTemplateAdapterVV2.e).get(0)).getSubStickers())) {
                z = false;
            }
            liveSmallItemBeautyTemplateAdapterVV2.h = 0;
            if (z) {
                liveSmallItemBeautyTemplateAdapterVV2.j.put(0, Boolean.TRUE);
                ((Sticker) ((ArrayList) liveSmallItemBeautyTemplateAdapterVV2.e).get(0)).getSubStickers();
            } else {
                InterfaceC1437160nOR interfaceC1437160nOR = liveSmallItemBeautyTemplateAdapterVV2.i;
                if (interfaceC1437160nOR != null) {
                    interfaceC1437160nOR.LIZ((Sticker) ((ArrayList) liveSmallItemBeautyTemplateAdapterVV2.e).get(0));
                }
            }
        }
        liveBeautySecondLevelFragment.vV().notifyDataSetChanged();
        RecyclerView recyclerView = (RecyclerView) liveBeautySecondLevelFragment._$_findCachedViewById(R.id.yl0);
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        LiveBeautySecLevelSlidingTab liveBeautySecLevelSlidingTab = (LiveBeautySecLevelSlidingTab) liveBeautySecondLevelFragment._$_findCachedViewById(R.id.cao);
        if (liveBeautySecLevelSlidingTab != null) {
            liveBeautySecLevelSlidingTab.LIZIZ(0);
        }
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, -360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(600L);
        rotateAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0nOZ
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation) {
                liveBeautySecondLevelFragment.uV();
            }
        });
        View view = liveBeautySecondLevelFragment.w;
        if (view != null) {
            view.startAnimation(rotateAnimation);
        }
        C1434230nJi.LIZ(liveBeautySecondLevelFragment.l);
        liveBeautySecondLevelFragment.EV("live_beauty_reset_confirm");
    }
}
