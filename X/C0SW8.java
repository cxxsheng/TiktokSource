package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.0SW8, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SW8 extends ViewModel {
    public MutableLiveData<C715290Ruu> a;
    public MutableLiveData<C719460S3x> b;
    public MutableLiveData<Boolean> c;
    public MutableLiveData<Boolean> d;
    public MutableLiveData<Boolean> e;

    public final MutableLiveData<C719460S3x> Yk1() {
        if (this.b == null) {
            this.b = new MutableLiveData<>();
        }
        return this.b;
    }

    public final MutableLiveData<C715290Ruu> Z31() {
        if (this.a == null) {
            this.a = new MutableLiveData<>();
        }
        return this.a;
    }
}
