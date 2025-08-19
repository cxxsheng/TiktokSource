package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ToA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C762070ToA<T> extends C762080ToB<T> {
    public T a;

    public C762070ToA(T t2) {
        super(t2);
        this.a = t2;
    }

    @Override // X.C762080ToB, androidx.lifecycle.LiveData
    public final void postValue(T t2) {
        if (!Intrinsics.areEqual(t2, this.a)) {
            this.a = t2;
            super.postValue(t2);
        }
    }

    @Override // X.C762080ToB, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (!Intrinsics.areEqual(t2, this.a)) {
            this.a = t2;
            super.setValue(t2);
        }
    }
}
