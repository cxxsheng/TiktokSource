package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FVx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395500FVx<T> extends MutableLiveData<T> {
    public C395500FVx() {
    }

    public C395500FVx(T t2) {
        super(t2);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        if (t2 != null && !Intrinsics.areEqual(t2, getValue())) {
            super.postValue(t2);
        }
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (t2 != null && !Intrinsics.areEqual(t2, getValue())) {
            super.setValue(t2);
        }
    }
}
