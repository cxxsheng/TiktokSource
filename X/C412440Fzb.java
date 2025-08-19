package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412440Fzb {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C412490Fzg LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412440Fzb)) {
            return false;
        }
        C412440Fzb c412440Fzb = (C412440Fzb) obj;
        return this.LIZ == c412440Fzb.LIZ && Intrinsics.areEqual(this.LIZIZ, c412440Fzb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c412440Fzb.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C412490Fzg c412490Fzg = this.LIZJ;
        return iHashCode + (c412490Fzg != null ? c412490Fzg.hashCode() : 0);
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

    public final C412490Fzg LIZIZ() {
        return this.LIZJ;
    }

    public C412440Fzb() {
        this(0, null, null);
    }

    public C412440Fzb(int i, String str, C412490Fzg c412490Fzg) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c412490Fzg;
    }
}
