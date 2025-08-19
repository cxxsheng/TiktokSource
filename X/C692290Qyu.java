package X;

import Y.AObserverS246S0100000_16;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;

/* renamed from: X.0Qyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C692290Qyu<T> extends C689040Qtf<T> {
    public final MutableLiveData<T> LIZ;

    @Override // X.C689040Qtf
    public T getValue() {
        return this.LIZ.getValue();
    }

    @Override // X.C689040Qtf, com.bytedance.als.LiveValue
    public final void LIZ(C08VT<T> c08vt) {
        this.LIZ.removeObserver(c08vt);
    }

    public final void LIZIZ(C08VT<T> c08vt) {
        this.LIZ.observeForever(c08vt);
    }

    public final void LIZLLL(LifecycleOwner lifecycleOwner) {
        this.LIZ.removeObservers(lifecycleOwner);
    }

    public C692290Qyu(T t2) {
        MutableLiveData<T> mutableLiveData = new MutableLiveData<>();
        this.LIZ = mutableLiveData;
        mutableLiveData.setValue(t2);
    }

    @Override // X.C689040Qtf, com.bytedance.als.LiveValue
    public void observe(LifecycleOwner lifecycleOwner, C08VT<T> c08vt) {
        this.LIZ.observe(lifecycleOwner, c08vt);
    }

    public final void LIZJ(LifecycleOwner lifecycleOwner, C08VT<T> c08vt) {
        this.LIZ.observe(lifecycleOwner, new AObserverS246S0100000_16(c08vt, 0));
    }
}
