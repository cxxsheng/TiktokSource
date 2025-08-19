package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19801512Ss {

    @SerializedName("fileName")
    public final String LIZ;

    @SerializedName("lastTime")
    public long LIZIZ;

    @SerializedName("useCount")
    public int LIZJ;

    @SerializedName("fileSize")
    public long LIZLLL;

    @SerializedName("type")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19801512Ss)) {
            return false;
        }
        C19801512Ss c19801512Ss = (C19801512Ss) obj;
        return Intrinsics.areEqual(this.LIZ, c19801512Ss.LIZ) && this.LIZIZ == c19801512Ss.LIZIZ && this.LIZJ == c19801512Ss.LIZJ && this.LIZLLL == c19801512Ss.LIZLLL && Intrinsics.areEqual(this.LJ, c19801512Ss.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.LJ;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheFileModel(fileName=");
        sb.append(this.LIZ);
        sb.append(", lastTime=");
        sb.append(this.LIZIZ);
        sb.append(", useCount=");
        sb.append(this.LIZJ);
        sb.append(", fileSize=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ(long j) {
        this.LIZLLL = j;
    }

    public final void LJFF(long j) {
        this.LIZIZ = j;
    }

    public final void LJI(String str) {
        this.LJ = str;
    }

    public final void LJII(int i) {
        this.LIZJ = i;
    }

    public C19801512Ss(String fileName, long j, int i, long j2, String str) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.LIZ = fileName;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = j2;
        this.LJ = str;
    }
}
