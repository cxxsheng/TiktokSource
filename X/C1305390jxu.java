package X;

import android.app.Dialog;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.sheet.DuxActionSheet;

/* renamed from: X.0jxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305390jxu implements InterfaceC282510AvW {
    public final /* synthetic */ DialogFragment a;

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        C1305410jxw.onCreate(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C1305410jxw.onDestroy(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        C1305410jxw.onPause(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        C1305410jxw.onStart(this);
    }

    @Override // X.InterfaceC282510AvW
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        C1305410jxw.onStop(this);
    }

    @Override // X.InterfaceC282510AvW
    public final void onResume() {
        Window window;
        Dialog dialog = this.a.getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public C1305390jxu(DuxActionSheet duxActionSheet) {
        this.a = duxActionSheet;
    }
}
