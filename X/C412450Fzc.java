package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412450Fzc {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1149130fts LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412450Fzc)) {
            return false;
        }
        C412450Fzc c412450Fzc = (C412450Fzc) obj;
        return this.LIZ == c412450Fzc.LIZ && Intrinsics.areEqual(this.LIZIZ, c412450Fzc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412450Fzc.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1149130fts c1149130fts = this.LIZJ;
        return iHashCode + (c1149130fts != null ? c1149130fts.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C1149130fts LIZIZ() {
        return this.LIZJ;
    }

    public C412450Fzc() {
        this(0, null, null);
    }

    public C412450Fzc(int i, String str, C1149130fts c1149130fts) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1149130fts;
    }
}
