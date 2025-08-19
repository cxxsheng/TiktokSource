package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C980303le<T> implements Observer<T> {
    public final String a;
    public final Observer<T> b;

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) {
        this.b.onChanged(t2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C980303le)) {
            return false;
        }
        return Intrinsics.areEqual(this.a, ((C980303le) obj).a);
    }

    public C980303le(String identifier, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a = identifier;
        this.b = observer;
    }
}
