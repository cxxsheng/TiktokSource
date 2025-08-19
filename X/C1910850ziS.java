package X;

import android.util.LruCache;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ziS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910850ziS {
    public final Object LIZ;

    static {
        new LruCache(9);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PresetSize:%s", this.LIZ);
    }

    public C1910850ziS(Object size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1910850ziS)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1910850ziS) obj).LIZ}, new Object[]{this.LIZ});
    }

    public static int LIZ(C1910850ziS c1910850ziS, int i, int i2) throws NumberFormatException {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(size);
        sb.append('_');
        sb.append(size2);
        sb.append('_');
        sb.append(c1910850ziS.LIZ);
        StringBuilderCache.release(sb);
        boolean z = C1910470zhq.LIZ;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("SW", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(C1910470zhq.LJII())))), TuplesKt.to("SH", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(C1910470zhq.LJI(null))))), TuplesKt.to("CW", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(size)))), TuplesKt.to("CH", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(size2)))));
        double dLIZIZ = C2333901GHh.LIZIZ(c1910850ziS.LIZ, mapMutableMapOf);
        Integer numValueOf = Integer.valueOf(C1906080zal.LIZJ(Double.valueOf(dLIZIZ)));
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("size:");
        sb2.append(c1910850ziS.LIZ);
        sb2.append(",calculate result is ");
        sb2.append(dLIZIZ);
        sb2.append(",dataContext:");
        sb2.append(mapMutableMapOf);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
