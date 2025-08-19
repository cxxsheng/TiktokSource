package X;

import android.util.LruCache;
import android.view.View;
import com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ziT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910860ziT {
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

    public C1910860ziT(Object size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.LIZ = size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1910860ziT)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1910860ziT) obj).LIZ}, new Object[]{this.LIZ});
    }

    public static int LIZ(C1910860ziT c1910860ziT, int i, int i2) throws NumberFormatException {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(size);
        sb.append('_');
        sb.append(size2);
        sb.append('_');
        sb.append(c1910860ziT.LIZ);
        StringBuilderCache.release(sb);
        DitoUIUtils.INSTANCE.getClass();
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("SW", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(ApplicationUtil.LIZ().getResources().getDisplayMetrics().widthPixels)))), TuplesKt.to("SH", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(DitoUIUtils.LJFF(null))))), TuplesKt.to("CW", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(size)))), TuplesKt.to("CH", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(size2)))));
        double dLIZIZ = C2333891GHg.LIZIZ(c1910860ziT.LIZ, mapMutableMapOf);
        Integer numValueOf = Integer.valueOf(DimensUtilKt.LIZIZ(Double.valueOf(dLIZIZ)));
        if (numValueOf.intValue() > 0) {
            return numValueOf.intValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("size:");
        sb2.append(c1910860ziT.LIZ);
        sb2.append(",calculate result is ");
        sb2.append(dLIZIZ);
        sb2.append(",dataContext:");
        sb2.append(mapMutableMapOf);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }
}
