package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943420aY5 {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1136580fZd LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C943420aY5)) {
            return false;
        }
        C943420aY5 c943420aY5 = (C943420aY5) obj;
        return this.LIZ == c943420aY5.LIZ && Intrinsics.areEqual(this.LIZIZ, c943420aY5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c943420aY5.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1136580fZd c1136580fZd = this.LIZJ;
        return iHashCode + (c1136580fZd != null ? c1136580fZd.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadTaskResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1136580fZd LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C943420aY5() {
        this(-1, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C943420aY5(int i, String str, C1136580fZd c1136580fZd) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1136580fZd;
    }
}
