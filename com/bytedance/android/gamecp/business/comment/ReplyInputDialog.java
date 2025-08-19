package com.bytedance.android.gamecp.business.comment;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2546809rj;
import X.C818860VxZ;
import X.C826900WPd;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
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
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class ReplyInputDialog extends Dialog {
    public String mCommentId;
    public View mContentView;
    public String mEnterFrom;
    public ReplyInputView mInputView;
    public int mPrePosition;
    public String mReplyCommentLevel;
    public GamePromoteCommentViewModel mViewModel;

    public void com_bytedance_android_gamecp_business_comment_ReplyInputDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_comment_ReplyInputDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_comment_ReplyInputDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILL(this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        EditText editText;
        super.dismiss();
        ReplyInputView replyInputView = this.mInputView;
        if (replyInputView != null && (editText = replyInputView.a) != null) {
            editText.removeTextChangedListener(replyInputView.d);
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIILJJIL(this);
    }

    private final Map<String, String> getPageAttrs() {
        C2546809rj c2546809rj;
        HashMap map = new HashMap();
        map.put("comment_order", String.valueOf(this.mPrePosition));
        map.put("comment_id", this.mCommentId);
        GamePromoteCommentViewModel gamePromoteCommentViewModel = this.mViewModel;
        if (gamePromoteCommentViewModel != null && (c2546809rj = gamePromoteCommentViewModel.r) != null) {
            map.put("comment_keyword", String.valueOf(c2546809rj.b));
            map.put("comment_count", String.valueOf(c2546809rj.c));
        }
        return map;
    }

    public final void initView() {
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
        }
        final ReplyInputView replyInputView = (ReplyInputView) findViewById(R.id.lxb);
        this.mInputView = replyInputView;
        if (replyInputView != null) {
            TextView textView = replyInputView.b;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIIIIZZ(textView);
            }
            EditText editText = replyInputView.a;
            if (editText != null) {
                UtilityKotlinExtentionsKt.LJIIJ(editText);
            }
            ImageView imageView = replyInputView.c;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIIJ(imageView);
            }
            EditText editText2 = replyInputView.a;
            if (editText2 != null) {
                TimonTransmit.android_view_View_postDelayed(editText2, new Runnable() { // from class: X.04wZ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InputMethodManager inputMethodManager;
                        EditText editText3 = replyInputView.a;
                        if (editText3 != null) {
                            editText3.setFocusable(true);
                        }
                        EditText editText4 = replyInputView.a;
                        if (editText4 != null) {
                            editText4.requestFocus();
                        }
                        Object systemService = replyInputView.getContext().getSystemService("input_method");
                        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                            inputMethodManager.showSoftInput(replyInputView.a, 1);
                        }
                    }
                }, 100L);
            }
        }
    }

    private final void initWindow() {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
            if (attributes != null) {
                attributes.gravity = 80;
                attributes.width = -1;
            }
        } else {
            attributes = null;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setDimAmount(0.5f);
        }
    }

    private final void initTrack() {
        ImageView mPublish;
        String str;
        Long l;
        C2546809rj c2546809rj;
        C2546809rj c2546809rj2;
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIJJLI(this, this.mContentView, "comment_reply_write", getPageAttrs(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("previous_page", this.mEnterFrom)), true, false);
        ReplyInputView replyInputView = this.mInputView;
        if (replyInputView != null && (mPublish = replyInputView.getMPublish()) != null) {
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("comment_order", String.valueOf(this.mPrePosition));
            pairArr[1] = TuplesKt.to("comment_id", this.mCommentId);
            pairArr[2] = TuplesKt.to("reply_comment_level", this.mReplyCommentLevel);
            GamePromoteCommentViewModel gamePromoteCommentViewModel = this.mViewModel;
            if (gamePromoteCommentViewModel == null || (c2546809rj2 = gamePromoteCommentViewModel.r) == null || (str = c2546809rj2.b) == null) {
                str = "";
            }
            pairArr[3] = TuplesKt.to("comment_keyword", str);
            GamePromoteCommentViewModel gamePromoteCommentViewModel2 = this.mViewModel;
            if (gamePromoteCommentViewModel2 != null && (c2546809rj = gamePromoteCommentViewModel2.r) != null) {
                l = c2546809rj.c;
            } else {
                l = null;
            }
            pairArr[4] = TuplesKt.to("comment_count", String.valueOf(l));
            GamecpTracker.LJIIZILJ(mPublish, "comment_reply_write", MapsKt__MapsKt.mapOf(pairArr), new TrackRegisterStrategy() { // from class: X.0WO1
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 4;
                }
            }, false, 48);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReplyInputDialog replyInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replyInputDialog, false);
        }
        replyInputDialog.com_bytedance_android_gamecp_business_comment_ReplyInputDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReplyInputDialog replyInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replyInputDialog, true);
        }
        replyInputDialog.com_bytedance_android_gamecp_business_comment_ReplyInputDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReplyInputDialog replyInputDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(replyInputDialog, false);
        }
        replyInputDialog.com_bytedance_android_gamecp_business_comment_ReplyInputDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public final void setOnSendClickListener(Function1<? super String, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        ReplyInputView replyInputView = this.mInputView;
        if (replyInputView != null) {
            replyInputView.setOnSendClickListener(new ALambdaS888S0100000_4((Function1) action, 19));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplyInputDialog(Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mEnterFrom = "";
        this.mCommentId = "";
        this.mReplyCommentLevel = "";
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d13a5, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mContentView = viewInflate;
        setContentView(viewInflate);
        initWindow();
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_comment_ReplyInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public final void bindData(String str, String enterFrom, int i, String commentId, String replyCommentLevel, GamePromoteCommentViewModel gamePromoteCommentViewModel) {
        ReplyInputView replyInputView;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(commentId, "commentId");
        Intrinsics.checkNotNullParameter(replyCommentLevel, "replyCommentLevel");
        if (str != null && str.length() > 0 && (replyInputView = this.mInputView) != null) {
            replyInputView.setHintText(C826900WPd.LJIIJJI(R.string.__res_0x7f11984a, str));
        }
        this.mEnterFrom = enterFrom;
        this.mPrePosition = i;
        this.mCommentId = commentId;
        this.mReplyCommentLevel = replyCommentLevel;
        this.mViewModel = gamePromoteCommentViewModel;
        initTrack();
    }
}
