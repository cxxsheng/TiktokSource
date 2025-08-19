package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bE9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969500bE9 {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C969500bE9) {
            return CheckNpe.checkEqual(((C969500bE9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BackViewManager$ActivityInstance:%s,%s", LIZ());
    }

    public C969500bE9(String className, int i) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.LIZ = className;
        this.LIZIZ = i;
    }
}
