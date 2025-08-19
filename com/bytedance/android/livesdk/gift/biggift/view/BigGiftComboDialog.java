package com.bytedance.android.livesdk.gift.biggift.view;

import X.AbstractC1649500suv;
import X.C0WOR;
import X.C0XNL;
import X.C1062003yp;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C1505605oB;
import X.C15979067i;
import X.C1621630sBy;
import X.C1638080scV;
import X.C1645340soD;
import X.C1646450sq0;
import X.C1647160sr9;
import X.C1648880stv;
import X.C1648910sty;
import X.C1649510suw;
import X.C1649550sv0;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C1865307Ce;
import X.C21142717hm;
import X.C21223317um;
import X.C21236517wu;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C658270Pl8;
import X.C670780QCr;
import X.C818860VxZ;
import X.InterfaceC1456830nuA;
import X.InterfaceC15980067j;
import X.InterfaceC1644080smB;
import X.InterfaceC1645360soF;
import X.InterfaceC20992016yZ;
import X.InterfaceC823890WDo;
import Y.AObjectS169S0100000_32;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog;
import com.bytedance.android.livesdk.gift.biggift.viewModel.BigGiftViewModel;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.DialogAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Arrays;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class BigGiftComboDialog extends Dialog implements View.OnClickListener, WeakHandler.IHandler {
    public static final C1649550sv0 Companion = new Object() { // from class: X.0sv0
    };
    public final Activity activity;
    public final Boolean clickOptClientAbKey;
    public final int comboButtonStyle;
    public C17MI currentHybridCard;
    public final DataCenter dataCenter;
    public final String giftType;
    public final boolean isAnchor;
    public final boolean isGroupSend;
    public final boolean isSeriesSend;
    public final boolean isSupportLongPressCombo;
    public final boolean isVertical;
    public C1062003yp mBuffDescribeView;
    public View mComboTitle;
    public FrameLayout mComboTrayView;
    public AbstractC1649500suv mComboView;
    public C0WOR mCustomGiftView;
    public final int mDefaultSecondTime;
    public ConstraintLayout mDialogLayout;
    public View mDummy;
    public AnimatorSet mEnterAnim;
    public AnimatorSet mExitAnim;
    public final Handler mHandler;
    public final Observer<C1648880stv> mObserver;
    public final Observer<Map<String, Object>> mTrayLynxObserver;
    public InterfaceC1644080smB toolbarBubbleManager;
    public final C21236517wu touchController;
    public final BigGiftViewModel viewModel;

    public void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Activity getActivity() {
        return this.activity;
    }

    public final int getComboButtonStyle() {
        return this.comboButtonStyle;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final String getGiftType() {
        return this.giftType;
    }

    public final BigGiftViewModel getViewModel() {
        return this.viewModel;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    public final boolean isGroupSend() {
        return this.isGroupSend;
    }

    public final boolean isSeriesSend() {
        return this.isSeriesSend;
    }

    public final boolean isSupportLongPressCombo() {
        return this.isSupportLongPressCombo;
    }

    public final boolean isVertical() {
        return this.isVertical;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnimType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnimType[] $VALUES;
        public static final AnimType ENTER;
        public static final AnimType EXIT;

        public static EnumEntries<AnimType> getEntries() {
            return $ENTRIES;
        }

        public static AnimType[] values() {
            return (AnimType[]) $VALUES.clone();
        }

        static {
            AnimType animType = new AnimType("ENTER", 0);
            ENTER = animType;
            AnimType animType2 = new AnimType("EXIT", 1);
            EXIT = animType2;
            AnimType[] animTypeArr = {animType, animType2};
            $VALUES = animTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(animTypeArr);
        }

        public static AnimType valueOf(String str) {
            return (AnimType) Enum.valueOf(AnimType.class, str);
        }

        public AnimType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class DismissType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DismissType[] $VALUES;
        public static final DismissType NORMAL;
        public static final DismissType USER_CANCEL;

        public static EnumEntries<DismissType> getEntries() {
            return $ENTRIES;
        }

        public static DismissType[] values() {
            return (DismissType[]) $VALUES.clone();
        }

        static {
            DismissType dismissType = new DismissType("NORMAL", 0);
            NORMAL = dismissType;
            DismissType dismissType2 = new DismissType("USER_CANCEL", 1);
            USER_CANCEL = dismissType2;
            DismissType[] dismissTypeArr = {dismissType, dismissType2};
            $VALUES = dismissTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dismissTypeArr);
        }

        public static DismissType valueOf(String str) {
            return (DismissType) Enum.valueOf(DismissType.class, str);
        }

        public DismissType(String str, int i) {
        }
    }

    public final void closeComboTray() {
        FrameLayout frameLayout = this.mComboTrayView;
        AbstractC1649500suv abstractC1649500suv = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboTrayView");
            frameLayout = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(frameLayout);
        AbstractC1649500suv abstractC1649500suv2 = this.mComboView;
        if (abstractC1649500suv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboView");
        } else {
            abstractC1649500suv = abstractC1649500suv2;
        }
        abstractC1649500suv.LIZJ();
    }

    public final void handleRepeatSendGift() {
        if (QmiHandler.hasMessages2(this.mHandler, 110)) {
            QmiHandler.removeMessages2(this.mHandler, 110);
        }
        this.mHandler.sendEmptyMessageDelayed(110, this.mDefaultSecondTime * 1000);
    }

    public final void openComboTray() {
        FrameLayout frameLayout = this.mComboTrayView;
        AbstractC1649500suv abstractC1649500suv = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboTrayView");
            frameLayout = null;
        }
        UtilityKotlinExtentionsKt.LJIL(frameLayout);
        AbstractC1649500suv abstractC1649500suv2 = this.mComboView;
        if (abstractC1649500suv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboView");
        } else {
            abstractC1649500suv = abstractC1649500suv2;
        }
        abstractC1649500suv.LIZ();
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1644080smB interfaceC1644080smB = (InterfaceC1644080smB) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1644080smB.class);
        if (interfaceC1644080smB != null) {
            interfaceC1644080smB.ld(this);
        } else {
            interfaceC1644080smB = null;
        }
        this.toolbarBubbleManager = interfaceC1644080smB;
        showEnterAnim();
    }

    private final void showEnterAnim() {
        AbstractC1649500suv abstractC1649500suv = this.mComboView;
        AbstractC1649500suv abstractC1649500suv2 = null;
        if (abstractC1649500suv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboView");
            abstractC1649500suv = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(abstractC1649500suv, "scaleX", 0.0f, 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        AbstractC1649500suv abstractC1649500suv3 = this.mComboView;
        if (abstractC1649500suv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboView");
        } else {
            abstractC1649500suv2 = abstractC1649500suv3;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(abstractC1649500suv2, "scaleY", 0.0f, 1.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        this.mEnterAnim = animatorSet;
        animatorSet.playTogether(duration, duration2);
        AnimatorSet animatorSet2 = this.mEnterAnim;
        if (animatorSet2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new C1649510suw(this, AnimType.ENTER));
        }
        AnimatorSet animatorSet3 = this.mEnterAnim;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    private final void showExitAnim() {
        C1062003yp c1062003yp = this.mBuffDescribeView;
        if (c1062003yp != null) {
            UtilityKotlinExtentionsKt.LJIJI(c1062003yp);
        }
        AbstractC1649500suv abstractC1649500suv = this.mComboView;
        AbstractC1649500suv abstractC1649500suv2 = null;
        if (abstractC1649500suv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboView");
            abstractC1649500suv = null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(abstractC1649500suv, "scaleX", 1.0f, 0.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        AbstractC1649500suv abstractC1649500suv3 = this.mComboView;
        if (abstractC1649500suv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboView");
        } else {
            abstractC1649500suv2 = abstractC1649500suv3;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(abstractC1649500suv2, "scaleY", 1.0f, 0.0f).setDuration(200L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        this.mExitAnim = animatorSet;
        animatorSet.playTogether(duration, duration2);
        AnimatorSet animatorSet2 = this.mExitAnim;
        if (animatorSet2 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new C1649510suw(this, AnimType.EXIT));
        }
        AnimatorSet animatorSet3 = this.mExitAnim;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        InterfaceC1644080smB interfaceC1644080smB = this.toolbarBubbleManager;
        if (interfaceC1644080smB != null) {
            interfaceC1644080smB.unlock(this);
        }
        C17MI c17mi = this.currentHybridCard;
        if (c17mi != null) {
            c17mi.dispose();
        }
        FrameLayout frameLayout = this.mComboTrayView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboTrayView");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
        this.currentHybridCard = null;
        this.viewModel.LIZJ();
        BigGiftViewModel bigGiftViewModel = this.viewModel;
        Observer<C1648880stv> observer = this.mObserver;
        bigGiftViewModel.getClass();
        Intrinsics.checkNotNullParameter(observer, "observer");
        bigGiftViewModel.h.removeObserver(observer);
        BigGiftViewModel bigGiftViewModel2 = this.viewModel;
        Observer<Map<String, Object>> observer2 = this.mTrayLynxObserver;
        bigGiftViewModel2.getClass();
        Intrinsics.checkNotNullParameter(observer2, "observer");
        bigGiftViewModel2.j.removeObserver(observer2);
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        AnimatorSet animatorSet = this.mEnterAnim;
        if (animatorSet != null && animatorSet.isStarted()) {
            AnimatorSet animatorSet2 = this.mEnterAnim;
            if (animatorSet2 != null) {
                animatorSet2.removeAllListeners();
            }
            AnimatorSet animatorSet3 = this.mEnterAnim;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
        }
        AnimatorSet animatorSet4 = this.mExitAnim;
        if (animatorSet4 != null && animatorSet4.isStarted()) {
            AnimatorSet animatorSet5 = this.mExitAnim;
            if (animatorSet5 != null) {
                animatorSet5.removeAllListeners();
            }
            AnimatorSet animatorSet6 = this.mExitAnim;
            if (animatorSet6 != null) {
                animatorSet6.cancel();
            }
        }
        if (((Boolean) C1638080scV.LIZJ.getValue(null, C1638080scV.LIZ[1])).booleanValue() || this.clickOptClientAbKey.booleanValue()) {
            AbstractC1649500suv abstractC1649500suv = this.mComboView;
            if (abstractC1649500suv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                abstractC1649500suv = null;
            }
            abstractC1649500suv.LIZLLL();
        }
        if (GiftUtilsKt.LJIILLIIL() && ((Number) C670780QCr.LIZIZ.getValue(null, C670780QCr.LIZ[0])).intValue() == 1) {
            this.dataCenter.lambda$put$1("data_vs_room_big_gift_combo_dialog_show", Boolean.FALSE);
        }
        if (isShowing() && !this.activity.isFinishing() && !this.activity.isDestroyed()) {
            super.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initView() {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.biggift.view.BigGiftComboDialog.initView():void");
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(BigGiftComboDialog bigGiftComboDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bigGiftComboDialog, false);
        }
        bigGiftComboDialog.com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(BigGiftComboDialog bigGiftComboDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bigGiftComboDialog, true);
        }
        bigGiftComboDialog.com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(BigGiftComboDialog bigGiftComboDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(bigGiftComboDialog, false);
        }
        bigGiftComboDialog.com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public final void dismiss(DismissType dismissType) {
        if (dismissType != DismissType.USER_CANCEL) {
            BigGiftViewModel bigGiftViewModel = this.viewModel;
            DialogAfterSendService dialogAfterSendService = bigGiftViewModel.b;
            if (dialogAfterSendService != null) {
                dialogAfterSendService.LIZIZ();
            }
            FePageAfterSendService fePageAfterSendService = bigGiftViewModel.c;
            if (fePageAfterSendService != null) {
                fePageAfterSendService.LIZJ();
            }
        }
        dismiss();
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message != null && message.what == 110) {
            C1062003yp c1062003yp = this.mBuffDescribeView;
            if (c1062003yp != null) {
                UtilityKotlinExtentionsKt.LJIJI(c1062003yp);
            }
            dismiss(DismissType.NORMAL);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private final long getGiftId(C1648880stv c1648880stv) {
        C1645340soD c1645340soDLJFF;
        IGiftBuffInfo iGiftBuffInfo = c1648880stv.LJ;
        if (iGiftBuffInfo != null) {
            return iGiftBuffInfo.getBuffGiftId();
        }
        C1648910sty c1648910sty = c1648880stv.LIZLLL;
        if (c1648910sty != null) {
            return c1648910sty.LIZ.getRelatedGiftId();
        }
        InterfaceC1645360soF interfaceC1645360soF = this.viewModel.f;
        if (interfaceC1645360soF != null && (c1645340soDLJFF = interfaceC1645360soF.LJFF()) != null) {
            return c1645340soDLJFF.LIZ;
        }
        return 0L;
    }

    public void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__onClick$___twin___(View view) {
        if (view == null) {
            return;
        }
        BigGiftViewModel bigGiftViewModel = this.viewModel;
        DialogAfterSendService dialogAfterSendService = bigGiftViewModel.b;
        if (dialogAfterSendService != null) {
            dialogAfterSendService.LIZ();
        }
        FePageAfterSendService fePageAfterSendService = bigGiftViewModel.c;
        if (fePageAfterSendService != null) {
            fePageAfterSendService.LIZIZ();
            fePageAfterSendService.LIZ();
        }
        if (view.getId() == R.id.yrj) {
            dismiss(DismissType.USER_CANCEL);
        } else if (view.getId() == R.id.gn3) {
            this.viewModel.LIZLLL(1, false);
        } else {
            view.getId();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setDimAmount(0.0f);
        }
        setContentView(LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d393d, (ViewGroup) null));
        if (window != null) {
            if (!this.isVertical || (!this.isAnchor && !DigHoleScreenUtil.LIZ(getContext()))) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                if (!this.isVertical && !PadConfigUtils.LIZJ()) {
                    C1505605oB.LIZJ(window);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
            window.setLayout(-1, -1);
        }
        initView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateLynxRenderData(Map<String, ? extends Object> map) {
        C17MI c17mi = this.currentHybridCard;
        if (c17mi != null) {
            C17NE<?> c17neM8 = c17mi.m8();
            if (c17neM8 != null) {
                c17neM8.sendJsEvent("H5_comboTrayInfoEvent", map);
                return;
            }
            return;
        }
        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C21142717hm c21142717hmBD = c17ai.bD(context, Uri.parse(C1647160sr9.LIZ().LIZIZ()), null);
        this.currentHybridCard = c21142717hmBD;
        if (c21142717hmBD == null) {
            return;
        }
        FrameLayout frameLayout = this.mComboTrayView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mComboTrayView");
            frameLayout = null;
        }
        frameLayout.addView((View) c21142717hmBD.b);
        C17NE<?> c17neM82 = c21142717hmBD.m8();
        if (c17neM82 == null) {
            return;
        }
        c17neM82.load(null, map);
    }

    private final void addCustomGiftViewIfNeed(C1648880stv c1648880stv) {
        C1648910sty c1648910sty = c1648880stv.LIZLLL;
        if (c1648910sty != null && this.mCustomGiftView == null && c1648910sty.LIZ.getLeftScores() >= 0) {
            final C0WOR c0wor = new C0WOR(this.activity);
            this.mCustomGiftView = c0wor;
            View view = this.mComboTitle;
            ConstraintLayout constraintLayout = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mComboTitle");
                view = null;
            }
            LayoutParamExtensionsKt.LJIIJJI(view, UtilityKotlinExtentionsKt.LJIIJ(34));
            if (this.isVertical) {
                FrameLayout frameLayout = c0wor.a;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftLayout");
                    frameLayout = null;
                }
                if (frameLayout.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    FrameLayout frameLayout2 = c0wor.a;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftLayout");
                        frameLayout2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = frameLayout2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.rightMargin = (int) C1621630sBy.LIZIZ(8.0f);
                    marginLayoutParams.bottomMargin = (int) C1621630sBy.LIZIZ(10.5f);
                    FrameLayout frameLayout3 = c0wor.a;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftLayout");
                        frameLayout3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, marginLayoutParams);
                }
            } else {
                FrameLayout frameLayout4 = c0wor.a;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftLayout");
                    frameLayout4 = null;
                }
                if (frameLayout4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    FrameLayout frameLayout5 = c0wor.a;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftLayout");
                        frameLayout5 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = frameLayout5.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.rightMargin = (int) C1621630sBy.LIZIZ(32.0f);
                    marginLayoutParams2.bottomMargin = (int) C1621630sBy.LIZIZ(110.0f);
                    FrameLayout frameLayout6 = c0wor.a;
                    if (frameLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftLayout");
                        frameLayout6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout6, marginLayoutParams2);
                }
            }
            bindCustomGiftData(c1648880stv.LIZLLL);
            c0wor.setOnCustomGiftDialogListener(new InterfaceC823890WDo() { // from class: X.0suu
                @Override // X.InterfaceC823890WDo
                public final void LIZ() {
                    this.dismiss(BigGiftComboDialog.DismissType.NORMAL);
                }

                @Override // X.InterfaceC823890WDo
                public final void LIZIZ() {
                    Object objLJFF;
                    long j;
                    C1645340soD c1645340soDLJFF;
                    UtilityKotlinExtentionsKt.LJIJI(c0wor);
                    AbstractC1649500suv abstractC1649500suv = this.mComboView;
                    Long lLJIIJJI = null;
                    if (abstractC1649500suv == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                        abstractC1649500suv = null;
                    }
                    UtilityKotlinExtentionsKt.LJIL(abstractC1649500suv);
                    View view2 = this.mDummy;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mDummy");
                        view2 = null;
                    }
                    UtilityKotlinExtentionsKt.LJIL(view2);
                    View view3 = this.mComboTitle;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mComboTitle");
                        view3 = null;
                    }
                    LayoutParamExtensionsKt.LJIIJJI(view3, UtilityKotlinExtentionsKt.LJIIJ(28));
                    this.handleRepeatSendGift();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("confirm dialog continue send id");
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
                    } else {
                        objLJFF = null;
                    }
                    GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
                    if (giftExtraRepo != null) {
                        InterfaceC1645360soF interfaceC1645360soF = this.getViewModel().f;
                        if (interfaceC1645360soF != null && (c1645340soDLJFF = interfaceC1645360soF.LJFF()) != null) {
                            j = c1645340soDLJFF.LIZ;
                        } else {
                            j = 0;
                        }
                        lLJIIJJI = giftExtraRepo.LJIIJJI(j);
                    }
                    sb.append(lLJIIJJI);
                    C21223317um.LIZLLL("CustomSpecialGiftEffects", StringBuilderCache.release(sb));
                    this.getViewModel().LIZIZ();
                }
            });
            ConstraintLayout constraintLayout2 = this.mDialogLayout;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogLayout");
            } else {
                constraintLayout = constraintLayout2;
            }
            constraintLayout.addView(c0wor);
        }
    }

    public final void bindCustomGiftData(C1648910sty c1648910sty) {
        TextView textView = null;
        if (c1648910sty.LIZIZ <= 0) {
            C0WOR c0wor = this.mCustomGiftView;
            if (c0wor != null) {
                c0wor.setDialogData(c1648910sty.LIZ);
            }
            View view = this.mDummy;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDummy");
                view = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(view);
            AbstractC1649500suv abstractC1649500suv = this.mComboView;
            if (abstractC1649500suv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                abstractC1649500suv = null;
            }
            UtilityKotlinExtentionsKt.LJIJI(abstractC1649500suv);
            if (QmiHandler.hasMessages2(this.mHandler, 110)) {
                QmiHandler.removeMessages2(this.mHandler, 110);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("combo showConfirm dialog relate id: ");
            sb.append(c1648910sty.LIZ.getRelatedGiftId());
            C21223317um.LIZLLL("CustomSpecialGiftEffects", StringBuilderCache.release(sb));
        }
        C0WOR c0wor2 = this.mCustomGiftView;
        if (c0wor2 != null) {
            int i = c1648910sty.LIZIZ;
            TextView textView2 = c0wor2.c;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCustomGiftLeftCount");
            } else {
                textView = textView2;
            }
            String string = c0wor2.getContext().getString(R.string.__res_0x7f1194e7);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
        }
    }

    private final void addBuffDescribeViewIfNeed(C1648880stv c1648880stv) {
        float fLIZIZ;
        IGiftBuffInfo iGiftBuffInfo = c1648880stv.LJ;
        if (iGiftBuffInfo != null && this.mBuffDescribeView == null && iGiftBuffInfo.getBuffLevel() >= 0) {
            C1062003yp c1062003yp = new C1062003yp(this.activity);
            this.mBuffDescribeView = c1062003yp;
            ViewGroup viewGroup = null;
            if (GiftUtilsKt.LJIILLIIL() && !this.isVertical) {
                AbstractC1649500suv abstractC1649500suv = this.mComboView;
                if (abstractC1649500suv == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    abstractC1649500suv = null;
                }
                if (abstractC1649500suv.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    AbstractC1649500suv abstractC1649500suv2 = this.mComboView;
                    if (abstractC1649500suv2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                        abstractC1649500suv2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams = abstractC1649500suv2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    RectF rectF = (RectF) this.dataCenter.get("data_vs_interactive_widget_region", (String) null);
                    if (rectF != null) {
                        fLIZIZ = (C1621630sBy.LJIILL(getContext()).widthPixels - rectF.right) + ((rectF.width() - marginLayoutParams.width) / 2);
                    } else {
                        fLIZIZ = C1621630sBy.LIZIZ(144.0f);
                    }
                    marginLayoutParams.rightMargin = (int) fLIZIZ;
                    AbstractC1649500suv abstractC1649500suv3 = this.mComboView;
                    if (abstractC1649500suv3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mComboView");
                    } else {
                        viewGroup = abstractC1649500suv3;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, marginLayoutParams);
                    return;
                }
                return;
            }
            if (c1648880stv.LJ.getBuffLevel() <= 0) {
                return;
            }
            View view = this.mComboTitle;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mComboTitle");
                view = null;
            }
            LayoutParamExtensionsKt.LJIIJJI(view, UtilityKotlinExtentionsKt.LJIIJ(34));
            if (this.isVertical) {
                HSImageView hSImageView = c1062003yp.a;
                if (hSImageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                    hSImageView = null;
                }
                if (hSImageView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    HSImageView hSImageView2 = c1062003yp.a;
                    if (hSImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                        hSImageView2 = null;
                    }
                    ViewGroup.LayoutParams layoutParams2 = hSImageView2.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    marginLayoutParams2.rightMargin = (int) C1621630sBy.LIZIZ(9.0f);
                    marginLayoutParams2.bottomMargin = (int) C1621630sBy.LIZIZ(11.0f);
                    HSImageView hSImageView3 = c1062003yp.a;
                    if (hSImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                        hSImageView3 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, marginLayoutParams2);
                }
            } else {
                HSImageView hSImageView4 = c1062003yp.a;
                if (hSImageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                    hSImageView4 = null;
                }
                if (hSImageView4.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    HSImageView hSImageView5 = c1062003yp.a;
                    if (hSImageView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                        hSImageView5 = null;
                    }
                    ViewGroup.LayoutParams layoutParams3 = hSImageView5.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams3.rightMargin = (int) C1621630sBy.LIZIZ(32.0f);
                    marginLayoutParams3.bottomMargin = (int) C1621630sBy.LIZIZ(110.0f);
                    HSImageView hSImageView6 = c1062003yp.a;
                    if (hSImageView6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                        hSImageView6 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView6, marginLayoutParams3);
                }
            }
            IGiftBuffInfo buffInfo = c1648880stv.LJ;
            Intrinsics.checkNotNullParameter(buffInfo, "buffInfo");
            IImageModel buffDescribeImg = buffInfo.getBuffDescribeImg();
            HSImageView hSImageView7 = c1062003yp.a;
            if (hSImageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("buffDescribeView");
                hSImageView7 = null;
            }
            ImageLoader.LJFF(hSImageView7, buffDescribeImg);
            ConstraintLayout constraintLayout = this.mDialogLayout;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDialogLayout");
            } else {
                viewGroup = constraintLayout;
            }
            viewGroup.addView(c1062003yp);
        }
    }

    public static void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BigGiftComboDialog bigGiftComboDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bigGiftComboDialog, view);
        } else {
            OperateMonitor.onClick(view, bigGiftComboDialog.getClass().getName());
            com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bigGiftComboDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BigGiftComboDialog bigGiftComboDialog, View view) {
        String simpleName;
        bigGiftComboDialog.com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(bigGiftComboDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.biggift.v.BigGiftComboDialog", "com_bytedance_android_livesdk_gift_biggift_view_BigGiftComboDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BigGiftComboDialog(Activity activity, boolean z, boolean z2, BigGiftViewModel viewModel, DataCenter dataCenter, String giftType, boolean z3, boolean z4, boolean z5, int i) {
        int i2;
        int iLJ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(giftType, "giftType");
        if (z && (z2 || DigHoleScreenUtil.LIZ(activity))) {
            i2 = R.style.__res_0x7f120c61;
        } else {
            i2 = R.style.__res_0x7f120c60;
        }
        super(activity, i2);
        this.activity = activity;
        this.isVertical = z;
        this.isAnchor = z2;
        this.viewModel = viewModel;
        this.dataCenter = dataCenter;
        this.giftType = giftType;
        this.isGroupSend = z3;
        this.isSupportLongPressCombo = z4;
        this.isSeriesSend = z5;
        this.comboButtonStyle = i;
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BigGiftComboDialog_<init>");
        this.mHandler = weakHandler;
        if (C1646450sq0.LJ() == 0) {
            iLJ = 10;
        } else {
            iLJ = C1646450sq0.LJ();
        }
        this.mDefaultSecondTime = iLJ;
        InterfaceC20992016yZ interfaceC20992016yZ = (InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class);
        ClientABTestKey<Boolean> LIVE_BIG_GIFT_COMBO_CLICK_OPT = InterfaceC1456830nuA.LJII;
        Intrinsics.checkNotNullExpressionValue(LIVE_BIG_GIFT_COMBO_CLICK_OPT, "LIVE_BIG_GIFT_COMBO_CLICK_OPT");
        this.clickOptClientAbKey = (Boolean) interfaceC20992016yZ.getClientABValue(LIVE_BIG_GIFT_COMBO_CLICK_OPT);
        this.mObserver = new AObjectS169S0100000_32(this, 11);
        this.mTrayLynxObserver = new AObjectS169S0100000_32(this, 12);
        this.touchController = new C21236517wu(new ALambdaS863S0100000_32(this, 129), new ALambdaS863S0100000_32(this, 130), new ALambdaS863S0100000_32(this, 131), new ALambdaS863S0100000_32(this, 132));
    }
}
