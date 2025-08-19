package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115A, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115A {

    @SerializedName("appointment_id")
    public final String LIZ;

    @SerializedName("expired_time")
    public final long LIZIZ;

    @SerializedName("current_time")
    public final long LIZJ;

    @SerializedName("appointment_tip_style")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C115A)) {
            return false;
        }
        C115A c115a = (C115A) obj;
        return Intrinsics.areEqual(this.LIZ, c115a.LIZ) && this.LIZIZ == c115a.LIZIZ && this.LIZJ == c115a.LIZJ && this.LIZLLL == c115a.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Subscription(appointmentId=");
        sb.append(this.LIZ);
        sb.append(", expiredTime=");
        sb.append(this.LIZIZ);
        sb.append(", currentTime=");
        sb.append(this.LIZJ);
        sb.append(", appointmentTipStyle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C115A() {
        this(null, 0L, 0L, 0);
    }

    public C115A(String str, long j, long j2, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
    }
}
