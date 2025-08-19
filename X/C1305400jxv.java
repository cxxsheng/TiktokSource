package X;

import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.sheet.DuxActionSheet;

/* renamed from: X.0jxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305400jxv implements InterfaceC282510AvW {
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
        Dialog dialog = this.a.getDialog();
        if (dialog != null) {
            C05PQ.LIZ(dialog);
        }
    }

    public C1305400jxv(DuxActionSheet duxActionSheet) {
        this.a = duxActionSheet;
    }
}
