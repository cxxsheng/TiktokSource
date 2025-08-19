package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994640bsh {

    @SerializedName("cache_valid_time")
    public final int LIZ;

    @SerializedName("preload_valid_time")
    public final int LIZIZ;

    @SerializedName("cache_aweme_type")
    public final List<Integer> LIZJ;

    @SerializedName("max_pre_request_times")
    public final int LIZLLL;

    @SerializedName("repeats_time_interval")
    public final int LJ;

    @SerializedName("first_req_type")
    public final int LJFF;

    @SerializedName("need_hide_dis_tag")
    public final int LJI;

    @SerializedName("listen_l3_change_type")
    public final int LJII;

    @SerializedName("is_hot_recommend")
    public final int LJIIIIZZ;
    public final HashSet<Integer> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994640bsh)) {
            return false;
        }
        C994640bsh c994640bsh = (C994640bsh) obj;
        return this.LIZ == c994640bsh.LIZ && this.LIZIZ == c994640bsh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c994640bsh.LIZJ) && this.LIZLLL == c994640bsh.LIZLLL && this.LJ == c994640bsh.LJ && this.LJFF == c994640bsh.LJFF && this.LJI == c994640bsh.LJI && this.LJII == c994640bsh.LJII && this.LJIIIIZZ == c994640bsh.LJIIIIZZ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<Integer> list = this.LIZJ;
        return ((((((((((((i + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyVideoPreloadConfig(cacheValidTime=");
        sb.append(this.LIZ);
        sb.append(", preloadValidTime=");
        sb.append(this.LIZIZ);
        sb.append(", cacheTypeList=");
        sb.append(this.LIZJ);
        sb.append(", maxPreRequestTimes=");
        sb.append(this.LIZLLL);
        sb.append(", repeatsTimeInterval=");
        sb.append(this.LJ);
        sb.append(", firstReqType=");
        sb.append(this.LJFF);
        sb.append(", needHideDisTag=");
        sb.append(this.LJI);
        sb.append(", listenL3ChangeType=");
        sb.append(this.LJII);
        sb.append(", isHotRecommend=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LJII;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public C994640bsh() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        arrayList.add(55);
        arrayList.add(68);
        arrayList.add(53);
        arrayList.add(61);
        arrayList.add(110);
        this(86400000, 21600000, arrayList, 1, 0, 0, 1, 0, 0);
    }

    public C994640bsh(int i, int i2, List<Integer> list, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = i6;
        this.LJII = i7;
        this.LJIIIIZZ = i8;
        HashSet<Integer> hashSet = new HashSet<>();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(Integer.valueOf(((Number) it.next()).intValue()));
            }
        }
        this.LJIIIZ = hashSet;
    }
}
