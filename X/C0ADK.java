package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADK, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADK {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("icon")
    public final C261510A6o LIZIZ;

    @SerializedName("coupon")
    public final C0ADJ LIZJ;

    @SerializedName("coin")
    public final C0ADL LIZLLL;

    @SerializedName("product")
    public final C269270AaA LJ;

    @SerializedName("rectangle")
    public final C0ADG LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADK)) {
            return false;
        }
        C0ADK c0adk = (C0ADK) obj;
        return Intrinsics.areEqual(this.LIZ, c0adk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0adk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0adk.LIZLLL) && Intrinsics.areEqual(this.LJ, c0adk.LJ) && Intrinsics.areEqual(this.LJFF, c0adk.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C261510A6o c261510A6o = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c261510A6o == null ? 0 : c261510A6o.hashCode())) * 31;
        C0ADJ c0adj = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c0adj == null ? 0 : c0adj.hashCode())) * 31;
        C0ADL c0adl = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0adl == null ? 0 : c0adl.hashCode())) * 31;
        C269270AaA c269270AaA = this.LJ;
        int iHashCode5 = (iHashCode4 + (c269270AaA == null ? 0 : c269270AaA.hashCode())) * 31;
        C0ADG c0adg = this.LJFF;
        return iHashCode5 + (c0adg != null ? c0adg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BodyInfo(type=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", coupon=");
        sb.append(this.LIZJ);
        sb.append(", coin=");
        sb.append(this.LIZLLL);
        sb.append(", product=");
        sb.append(this.LJ);
        sb.append(", rectangle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0ADK() {
        this(null, null, null, null, null, null);
    }

    public C0ADK(Integer num, C261510A6o c261510A6o, C0ADJ c0adj, C0ADL c0adl, C269270AaA c269270AaA, C0ADG c0adg) {
        this.LIZ = num;
        this.LIZIZ = c261510A6o;
        this.LIZJ = c0adj;
        this.LIZLLL = c0adl;
        this.LJ = c269270AaA;
        this.LJFF = c0adg;
    }
}
