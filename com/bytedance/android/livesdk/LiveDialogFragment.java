package com.bytedance.android.livesdk;

import X.C1283204tP;
import X.C13472058x;
import X.C624702Pa;
import X.InterfaceC1461790o2A;
import X.InterfaceC212660183z;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class LiveDialogFragment extends LiveBottomSheetDialogFragment {
    public static final C13472058x Companion = new C13472058x();
    public boolean banLandscapeStyleSetting;
    public boolean isViewValid;
    public boolean noTitleAndCancelOutside;
    public DialogInterface.OnDismissListener onDismissListener;
    public boolean isVertical = true;
    public InterfaceC1461790o2A bottomSheetSlideProcessor = new InterfaceC1461790o2A() { // from class: X.0o28
        @Override // X.InterfaceC1461790o2A
        public final /* synthetic */ boolean LIZ(int i) {
            return true;
        }

        @Override // X.InterfaceC1461790o2A
        public final boolean LIZIZ() {
            return !this.LIZ.isVertical();
        }
    };
    public InterfaceC212660183z bottomSheetPullUpProcessor = new InterfaceC212660183z() { // from class: X.0o2B
        @Override // X.InterfaceC212660183z
        public final boolean LIZ() {
            return false;
        }

        @Override // X.InterfaceC212660183z
        public final /* synthetic */ boolean LIZIZ() {
            return false;
        }

        @Override // X.InterfaceC212660183z
        public final /* synthetic */ boolean LIZJ() {
            return true;
        }

        @Override // X.InterfaceC212660183z
        public final /* synthetic */ boolean LIZLLL() {
            return true;
        }

        @Override // X.InterfaceC212660183z
        public final /* synthetic */ boolean LJ() {
            return true;
        }
    };

    @JvmStatic
    public static final void show(FragmentActivity fragmentActivity, DialogFragment dialogFragment) {
        Companion.getClass();
        C13472058x.LIZ(fragmentActivity, dialogFragment);
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        Companion.getClass();
        C13472058x.LIZIZ(fragmentManager, dialogFragment, str);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/LiveDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveDialogFragment";
    }

    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public final boolean getBanLandscapeStyleSetting() {
        return this.banLandscapeStyleSetting;
    }

    public final InterfaceC212660183z getBottomSheetPullUpProcessor() {
        return this.bottomSheetPullUpProcessor;
    }

    public final InterfaceC1461790o2A getBottomSheetSlideProcessor() {
        return this.bottomSheetSlideProcessor;
    }

    public final boolean getNoTitleAndCancelOutside() {
        return this.noTitleAndCancelOutside;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean isVertical() {
        return this.isVertical;
    }

    public final boolean isViewValid() {
        return this.isViewValid;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.isViewValid = false;
        super.onDestroyView();
    }

    public int getContentViewHeight() {
        View view = getView();
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    public final boolean isShowing() {
        Dialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        return true;
    }

    public final void setBanLandscapeStyleSetting(boolean z) {
        this.banLandscapeStyleSetting = z;
    }

    public final void setNoTitleAndCancelOutside(boolean z) {
        this.noTitleAndCancelOutside = z;
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setVertical(boolean z) {
        this.isVertical = z;
    }

    public final void setViewValid(boolean z) {
        this.isViewValid = z;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isViewValid = false;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (this.isViewValid) {
            try {
                dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv237", "ocan1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                dismissAllowingStateLoss();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        if (!this.banLandscapeStyleSetting && !isVertical()) {
            C1283204tP.LIZ(getDialog());
            Dialog dialog = getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (this.noTitleAndCancelOutside) {
            try {
                dialogOnCreateDialog.requestWindowFeature(1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv237", "ocdi", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e(getClass().getSimpleName(), String.valueOf(e.getMessage()));
            }
            if (dialogOnCreateDialog != null) {
                dialogOnCreateDialog.setCanceledOnTouchOutside(true);
            }
        }
        return dialogOnCreateDialog;
    }

    public final void setBottomSheetPullUpProcessor(final InterfaceC212660183z value) {
        LiveStandardSheetDialog liveStandardSheetDialog;
        LiveBottomSheetDialog liveBottomSheetDialog;
        Intrinsics.checkNotNullParameter(value, "value");
        this.bottomSheetPullUpProcessor = new InterfaceC212660183z() { // from class: X.183y
            @Override // X.InterfaceC212660183z
            public final boolean LIZIZ() {
                return value.LIZIZ();
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZJ() {
                return value.LIZJ();
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZLLL() {
                return value.LIZLLL();
            }

            @Override // X.InterfaceC212660183z
            public final boolean LJ() {
                return value.LJ();
            }

            @Override // X.InterfaceC212660183z
            public final boolean LIZ() {
                if (value.LIZ() && this.isVertical()) {
                    return true;
                }
                return false;
            }
        };
        Dialog dialog = getDialog();
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null) {
            liveBottomSheetDialog.setBottomSheetPullUpProcessor(this.bottomSheetPullUpProcessor);
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof LiveStandardSheetDialog) && (liveStandardSheetDialog = (LiveStandardSheetDialog) dialog2) != null) {
            liveStandardSheetDialog.setBottomSheetPullUpProcessor(this.bottomSheetPullUpProcessor);
        }
    }

    public final void setBottomSheetSlideProcessor(final InterfaceC1461790o2A value) {
        LiveStandardSheetDialog liveStandardSheetDialog;
        LiveBottomSheetDialog liveBottomSheetDialog;
        Intrinsics.checkNotNullParameter(value, "value");
        this.bottomSheetSlideProcessor = new InterfaceC1461790o2A() { // from class: X.0o29
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                if (!value.LIZIZ() && this.isVertical()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i) {
                return value.LIZ(i);
            }
        };
        Dialog dialog = getDialog();
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null) {
            liveBottomSheetDialog.setBottomSheetSlideProcessor(this.bottomSheetSlideProcessor);
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof LiveStandardSheetDialog) && (liveStandardSheetDialog = (LiveStandardSheetDialog) dialog2) != null) {
            liveStandardSheetDialog.setBottomSheetSlideProcessor(this.bottomSheetSlideProcessor);
        }
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, DialogFragment dialogFragment) {
        String canonicalName;
        C13472058x c13472058x = Companion;
        if (dialogFragment != null) {
            c13472058x.getClass();
            canonicalName = dialogFragment.getClass().getCanonicalName();
        } else {
            canonicalName = null;
        }
        c13472058x.getClass();
        C13472058x.LIZIZ(fragmentManager, dialogFragment, canonicalName);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded()) {
            return;
        }
        C624702Pa.LJIIJJI(this, "mDismissed", Boolean.FALSE);
        C624702Pa.LJIIJJI(this, "mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LiveStandardSheetDialog liveStandardSheetDialog;
        LiveBottomSheetDialog liveBottomSheetDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.isViewValid = true;
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0o27
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (4 == i && 1 == event.getAction()) {
                        return this.a.onBackPressed();
                    }
                    return false;
                }
            });
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog2) != null) {
            liveBottomSheetDialog.setCancelable(true);
            liveBottomSheetDialog.setBottomSheetSlideProcessor(this.bottomSheetSlideProcessor);
            liveBottomSheetDialog.setBottomSheetPullUpProcessor(this.bottomSheetPullUpProcessor);
        }
        Dialog dialog3 = getDialog();
        if ((dialog3 instanceof LiveStandardSheetDialog) && (liveStandardSheetDialog = (LiveStandardSheetDialog) dialog3) != null) {
            liveStandardSheetDialog.setCancelable(true);
            liveStandardSheetDialog.setBottomSheetSlideProcessor(this.bottomSheetSlideProcessor);
            liveStandardSheetDialog.setBottomSheetPullUpProcessor(this.bottomSheetPullUpProcessor);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        if (isAdded()) {
            return 0;
        }
        Boolean bool = Boolean.FALSE;
        C624702Pa.LJIIJJI(this, "mDismissed", bool);
        C624702Pa.LJIIJJI(this, "mShownByMe", Boolean.TRUE);
        transaction.add(this, str);
        C624702Pa.LJIIJJI(this, "mViewDestroyed", bool);
        int iCommitAllowingStateLoss = transaction.commitAllowingStateLoss();
        C624702Pa.LJIIJJI(this, "mBackStackId", Integer.valueOf(iCommitAllowingStateLoss));
        return iCommitAllowingStateLoss;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (isAdded()) {
            return;
        }
        C624702Pa.LJIIJJI(this, "mDismissed", Boolean.FALSE);
        C624702Pa.LJIIJJI(this, "mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        if (fragmentTransactionBeginTransaction == null) {
            return;
        }
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @JvmStatic
    public static final void show(FragmentActivity fragmentActivity, DialogFragment dialogFragment, String str) {
        FragmentManager supportFragmentManager;
        Companion.getClass();
        if (fragmentActivity != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        C13472058x.LIZIZ(supportFragmentManager, dialogFragment, str);
    }
}
