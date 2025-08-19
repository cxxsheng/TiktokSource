package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853830yEU {
    public final String LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public Throwable LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Trace:%s", this.LIZ);
    }

    public C1853830yEU(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZJ = -1L;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853830yEU)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1853830yEU) obj).LIZ}, new Object[]{this.LIZ});
    }
}
