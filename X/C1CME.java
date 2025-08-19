package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CME, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CME {

    @SerializedName("large_style")
    public final C1CMD LIZ;

    @SerializedName("middle_style")
    public final C1CMD LIZIZ;

    @SerializedName("small_style")
    public final C1CMD LIZJ;

    @SerializedName("tiny_style")
    public final C1CMD LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CME)) {
            return false;
        }
        C1CME c1cme = (C1CME) obj;
        return Intrinsics.areEqual(this.LIZ, c1cme.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1cme.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1cme.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1cme.LIZLLL);
    }

    public final int hashCode() {
        C1CMD c1cmd = this.LIZ;
        int iHashCode = (c1cmd == null ? 0 : c1cmd.hashCode()) * 31;
        C1CMD c1cmd2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1cmd2 == null ? 0 : c1cmd2.hashCode())) * 31;
        C1CMD c1cmd3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1cmd3 == null ? 0 : c1cmd3.hashCode())) * 31;
        C1CMD c1cmd4 = this.LIZLLL;
        return iHashCode3 + (c1cmd4 != null ? c1cmd4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonShapeConfig(largeStyle=");
        sb.append(this.LIZ);
        sb.append(", middleStyle=");
        sb.append(this.LIZIZ);
        sb.append(", smallStyle=");
        sb.append(this.LIZJ);
        sb.append(", tinyStyle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1CMD LIZIZ() {
        return this.LIZ;
    }

    public final C1CMD LIZJ() {
        return this.LIZIZ;
    }

    public final C1CMD LIZLLL() {
        return this.LIZJ;
    }

    public final C1CMD LJ() {
        return this.LIZLLL;
    }

    public C1CME() {
        this(null, null, null, null);
    }

    public final C1CME LIZ(C1CME c1cme) {
        C1CMD c1cmdLIZ;
        C1CMD c1cmdLIZ2;
        if (c1cme == null) {
            return this;
        }
        C1CMD c1cmd = this.LIZ;
        C1CMD c1cmdLIZ3 = null;
        if (c1cmd != null) {
            c1cmdLIZ = c1cmd.LIZ(c1cme.LIZ);
        } else {
            c1cmdLIZ = null;
        }
        C1CMD c1cmd2 = this.LIZIZ;
        if (c1cmd2 != null) {
            c1cmdLIZ2 = c1cmd2.LIZ(c1cme.LIZIZ);
        } else {
            c1cmdLIZ2 = null;
        }
        C1CMD c1cmd3 = this.LIZJ;
        if (c1cmd3 != null) {
            c1cmdLIZ3 = c1cmd3.LIZ(c1cme.LIZJ);
        }
        return new C1CME(c1cmdLIZ, c1cmdLIZ2, c1cmdLIZ3, this.LIZLLL);
    }

    public C1CME(C1CMD c1cmd, C1CMD c1cmd2, C1CMD c1cmd3, C1CMD c1cmd4) {
        this.LIZ = c1cmd;
        this.LIZIZ = c1cmd2;
        this.LIZJ = c1cmd3;
        this.LIZLLL = c1cmd4;
    }
}
