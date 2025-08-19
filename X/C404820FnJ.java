package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404820FnJ {

    @SerializedName("image")
    public final C409840FvP LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    @SerializedName("count")
    public final Long LIZJ;

    @SerializedName("type")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404820FnJ)) {
            return false;
        }
        C404820FnJ c404820FnJ = (C404820FnJ) obj;
        return Intrinsics.areEqual(this.LIZ, c404820FnJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c404820FnJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404820FnJ.LIZJ) && this.LIZLLL == c404820FnJ.LIZLLL;
    }

    public final int hashCode() {
        C409840FvP c409840FvP = this.LIZ;
        int iHashCode = (c409840FvP == null ? 0 : c409840FvP.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        return ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtmosphereContent(image=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final C409840FvP LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public C404820FnJ() {
        this(null, null, null, 0);
    }

    public C404820FnJ(C409840FvP c409840FvP, String str, Long l, int i) {
        this.LIZ = c409840FvP;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = i;
    }
}
