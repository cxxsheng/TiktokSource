package X;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.0dku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066690dku {
    public DialogFragment LIZ;
    public final MutableLiveData<Boolean> LIZIZ = new MutableLiveData<>();
    public final C1066680dkt LIZJ = new InterfaceC21151517jC() { // from class: X.0dkt
        @Override // X.InterfaceC21151517jC
        public final void LIZ(int i) {
            Lifecycle lifecycle;
            if (i == 1) {
                DialogFragment dialogFragment = this.LIZ.LIZ;
                if (dialogFragment != null && (lifecycle = dialogFragment.getLifecycle()) != null) {
                    lifecycle.removeObserver(this.LIZ.LIZLLL);
                }
                this.LIZ.LIZIZ.setValue(Boolean.TRUE);
            }
        }
    };
    public final C1066700dkv LIZLLL = new ByteXGenericLifecycleObserver() { // from class: X.0dkv
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroy() {
            this.a.LIZIZ.setValue(Boolean.FALSE);
        }
    };
}
