package com.bytedance.android.livesdk.chatroom.ui;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C1869207Dr;
import X.C1869507Du;
import X.C1869607Dv;
import X.C1869807Dx;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C818860VxZ;
import X.RunnableC1869307Ds;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.SpannableStringUtils;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.livesdk.chatroom.ui.QuitRoomWithTaskDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import java.util.Date;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class QuitRoomWithTaskDialog extends Dialog {
    public static final C1869807Dx Companion = new Object() { // from class: X.07Dx
    };
    public final RunnableC1869307Ds countDownRunnable;
    public Runnable mAfterQuitRunnable;
    public String mContent;
    public C1869607Dv mContentMemory;
    public TextView mContentTextView;
    public Context mContext;
    public int mCountdown;
    public WeakHandler mHandle;
    public Button mLeftButton;
    public boolean mLeftButtonClickFlag;
    public Button mRightButton;
    public boolean mRightButtonClickFlag;
    public View mRootView;
    public TextView mTopTitle;

    public void com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        WeakHandler weakHandler = this.mHandle;
        if (weakHandler != null) {
            weakHandler.postDelayed(this.countDownRunnable, 1000L);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        WeakHandler weakHandler = this.mHandle;
        if (weakHandler != null) {
            QmiHandler.removeCallbacks2(weakHandler, this.countDownRunnable);
        }
        if (!this.mLeftButtonClickFlag && !this.mRightButtonClickFlag) {
            logQuitDialogPopupClick("close");
        }
    }

    private final void setRetainContent() {
        String str;
        int i;
        int i2;
        C1869607Dv c1869607Dv = this.mContentMemory;
        if (c1869607Dv != null) {
            str = c1869607Dv.LIZ;
        } else {
            str = null;
        }
        if ("ad_reward_retain_data".equals(str)) {
            i = R.string.__res_0x7f11a19d;
            i2 = R.string.__res_0x7f11a19e;
        } else {
            i = R.string.__res_0x7f11a199;
            i2 = R.string.__res_0x7f11ac78;
        }
        Button button = this.mLeftButton;
        if (button != null) {
            button.setText(i);
        }
        TextView textView = this.mTopTitle;
        if (textView != null) {
            textView.setText(i2);
        }
    }

    private final void bindView() {
        this.mContentTextView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.va4);
        this.mTopTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.va5);
        this.mLeftButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.va1);
        this.mRightButton = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.e6s);
        Button button = this.mLeftButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS41S0100000_3(this, 141));
        }
        Button button2 = this.mRightButton;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS41S0100000_3(this, 142));
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.07Dw
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.logQuitDialogPopupShow();
            }
        });
        setCountDownContent();
        setRetainContent();
    }

    public final void logQuitDialogPopupShow() {
        String strLIZIZ;
        C1869507Du c1869507DuLIZIZ;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("remaining", String.valueOf(this.mCountdown / 1000));
        C1869607Dv c1869607Dv = this.mContentMemory;
        if (c1869607Dv == null || (c1869507DuLIZIZ = c1869607Dv.LIZIZ()) == null || (strLIZIZ = c1869507DuLIZIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        pairArr[1] = TuplesKt.to("score", strLIZIZ);
        C2359291HGy.LIZLLL().sendLog("livesdk_keep_popup_show", MapsKt__MapsKt.mutableMapOf(pairArr), Room.class, C274780Aj3.class);
    }

    public final void setCountDownContent() {
        int i;
        String str = this.mContent;
        int length = str.length();
        int i2 = 0;
        while (true) {
            i = -1;
            if (i2 < length) {
                if (str.charAt(i2) == '{') {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        String strSubstring = str.substring(0, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String str2 = this.mContent;
        int length2 = str2.length();
        int i3 = 0;
        while (true) {
            if (i3 >= length2) {
                break;
            }
            if (str2.charAt(i3) == '}') {
                i = i3;
                break;
            }
            i3++;
        }
        String strSubstring2 = str2.substring(i + 1, this.mContent.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String videoDuration = TimeUtils.formatVideoDuration(this.mCountdown);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strSubstring);
        sb.append(videoDuration);
        sb.append(strSubstring2);
        SpannableString diffColorSpannable = SpannableStringUtils.getDiffColorSpannable(StringBuilderCache.release(sb), strSubstring.length(), strSubstring.length() + videoDuration.length(), -65536);
        TextView textView = this.mContentTextView;
        if (textView != null) {
            textView.setText(diffColorSpannable);
        }
        this.mCountdown -= 1000;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(QuitRoomWithTaskDialog quitRoomWithTaskDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(quitRoomWithTaskDialog, false);
        }
        quitRoomWithTaskDialog.com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(QuitRoomWithTaskDialog quitRoomWithTaskDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(quitRoomWithTaskDialog, true);
        }
        quitRoomWithTaskDialog.com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(QuitRoomWithTaskDialog quitRoomWithTaskDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(quitRoomWithTaskDialog, false);
        }
        quitRoomWithTaskDialog.com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_ui_QuitRoomWithTaskDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public final void logQuitDialogPopupClick(String str) {
        String strLIZIZ;
        C1869507Du c1869507DuLIZIZ;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("remaining", String.valueOf(this.mCountdown / 1000));
        C1869607Dv c1869607Dv = this.mContentMemory;
        if (c1869607Dv == null || (c1869507DuLIZIZ = c1869607Dv.LIZIZ()) == null || (strLIZIZ = c1869507DuLIZIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        pairArr[1] = TuplesKt.to("score", strLIZIZ);
        pairArr[2] = TuplesKt.to("click_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_keep_popup_click", MapsKt__MapsKt.mutableMapOf(pairArr), Room.class, C274780Aj3.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.07Ds] */
    public QuitRoomWithTaskDialog(Context context, WeakHandler weakHandler, Runnable afterQuitRunnable) {
        int iLongValue;
        String strLIZ;
        C1869507Du c1869507DuLIZIZ;
        Long lLIZ;
        super(context, R.style.__res_0x7f120bfa);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(weakHandler, "weakHandler");
        Intrinsics.checkNotNullParameter(afterQuitRunnable, "afterQuitRunnable");
        this.countDownRunnable = new Runnable() { // from class: X.07Ds
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                QuitRoomWithTaskDialog quitRoomWithTaskDialog = this.a;
                if (quitRoomWithTaskDialog.mCountdown >= 1000) {
                    quitRoomWithTaskDialog.setCountDownContent();
                    WeakHandler weakHandler2 = this.a.mHandle;
                    if (weakHandler2 != null) {
                        weakHandler2.postDelayed(this, 1000L);
                        return;
                    }
                    return;
                }
                WeakHandler weakHandler3 = quitRoomWithTaskDialog.mHandle;
                if (weakHandler3 != null) {
                    QmiHandler.removeCallbacks2(weakHandler3, this);
                }
                this.a.dismiss();
            }
        };
        this.mCountdown = 180000;
        this.mContent = "再逛{count_down}可获得500金币，确定要退出吗？";
        this.mContext = context;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3aa8, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.mRootView = viewInflate;
        setContentView(viewInflate);
        this.mHandle = weakHandler;
        C1869607Dv c1869607DvLIZIZ = C1869207Dr.LIZIZ();
        this.mContentMemory = c1869607DvLIZIZ;
        if (c1869607DvLIZIZ != null && (c1869507DuLIZIZ = c1869607DvLIZIZ.LIZIZ()) != null && (lLIZ = c1869507DuLIZIZ.LIZ()) != null) {
            iLongValue = (int) (lLIZ.longValue() - new Date().getTime());
        } else {
            iLongValue = 0;
        }
        this.mCountdown = iLongValue;
        this.mAfterQuitRunnable = afterQuitRunnable;
        C1869607Dv c1869607Dv = this.mContentMemory;
        if (c1869607Dv != null && (strLIZ = c1869607Dv.LIZ()) != null) {
            this.mContent = strLIZ;
        }
        bindView();
    }
}
