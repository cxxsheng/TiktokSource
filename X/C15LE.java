package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15LE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15LE {

    @SerializedName("chat")
    public final C15LD LIZ;

    @SerializedName("setting")
    public final C501100JeD LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15LE)) {
            return false;
        }
        C15LE c15le = (C15LE) obj;
        return Intrinsics.areEqual(this.LIZ, c15le.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15le.LIZIZ);
    }

    public final int hashCode() {
        C15LD c15ld = this.LIZ;
        int iHashCode = (c15ld == null ? 0 : c15ld.hashCode()) * 31;
        C501100JeD c501100JeD = this.LIZIZ;
        return iHashCode + (c501100JeD != null ? c501100JeD.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopDialogConfig(presentDialogConfig=");
        sb.append(this.LIZ);
        sb.append(", dialogConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C15LD LIZ() {
        return this.LIZ;
    }

    public C15LE() {
        this(null, null);
    }

    public C15LE(C15LD c15ld, C501100JeD c501100JeD) {
        this.LIZ = c15ld;
        this.LIZIZ = c501100JeD;
    }
}
