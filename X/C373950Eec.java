package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373950Eec implements InterfaceC373960Eed {
    public final List<C10SJ> a;

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProfileTabState:%s", this.a);
    }

    public C373950Eec(List<C10SJ> state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.a = state;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373950Eec)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C373950Eec) obj).a}, new Object[]{this.a});
    }
}
