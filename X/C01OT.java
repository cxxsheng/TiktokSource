package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OT {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("status_code")
    public final int LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OT)) {
            return false;
        }
        C01OT c01ot = (C01OT) obj;
        return Intrinsics.areEqual(this.LIZ, c01ot.LIZ) && this.LIZIZ == c01ot.LIZIZ && Intrinsics.areEqual(this.LIZJ, c01ot.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackUrlResp(url=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C01OT() {
        this(null, -1, null);
    }

    public C01OT(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
