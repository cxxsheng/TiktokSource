package X;

import android.graphics.PointF;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726080STj {
    public float LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public float LJ;
    public final List<? extends PointF> LJFF;

    public C726080STj() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C726080STj)) {
            return false;
        }
        C726080STj c726080STj = (C726080STj) obj;
        return Float.compare(this.LIZ, c726080STj.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c726080STj.LIZIZ) && this.LIZJ == c726080STj.LIZJ && Intrinsics.areEqual(this.LIZLLL, c726080STj.LIZLLL) && Float.compare(this.LJ, c726080STj.LJ) == 0 && Intrinsics.areEqual(this.LJFF, c726080STj.LJFF);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((((Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        List<? extends PointF> list = this.LJFF;
        return iFloatToIntBits + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpeedInfo(normalSpeed=");
        sb.append(this.LIZ);
        sb.append(", resourceId=");
        sb.append(this.LIZIZ);
        sb.append(", mode=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(", aveSpeed=");
        sb.append(this.LJ);
        sb.append(", curveSpeed=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C726080STj(Object obj) {
        this.LIZ = 1.0f;
        this.LIZIZ = "";
        this.LIZJ = 0;
        this.LIZLLL = "";
        this.LJ = 1.0f;
        this.LJFF = null;
    }
}
