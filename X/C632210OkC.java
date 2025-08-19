package X;

import X.C05I4;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C632210OkC<T extends C05I4> extends AbstractC632190OkA<T> {
    public final InterfaceC1710670uVa<T> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Result$Instance:%s", this.LIZ);
    }

    public C632210OkC(InterfaceC1710670uVa<T> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZ = holder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C632210OkC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C632210OkC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
