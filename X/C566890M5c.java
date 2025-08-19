package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566890M5c {

    @SerializedName("over_size_tips_for_android")
    public final String LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("show_file_size")
    public final long LIZJ;

    @SerializedName("max_file_size")
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C566890M5c)) {
            return false;
        }
        C566890M5c c566890M5c = (C566890M5c) obj;
        return Intrinsics.areEqual(this.LIZ, c566890M5c.LIZ) && this.LIZIZ == c566890M5c.LIZIZ && this.LIZJ == c566890M5c.LIZJ && this.LIZLLL == c566890M5c.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageSizeLimit(overSizeTips=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(", showFileSize=");
        sb.append(this.LIZJ);
        sb.append(", maxFileSize=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C566890M5c() {
        this(C0FEA.LIZ(R.string.__res_0x7f114289), true, 3145728L, 15728640L);
    }

    public C566890M5c(String str, boolean z, long j, long j2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
