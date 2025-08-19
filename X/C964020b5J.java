package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964020b5J {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("record_max_size")
    public final int LIZIZ;

    @SerializedName("record_max_duration")
    public final int LIZJ;

    @SerializedName("conditions")
    public final List<C960770b04> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964020b5J)) {
            return false;
        }
        C964020b5J c964020b5J = (C964020b5J) obj;
        return this.LIZ == c964020b5J.LIZ && this.LIZIZ == c964020b5J.LIZIZ && this.LIZJ == c964020b5J.LIZJ && Intrinsics.areEqual(this.LIZLLL, c964020b5J.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<C960770b04> list = this.LIZLLL;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ColdLaunchLandingTabMonitor(enable=");
        sb.append(this.LIZ);
        sb.append(", recordMaxSize=");
        sb.append(this.LIZIZ);
        sb.append(", recordMaxDurationH=");
        sb.append(this.LIZJ);
        sb.append(", conditions=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C960770b04> LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C964020b5J() {
        this(false, 100, 168, null);
    }

    public C964020b5J(boolean z, int i, int i2, List<C960770b04> list) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = list;
    }
}
