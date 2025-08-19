package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19316810ax implements Observer<C964150b5W> {
    public final InterfaceC1723110upe a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MarkFriendStatusChangedListenerProxyKt$unwrap$Internal:%s", this.a);
    }

    public C19316810ax(InterfaceC1723110upe real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19316810ax)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19316810ax) obj).a}, new Object[]{this.a});
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C964150b5W it = (C964150b5W) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.LIZ(new C962160b2J(it.LIZ, it.LIZIZ));
    }
}
