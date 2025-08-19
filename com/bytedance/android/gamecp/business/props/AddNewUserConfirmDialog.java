package com.bytedance.android.gamecp.business.props;

import X.C826900WPd;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AddNewUserConfirmDialog extends BaseGamePromoteDialogV2 {
    public final AccountInputDialog inputDialog;
    public Function0<Unit> mCallback;
    public final PropDetailPresenter mPresenter;
    public final Map<String, Object> params;

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int getLayoutId() {
        return R.layout.__res_0x7f0d13af;
    }

    public final PropDetailPresenter getMPresenter() {
        return this.mPresenter;
    }

    public final void accountInputDialogShow() {
        PropDetailInfo propDetailInfo;
        AccountInputDialog accountInputDialog = this.inputDialog;
        if (accountInputDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(accountInputDialog);
        }
        PropDetailPresenter propDetailPresenter = this.mPresenter;
        if (propDetailPresenter != null) {
            propDetailInfo = propDetailPresenter.LJIIIIZZ;
        } else {
            propDetailInfo = null;
        }
        GamePromoteTrack.LJIIL(propDetailInfo, "2", this.params);
        dismiss();
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public int[] initDialogSize() {
        return new int[]{-1, -1, C826900WPd.LIZIZ(393.0f), -1};
    }

    @Override // com.bytedance.android.gamecp.business.BaseGamePromoteDialogV2
    public void initView() {
        View viewFindViewById = findViewById(R.id.tv_cancel);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 118));
        }
        View viewFindViewById2 = findViewById(R.id.tv_ok);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 119));
        }
    }

    public final void setOnOkClickListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mCallback = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddNewUserConfirmDialog(Context context, boolean z, PropDetailPresenter propDetailPresenter, AccountInputDialog accountInputDialog, Map<String, Object> params) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.mPresenter = propDetailPresenter;
        this.inputDialog = accountInputDialog;
        this.params = params;
        this.mCallback = AFLambdaS298S0000000_2.get$arr$(4);
    }
}
