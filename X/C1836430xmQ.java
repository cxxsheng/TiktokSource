package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836430xmQ {

    @SerializedName("source_app_id")
    public final int LIZ;

    @SerializedName("source_device_id")
    public final long LIZIZ;

    @SerializedName("source_user_id")
    public final long LIZJ;

    @SerializedName("target_app_id")
    public final long LIZLLL;

    @SerializedName("target_device_id")
    public final long LJ;

    @SerializedName("target_user_id")
    public final long LJFF;

    @SerializedName("domain_id")
    public final String LJI;

    @SerializedName("action_ts")
    public final long LJII;

    @SerializedName("action_type")
    public final int LJIIIIZZ;

    @SerializedName("source")
    public final String LJIIIZ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1836430xmQ) {
                C1836430xmQ c1836430xmQ = (C1836430xmQ) obj;
                if (this.LIZ != c1836430xmQ.LIZ || this.LIZIZ != c1836430xmQ.LIZIZ || this.LIZJ != c1836430xmQ.LIZJ || this.LIZLLL != c1836430xmQ.LIZLLL || this.LJ != c1836430xmQ.LJ || this.LJFF != c1836430xmQ.LJFF || !Intrinsics.areEqual(this.LJI, c1836430xmQ.LJI) || this.LJII != c1836430xmQ.LJII || this.LJIIIIZZ != c1836430xmQ.LJIIIIZZ || !Intrinsics.areEqual(this.LJIIIZ, c1836430xmQ.LJIIIZ)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJFF;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        String str = this.LJI;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j6 = this.LJII;
        int i7 = (((((i6 + iHashCode) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.LJIIIIZZ) * 31;
        String str2 = this.LJIIIZ;
        return i7 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source_app_id: ");
        sb.append(this.LIZ);
        sb.append(", source_device_id: ");
        sb.append(this.LIZIZ);
        sb.append(", source_user_id: ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append("target_app_id: ");
        sb.append(this.LIZLLL);
        sb.append(", target_device_id: ");
        sb.append(this.LJ);
        sb.append(", target_user_id: ");
        sb.append(this.LJFF);
        sb.append(", ");
        sb.append("domain_id: ");
        sb.append(this.LJI);
        sb.append(", action_ts: ");
        sb.append(this.LJII);
        sb.append(", action_type: ");
        sb.append(this.LJIIIIZZ);
        sb.append(", source: ");
        sb.append(this.LJIIIZ);
        return StringBuilderCache.release(sb);
    }

    public C1836430xmQ(int i, long j, long j2, long j3, long j4, long j5, String str, long j6, int i2, String str2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
        this.LJI = str;
        this.LJII = j6;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = str2;
    }
}
