package X;

import X.InterfaceC19626311jm;
import Y.AObserverS269S0100000_39;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;

/* renamed from: X.11rw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19676911rw<S extends InterfaceC19626311jm> implements InterfaceC19618411iV<S> {
    public final MutableLiveData<S> LIZ = new MutableLiveData<>();

    @Override // X.InterfaceC19618411iV
    public final InterfaceC19626311jm LIZIZ() {
        return this.LIZ.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.11rx] */
    @Override // X.InterfaceC19618411iV
    public final C19677011rx LIZ(LifecycleOwner lifecycleOwner, Function1 function1) {
        final AObserverS269S0100000_39 aObserverS269S0100000_39 = new AObserverS269S0100000_39(function1, 1);
        this.LIZ.observe(lifecycleOwner, aObserverS269S0100000_39);
        final MutableLiveData<S> mutableLiveData = this.LIZ;
        return new InterfaceC19676011rn(mutableLiveData, aObserverS269S0100000_39) { // from class: X.11rx
            public final LiveData<S> LIZ;
            public final Observer<S> LIZIZ;

            @Override // X.InterfaceC19676011rn
            public final void dispose() {
                this.LIZ.removeObserver(this.LIZIZ);
            }

            {
                this.LIZ = mutableLiveData;
                this.LIZIZ = aObserverS269S0100000_39;
            }
        };
    }
}
