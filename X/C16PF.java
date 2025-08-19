package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16PF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PF {

    @SerializedName("whole_process_opt_strategy")
    public final C16PE LIZ;

    @SerializedName("whole_process_opt_channel")
    public final String[] LIZIZ;

    @SerializedName("jato")
    public final C16PG LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16PF)) {
            return false;
        }
        C16PF c16pf = (C16PF) obj;
        return Intrinsics.areEqual(this.LIZ, c16pf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16pf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16pf.LIZJ);
    }

    public final int hashCode() {
        C16PE c16pe = this.LIZ;
        int iHashCode = (c16pe == null ? 0 : c16pe.hashCode()) * 31;
        String[] strArr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        C16PG c16pg = this.LIZJ;
        return iHashCode2 + (c16pg != null ? c16pg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalServiceOptSettingEntity(wholeProcessOptStrategy=");
        sb.append(this.LIZ);
        sb.append(", wholeProcessOptChannel=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", jato=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C16PG LIZ() {
        return this.LIZJ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public final C16PE LIZJ() {
        return this.LIZ;
    }

    public C16PF() {
        this(null, null, null);
    }

    public C16PF(C16PE c16pe, String[] strArr, C16PG c16pg) {
        this.LIZ = c16pe;
        this.LIZIZ = strArr;
        this.LIZJ = c16pg;
    }
}
