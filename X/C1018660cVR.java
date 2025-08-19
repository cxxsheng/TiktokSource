package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018660cVR {

    @SerializedName("height")
    public final int LIZ;

    @SerializedName("needBounce")
    public final boolean LIZIZ;

    @SerializedName("actionCommonParams")
    public final C1018750cVa LIZJ;

    @SerializedName("trackingParams")
    public final Map<String, Object> LIZLLL;

    @SerializedName("itemInfoList")
    public final List<C1018670cVS> LJ;

    @SerializedName("itemTabInfo")
    public final C2181008Zp LJFF;

    @SerializedName("pointInfoList")
    public final List<List<C968370bCK>> LJI;

    @SerializedName("containerPoint")
    public final List<C968370bCK> LJII;

    @SerializedName("pointDelayShowTime")
    public final long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018660cVR)) {
            return false;
        }
        C1018660cVR c1018660cVR = (C1018660cVR) obj;
        return this.LIZ == c1018660cVR.LIZ && this.LIZIZ == c1018660cVR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1018660cVR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1018660cVR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1018660cVR.LJ) && Intrinsics.areEqual(this.LJFF, c1018660cVR.LJFF) && Intrinsics.areEqual(this.LJI, c1018660cVR.LJI) && Intrinsics.areEqual(this.LJII, c1018660cVR.LJII) && this.LJIIIIZZ == c1018660cVR.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C1018750cVa c1018750cVa = this.LIZJ;
        int iHashCode = (i + (c1018750cVa == null ? 0 : c1018750cVa.hashCode())) * 31;
        Map<String, Object> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<C1018670cVS> list = this.LJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C2181008Zp c2181008Zp = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c2181008Zp == null ? 0 : c2181008Zp.hashCode())) * 31;
        List<List<C968370bCK>> list2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C968370bCK> list3 = this.LJII;
        int iHashCode6 = (iHashCode5 + (list3 != null ? list3.hashCode() : 0)) * 31;
        long j = this.LJIIIIZZ;
        return iHashCode6 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadImageVO(height=");
        sb.append(this.LIZ);
        sb.append(", needBounce=");
        sb.append(this.LIZIZ);
        sb.append(", actionCommonParams=");
        sb.append(this.LIZJ);
        sb.append(", trackingParams=");
        sb.append(this.LIZLLL);
        sb.append(", itemInfoList=");
        sb.append(this.LJ);
        sb.append(", tabVO=");
        sb.append(this.LJFF);
        sb.append(", pointInfoList=");
        sb.append(this.LJI);
        sb.append(", containerPoint=");
        sb.append(this.LJII);
        sb.append(", pointDelayShowTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1018750cVa LIZ() {
        return this.LIZJ;
    }

    public final List<C968370bCK> LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final List<C1018670cVS> LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LJIIIIZZ;
    }

    public final List<List<C968370bCK>> LJFF() {
        return this.LJI;
    }

    public final C2181008Zp LJI() {
        return this.LJFF;
    }

    public final Map<String, Object> LJII() {
        return this.LIZLLL;
    }

    public C1018660cVR() {
        this(0, false, null, null, null, null, null, null, PageSessionHandleDelay.DEFAULT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1018660cVR(int i, boolean z, C1018750cVa c1018750cVa, Map<String, ? extends Object> map, List<C1018670cVS> list, C2181008Zp c2181008Zp, List<? extends List<C968370bCK>> list2, List<C968370bCK> list3, long j) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = c1018750cVa;
        this.LIZLLL = map;
        this.LJ = list;
        this.LJFF = c2181008Zp;
        this.LJI = list2;
        this.LJII = list3;
        this.LJIIIIZZ = j;
    }
}
