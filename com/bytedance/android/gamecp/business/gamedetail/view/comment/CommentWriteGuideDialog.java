package com.bytedance.android.gamecp.business.gamedetail.view.comment;

import X.C1261570ipE;
import X.C818860VxZ;
import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class CommentWriteGuideDialog extends Dialog {
    public String _context;
    public String _title;
    public TextView contentText;
    public TextView knowButton;
    public Function0<Unit> knowButtonClick;
    public TextView titleText;

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final Function0<Unit> getKnowButtonClick() {
        return this.knowButtonClick;
    }

    private final void initListener() {
        TextView textView = this.knowButton;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 106));
        }
    }

    private final void initData() {
        TextView textView = this.titleText;
        if (textView != null) {
            textView.setText(this._title);
        }
        TextView textView2 = this.contentText;
        if (textView2 != null) {
            textView2.setText(this._context);
        }
    }

    private final void initView() {
        this.knowButton = (TextView) findViewById(R.id.d_u_res_0x7f0a2038);
        this.titleText = (TextView) findViewById(R.id.d_w_res_0x7f0a203a);
        this.contentText = (TextView) findViewById(R.id.d_s_res_0x7f0a2036);
    }

    public final void setKnowButtonClick(Function0<Unit> function0) {
        this.knowButtonClick = function0;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommentWriteGuideDialog commentWriteGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentWriteGuideDialog, false);
        }
        commentWriteGuideDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommentWriteGuideDialog commentWriteGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentWriteGuideDialog, true);
        }
        commentWriteGuideDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommentWriteGuideDialog commentWriteGuideDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentWriteGuideDialog, false);
        }
        commentWriteGuideDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentWriteGuideDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d1387);
        setCanceledOnTouchOutside(false);
        initView();
        initData();
        initListener();
    }

    public final void initTxt(String str, String str2) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            this._title = str;
        }
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            this._context = str2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentWriteGuideDialog(Context context, Function0<Unit> function0) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        this.knowButtonClick = function0;
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11983b);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
        this._title = strLJIIJ;
        String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f119839);
        Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
        this._context = strLJIIJ2;
    }
}
