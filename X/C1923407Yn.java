package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1923407Yn {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1866707Cs LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1923407Yn)) {
            return false;
        }
        C1923407Yn c1923407Yn = (C1923407Yn) obj;
        return this.LIZ == c1923407Yn.LIZ && Intrinsics.areEqual(this.LIZIZ, c1923407Yn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1923407Yn.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1866707Cs c1866707Cs = this.LIZJ;
        return iHashCode + (c1866707Cs != null ? c1866707Cs.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponEntryResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", grouponEntry=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1866707Cs LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1923407Yn() {
        this(-1, null, null);
    }

    public C1923407Yn(int i, String str, C1866707Cs c1866707Cs) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1866707Cs;
    }
}
