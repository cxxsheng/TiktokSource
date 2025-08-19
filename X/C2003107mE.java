package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003107mE {

    @SerializedName("life_trans_util")
    public final List<C919603br> LIZ;

    @SerializedName("life_service_entrance")
    public final List<C919603br> LIZIZ;

    @SerializedName("life_resource_image")
    public final List<C919603br> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2003107mE)) {
            return false;
        }
        C2003107mE c2003107mE = (C2003107mE) obj;
        return Intrinsics.areEqual(this.LIZ, c2003107mE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2003107mE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2003107mE.LIZJ);
    }

    public final int hashCode() {
        List<C919603br> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C919603br> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C919603br> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyPreloadResource(lifeTransUtil=");
        sb.append(this.LIZ);
        sb.append(", lifeServiceEntrance=");
        sb.append(this.LIZIZ);
        sb.append(", lifeResourceImage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C919603br> LIZ() {
        return this.LIZJ;
    }

    public final List<C919603br> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C919603br> LIZJ() {
        return this.LIZ;
    }

    public C2003107mE() {
        this(null, null, null);
    }

    public C2003107mE(List<C919603br> list, List<C919603br> list2, List<C919603br> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
