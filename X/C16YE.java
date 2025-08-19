package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.16YE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YE extends MutableLiveData<Boolean> {
    public final /* synthetic */ C16YA a;

    public C16YE(C16YA c16ya) {
        this.a = c16ya;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void postValue(Boolean bool) {
        super.postValue(bool);
        C16YA.el1(this.a, null, bool, 3);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(Object obj) {
        Boolean bool = (Boolean) obj;
        super.setValue(bool);
        C16YA.el1(this.a, null, bool, 3);
    }
}
