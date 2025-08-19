package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SMR, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SMR {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0SMR) {
            return CheckNpe.checkEqual(((C0SMR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ActionMsg:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0SMR(String str) {
        this(str, "", "");
    }

    public C0SMR(String name, String from, String to) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = name;
        this.LIZIZ = from;
        this.LIZJ = to;
    }
}
