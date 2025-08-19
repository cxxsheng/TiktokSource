package X;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12h1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19864012h1 implements InterfaceC2243381CkX {
    public final DialogFragment a;

    @Override // X.InterfaceC856300Xbl
    public final void dismissPopView() {
        this.a.dismissAllowingStateLoss();
    }

    @Override // X.InterfaceC856300Xbl
    public final View getRootView() {
        Window window;
        View view = this.a.getView();
        if (view == null) {
            Dialog dialog = this.a.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            }
            return null;
        }
        return view;
    }

    public C19864012h1(DuxBasicPanel popView) {
        Intrinsics.checkNotNullParameter(popView, "popView");
        this.a = popView;
    }

    @Override // X.InterfaceC2243381CkX
    public final void PB(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a.show(activity.getSupportFragmentManager(), "dynamic_pop_view");
    }

    @Override // X.InterfaceC2243381CkX
    public final void SQ(final DialogInterface.OnShowListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.12gz
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_START) {
                    onStart();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                listener.onShow(null);
                this.a.getLifecycle().removeObserver(this);
            }
        });
    }

    @Override // X.InterfaceC2243381CkX
    public final void addOnDismissListener(DialogInterface.OnDismissListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final DialogInterfaceOnDismissListenerC2243421Ckb dialogInterfaceOnDismissListenerC2243421Ckb = (DialogInterfaceOnDismissListenerC2243421Ckb) listener;
        this.a.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.12h0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                dialogInterfaceOnDismissListenerC2243421Ckb.onDismiss(null);
                this.a.getLifecycle().removeObserver(this);
            }
        });
    }
}
