package com.bytedance.android.gamecp.business.gamedetail.view.comment;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommentEditorExitConfirmDialog extends Dialog {
    public final Function0<Unit> confirmButtonClick;
    public TextView tvCancel;
    public TextView tvConfirm;

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getConfirmButtonClick() {
        return this.confirmButtonClick;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.d_x);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvCancel = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.d_y);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvConfirm = (TextView) viewFindViewById2;
    }

    private final void initListener() {
        TextView textView = this.tvCancel;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCancel");
            textView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 104));
        TextView textView3 = this.tvConfirm;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvConfirm");
        } else {
            textView2 = textView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 105));
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommentEditorExitConfirmDialog commentEditorExitConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentEditorExitConfirmDialog, false);
        }
        commentEditorExitConfirmDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommentEditorExitConfirmDialog commentEditorExitConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentEditorExitConfirmDialog, true);
        }
        commentEditorExitConfirmDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommentEditorExitConfirmDialog commentEditorExitConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentEditorExitConfirmDialog, false);
        }
        commentEditorExitConfirmDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentEditorExitConfirmDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1386);
        initView();
        initListener();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentEditorExitConfirmDialog(Context context, Function0<Unit> function0) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        this.confirmButtonClick = function0;
    }
}
