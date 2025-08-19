package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRB, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRB extends C0LPV {
    public final String LIZ;
    public final boolean LIZIZ;
    public final double LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LRB) {
            return CheckNpe.checkEqual(((C0LRB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TypeWriterEvent$Update:%s,%s,%s", LIZ());
    }

    public C0LRB(double d, String content, boolean z) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = z;
        this.LIZJ = d;
    }
}
