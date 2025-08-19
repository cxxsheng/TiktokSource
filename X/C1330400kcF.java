package X;

import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;

/* renamed from: X.0kcF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1330400kcF extends AbstractC1330370kcC implements GenericLifecycleObserver, Observer<C09BC> {
    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public void onChanged(C09BC c09bc) {
    }

    public final void LJIJJ() {
        super.onDestroy();
    }

    @Override // X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else {
            if (event != Lifecycle.Event.ON_DESTROY) {
                return;
            }
            onDestroy();
        }
    }
}
