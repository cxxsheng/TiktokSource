package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785040Uk7 {

    @SerializedName("group_id")
    public final String LIZ;

    @SerializedName("msg_matching")
    public final List<C549401yL> LIZIZ;

    @SerializedName("chat_type")
    public final List<Integer> LIZJ;

    @SerializedName("group_category")
    public final List<String> LIZLLL;

    @SerializedName("default_fold")
    public final Boolean LJ;

    @SerializedName("fold_threshold")
    public final Integer LJFF;

    @SerializedName("enable_fold_get_online")
    public final Boolean LJI;

    @SerializedName("enable_fold_older")
    public final Boolean LJII;

    @SerializedName("enable_fold_newer")
    public final Boolean LJIIIIZZ;

    @SerializedName("fold_msg_config")
    public final C785050Uk8 LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785040Uk7)) {
            return false;
        }
        C785040Uk7 c785040Uk7 = (C785040Uk7) obj;
        return Intrinsics.areEqual(this.LIZ, c785040Uk7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c785040Uk7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c785040Uk7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c785040Uk7.LIZLLL) && Intrinsics.areEqual(this.LJ, c785040Uk7.LJ) && Intrinsics.areEqual(this.LJFF, c785040Uk7.LJFF) && Intrinsics.areEqual(this.LJI, c785040Uk7.LJI) && Intrinsics.areEqual(this.LJII, c785040Uk7.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c785040Uk7.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c785040Uk7.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C549401yL> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<Integer> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        C785050Uk8 c785050Uk8 = this.LJIIIZ;
        return iHashCode9 + (c785050Uk8 != null ? c785050Uk8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMMsgFoldItemConfig(foldGroupId=");
        sb.append(this.LIZ);
        sb.append(", msgMatching=");
        sb.append(this.LIZIZ);
        sb.append(", chatType=");
        sb.append(this.LIZJ);
        sb.append(", groupCategoryList=");
        sb.append(this.LIZLLL);
        sb.append(", defaultFold=");
        sb.append(this.LJ);
        sb.append(", foldThreshold=");
        sb.append(this.LJFF);
        sb.append(", enableFoldOnline=");
        sb.append(this.LJI);
        sb.append(", enableFoldOlder=");
        sb.append(this.LJII);
        sb.append(", enableFoldNewer=");
        sb.append(this.LJIIIIZZ);
        sb.append(", foldMsgConfig=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final Boolean LIZLLL() {
        return this.LJII;
    }

    public final Boolean LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final C785050Uk8 LJI() {
        return this.LJIIIZ;
    }

    public final Integer LJII() {
        return this.LJFF;
    }

    public final List<String> LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final List<C549401yL> LJIIIZ() {
        return this.LIZIZ;
    }

    public C785040Uk7() {
        this(null, null, null, null, Boolean.TRUE, 0, Boolean.FALSE, Boolean.TRUE, Boolean.TRUE, null);
    }

    public C785040Uk7(String str, List<C549401yL> list, List<Integer> list2, List<String> list3, Boolean bool, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, C785050Uk8 c785050Uk8) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = bool;
        this.LJFF = num;
        this.LJI = bool2;
        this.LJII = bool3;
        this.LJIIIIZZ = bool4;
        this.LJIIIZ = c785050Uk8;
    }
}
