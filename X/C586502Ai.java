package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C586502Ai {
    public final List<String> LIZ;
    public final Set<String> LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C586502Ai) {
            return CheckNpe.checkEqual(((C586502Ai) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ParseResult:%s,%s,%s,%s", LIZ());
    }

    public C586502Ai(List<String> tokens, Set<String> parameters, String paramPrefix, String paramSuffix) {
        Intrinsics.checkNotNullParameter(tokens, "tokens");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(paramPrefix, "paramPrefix");
        Intrinsics.checkNotNullParameter(paramSuffix, "paramSuffix");
        this.LIZ = tokens;
        this.LIZIZ = parameters;
        this.LIZJ = paramPrefix;
        this.LIZLLL = paramSuffix;
    }
}
