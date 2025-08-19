package X;

import androidx.lifecycle.MutableLiveData;

/* renamed from: X.16YD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YD extends MutableLiveData<C16YB> {
    public final /* synthetic */ C16YA a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16YD(C16YA c16ya) {
        super(null);
        this.a = c16ya;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void postValue(C16YB c16yb) {
        boolean z;
        super.postValue(c16yb);
        C16YA c16ya = this.a;
        if (c16yb != null) {
            z = true;
        } else {
            z = false;
        }
        C16YA.el1(c16ya, Boolean.valueOf(z), null, 5);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(Object obj) {
        boolean z;
        super.setValue(obj);
        C16YA c16ya = this.a;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        C16YA.el1(c16ya, Boolean.valueOf(z), null, 5);
    }
}
