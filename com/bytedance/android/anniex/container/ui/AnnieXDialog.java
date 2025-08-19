package com.bytedance.android.anniex.container.ui;

import X.AbstractC1539970q4G;
import X.C1535470px0;
import X.C1535480px1;
import X.C1535920pxj;
import X.C1535930pxk;
import X.C1539930q4C;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.lite.container.AnnieXFlowPopupContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXDialog extends DialogFragment implements DialogInterface.OnShowListener {
    public static final C1535930pxk Companion = new Object() { // from class: X.0pxk
    };
    public C1535470px0 listener;
    public final C1535920pxj popupComponent = new AbstractC1539970q4G() { // from class: X.0pxj
        @Override // X.AbstractC1535330pwm
        public final void LIZ() {
            this.LIZ.dismiss();
        }

        @Override // X.AbstractC1535330pwm
        public final View LIZIZ() {
            IPopupContainer iPopupContainer = this.LIZ.popupContainer;
            if (iPopupContainer != null) {
                return C1533460ptl.LIZ(iPopupContainer);
            }
            return null;
        }

        @Override // X.AbstractC1535330pwm
        public final View LIZJ() {
            IPopupContainer iPopupContainer = this.LIZ.popupContainer;
            if (iPopupContainer != null) {
                return C1533460ptl.LIZIZ(iPopupContainer);
            }
            return null;
        }

        @Override // X.AbstractC1539970q4G
        public final Dialog LJI(Bundle bundle) {
            return this.LIZ.onSuperCreateDialog(bundle);
        }
    };
    public IPopupContainer popupContainer;
    public View rootView;

    private final void bindOnBackPressedCallback() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0pxi
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    IPopupContainer iPopupContainer;
                    Intrinsics.checkNotNullParameter(dialogInterface, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
                    if (i != 4 || keyEvent.getAction() != 1 || (iPopupContainer = this.a.popupContainer) == null || iPopupContainer.canBackPress()) {
                        return false;
                    }
                    HybridLogger.INSTANCE.i("AnnieXDialog", "====intercept backPress=====", null, null);
                    return true;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.release();
        }
        this.popupContainer = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onResume();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onStop();
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onShow(dialogInterface);
        }
    }

    public final void setListener$anniex_release(C1535470px0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void setPopupContainer$anniex_release(IPopupContainer popupContainer) {
        Intrinsics.checkNotNullParameter(popupContainer, "popupContainer");
        this.popupContainer = popupContainer;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onConfigurationChanged(newConfig);
        }
    }

    public final Dialog onSuperCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.setUserVisibleHint(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        super.onActivityCreated(bundle);
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onActivityCreated(bundle);
        }
        if (getShowsDialog() && (dialog = getDialog()) != null) {
            dialog.setOnShowListener(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.LJIIL(this.popupComponent);
            iPopupContainer.LJIILIIL(this);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogLIZIZ;
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer == null || (dialogLIZIZ = iPopupContainer.LIZIZ(bundle)) == null) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(\n  …edInstanceState\n        )");
            return dialogOnCreateDialog;
        }
        return dialogLIZIZ;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onDismiss(dialog);
        }
        C1535470px0 c1535470px0 = this.listener;
        if (c1535470px0 != null) {
            c1535470px0.LIZ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IPopupContainer c1539930q4C;
        super.onCreate(bundle);
        if (this.popupContainer == null) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                boolean z = arguments.getBoolean("bundle_annie_x_flow", false);
                C1535480px1 c1535480px1 = new C1535480px1();
                String string = arguments.getString("bundle_annie_x_bid");
                if (string == null) {
                    string = "default_bid";
                }
                c1535480px1.LIZ(string);
                c1535480px1.LIZIZ(arguments);
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
                c1535480px1.LJ(fragmentActivityRequireActivity);
                c1535480px1.LJIIIZ = z;
                c1535480px1.LIZJ.putBoolean("bundle_annie_x_flow", z);
                if (z) {
                    c1539930q4C = new AnnieXFlowPopupContainer(c1535480px1);
                } else {
                    c1539930q4C = new C1539930q4C(c1535480px1);
                }
            } else {
                c1539930q4C = null;
            }
            this.popupContainer = c1539930q4C;
            if (c1539930q4C != null) {
                c1539930q4C.LJIIL(this.popupComponent);
                c1539930q4C.LJIILIIL(this);
            }
        }
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onCreate(bundle);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        IPopupContainer iPopupContainer;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IPopupContainer iPopupContainer2 = this.popupContainer;
        if (iPopupContainer2 != null) {
            iPopupContainer2.onViewCreated(view, bundle);
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getBoolean("bundle_annie_x_flow", false) && (string = arguments.getString("__x_inner_schema")) != null && (iPopupContainer = this.popupContainer) != null) {
            iPopupContainer.loadSchema(string, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(manager, "manager");
        HybridLogger.INSTANCE.i("AnnieXDialog", "===show()===", null, null);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ui.ann85", "s", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (manager.isDestroyed()) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commit();
        super.show(manager, str);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===show error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            sb.append("===");
            hybridLogger.e("AnnieXDialog", StringBuilderCache.release(sb), null, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0255, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        IPopupContainer iPopupContainer = this.popupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        bindOnBackPressedCallback();
        return this.rootView;
    }
}
