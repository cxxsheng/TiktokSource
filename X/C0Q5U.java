package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q5U, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q5U {

    @SerializedName("property")
    public final String LIZ;

    @SerializedName("duration")
    public final long LIZIZ;

    @SerializedName("from")
    public final Object LIZJ;

    @SerializedName("to")
    public final Object LIZLLL;

    @SerializedName("reload")
    public final Boolean LJ;

    @SerializedName("delay")
    public final Long LJFF;

    @SerializedName("interpolator")
    public final List<Float> LJI;

    @SerializedName("bezier_controls")
    public final List<C2261808mr> LJII;

    @SerializedName("repeat_count")
    public final Long LJIIIIZZ;

    public final List<C2261808mr> LIZ() {
        return this.LJII;
    }

    public final Long LIZIZ() {
        return this.LJFF;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final Object LIZLLL() {
        return this.LIZJ;
    }

    public final List<Float> LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final Long LJI() {
        return this.LJIIIIZZ;
    }

    public final Object LJII() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropertyAnimation(property='");
        sb.append(this.LIZ);
        sb.append("', duration=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", to=");
        sb.append(this.LIZLLL);
        sb.append(", reload=");
        sb.append(this.LJ);
        sb.append(", delay=");
        sb.append(this.LJFF);
        sb.append(", interpolator=");
        sb.append(this.LJI);
        sb.append(", bezierControls=");
        sb.append(this.LJII);
        sb.append(", repeatCount=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Q5U(String property, long j, Object obj, Object obj2, Boolean bool, Long l, List<Float> list, List<C2261808mr> list2, Long l2) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZ = property;
        this.LIZIZ = j;
        this.LIZJ = obj;
        this.LIZLLL = obj2;
        this.LJ = bool;
        this.LJFF = l;
        this.LJI = list;
        this.LJII = list2;
        this.LJIIIIZZ = l2;
    }
}
