package com.bytedance.android.gamecp.business.gamedetail.view.comment;

import X.C1261570ipE;
import X.C818860VxZ;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CommentDeleteConfirmDialog extends Dialog {
    public TextView contentText;
    public Button leftButton;
    public Button rightButton;
    public TextView titleText;

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final TextView getContentText() {
        TextView textView = this.contentText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentText");
        return null;
    }

    public final Button getLeftButton() {
        Button button = this.leftButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("leftButton");
        return null;
    }

    public final Button getRightButton() {
        Button button = this.rightButton;
        if (button != null) {
            return button;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rightButton");
        return null;
    }

    public final TextView getTitleText() {
        TextView textView = this.titleText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("titleText");
        return null;
    }

    private final void initView() {
        View viewFindViewById = findViewById(R.id.c___res_0x7f0a196a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setTitleText((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.c_s_res_0x7f0a1956);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        setContentText((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.lm__res_0x7f0a4ee3);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        setLeftButton((Button) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.r56);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        setRightButton((Button) viewFindViewById4);
    }

    public final void setContentText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.contentText = textView;
    }

    public final void setLeftButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.leftButton = button;
    }

    public final void setRightButton(Button button) {
        Intrinsics.checkNotNullParameter(button, "<set-?>");
        this.rightButton = button;
    }

    public final void setTitleText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.titleText = textView;
    }

    public static void INVOKESPECIAL_com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CommentDeleteConfirmDialog commentDeleteConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentDeleteConfirmDialog, false);
        }
        commentDeleteConfirmDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog__hide$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CommentDeleteConfirmDialog commentDeleteConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentDeleteConfirmDialog, true);
        }
        commentDeleteConfirmDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CommentDeleteConfirmDialog commentDeleteConfirmDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(commentDeleteConfirmDialog, false);
        }
        commentDeleteConfirmDialog.com_bytedance_android_gamecp_business_gamedetail_view_comment_CommentDeleteConfirmDialog__onStop$___twin___();
    }

    private final void initTrack(String str, String str2) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIJJLI(this, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, str, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap(), false, false);
        }
        GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
        GamecpTracker.LJIIZILJ(getLeftButton(), str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button", "cancel")), new TrackRegisterStrategy() { // from class: X.053I
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 0;
            }
        }, false, 48);
        GamecpTracker.LJIIZILJ(getRightButton(), str2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button", "delete")), new TrackRegisterStrategy() { // from class: X.053J
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 0;
            }
        }, false, 48);
    }

    public final void bindData(String str, String str2, String str3) {
        getTitleText().setText(str);
        getContentText().setText(str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentDeleteConfirmDialog(Context context, String tracePageName, String traceModuleName) {
        super(context, R.style.__res_0x7f12081d);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tracePageName, "tracePageName");
        Intrinsics.checkNotNullParameter(traceModuleName, "traceModuleName");
        setContentView(R.layout.__res_0x7f0d1385);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        initView();
        initTrack(tracePageName, traceModuleName);
    }
}
