package X;

import Y.ACListenerS40S0100000_2;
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
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.core.DialogWithWindowVisibility;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class DialogInterfaceOnCancelListenerC1334380kif extends Fragment implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, SceneInterface {
    public static final C1334400kih Companion = new Object() { // from class: X.0kih
    };
    public Function0<Unit> clickOuterSpace;
    public int contentBackgroundColor;
    public DialogWithWindowVisibility mDialog;
    public boolean mDismissed;
    public Handler mHandler;
    public InterfaceC824710WGs mListener;
    public boolean mShownByMe;
    public int mStyle;
    public int mTheme;
    public boolean mViewDestroyed;
    public final Runnable mDismissRunnable = new Runnable() { // from class: X.0kig
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.getMDialog() != null) {
                DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = this.a;
                DialogWithWindowVisibility mDialog = dialogInterfaceOnCancelListenerC1334380kif.getMDialog();
                Intrinsics.checkNotNull(mDialog);
                dialogInterfaceOnCancelListenerC1334380kif.onDismiss(mDialog);
            }
        }
    };
    public boolean mCancelable = true;
    public boolean mShowsDialog = true;
    public int mBackStackId = -1;
    public int viewHeight = -1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/dito/core/DitoInteractDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DitoInteractDialogFragment";
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    public final DialogWithWindowVisibility getDialog() {
        return this.mDialog;
    }

    public final int getMBackStackId() {
        return this.mBackStackId;
    }

    public final boolean getMCancelable() {
        return this.mCancelable;
    }

    public final DialogWithWindowVisibility getMDialog() {
        return this.mDialog;
    }

    public final boolean getMDismissed() {
        return this.mDismissed;
    }

    public final InterfaceC824710WGs getMListener() {
        return this.mListener;
    }

    public final boolean getMShownByMe() {
        return this.mShownByMe;
    }

    public final boolean getMShowsDialog() {
        return this.mShowsDialog;
    }

    public final int getMStyle() {
        return this.mStyle;
    }

    public final int getMTheme() {
        return this.mTheme;
    }

    public final boolean getMViewDestroyed() {
        return this.mViewDestroyed;
    }

    public final boolean getShowsDialog() {
        return this.mShowsDialog;
    }

    public final int getTheme() {
        return this.mTheme;
    }

    public final boolean isCancelable() {
        return this.mCancelable;
    }

    public final void dismiss() {
        dismissInternal(false, false);
    }

    public final void dismissAllowingStateLoss() {
        dismissInternal(true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.clickOuterSpace = null;
    }

    public final Window getWindow() {
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null) {
            return dialogWithWindowVisibility.getWindow();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        if (!this.mShownByMe && !this.mDismissed) {
            this.mDismissed = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null) {
            Intrinsics.checkNotNull(dialogWithWindowVisibility);
            dialogWithWindowVisibility.hide();
        }
    }

    private final void updateContentBg() {
        View view;
        if (this.contentBackgroundColor != 0) {
            View view2 = getView();
            Object parent = null;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if ((parent instanceof View) && (view = (View) parent) != null) {
                view.setBackgroundColor(this.contentBackgroundColor);
            }
        }
    }

    private final void adjustViewHeight() {
        View view;
        View view2;
        FrameLayout.LayoutParams layoutParams;
        if (this.viewHeight > 0 && (view = getView()) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                int i = layoutParams2.height;
                int i2 = this.viewHeight;
                if (i != i2) {
                    layoutParams2.height = i2;
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.gravity = 80;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                }
            }
            Object parent = view.getParent();
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1144));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null) {
            this.mViewDestroyed = true;
            Intrinsics.checkNotNull(dialogWithWindowVisibility);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialogWithWindowVisibility, null);
            DialogWithWindowVisibility dialogWithWindowVisibility2 = this.mDialog;
            Intrinsics.checkNotNull(dialogWithWindowVisibility2);
            dialogWithWindowVisibility2.dismiss();
            if (!this.mDismissed) {
                DialogWithWindowVisibility dialogWithWindowVisibility3 = this.mDialog;
                Intrinsics.checkNotNull(dialogWithWindowVisibility3);
                onDismiss(dialogWithWindowVisibility3);
            }
            this.mDialog = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null) {
            Window window = dialogWithWindowVisibility.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (attributes != null) {
                    attributes.dimAmount = 0.0f;
                }
                if (window != null) {
                    window.setAttributes(attributes);
                }
            }
            adjustViewHeight();
            updateContentBg();
            this.mViewDestroyed = false;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dialogWithWindowVisibility);
        }
    }

    public final DialogWithWindowVisibility requireDialog() {
        DialogWithWindowVisibility dialog = getDialog();
        if (dialog != null) {
            return dialog;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogFragment ");
        sb.append(this);
        sb.append(" does not have a Dialog.");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final void setMBackStackId(int i) {
        this.mBackStackId = i;
    }

    public final void setMCancelable(boolean z) {
        this.mCancelable = z;
    }

    public final void setMDialog(DialogWithWindowVisibility dialogWithWindowVisibility) {
        this.mDialog = dialogWithWindowVisibility;
    }

    public final void setMDismissed(boolean z) {
        this.mDismissed = z;
    }

    public final void setMListener(InterfaceC824710WGs interfaceC824710WGs) {
        this.mListener = interfaceC824710WGs;
    }

    public final void setMShownByMe(boolean z) {
        this.mShownByMe = z;
    }

    public final void setMShowsDialog(boolean z) {
        this.mShowsDialog = z;
    }

    public final void setMStyle(int i) {
        this.mStyle = i;
    }

    public final void setMTheme(int i) {
        this.mTheme = i;
    }

    public final void setMViewDestroyed(boolean z) {
        this.mViewDestroyed = z;
    }

    public final void setShowsDialog(boolean z) {
        this.mShowsDialog = z;
    }

    public final void setContentBackground(int i) {
        this.contentBackgroundColor = i;
        updateContentBg();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!this.mShownByMe) {
            this.mDismissed = false;
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.mViewDestroyed) {
            dismissInternal(true, true);
        }
    }

    public final void setCancelable(boolean z) {
        this.mCancelable = z;
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null) {
            Intrinsics.checkNotNull(dialogWithWindowVisibility);
            dialogWithWindowVisibility.setCancelable(z);
        }
    }

    private final DialogWithWindowVisibility onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        return new DialogWithWindowVisibility(contextRequireContext, getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "DitoInteractDialogFragment_onCreate_mHandler");
        this.mHandler = transmitHandler;
        this.mShowsDialog = true;
        if (bundle != null) {
            this.mStyle = bundle.getInt("android:style", 0);
            this.mTheme = bundle.getInt("android:theme", 0);
            this.mCancelable = bundle.getBoolean("android:cancelable", true);
            this.mShowsDialog = bundle.getBoolean("android:showsDialog", this.mShowsDialog);
            this.mBackStackId = bundle.getInt("android:backStackId", -1);
            this.viewHeight = bundle.getInt("app:viewHeight", -1);
            this.contentBackgroundColor = bundle.getInt("app:contentBackgroundColor", 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflater;
        if (!this.mShowsDialog) {
            LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater, "super.onGetLayoutInflater(savedInstanceState)");
            return layoutInflaterOnGetLayoutInflater;
        }
        DialogWithWindowVisibility dialogWithWindowVisibilityOnCreateDialog = onCreateDialog(bundle);
        this.mDialog = dialogWithWindowVisibilityOnCreateDialog;
        if (dialogWithWindowVisibilityOnCreateDialog != null) {
            dialogWithWindowVisibilityOnCreateDialog.setListener(this.mListener);
            DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
            Intrinsics.checkNotNull(dialogWithWindowVisibility);
            setupDialog(dialogWithWindowVisibility, this.mStyle);
            DialogWithWindowVisibility dialogWithWindowVisibility2 = this.mDialog;
            Intrinsics.checkNotNull(dialogWithWindowVisibility2);
            Object systemService = dialogWithWindowVisibility2.getContext().getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            return (LayoutInflater) systemService;
        }
        Context context = getContext();
        Object systemService2 = null;
        if (context != null) {
            systemService2 = context.getSystemService("layout_inflater");
        }
        if ((systemService2 instanceof LayoutInflater) && (layoutInflater = (LayoutInflater) systemService2) != null) {
            return layoutInflater;
        }
        LayoutInflater layoutInflaterOnGetLayoutInflater2 = super.onGetLayoutInflater(bundle);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterOnGetLayoutInflater2, "super.onGetLayoutInflater(savedInstanceState)");
        return layoutInflaterOnGetLayoutInflater2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Bundle bundleOnSaveInstanceState;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null && (bundleOnSaveInstanceState = dialogWithWindowVisibility.onSaveInstanceState()) != null) {
            outState.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.mStyle;
        if (i != 0) {
            outState.putInt("android:style", i);
        }
        int i2 = this.mTheme;
        if (i2 != 0) {
            outState.putInt("android:theme", i2);
        }
        boolean z = this.mCancelable;
        if (!z) {
            outState.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.mShowsDialog;
        if (!z2) {
            outState.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.mBackStackId;
        if (i3 != -1) {
            outState.putInt("android:backStackId", i3);
        }
        int i4 = this.viewHeight;
        if (i4 != -1) {
            outState.putInt("app:viewHeight", i4);
        }
        int i5 = this.contentBackgroundColor;
        if (i5 != 0) {
            outState.putInt("app:contentBackgroundColor", i5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Bundle bundle2;
        DialogWithWindowVisibility dialogWithWindowVisibility;
        super.onActivityCreated(bundle);
        if (!this.mShowsDialog) {
            return;
        }
        View view = getView();
        if (view != null) {
            if (view.getParent() == null) {
                DialogWithWindowVisibility dialogWithWindowVisibility2 = this.mDialog;
                Intrinsics.checkNotNull(dialogWithWindowVisibility2);
                dialogWithWindowVisibility2.setContentView(view);
            } else {
                "DialogFragment can not be attached to a container view".toString();
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (dialogWithWindowVisibility = this.mDialog) != null) {
            dialogWithWindowVisibility.setOwnerActivity(activity);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility3 = this.mDialog;
        if (dialogWithWindowVisibility3 != null) {
            dialogWithWindowVisibility3.setCancelable(this.mCancelable);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility4 = this.mDialog;
        if (dialogWithWindowVisibility4 != null) {
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dialogWithWindowVisibility4, this);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility5 = this.mDialog;
        if (dialogWithWindowVisibility5 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialogWithWindowVisibility5, this);
        }
        if (bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            DialogWithWindowVisibility dialogWithWindowVisibility6 = this.mDialog;
            Intrinsics.checkNotNull(dialogWithWindowVisibility6);
            dialogWithWindowVisibility6.onRestoreInstanceState(bundle2);
        }
        DialogWithWindowVisibility dialogWithWindowVisibility7 = this.mDialog;
        if (dialogWithWindowVisibility7 != null && (window = dialogWithWindowVisibility7.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
        }
    }

    public final void setStyle(int i, int i2) {
        this.mStyle = i;
        if (i2 != 0) {
            this.mTheme = i2;
        }
    }

    public final void setViewHeight(int i, Function0<Unit> function0) {
        this.viewHeight = i;
        this.clickOuterSpace = function0;
        adjustViewHeight();
    }

    public final int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        this.mDismissed = false;
        this.mShownByMe = true;
        transaction.add(this, str);
        this.mViewDestroyed = false;
        int iCommitAllowingStateLoss = transaction.commitAllowingStateLoss();
        this.mBackStackId = iCommitAllowingStateLoss;
        return iCommitAllowingStateLoss;
    }

    public final void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.mDismissed = false;
        this.mShownByMe = true;
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "manager.beginTransaction()");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitNow();
    }

    public final void setupDialog(DialogWithWindowVisibility dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i != 1 && i != 2) {
            if (i == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 24);
                }
                dialog.requestWindowFeature(1);
                return;
            }
            return;
        }
        dialog.requestWindowFeature(1);
    }

    public final void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.mDismissed = false;
        this.mShownByMe = true;
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "manager.beginTransaction()");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    public final void dismissInternal(boolean z, boolean z2) {
        if (this.mDismissed) {
            return;
        }
        this.mDismissed = true;
        this.mShownByMe = false;
        DialogWithWindowVisibility dialogWithWindowVisibility = this.mDialog;
        if (dialogWithWindowVisibility != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(dialogWithWindowVisibility, null);
            DialogWithWindowVisibility dialogWithWindowVisibility2 = this.mDialog;
            if (dialogWithWindowVisibility2 != null) {
                dialogWithWindowVisibility2.dismiss();
            }
            if (!z2) {
                Looper looperMyLooper = Looper.myLooper();
                Handler handler = this.mHandler;
                Intrinsics.checkNotNull(handler);
                if (Intrinsics.areEqual(looperMyLooper, handler.getLooper())) {
                    DialogWithWindowVisibility dialogWithWindowVisibility3 = this.mDialog;
                    Intrinsics.checkNotNull(dialogWithWindowVisibility3);
                    onDismiss(dialogWithWindowVisibility3);
                } else {
                    Handler handler2 = this.mHandler;
                    Intrinsics.checkNotNull(handler2);
                    handler2.post(this.mDismissRunnable);
                }
            }
        }
        this.mViewDestroyed = true;
        if (this.mBackStackId >= 0) {
            requireFragmentManager().popBackStack(this.mBackStackId, 1);
            this.mBackStackId = -1;
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = requireFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "requireFragmentManager().beginTransaction()");
        fragmentTransactionBeginTransaction.remove(this);
        if (z) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
