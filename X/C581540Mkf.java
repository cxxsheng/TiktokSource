package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mkf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581540Mkf {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("qid")
    public final long LIZIZ;

    @SerializedName("id")
    public final long LIZJ;

    @SerializedName("kbid")
    public final long LIZLLL;

    @SerializedName("version")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581540Mkf)) {
            return false;
        }
        C581540Mkf c581540Mkf = (C581540Mkf) obj;
        return Intrinsics.areEqual(this.LIZ, c581540Mkf.LIZ) && this.LIZIZ == c581540Mkf.LIZIZ && this.LIZJ == c581540Mkf.LIZJ && this.LIZLLL == c581540Mkf.LIZLLL && Intrinsics.areEqual(this.LJ, c581540Mkf.LJ) && Intrinsics.areEqual(this.LJFF, c581540Mkf.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (i3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Content(type=");
        sb.append(this.LIZ);
        sb.append(", questionId=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", knowledgeBaseId=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(", content=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C581540Mkf() {
        this(null, 0L, 0L, 0L, null, null);
    }

    public C581540Mkf(String str, long j, long j2, long j3, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
