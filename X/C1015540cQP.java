package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015540cQP extends AbstractC1015550cQQ {
    public final String LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverValue$StringType:%s", this.LIZIZ);
    }

    public C1015540cQP(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1015540cQP)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1015540cQP) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
