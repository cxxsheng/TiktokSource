package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367501Oc {

    @SerializedName("effect")
    public final C367301Oa LIZ;

    @SerializedName("music")
    public final C367401Ob LIZIZ;

    @SerializedName("trends")
    public final C01OE LIZJ;

    @SerializedName("templete")
    public final C367601Od LIZLLL;

    @SerializedName("uliketemplete")
    public final C01OZ LJ;

    @SerializedName("back")
    public final C01OD LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C367501Oc)) {
            return false;
        }
        C367501Oc c367501Oc = (C367501Oc) obj;
        return Intrinsics.areEqual(this.LIZ, c367501Oc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c367501Oc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c367501Oc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c367501Oc.LIZLLL) && Intrinsics.areEqual(this.LJ, c367501Oc.LJ) && Intrinsics.areEqual(this.LJFF, c367501Oc.LJFF);
    }

    public final int hashCode() {
        C367301Oa c367301Oa = this.LIZ;
        int iHashCode = (c367301Oa == null ? 0 : c367301Oa.hashCode()) * 31;
        C367401Ob c367401Ob = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c367401Ob == null ? 0 : c367401Ob.hashCode())) * 31;
        C01OE c01oe = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c01oe == null ? 0 : c01oe.hashCode())) * 31;
        C367601Od c367601Od = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c367601Od == null ? 0 : c367601Od.hashCode())) * 31;
        C01OZ c01oz = this.LJ;
        int iHashCode5 = (iHashCode4 + (c01oz == null ? 0 : c01oz.hashCode())) * 31;
        C01OD c01od = this.LJFF;
        return iHashCode5 + (c01od != null ? c01od.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrendsCollectEnhanceResponseData(effectReturn=");
        sb.append(this.LIZ);
        sb.append(", musicReturn=");
        sb.append(this.LIZIZ);
        sb.append(", trendsReturn=");
        sb.append(this.LIZJ);
        sb.append(", templateReturn=");
        sb.append(this.LIZLLL);
        sb.append(", uliketemplateReturn=");
        sb.append(this.LJ);
        sb.append(", backReturn=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C367301Oa LIZ() {
        return this.LIZ;
    }

    public final C367401Ob LIZIZ() {
        return this.LIZIZ;
    }

    public final C367601Od LIZJ() {
        return this.LIZLLL;
    }

    public final C01OZ LIZLLL() {
        return this.LJ;
    }

    public C367501Oc() {
        this(null, null, null, null, null, null);
    }

    public C367501Oc(C367301Oa c367301Oa, C367401Ob c367401Ob, C01OE c01oe, C367601Od c367601Od, C01OZ c01oz, C01OD c01od) {
        this.LIZ = c367301Oa;
        this.LIZIZ = c367401Ob;
        this.LIZJ = c01oe;
        this.LIZLLL = c367601Od;
        this.LJ = c01oz;
        this.LJFF = c01od;
    }
}
