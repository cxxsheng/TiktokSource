package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07YS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07YS {
    public final C07YY LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Map<String, Object> LJI;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardNode:%s", this.LIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07YS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C07YS) obj).LIZ}, new Object[]{this.LIZ});
    }

    public C07YS(C07YY builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = builder.LIZ;
        this.LIZJ = builder.LIZIZ;
        this.LIZLLL = builder.LIZJ;
        this.LJ = builder.LIZLLL;
        this.LJFF = builder.LJ;
        this.LJI = builder.LJFF;
    }
}
