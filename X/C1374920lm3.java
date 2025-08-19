package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374920lm3<T> extends MutableLiveData<T> {
    public T a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1374920lm3(Object obj) {
        super(obj);
        this.a = obj;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        if (!Intrinsics.areEqual(t2, this.a)) {
            this.a = t2;
            super.postValue(t2);
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (!Intrinsics.areEqual(t2, this.a)) {
            this.a = t2;
            super.setValue(t2);
        }
    }
}
