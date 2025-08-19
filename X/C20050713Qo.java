package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20050713Qo {

    @SerializedName("start_position")
    public final long LIZ;

    @SerializedName("end_position")
    public final long LIZIZ;

    @SerializedName("offset")
    public final long LIZJ;

    @SerializedName("file_hash")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20050713Qo)) {
            return false;
        }
        C20050713Qo c20050713Qo = (C20050713Qo) obj;
        return this.LIZ == c20050713Qo.LIZ && this.LIZIZ == c20050713Qo.LIZIZ && this.LIZJ == c20050713Qo.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20050713Qo.LIZLLL);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        long j3 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str = this.LIZLLL;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PosOffsetInfo(start=");
        sb.append(this.LIZ);
        sb.append(", end=");
        sb.append(this.LIZIZ);
        sb.append(", offset=");
        sb.append(this.LIZJ);
        sb.append(", fileHash=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C20050713Qo() {
        this(0L, 0L, 0L, "");
    }

    public final boolean LJ() {
        String str;
        long j = this.LIZ;
        if (j < 0) {
            return false;
        }
        long j2 = this.LIZIZ;
        if (j2 <= 0 || j2 <= j || this.LIZJ <= 0 || (str = this.LIZLLL) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public C20050713Qo(long j, long j2, long j3, String str) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = str;
    }
}
