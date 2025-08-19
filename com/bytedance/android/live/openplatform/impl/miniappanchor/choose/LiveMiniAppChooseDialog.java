package com.bytedance.android.live.openplatform.impl.miniappanchor.choose;

import X.C071K;
import X.C1303400juh;
import X.C1333790khi;
import X.C1621630sBy;
import X.InterfaceC1469000oDn;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.MiniAppChooseContainerFragment;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class LiveMiniAppChooseDialog extends LiveDialogFragment implements InterfaceC1469000oDn {
    public static final C1303400juh Companion = new Object() { // from class: X.0juh
    };
    public final Lazy chooseFragment$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS859S0100000_28(this, 9));
    public C1333790khi startParameter;

    @Override // X.InterfaceC1469000oDn
    public void close() {
        dismiss();
    }

    @Override // X.InterfaceC1469000oDn
    public C1333790khi getStartParameter() {
        return this.startParameter;
    }

    private final MiniAppChooseContainerFragment getChooseFragment() {
        return (MiniAppChooseContainerFragment) this.chooseFragment$delegate.getValue();
    }

    public void setStartParameter(C1333790khi c1333790khi) {
        this.startParameter = c1333790khi;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c20);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setStatusBarColor(C1621630sBy.LJ(R.color.transparent));
        }
        Window window3 = dialogOnCreateDialog.getWindow();
        if (window3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window3, C1621630sBy.LJ(R.color.__res_0x7f0603d9));
        }
        Window window4 = dialogOnCreateDialog.getWindow();
        if (window4 != null) {
            window4.setDimAmount(0.0f);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        if (getChildFragmentManager().findFragmentByTag("MiniAppChooseContainerFragment") == null) {
            fragmentTransactionBeginTransaction.add(R.id.djt, getChooseFragment(), "MiniAppChooseContainerFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f1e, viewGroup, false);
    }
}
