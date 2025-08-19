package com.bytedance.android.live.recharge;

import X.C1621630sBy;
import X.C21155417jp;
import X.C21159317kS;
import X.C21164117lE;
import X.C21190617pV;
import X.C21198317qk;
import X.C633220Olp;
import X.InterfaceC21157517kA;
import Y.ACListenerS80S0100000_43;
import Y.ADListenerS723S0100000_43;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RechargeSecurityConfirmDialogFragment extends LiveDialogFragment {
    public static final C21190617pV Companion = new Object() { // from class: X.17pV
    };
    public TextView mCancelBtn;
    public HSImageView mCloseBtn;
    public Context mContext;
    public boolean mIsShowToast = true;
    public TextView mOkBtn;
    public InterfaceC21157517kA mRechargeDialogContext;
    public View mRootView;
    public TextView mRuleText2;
    public ToggleButton mToggleBtn1;
    public LinearLayoutCompat mToggleBtn1Container;
    public ToggleButton mToggleBtn2;
    public LinearLayoutCompat mToggleBtn2Container;
    public ToggleButton mToggleBtn3;
    public LinearLayoutCompat mToggleBtn3Container;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/recharge/RechargeSecurityConfirmDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RechargeSecurityConfirmDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        InterfaceC21157517kA interfaceC21157517kA;
        super.dismiss();
        if (this.mIsShowToast && (interfaceC21157517kA = this.mRechargeDialogContext) != null) {
            interfaceC21157517kA.LJII();
        }
    }

    private final boolean isAllToggleChecked() {
        ToggleButton toggleButton;
        ToggleButton toggleButton2;
        ToggleButton toggleButton3 = this.mToggleBtn1;
        if (toggleButton3 != null && toggleButton3.isChecked() && (toggleButton = this.mToggleBtn2) != null && toggleButton.isChecked() && (toggleButton2 = this.mToggleBtn3) != null && toggleButton2.isChecked()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (isVertical()) {
            i = R.style.__res_0x7f120b77;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
    }

    private final void toggleBtnClickFun(ToggleButton toggleButton) {
        boolean z = false;
        if (toggleButton != null) {
            if (toggleButton.isChecked()) {
                z = true;
            }
            toggleButton.setChecked(!z);
        }
        if (isAllToggleChecked()) {
            TextView textView = this.mOkBtn;
            if (textView != null) {
                textView.setAlpha(1.0f);
                return;
            }
            return;
        }
        TextView textView2 = this.mOkBtn;
        if (textView2 == null) {
            return;
        }
        textView2.setAlpha(0.3f);
    }

    public static final void onViewCreated$lambda$2(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, View view) {
        rechargeSecurityConfirmDialogFragment.toggleBtnClickFun(rechargeSecurityConfirmDialogFragment.mToggleBtn1);
    }

    public static final void onViewCreated$lambda$3(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, View view) {
        rechargeSecurityConfirmDialogFragment.toggleBtnClickFun(rechargeSecurityConfirmDialogFragment.mToggleBtn2);
    }

    public static final void onViewCreated$lambda$4(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, View view) {
        rechargeSecurityConfirmDialogFragment.toggleBtnClickFun(rechargeSecurityConfirmDialogFragment.mToggleBtn3);
    }

    public static final void onViewCreated$lambda$5(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, View view) {
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_recharge_safe_confirm_cancel_click", false);
        rechargeSecurityConfirmDialogFragment.dismiss();
    }

    public static final void onViewCreated$lambda$6(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, View view) {
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_recharge_safe_confirm_cancel_click", false);
        rechargeSecurityConfirmDialogFragment.dismiss();
    }

    public static final void onViewCreated$lambda$1(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, DialogInterface dialogInterface) {
        if (rechargeSecurityConfirmDialogFragment.mIsShowToast) {
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f1192f4), 0);
        }
        InterfaceC21157517kA interfaceC21157517kA = rechargeSecurityConfirmDialogFragment.mRechargeDialogContext;
        if (interfaceC21157517kA != null) {
            C21159317kS.LIZ(interfaceC21157517kA, false);
        }
    }

    public static final void onViewCreated$lambda$7(RechargeSecurityConfirmDialogFragment rechargeSecurityConfirmDialogFragment, View view) {
        if (rechargeSecurityConfirmDialogFragment.isAllToggleChecked()) {
            C21155417jp.LJIIJJI(0L, "livesdk_recharge_recharge_safe_confirm_continue_click", false);
            InterfaceC21157517kA interfaceC21157517kA = rechargeSecurityConfirmDialogFragment.mRechargeDialogContext;
            if (interfaceC21157517kA != null) {
                C21164117lE.LIZ(interfaceC21157517kA);
            }
            rechargeSecurityConfirmDialogFragment.mIsShowToast = false;
            rechargeSecurityConfirmDialogFragment.dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C21155417jp.LJIIJJI(0L, "livesdk_recharge_recharge_safe_confirm_panel_show", false);
        View view2 = this.mRootView;
        if (view2 != null) {
            this.mToggleBtn1 = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wli);
            this.mToggleBtn2 = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wlk);
            this.mToggleBtn3 = (ToggleButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wln);
            this.mToggleBtn1Container = (LinearLayoutCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wlj);
            this.mToggleBtn2Container = (LinearLayoutCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wlm);
            this.mToggleBtn3Container = (LinearLayoutCompat) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wlo);
            this.mCancelBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cancel_btn);
            this.mOkBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sib);
            this.mCloseBtn = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c_x_res_0x7f0a19ab);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.wlg);
            this.mRuleText2 = textView;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1192f0, C633220Olp.LIZ()));
            }
        }
        setOnDismissListener(new ADListenerS723S0100000_43(this, 9));
        LinearLayoutCompat linearLayoutCompat = this.mToggleBtn1Container;
        if (linearLayoutCompat != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutCompat, new ACListenerS80S0100000_43(this, 132));
        }
        LinearLayoutCompat linearLayoutCompat2 = this.mToggleBtn2Container;
        if (linearLayoutCompat2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutCompat2, new ACListenerS80S0100000_43(this, 133));
        }
        LinearLayoutCompat linearLayoutCompat3 = this.mToggleBtn3Container;
        if (linearLayoutCompat3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayoutCompat3, new ACListenerS80S0100000_43(this, 134));
        }
        HSImageView hSImageView = this.mCloseBtn;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS80S0100000_43(this, 135));
        }
        ToggleButton toggleButton = this.mToggleBtn1;
        if (toggleButton != null) {
            toggleButton.setClickable(false);
        }
        ToggleButton toggleButton2 = this.mToggleBtn2;
        if (toggleButton2 != null) {
            toggleButton2.setClickable(false);
        }
        ToggleButton toggleButton3 = this.mToggleBtn3;
        if (toggleButton3 != null) {
            toggleButton3.setClickable(false);
        }
        TextView textView2 = this.mCancelBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS80S0100000_43(this, 136));
        }
        TextView textView3 = this.mOkBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS80S0100000_43(this, 137));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a7d, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
