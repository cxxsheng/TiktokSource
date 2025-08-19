package X;

import androidx.lifecycle.Observer;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZbS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907070ZbS<T> implements Observer<WeakReference<T>> {
    public final Observer<? super T> a;

    public C907070ZbS(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a = observer;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object obj2;
        Reference reference = (Reference) obj;
        if (reference != null && (obj2 = reference.get()) != null) {
            this.a.onChanged(obj2);
        }
    }
}
