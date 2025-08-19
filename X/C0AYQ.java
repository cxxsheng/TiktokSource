package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AYQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYQ {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("start_time")
    public final int LIZIZ;

    @SerializedName("end_time")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AYQ)) {
            return false;
        }
        C0AYQ c0ayq = (C0AYQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0ayq.LIZ) && this.LIZIZ == c0ayq.LIZIZ && this.LIZJ == c0ayq.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptionRow(text=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0AYQ() {
        this(null, 0, 0);
    }

    public C0AYQ(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
