package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415680GBn {

    @SerializedName("app_launch")
    public final C2081407yr LIZ;

    @SerializedName("shelf")
    public final C2009707nI LIZIZ;

    @SerializedName("mall")
    public final C2009707nI LIZJ;

    @SerializedName("shop")
    public final C2009707nI LIZLLL;

    @SerializedName("pre_order")
    public final C2009707nI LJ;

    @SerializedName("product_feed")
    public final C2009707nI LJFF;

    @SerializedName("live")
    public final C2009707nI LJI;

    @SerializedName("transaction_chain")
    public final C2009707nI LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C415680GBn)) {
            return false;
        }
        C415680GBn c415680GBn = (C415680GBn) obj;
        return Intrinsics.areEqual(this.LIZ, c415680GBn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c415680GBn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c415680GBn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c415680GBn.LIZLLL) && Intrinsics.areEqual(this.LJ, c415680GBn.LJ) && Intrinsics.areEqual(this.LJFF, c415680GBn.LJFF) && Intrinsics.areEqual(this.LJI, c415680GBn.LJI) && Intrinsics.areEqual(this.LJII, c415680GBn.LJII);
    }

    public final int hashCode() {
        C2081407yr c2081407yr = this.LIZ;
        int iHashCode = (c2081407yr == null ? 0 : c2081407yr.hashCode()) * 31;
        C2009707nI c2009707nI = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2009707nI == null ? 0 : c2009707nI.hashCode())) * 31;
        C2009707nI c2009707nI2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2009707nI2 == null ? 0 : c2009707nI2.hashCode())) * 31;
        C2009707nI c2009707nI3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c2009707nI3 == null ? 0 : c2009707nI3.hashCode())) * 31;
        C2009707nI c2009707nI4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c2009707nI4 == null ? 0 : c2009707nI4.hashCode())) * 31;
        C2009707nI c2009707nI5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c2009707nI5 == null ? 0 : c2009707nI5.hashCode())) * 31;
        C2009707nI c2009707nI6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c2009707nI6 == null ? 0 : c2009707nI6.hashCode())) * 31;
        C2009707nI c2009707nI7 = this.LJII;
        return iHashCode7 + (c2009707nI7 != null ? c2009707nI7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreConnectHostConfig(appLaunch=");
        sb.append(this.LIZ);
        sb.append(", shelf=");
        sb.append(this.LIZIZ);
        sb.append(", mall=");
        sb.append(this.LIZJ);
        sb.append(", shop=");
        sb.append(this.LIZLLL);
        sb.append(", preOrder=");
        sb.append(this.LJ);
        sb.append(", productFeed=");
        sb.append(this.LJFF);
        sb.append(", live=");
        sb.append(this.LJI);
        sb.append(", transactionChain=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2081407yr LIZ() {
        return this.LIZ;
    }

    public final C2009707nI LIZIZ() {
        return this.LJI;
    }

    public final C2009707nI LIZJ() {
        return this.LIZJ;
    }

    public final C2009707nI LIZLLL() {
        return this.LJ;
    }

    public final C2009707nI LJ() {
        return this.LJFF;
    }

    public final C2009707nI LJFF() {
        return this.LIZIZ;
    }

    public final C2009707nI LJI() {
        return this.LIZLLL;
    }

    public final C2009707nI LJII() {
        return this.LJII;
    }

    public C415680GBn() {
        this(null, null, null, null, null, null, null, null);
    }

    public C415680GBn(C2081407yr c2081407yr, C2009707nI c2009707nI, C2009707nI c2009707nI2, C2009707nI c2009707nI3, C2009707nI c2009707nI4, C2009707nI c2009707nI5, C2009707nI c2009707nI6, C2009707nI c2009707nI7) {
        this.LIZ = c2081407yr;
        this.LIZIZ = c2009707nI;
        this.LIZJ = c2009707nI2;
        this.LIZLLL = c2009707nI3;
        this.LJ = c2009707nI4;
        this.LJFF = c2009707nI5;
        this.LJI = c2009707nI6;
        this.LJII = c2009707nI7;
    }
}
