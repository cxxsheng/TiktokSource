package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943390aY2 {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1133660fUv LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C943390aY2)) {
            return false;
        }
        C943390aY2 c943390aY2 = (C943390aY2) obj;
        return this.LIZ == c943390aY2.LIZ && Intrinsics.areEqual(this.LIZIZ, c943390aY2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c943390aY2.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1133660fUv c1133660fUv = this.LIZJ;
        return iHashCode + (c1133660fUv != null ? c1133660fUv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletTabResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1133660fUv LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C943390aY2() {
        this(-1, null, null);
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C943390aY2(int i, String str, C1133660fUv c1133660fUv) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1133660fUv;
    }
}
