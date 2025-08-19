package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140760fgN {

    @SerializedName("start_color")
    public final String LIZ;

    @SerializedName("mid_color")
    public final String LIZIZ;

    @SerializedName("end_color")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140760fgN)) {
            return false;
        }
        C1140760fgN c1140760fgN = (C1140760fgN) obj;
        return Intrinsics.areEqual(this.LIZ, c1140760fgN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140760fgN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140760fgN.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackGround(startColor=");
        sb.append(this.LIZ);
        sb.append(", midColor=");
        sb.append(this.LIZIZ);
        sb.append(", endColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1140760fgN() {
        this(null, null, null);
    }

    public C1140760fgN(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
