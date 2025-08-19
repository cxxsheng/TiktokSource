package com.bytedance.android.live.profit.redpacket.rush;

import X.C07F3;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C17MI;
import X.C624702Pa;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RedPacketLynxDialog extends DialogFragment {
    public Function0<Unit> afterAddView;
    public C17MI hybridCard;
    public Function0<Unit> onDismissListener;
    public boolean showingFlag;

    public final Function0<Unit> getAfterAddView() {
        return this.afterAddView;
    }

    public final C17MI getHybridCard() {
        return this.hybridCard;
    }

    public final Function0<Unit> getOnDismissListener() {
        return this.onDismissListener;
    }

    public final boolean getShowingFlag() {
        return this.showingFlag;
    }

    public final boolean isShowing() {
        Dialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Function0<Unit> function0 = this.onDismissListener;
        if (function0 != null) {
            function0.invoke();
        }
        this.showingFlag = false;
        this.hybridCard = null;
        this.onDismissListener = null;
        this.afterAddView = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewGroup viewGroup;
        super.onDestroyView();
        View view = getView();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
    }

    private final void attachAnnieCard() {
        ViewGroup viewGroup;
        if (this.hybridCard != null && getContext() != null) {
            View view = getView();
            View viewMd = null;
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                C17MI c17mi = this.hybridCard;
                if (c17mi != null) {
                    viewMd = c17mi.Md();
                }
                viewGroup.addView(viewMd);
            }
            Function0<Unit> function0 = this.afterAddView;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void setAfterAddView(Function0<Unit> function0) {
        this.afterAddView = function0;
    }

    public final void setHybridCard(C17MI c17mi) {
        this.hybridCard = c17mi;
    }

    public final void setOnDismissListener(Function0<Unit> function0) {
        this.onDismissListener = function0;
    }

    public final void setShowingFlag(boolean z) {
        this.showingFlag = z;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c4a);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        WindowManager.LayoutParams attributes2;
        Window window3;
        WindowManager.LayoutParams attributes3;
        Window window4;
        WindowManager.LayoutParams attributes4;
        Window window5;
        WindowManager.LayoutParams attributes5;
        Window window6;
        Window window7;
        WindowManager.LayoutParams attributes6;
        Window window8;
        WindowManager.LayoutParams attributes7;
        Window window9;
        WindowManager.LayoutParams attributes8;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window9 = dialog.getWindow()) != null && (attributes8 = window9.getAttributes()) != null) {
            attributes8.width = C1621630sBy.LJJI();
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window8 = dialog2.getWindow()) != null && (attributes7 = window8.getAttributes()) != null) {
            attributes7.height = (int) (C1621630sBy.LJIL() * 0.7f);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window7 = dialog3.getWindow()) != null && (attributes6 = window7.getAttributes()) != null) {
            attributes6.windowAnimations = R.style.__res_0x7f1205f2;
        }
        View view = getView();
        if (view != null) {
            Dialog dialog4 = getDialog();
            if (dialog4 != null) {
                window6 = dialog4.getWindow();
            } else {
                window6 = null;
            }
            adjustLynxLandscapeDialog(window6, view);
        }
        if (PadConfigUtils.LIZ()) {
            Dialog dialog5 = getDialog();
            if (dialog5 != null && (window5 = dialog5.getWindow()) != null && (attributes5 = window5.getAttributes()) != null) {
                attributes5.width = C1621630sBy.LIZJ(375.0f);
            }
            Dialog dialog6 = getDialog();
            if (dialog6 != null && (window4 = dialog6.getWindow()) != null && (attributes4 = window4.getAttributes()) != null) {
                attributes4.gravity = 85;
            }
        }
        if (FoldScreenUtils.LJ()) {
            Dialog dialog7 = getDialog();
            if (dialog7 != null && (window3 = dialog7.getWindow()) != null && (attributes3 = window3.getAttributes()) != null) {
                attributes3.width = C1621630sBy.LIZJ(375.0f);
            }
            Dialog dialog8 = getDialog();
            if (dialog8 != null && (window2 = dialog8.getWindow()) != null && (attributes2 = window2.getAttributes()) != null) {
                attributes2.height = C1621630sBy.LIZJ(568.0f);
            }
            Dialog dialog9 = getDialog();
            if (dialog9 != null && (window = dialog9.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                attributes.gravity = 17;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.hybridCard != null && this.showingFlag) {
            attachAnnieCard();
        }
    }

    private final void adjustLynxLandscapeDialog(Window window, View view) {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && !interfaceC1642330sjM.LJJJJZI()) {
            view.setScaleX(0.8f);
            view.setScaleY(0.8f);
            if (window != null) {
                window.setLayout((int) (C1621630sBy.LJIL() * 0.8f), -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.gravity = 5;
                }
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded()) {
            return;
        }
        C07F3.LIZLLL().LIZ();
        C624702Pa.LJIIJJI(this, "mDismissed", Boolean.FALSE);
        C624702Pa.LJIIJJI(this, "mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d40b8, viewGroup, false);
    }

    public final void showImmediately(FragmentManager manager, String tag, C17MI c17mi, Function0<Unit> onDismissListener, Function0<Unit> afterAddView) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onDismissListener, "onDismissListener");
        Intrinsics.checkNotNullParameter(afterAddView, "afterAddView");
        if (isAdded()) {
            return;
        }
        this.showingFlag = true;
        this.hybridCard = c17mi;
        this.onDismissListener = onDismissListener;
        this.afterAddView = afterAddView;
        attachAnnieCard();
        showNow(manager, tag);
    }
}
