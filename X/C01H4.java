package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01H4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01H4 {
    public final int LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final double LIZLLL;
    public final List<Double> LJ;

    public C01H4() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Float.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01H4) {
            return CheckNpe.checkEqual(((C01H4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextContent:%s,%s,%s,%s,%s", LIZ());
    }

    public C01H4(Object obj) {
        List<Double> bounding_box = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d), Double.valueOf(0.0d)});
        Intrinsics.checkNotNullParameter(bounding_box, "bounding_box");
        this.LIZ = 0;
        this.LIZIZ = "";
        this.LIZJ = 0.0f;
        this.LIZLLL = 0.0d;
        this.LJ = bounding_box;
    }
}
