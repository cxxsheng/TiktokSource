package com.bytedance.android.live.ktv.common.view;

import X.C0Q6W;
import X.C1295704vQ;
import X.C1621630sBy;
import X.InterfaceC1461790o2A;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public abstract class BaseKtvDialogFragment extends LiveDialogFragment {
    public boolean canBackDirectly = true;
    public ViewPropertyAnimator panelRaiseAnimator;
    public ViewPropertyAnimator panelRecoverAnimator;
    public boolean polling;
    public Disposable pollingDisposable;
    public View rootView;
    public BaseKtvDialogFragment toBackDialogFragment;

    public View getContentView() {
        return null;
    }

    public abstract String getFragmentTag();

    public abstract int getLayoutId();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/view/BaseKtvDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseKtvDialogFragment";
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final BaseKtvDialogFragment getToBackDialogFragment() {
        return this.toBackDialogFragment;
    }

    public final void dismissWithoutBack() {
        this.toBackDialogFragment = null;
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        releaseKeyBoardListener();
        super.onDestroy();
    }

    public BaseKtvDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    public void showBackDialogFragment() {
        BaseKtvDialogFragment baseKtvDialogFragment = this.toBackDialogFragment;
        if (baseKtvDialogFragment != null && !baseKtvDialogFragment.isShowing() && this.canBackDirectly && 0 == 0) {
            baseKtvDialogFragment.canBackDirectly = true;
            baseKtvDialogFragment.show(getContext());
            this.toBackDialogFragment = null;
        }
    }

    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    public final void hideTouchOutSide() {
        Dialog dialog;
        View viewFindViewById;
        if (((Boolean) C0Q6W.LLLLZLLLI.getValue(null, C0Q6W.LIZ[209])).booleanValue() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id._1fo_res_0x7f0ab2a4)) != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public boolean onBackPressed() {
        Object systemService;
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        InputMethodManager inputMethodManager = null;
        if (activityLIZ != null) {
            systemService = activityLIZ.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        }
        if (inputMethodManager != null && inputMethodManager.isActive()) {
            return false;
        }
        dismissAllowingStateLoss();
        return true;
    }

    public final void releaseKeyBoardListener() {
        if (this.polling) {
            ViewPropertyAnimator viewPropertyAnimator = this.panelRaiseAnimator;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
            ViewPropertyAnimator viewPropertyAnimator2 = this.panelRecoverAnimator;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
            }
            Disposable disposable = this.pollingDisposable;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            this.polling = false;
        }
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    public final void setToBackDialogFragment(BaseKtvDialogFragment baseKtvDialogFragment) {
        this.toBackDialogFragment = baseKtvDialogFragment;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        hideKeyBoard();
        this.toBackDialogFragment = null;
        super.onCancel(dialog);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bf2);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        hideKeyBoard();
        super.onDismiss(dialog);
        showBackDialogFragment();
    }

    public void show(Context context) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            show(supportFragmentManager, getFragmentTag());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.height = C1621630sBy.LJIL() - C1621630sBy.LJJII();
            window.setAttributes(attributes);
            window.setGravity(80);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            window.setAttributes(window.getAttributes());
        }
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0BgX
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View contentView = getContentView();
        if (contentView == null) {
            contentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutId(), viewGroup, false);
        }
        this.rootView = contentView;
        return contentView;
    }

    public void showWithBackFragment(Context context, BaseKtvDialogFragment baseKtvDialogFragment, boolean z) {
        if (baseKtvDialogFragment != null) {
            baseKtvDialogFragment.canBackDirectly = false;
        }
        if (z && baseKtvDialogFragment != null) {
            baseKtvDialogFragment.dismiss();
        }
        this.toBackDialogFragment = baseKtvDialogFragment;
        show(context);
    }

    public static /* synthetic */ void showWithBackFragment$default(BaseKtvDialogFragment baseKtvDialogFragment, Context context, BaseKtvDialogFragment baseKtvDialogFragment2, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = true;
            }
            baseKtvDialogFragment.showWithBackFragment(context, baseKtvDialogFragment2, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showWithBackFragment");
    }
}
