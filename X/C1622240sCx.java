package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622240sCx {
    public final C1622230sCw LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TraceNode:%s", this.LIZ);
    }

    public C1622240sCx(C1622230sCw builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
        this.LIZIZ = builder.LIZJ;
        this.LIZJ = builder.LIZ;
        this.LIZLLL = builder.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1622240sCx)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1622240sCx) obj).LIZ}, new Object[]{this.LIZ});
    }
}
