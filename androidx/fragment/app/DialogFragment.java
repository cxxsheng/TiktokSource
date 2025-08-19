package androidx.fragment.app;

import X.AbstractC2258381DKv;
import X.C1261570ipE;
import X.C824580WGf;
import Y.ADListenerS727S0100000_48;
import Y.AObserverS274S0100000_48;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes44.dex */
public class DialogFragment extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public int mBackStackId;
    public boolean mCancelable;
    public boolean mCreatingDialog;
    public Dialog mDialog;
    public boolean mDialogCreated;
    public Runnable mDismissRunnable;
    public boolean mDismissed;
    public Handler mHandler;
    public Observer<LifecycleOwner> mObserver;
    public DialogInterface.OnCancelListener mOnCancelListener;
    public DialogInterface.OnDismissListener mOnDismissListener;
    public boolean mShownByMe;
    public boolean mShowsDialog;
    public int mStyle;
    public int mTheme;
    public boolean mViewDestroyed;

    public static void androidx_fragment_app_Fragment_fork_by_sceneContext_performCreateView_super(Fragment fragment, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean zPush = SceneContextTracker.push(fragment, "performCreateView", "fragment");
        super.performCreateView(layoutInflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogFragmentStart(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogFragmentStop(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_DialogFragmentLancet_onViewStateRestored(this, bundle);
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public boolean getShowsDialog() {
        return this.mShowsDialog;
    }

    public int getTheme() {
        return this.mTheme;
    }

    public boolean isCancelable() {
        return this.mCancelable;
    }

    public boolean onHasView() {
        return this.mDialogCreated;
    }

    public void dismiss() {
        dismissInternal(false, false);
    }

    public void dismissAllowingStateLoss() {
        dismissInternal(true, false);
    }

    public void androidx_fragment_app_DialogFragment__onStop$___twin___() {
        super.onStop();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public AbstractC2258381DKv createFragmentContainer() {
        final AbstractC2258381DKv abstractC2258381DKvCreateFragmentContainer = super.createFragmentContainer();
        return new AbstractC2258381DKv() { // from class: X.1DKu
            @Override // X.AbstractC2258381DKv
            public final boolean LIZIZ() {
                if (!abstractC2258381DKvCreateFragmentContainer.LIZIZ() && !this.b.onHasView()) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC2258381DKv
            public final View LIZ(int i) {
                if (abstractC2258381DKvCreateFragmentContainer.LIZIZ()) {
                    return abstractC2258381DKvCreateFragmentContainer.LIZ(i);
                }
                return this.b.onFindViewById(i);
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
        getViewLifecycleOwnerLiveData().removeObserver(this.mObserver);
    }

    public void androidx_fragment_app_DialogFragment__onStart$___twin___() {
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.mDialog.getWindow());
            ViewTreeLifecycleOwner.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this);
            ViewTreeViewModelStoreOwner.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this);
            ViewTreeSavedStateRegistryOwner.LIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            this.mViewDestroyed = true;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, null);
            this.mDialog.dismiss();
            if (!this.mDismissed) {
                onDismiss(this.mDialog);
            }
            this.mDialog = null;
            this.mDialogCreated = false;
        }
    }

    public final Dialog requireDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogFragment ");
        sb.append(this);
        sb.append(" does not have a Dialog.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public DialogFragment() {
        this.mDismissRunnable = new Runnable() { // from class: X.1Cct
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DialogFragment dialogFragment = this.a;
                dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
            }
        };
        this.mOnCancelListener = new DialogInterface.OnCancelListener() { // from class: X.1D3N
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DialogFragment dialogFragment = this.a;
                Dialog dialog = dialogFragment.mDialog;
                if (dialog != null) {
                    dialogFragment.onCancel(dialog);
                }
            }
        };
        this.mOnDismissListener = new ADListenerS727S0100000_48(this, 0);
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new AObserverS274S0100000_48(this, 0);
        this.mDialogCreated = false;
    }

    public void setShowsDialog(boolean z) {
        this.mShowsDialog = z;
    }

    public static void androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogFragmentStart(DialogFragment dialogFragment) {
        if (C1261570ipE.LIZIZ()) {
            C824580WGf.LIZ.LIZ(dialogFragment, true);
        }
        androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_onStart(dialogFragment);
    }

    public static void androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogFragmentStop(DialogFragment dialogFragment) {
        if (C1261570ipE.LIZIZ()) {
            C824580WGf.LIZ.LIZ(dialogFragment, false);
        }
        dialogFragment.androidx_fragment_app_DialogFragment__onStop$___twin___();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.mViewDestroyed) {
            FragmentManager.isLoggingEnabled(3);
            dismissInternal(true, true);
        }
    }

    public View onFindViewById(int i) {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    public void setCancelable(boolean z) {
        this.mCancelable = z;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public static void androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_onStart(DialogFragment dialogFragment) {
        try {
            dialogFragment.androidx_fragment_app_DialogFragment__onStart$___twin___();
        } catch (WindowManager.BadTokenException unused) {
        } catch (IllegalStateException e) {
            ALog.e("DialogFragment onStart", dialogFragment.getClass().getName());
            throw e;
        }
    }

    public void androidx_fragment_app_DialogFragment__onViewStateRestored$___twin___(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.mDialog != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.mDialog.onRestoreInstanceState(bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().observeForever(this.mObserver);
        if (!this.mShownByMe) {
            this.mDismissed = false;
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        FragmentManager.isLoggingEnabled(3);
        return new Dialog(requireContext(), getTheme());
    }

    public DialogFragment(int i) {
        super(i);
        this.mDismissRunnable = new Runnable() { // from class: X.1Cct
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DialogFragment dialogFragment = this.a;
                dialogFragment.mOnDismissListener.onDismiss(dialogFragment.mDialog);
            }
        };
        this.mOnCancelListener = new DialogInterface.OnCancelListener() { // from class: X.1D3N
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                DialogFragment dialogFragment = this.a;
                Dialog dialog = dialogFragment.mDialog;
                if (dialog != null) {
                    dialogFragment.onCancel(dialog);
                }
            }
        };
        this.mOnDismissListener = new ADListenerS727S0100000_48(this, 0);
        this.mStyle = 0;
        this.mTheme = 0;
        this.mCancelable = true;
        this.mShowsDialog = true;
        this.mBackStackId = -1;
        this.mObserver = new AObserverS274S0100000_48(this, 0);
        this.mDialogCreated = false;
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        if (this.mShowsDialog && !this.mCreatingDialog) {
            prepareDialog(bundle);
            FragmentManager.isLoggingEnabled(2);
            Dialog dialog = this.mDialog;
            if (dialog != null) {
                return layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext());
            }
            return layoutInflaterOnGetLayoutInflater;
        }
        if (FragmentManager.isLoggingEnabled(2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getting layout inflater for DialogFragment ");
            sb.append(this);
            StringBuilderCache.release(sb);
        }
        return layoutInflaterOnGetLayoutInflater;
    }

    private void prepareDialog(Bundle bundle) {
        if (this.mShowsDialog && !this.mDialogCreated) {
            try {
                this.mCreatingDialog = true;
                Dialog dialogOnCreateDialog = onCreateDialog(bundle);
                this.mDialog = dialogOnCreateDialog;
                if (this.mShowsDialog) {
                    setupDialog(dialogOnCreateDialog, this.mStyle);
                    Context context = getContext();
                    if (context instanceof Activity) {
                        this.mDialog.setOwnerActivity((Activity) context);
                    }
                    this.mDialog.setCancelable(this.mCancelable);
                    this.mDialog.setOnCancelListener(this.mOnCancelListener);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.mDialog, this.mOnDismissListener);
                    this.mDialogCreated = true;
                } else {
                    this.mDialog = null;
                }
            } finally {
                this.mCreatingDialog = false;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DialogFragment_onCreate_mHandler");
        this.mHandler = transmitHandler;
        if (this.mContainerId == 0) {
            z = true;
        } else {
            z = false;
        }
        this.mShowsDialog = z;
        if (bundle != null) {
            this.mStyle = bundle.getInt("android:style", 0);
            this.mTheme = bundle.getInt("android:theme", 0);
            this.mCancelable = bundle.getBoolean("android:cancelable", true);
            this.mShowsDialog = bundle.getBoolean("android:showsDialog", this.mShowsDialog);
            this.mBackStackId = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.mStyle;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.mTheme;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.mCancelable;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.mShowsDialog;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.mBackStackId;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    public void setStyle(int i, int i2) {
        FragmentManager.isLoggingEnabled(2);
        this.mStyle = i;
        if (i == 2 || i == 3) {
            this.mTheme = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.mTheme = i2;
        }
    }

    public void setupDialog(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    public void show(FragmentManager fragmentManager, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commit();
    }

    public void showNow(FragmentManager fragmentManager, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitNow();
    }

    public int show(FragmentTransaction fragmentTransaction, String str) {
        this.mDismissed = false;
        this.mShownByMe = true;
        fragmentTransaction.add(this, str);
        this.mViewDestroyed = false;
        int iCommit = fragmentTransaction.commit();
        this.mBackStackId = iCommit;
        return iCommit;
    }

    public static void androidx_fragment_app_DialogFragment_com_ss_android_ugc_aweme_lancet_DialogFragmentLancet_onViewStateRestored(DialogFragment dialogFragment, Bundle bundle) {
        try {
            dialogFragment.androidx_fragment_app_DialogFragment__onViewStateRestored$___twin___(bundle);
        } catch (IllegalStateException e) {
            StringBuilder sb = new StringBuilder("DialogFragment: ");
            sb.append(dialogFragment);
            sb.append(", class: ");
            sb.append(dialogFragment.getClass().getName());
            Dialog dialog = dialogFragment.getDialog();
            if (dialog != null) {
                sb.append(", dialog: ");
                sb.append(dialog);
                sb.append(", class: ");
                sb.append(dialog.getClass().getName());
            }
            throw new IllegalStateException(sb.toString(), e);
        }
    }

    private void dismissInternal(boolean z, boolean z2) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog, null);
            this.mDialog.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.mHandler.getLooper()) {
                    onDismiss(this.mDialog);
                } else {
                    this.mHandler.post(this.mDismissRunnable);
                }
            }
        }
        this.mViewDestroyed = true;
        if (this.mBackStackId >= 0) {
            getParentFragmentManager().popBackStack(this.mBackStackId, 1);
            this.mBackStackId = -1;
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        if (z) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        androidx_fragment_app_Fragment_fork_by_sceneContext_performCreateView_super(this, layoutInflater, viewGroup, bundle);
        if (this.mView == null && this.mDialog != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.mDialog.onRestoreInstanceState(bundle2);
        }
    }
}
