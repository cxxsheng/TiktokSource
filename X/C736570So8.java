package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0So8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736570So8<T> extends C736580So9<T> {
    public T a;

    public C736570So8(T t2) {
        super(t2);
        this.a = t2;
    }

    @Override // X.C736580So9, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        if (!Intrinsics.areEqual(t2, this.a)) {
            this.a = t2;
            super.postValue(t2);
        }
    }

    @Override // X.C736580So9, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (!Intrinsics.areEqual(t2, this.a)) {
            this.a = t2;
            super.setValue(t2);
        }
    }
}
