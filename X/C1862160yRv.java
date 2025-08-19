package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862160yRv implements Observer<C1050920dLT> {
    public final InterfaceC1851300yAP a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserBlockStatusChangedListenerProxyKt$unwrap$Internal:%s", this.a);
    }

    public C1862160yRv(C1851240yAJ real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1862160yRv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1862160yRv) obj).a}, new Object[]{this.a});
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1050920dLT it = (C1050920dLT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.LIZ(new C1851260yAL(it.LIZ, it.LIZIZ, it.LIZJ, it.LIZLLL));
    }
}
