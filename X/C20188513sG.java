package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;

/* renamed from: X.13sG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20188513sG extends ViewModel {
    public final MutableLiveData<Integer> a = new MutableLiveData<>(-1);
    public final MutableLiveData<Integer> b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Integer> d;
    public final MutableLiveData<Boolean> e;
    public final NextLiveData<Boolean> f;

    public C20188513sG() {
        Boolean bool = Boolean.FALSE;
        new MutableLiveData(bool);
        this.b = new MutableLiveData<>(0);
        this.c = new MutableLiveData<>(Boolean.TRUE);
        this.d = new MutableLiveData<>(1);
        this.e = new MutableLiveData<>(bool);
        this.f = new NextLiveData<>(bool);
    }

    public final void Yk1(int i) {
        this.b.setValue(Integer.valueOf(i));
    }

    public final void Zk1(int i) {
        this.a.setValue(Integer.valueOf(i));
    }
}
