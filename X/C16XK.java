package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.16XK, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XK extends MutableLiveData<C16XC> {
    public final /* synthetic */ C16XJ a;

    public C16XK(C16XJ c16xj) {
        this.a = c16xj;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void postValue(C16XC c16xc) {
        this.a.LIZIZ = c16xc;
        super.postValue(c16xc);
    }
}
