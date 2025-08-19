package X;

import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW8<T> extends MutableLiveData<T> {
    public boolean a = true;
    public T b;

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t2) {
        if (this.a) {
            this.b = t2;
            super.setValue(t2);
            this.a = false;
        } else {
            if (Intrinsics.areEqual(this.b, t2)) {
                return;
            }
            this.b = t2;
            super.setValue(t2);
        }
    }
}
