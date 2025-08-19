package com.bytedance.android.livesdk.chatroom.backtrack;

import X.C07F3;
import X.C1254790ieI;
import X.C1621630sBy;
import X.C1773306qG;
import X.C1773506qI;
import X.C1773606qJ;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1265304qW;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LiveAnchorBacktrackPreviewDialog extends CommonBottomDialog implements Observer<KVData> {
    public IAnchorBacktrackService mBacktrackService;
    public View mCancelView;
    public DataCenter mDateCenter;
    public View mDownloadView;
    public TextView mLoadingPercentView;
    public LiveCircleProgressView mLoadingProgressView;
    public View mLoadingView;
    public int mMode;
    public LiveVideoPreviewView mPreviewView;
    public View mSaveDraftView;
    public TextView mTitleView;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3a01;
    }

    public void internalOnCancel() {
        super.cancel();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.mDateCenter.removeObserver(this);
        super.onDetachedFromWindow();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        DataCenter dataCenter = this.mDateCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_backtrack_preview_dialog_show", Boolean.FALSE);
        }
        C07F3.LIZLLL().LJI("ANCHOR_BACKTRACK");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mDateCenter.observeForever("data_backtrack_state_changed", this);
        this.mDateCenter.observeForever("data_backtrack_progress_changed", this);
        this.mDateCenter.observeForever("data_backtrack_operation_progress_changed", this);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, X.C06QI
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        DataCenter dataCenter = this.mDateCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_backtrack_preview_dialog_show", Boolean.TRUE);
        }
        C07F3.LIZLLL().LIZIZ(this, "ANCHOR_BACKTRACK");
    }

    private void initViewForDownload() {
        this.mCancelView.setEnabled(false);
        this.mDownloadView.setEnabled(false);
        this.mSaveDraftView.setEnabled(false);
        this.mCancelView.setAlpha(0.5f);
        this.mDownloadView.setAlpha(0.5f);
        this.mSaveDraftView.setAlpha(0.5f);
        this.mTitleView.setText(R.string.__res_0x7f118e83);
        this.mLoadingView.setVisibility(0);
        this.mPreviewView.setFirstFrameMode();
        updatePercent(this.mBacktrackService.LIZJ());
    }

    private void initViewForSaveDraft() {
        this.mCancelView.setEnabled(false);
        this.mDownloadView.setEnabled(false);
        this.mSaveDraftView.setEnabled(false);
        this.mCancelView.setAlpha(0.5f);
        this.mDownloadView.setAlpha(0.5f);
        this.mSaveDraftView.setAlpha(0.5f);
        this.mTitleView.setText(R.string.__res_0x7f118e84);
        this.mLoadingView.setVisibility(0);
        this.mPreviewView.setFirstFrameMode();
        updatePercent(this.mBacktrackService.LIZJ());
    }

    private void onCancelClick() {
        int i = this.mMode;
        if (i != 1 && i != 4) {
            this.mBacktrackService.LIZLLL();
            dismiss();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackCancelDialog(this.mDateCenter, getContext(), new InterfaceC1265304qW() { // from class: X.07CZ
                @Override // X.InterfaceC1265304qW
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1265304qW
                public final void LIZ() {
                    this.LIZ.mBacktrackService.LIZLLL();
                    this.LIZ.dismiss();
                }
            }));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        IAnchorBacktrackService iAnchorBacktrackService = this.mBacktrackService;
        if (iAnchorBacktrackService == null) {
            return;
        }
        IAnchorBacktrackService.State state = iAnchorBacktrackService.getState();
        if (state == null) {
            internalOnCancel();
        } else if (state == IAnchorBacktrackService.State.BACKTRACK_DONE) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAnchorBacktrackCancelDialog(this.mDateCenter, getContext(), new InterfaceC1265304qW() { // from class: X.07CY
                @Override // X.InterfaceC1265304qW
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1265304qW
                public final void LIZ() {
                    this.LIZ.internalOnCancel();
                    IAnchorBacktrackService iAnchorBacktrackService2 = this.LIZ.mBacktrackService;
                    if (iAnchorBacktrackService2 != null) {
                        iAnchorBacktrackService2.LIZLLL();
                    }
                }
            }));
        } else {
            internalOnCancel();
        }
    }

    private void initViewForBacktrack() {
        this.mCancelView.setEnabled(true);
        this.mDownloadView.setEnabled(false);
        this.mSaveDraftView.setEnabled(false);
        this.mCancelView.setAlpha(1.0f);
        this.mDownloadView.setAlpha(0.5f);
        this.mSaveDraftView.setAlpha(0.5f);
        this.mTitleView.setText(R.string.__res_0x7f118e80);
        this.mLoadingView.setVisibility(0);
        this.mPreviewView.setFirstFrameMode();
        updatePercent(this.mBacktrackService.LIZJ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelView, new ACListenerS41S0100000_3(this, 481));
    }

    private void initViewForNormal() {
        this.mCancelView.setEnabled(true);
        this.mDownloadView.setEnabled(true);
        this.mSaveDraftView.setEnabled(true);
        this.mCancelView.setAlpha(1.0f);
        this.mDownloadView.setAlpha(1.0f);
        this.mSaveDraftView.setAlpha(1.0f);
        this.mTitleView.setText(R.string.__res_0x7f118e82);
        this.mPreviewView.setPreviewMode();
        this.mLoadingView.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mCancelView, new ACListenerS41S0100000_3(this, 478));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDownloadView, new ACListenerS41S0100000_3(this, 479));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mSaveDraftView, new ACListenerS41S0100000_3(this, 480));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewForBacktrack$3(View view) {
        onCancelClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewForNormal$0(View view) {
        onCancelClick();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        super.show();
        DialogLancet.injectIfEnable(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonBottomDialog);
        C1254790ieI.LIZ(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(CommonBottomDialog commonBottomDialog) {
        Intrinsics.checkNotNull(commonBottomDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(commonBottomDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(commonBottomDialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(commonBottomDialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(CommonBottomDialog commonBottomDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        } else {
            ModalEventMonitor.record(3, commonBottomDialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(commonBottomDialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewForNormal$2(View view) {
        if (!isShowing()) {
            return;
        }
        this.mBacktrackService.LJI(getContext());
        dismiss();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(CommonBottomDialog commonBottomDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(commonBottomDialog);
        if (commonBottomDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((commonBottomDialog instanceof BottomSheetDialog) || (commonBottomDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (commonBottomDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(commonBottomDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(commonBottomDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViewForNormal$1(View view) {
        String str;
        if (!isShowing()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        if (LiveFlavorUtils.isDouyin) {
            str = "douyin_";
        } else {
            str = "hotsoon_";
        }
        sb.append(str);
        sb.append(System.currentTimeMillis());
        sb.append(".mp4");
        this.mBacktrackService.LJ(getContext(), StringBuilderCache.release(sb));
        dismiss();
    }

    private void updatePercent(int i) {
        if (this.mLoadingView.getVisibility() == 0) {
            TextView textView = this.mLoadingPercentView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("%");
            textView.setText(StringBuilderCache.release(sb));
            this.mLoadingProgressView.setProgress(i);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(CommonBottomDialog commonBottomDialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_backtrack_LiveAnchorBacktrackPreviewDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(commonBottomDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(commonBottomDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
                c2252541CzJ.LJIIIIZZ(commonBottomDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(commonBottomDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (commonBottomDialog instanceof Dialog) && commonBottomDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(commonBottomDialog));
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        IAnchorBacktrackService.State state;
        if (kVData == null) {
            return;
        }
        if ("data_backtrack_state_changed".equals(kVData.getKey())) {
            C1773306qG c1773306qG = (C1773306qG) kVData.getData();
            if (c1773306qG == null) {
                return;
            }
            IAnchorBacktrackService.State state2 = c1773306qG.LIZ;
            IAnchorBacktrackService.State state3 = c1773306qG.LIZIZ;
            IAnchorBacktrackService.State state4 = IAnchorBacktrackService.State.DOWNLOAD;
            if ((state2 == state4 && state3 == IAnchorBacktrackService.State.DONE) || (state2 == (state = IAnchorBacktrackService.State.SAVE_DRAFT) && state3 == IAnchorBacktrackService.State.DONE)) {
                dismiss();
                return;
            }
            if ((state2 == state4 && state3 == IAnchorBacktrackService.State.BACKTRACK_DONE) || (state2 == state && state3 == IAnchorBacktrackService.State.BACKTRACK_DONE)) {
                this.mMode = 1;
                initViewForNormal();
                return;
            } else {
                if (state2 == IAnchorBacktrackService.State.BACKTRACK_DOING) {
                    if (state3 == IAnchorBacktrackService.State.BACKTRACK_DONE) {
                        this.mMode = 1;
                        this.mPreviewView.setDataSource(new LiveVideoPreviewView.Data(1, this.mBacktrackService.LJFF()));
                        initViewForNormal();
                        return;
                    } else {
                        this.mMode = 5;
                        UIUtils.setText(this.mTitleView, C1621630sBy.LJJIII(R.string.__res_0x7f118e81));
                        UIUtils.setViewVisibility(this.mLoadingView, 8);
                        return;
                    }
                }
                return;
            }
        }
        if ("data_backtrack_operation_progress_changed".equals(kVData.getKey())) {
            C1773506qI c1773506qI = (C1773506qI) kVData.getData();
            if (c1773506qI != null) {
                updatePercent(c1773506qI.LIZ);
                return;
            }
            return;
        }
        if ("data_backtrack_progress_changed".equals(kVData.getKey())) {
            C1773606qJ c1773606qJ = (C1773606qJ) kVData.getData();
            if (c1773606qJ == null) {
                return;
            }
            updatePercent(c1773606qJ.LIZ);
            return;
        }
        if (!"data_save_back_record_preview_info".equals(kVData.getKey()) || !(kVData.getData() instanceof Bitmap)) {
            return;
        }
        this.mPreviewView.setFirstFrameBitmap((Bitmap) kVData.getData());
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        this.mDownloadView = findViewById(R.id.ws__res_0x7f0a9524);
        this.mSaveDraftView = findViewById(R.id.wss);
        this.mCancelView = findViewById(R.id.b5b);
        this.mTitleView = (TextView) findViewById(R.id.title);
        this.mLoadingView = findViewById(R.id.loading);
        this.mLoadingProgressView = (LiveCircleProgressView) findViewById(R.id.progress);
        this.mLoadingPercentView = (TextView) findViewById(R.id.gem);
        this.mPreviewView = (LiveVideoPreviewView) findViewById(R.id.ult);
        this.mLoadingProgressView.setProgressColor(-419430401);
        this.mLoadingProgressView.setCircleWidth(C1621630sBy.LIZJ(3.0f));
        this.mLoadingProgressView.setBgCircleWidth(C1621630sBy.LIZJ(3.0f));
        this.mLoadingProgressView.setBgCircleColor(436207615);
        this.mLoadingProgressView.setMaxProgress(100);
        DataCenter dataCenter = this.mDateCenter;
        if (dataCenter != null && (dataCenter.get("data_save_back_record_preview_info") instanceof Bitmap)) {
            this.mPreviewView.setFirstFrameBitmap((Bitmap) this.mDateCenter.get("data_save_back_record_preview_info"));
        }
        LiveVideoPreviewView liveVideoPreviewView = this.mPreviewView;
        if (this.mDateCenter.get("data_live_mode", (String) LiveMode.VIDEO) == LiveMode.THIRD_PARTY) {
            z = true;
        } else {
            z = false;
        }
        liveVideoPreviewView.setOrientation(z);
        this.mPreviewView.setDataSource(new LiveVideoPreviewView.Data(1, this.mBacktrackService.LJFF()));
        int i = this.mMode;
        if (i == 2) {
            initViewForDownload();
            return;
        }
        if (i == 3) {
            initViewForSaveDraft();
        } else if (i == 4) {
            initViewForBacktrack();
        } else {
            initViewForNormal();
        }
    }

    public LiveAnchorBacktrackPreviewDialog(Context context, DataCenter dataCenter) {
        super(context);
        this.mDateCenter = dataCenter;
        IAnchorBacktrackService iAnchorBacktrackService = (IAnchorBacktrackService) dataCenter.get("data_backtrack_service", (String) null);
        this.mBacktrackService = iAnchorBacktrackService;
        IAnchorBacktrackService.State state = iAnchorBacktrackService.getState();
        if (state == IAnchorBacktrackService.State.DOWNLOAD) {
            this.mMode = 2;
            return;
        }
        if (state == IAnchorBacktrackService.State.SAVE_DRAFT) {
            this.mMode = 3;
        } else if (state == IAnchorBacktrackService.State.BACKTRACK_DOING) {
            this.mMode = 4;
        } else {
            this.mMode = 1;
        }
    }
}
