package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738850Sro {
    public final PointF[] LIZ;
    public final RectF LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C738850Sro)) {
            return false;
        }
        C738850Sro c738850Sro = (C738850Sro) obj;
        return Intrinsics.areEqual(this.LIZ, c738850Sro.LIZ) && Intrinsics.areEqual(this.LIZIZ, c738850Sro.LIZIZ);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.LIZ) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RegionInfo(pointWithRotate=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", drawRect=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C738850Sro(PointF[] pointWithRotate, RectF drawRect) {
        Intrinsics.checkNotNullParameter(pointWithRotate, "pointWithRotate");
        Intrinsics.checkNotNullParameter(drawRect, "drawRect");
        this.LIZ = pointWithRotate;
        this.LIZIZ = drawRect;
    }
}
