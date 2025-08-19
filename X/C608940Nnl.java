package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608940Nnl {

    @SerializedName("replay_scheme")
    public final String LIZ;

    @SerializedName("fragment_id")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C608940Nnl)) {
            return false;
        }
        C608940Nnl c608940Nnl = (C608940Nnl) obj;
        return Intrinsics.areEqual(this.LIZ, c608940Nnl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c608940Nnl.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplayStructDTO(replaySchema=");
        sb.append(this.LIZ);
        sb.append(", fragmentId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C608940Nnl() {
        this("", 0L);
    }

    public C608940Nnl(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
