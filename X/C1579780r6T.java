package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579780r6T<T> extends AbstractC1443570nYm<T> {
    public final T LIZ;
    public final boolean LIZIZ;

    @Override // X.AbstractC1443570nYm
    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Some:%s", this.LIZ);
    }

    public C1579780r6T(T value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
        this.LIZIZ = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1579780r6T)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1579780r6T) obj).LIZ}, new Object[]{this.LIZ});
    }
}
