package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2077407yD {

    @SerializedName("leak_class_name")
    public final String LIZ;

    @SerializedName("leak_count")
    public final long LIZIZ;

    @SerializedName("finish_timestamp")
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2077407yD)) {
            return false;
        }
        C2077407yD c2077407yD = (C2077407yD) obj;
        return Intrinsics.areEqual(this.LIZ, c2077407yD.LIZ) && this.LIZIZ == c2077407yD.LIZIZ && this.LIZJ == c2077407yD.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightLeakItem(leakClassName=");
        sb.append((Object) this.LIZ);
        sb.append(", leakCount=");
        sb.append(this.LIZIZ);
        sb.append(", finishTimestamp=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2077407yD() {
        this("", 0L, 0L);
    }

    public C2077407yD(String str, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
