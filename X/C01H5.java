package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01H5, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01H5 {
    public final List<Float> LIZ;
    public final double LIZIZ;
    public final List<Double> LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final double LJFF;
    public final List<Double> LJI;
    public final List<C01H4> LJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Double.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Float.valueOf(this.LJ), Double.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01H5) {
            return CheckNpe.checkEqual(((C01H5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextTemplate:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C01H5() {
        Float fValueOf = Float.valueOf(0.0f);
        List<Float> position = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf});
        Double dValueOf = Double.valueOf(0.0d);
        List<Double> scale = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{dValueOf, dValueOf});
        List<Double> bounding_box = CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{dValueOf, dValueOf, dValueOf, dValueOf});
        List<C01H4> text_list = CollectionsKt__CollectionsKt.listOf((Object[]) new C01H4[]{new C01H4(null), new C01H4(null)});
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(scale, "scale");
        Intrinsics.checkNotNullParameter(bounding_box, "bounding_box");
        Intrinsics.checkNotNullParameter(text_list, "text_list");
        this.LIZ = position;
        this.LIZIZ = 0.0d;
        this.LIZJ = scale;
        this.LIZLLL = 0;
        this.LJ = 0.0f;
        this.LJFF = 0.0d;
        this.LJI = bounding_box;
        this.LJII = text_list;
    }
}
