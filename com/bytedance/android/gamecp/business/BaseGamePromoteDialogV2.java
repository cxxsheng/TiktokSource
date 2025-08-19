package com.bytedance.android.gamecp.business;

import X.C0PLD;
import X.C0WFW;
import X.C0WP4;
import X.C0WPQ;
import X.C0WPS;
import X.C0WTU;
import X.C1254720ieB;
import X.C1254790ieI;
import X.C1478570oTE;
import X.C1865307Ce;
import X.C19599911fW;
import X.C19600411fb;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C826900WPd;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import Y.AConsumerS107S0100000_20;
import Y.ADListenerS708S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.ui.LiveLoadingDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class BaseGamePromoteDialogV2 extends BottomSheetDialog {
    public C0WP4 callback;
    public int[] defaultSize;
    public final DialogInterface.OnDismissListener dismissListener;
    public final List<DialogInterface.OnDismissListener> dismissListenerList;
    public final boolean isPortrait;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public CompositeDisposable mCompositeDisposable;
    public View mContentView;
    public final Context mContext;
    public boolean mIsPause;
    public LiveLoadingDialog mLoadingDialog;
    public final Integer specifyPortraitWidth;

    public boolean enableSlide() {
        return true;
    }

    public Integer getBackgroundId() {
        return null;
    }

    public abstract int getLayoutId();

    public int horizontalGravity() {
        return 8388613;
    }

    public void initTrack(View pageView) {
        Intrinsics.checkNotNullParameter(pageView, "pageView");
    }

    public abstract void initView();

    public boolean isBgDim() {
        return false;
    }

    public void onPause() {
        this.mIsPause = true;
    }

    public int verticalGravity() {
        return 80;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final View getMContentView() {
        return this.mContentView;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public int[] initDialogSize() {
        return this.defaultSize;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.mIsPause) {
            onResume();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.mIsPause) {
            onPause();
        }
    }

    public void onResume() {
        this.mIsPause = false;
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILL(this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        try {
            super.dismiss();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.bas239", "dis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C19600411fb.LIZIZ();
    }

    public final LiveLoadingDialog getLoadingDialog() {
        if (this.mLoadingDialog == null) {
            this.mLoadingDialog = new LiveLoadingDialog(C0PLD.LIZ(getContext()));
        }
        LiveLoadingDialog liveLoadingDialog = this.mLoadingDialog;
        Intrinsics.checkNotNull(liveLoadingDialog);
        return liveLoadingDialog;
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStop() {
        super.onStop();
        if (!this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onStart() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
        this.mCompositeDisposable.add(C1478570oTE.LIZ().LIZJ(C19599911fW.class).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 5), 1)));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!Intrinsics.areEqual(C0WPQ.LIZIZ, name)) {
            C0WPQ.LIZIZ = name;
            C0WPQ.LIZJ = 0L;
        }
        if (C0WPQ.LIZ(500L)) {
            return;
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.callback = new C0WP4(this);
        initBottomSheet(this);
        C19600411fb.LIZ();
    }

    public final void setMContentView(View view) {
        this.mContentView = view;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        Intrinsics.checkNotNullParameter(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(BottomSheetDialog bottomSheetDialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(bottomSheetDialog);
        }
        super.onStart();
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null) {
            this.dismissListenerList.add(onDismissListener);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, this.dismissListener);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (this.mIsPause) {
                onResume();
            }
        } else {
            if (this.mIsPause) {
                return;
            }
            onPause();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    private final void initBottomSheet(BottomSheetDialog bottomSheetDialog) {
        int[] iArrInitDialogSize = initDialogSize();
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundResource(R.color.transparent);
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
            if (this.isPortrait) {
                bottomSheetBehaviorFrom.setHideable(enableSlide());
                bottomSheetBehaviorFrom.setPeekHeight(iArrInitDialogSize[1]);
            } else {
                bottomSheetBehaviorFrom.setHideable(false);
                bottomSheetBehaviorFrom.setPeekHeight(C826900WPd.LJII());
            }
            C0WP4 c0wp4 = this.callback;
            if (c0wp4 != null) {
                bottomSheetBehaviorFrom.setBottomSheetCallback(c0wp4);
            }
            this.mBehavior = bottomSheetBehaviorFrom;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (!this.isPortrait) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = C826900WPd.LIZIZ(393.0f);
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = iArrInitDialogSize[3];
                layoutParams2.gravity = horizontalGravity();
            } else {
                ((ViewGroup.MarginLayoutParams) layoutParams2).width = iArrInitDialogSize[0];
                ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
                layoutParams2.gravity = verticalGravity();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams2);
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.mBehavior;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setPeekHeight(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            }
        }
        View viewFindViewById2 = bottomSheetDialog.findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, new View.OnTouchListener() { // from class: X.0WPR
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    view.performClick();
                    return false;
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        int iIntValue;
        Window window;
        View view;
        if (this.isPortrait) {
            getContext().setTheme(R.style.__res_0x7f12080e);
        } else {
            getContext().setTheme(R.style.__res_0x7f120819);
        }
        super.onCreate(bundle);
        ViewGroup viewGroup = null;
        this.mContentView = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1400, (ViewGroup) null);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int layoutId = getLayoutId();
        View view2 = this.mContentView;
        if (view2 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.izy);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, layoutId, viewGroup, true);
        if (getBackgroundId() != null && (view = this.mContentView) != null) {
            Integer backgroundId = getBackgroundId();
            Intrinsics.checkNotNull(backgroundId);
            view.setBackgroundResource(backgroundId.intValue());
        }
        View view3 = this.mContentView;
        Intrinsics.checkNotNull(view3);
        setContentView(view3);
        initView();
        View view4 = this.mContentView;
        Intrinsics.checkNotNull(view4);
        initTrack(view4);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS708S0100000_20(this, 1));
        if (!isBgDim()) {
            Window window2 = getWindow();
            if (window2 != null) {
                window2.setBackgroundDrawable(new ColorDrawable(0));
            }
            Window window3 = getWindow();
            if (window3 != null) {
                window3.setDimAmount(0.0f);
            }
        }
        if (C0WPS.LIZ() && (window = getWindow()) != null) {
            window.setType(1000);
        }
        int[] iArrInitDialogSize = initDialogSize();
        if (this.isPortrait) {
            int i = iArrInitDialogSize[1];
            int iLIZJ = -1;
            if (i != -1) {
                iLIZJ = C0WTU.LIZJ(getContext()) + i;
            }
            Integer num = this.specifyPortraitWidth;
            if (num == null) {
                iIntValue = C826900WPd.LJIIIIZZ();
            } else {
                iIntValue = num.intValue();
            }
            Window window4 = getWindow();
            if (window4 != null) {
                window4.setLayout(iIntValue, iLIZJ);
            }
            Window window5 = getWindow();
            if (window5 != null) {
                window5.setGravity(80);
                return;
            }
            return;
        }
        Window window6 = getWindow();
        if (window6 != null) {
            window6.setLayout(iArrInitDialogSize[2] + C0WTU.LIZJ(getContext()), iArrInitDialogSize[3]);
        }
        Window window7 = getWindow();
        if (window7 == null) {
            return;
        }
        window7.setGravity(8388613);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(bottomSheetDialog, onDismissListener);
    }

    public final void setOnBottomSheetCallback(Function2<? super View, ? super Integer, Unit> function2, Function2<? super View, ? super Float, Unit> function22) {
        C0WP4 c0wp4 = this.callback;
        if (c0wp4 != null) {
            c0wp4.LIZIZ = function2;
            c0wp4.LIZJ = function22;
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(BottomSheetDialog bottomSheetDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.bas239", "INVOKESPECIAL_com_bytedance_android_gamecp_business_BaseGamePromoteDialogV2_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGamePromoteDialogV2(Context mContext, Integer num) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.specifyPortraitWidth = num;
        this.isPortrait = !C0WPS.LIZ();
        this.mCompositeDisposable = new CompositeDisposable();
        this.mIsPause = true;
        this.defaultSize = new int[]{-1, -2, C826900WPd.LIZIZ(393.0f), -1};
        this.dismissListenerList = new ArrayList();
        this.dismissListener = new ADListenerS708S0100000_20(this, 0);
    }
}
