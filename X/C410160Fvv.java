package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fvv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410160Fvv {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1149100ftp LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410160Fvv)) {
            return false;
        }
        C410160Fvv c410160Fvv = (C410160Fvv) obj;
        return this.LIZ == c410160Fvv.LIZ && Intrinsics.areEqual(this.LIZIZ, c410160Fvv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c410160Fvv.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1149100ftp c1149100ftp = this.LIZJ;
        return iHashCode + (c1149100ftp != null ? c1149100ftp.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OneMoreDetailResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1149100ftp LIZ() {
        return this.LIZJ;
    }

    public C410160Fvv() {
        this(0, null, null);
    }

    public C410160Fvv(int i, String str, C1149100ftp c1149100ftp) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1149100ftp;
    }
}
