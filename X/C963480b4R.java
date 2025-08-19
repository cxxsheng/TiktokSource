package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963480b4R {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1133760fV5 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963480b4R)) {
            return false;
        }
        C963480b4R c963480b4R = (C963480b4R) obj;
        return this.LIZ == c963480b4R.LIZ && Intrinsics.areEqual(this.LIZIZ, c963480b4R.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963480b4R.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1133760fV5 c1133760fV5 = this.LIZJ;
        return iHashCode + (c1133760fV5 != null ? c1133760fV5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayletIncentiveResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1133760fV5 LIZ() {
        return this.LIZJ;
    }

    public C963480b4R() {
        this(-1, null, null);
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C963480b4R(int i, String str, C1133760fV5 c1133760fV5) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1133760fV5;
    }
}
