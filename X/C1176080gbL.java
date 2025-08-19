package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* renamed from: X.0gbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176080gbL extends ViewModel {
    public static final /* synthetic */ int e = 0;
    public InterfaceC898560Z6t c;
    public final MutableLiveData<C1176150gbS> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();

    public final void Yk1(int i, String str, boolean z) {
        this.a.setValue(new C1176150gbS(z, i, str));
    }
}
