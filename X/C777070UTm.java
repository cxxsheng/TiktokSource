package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777070UTm {

    @SerializedName("day_button_configs")
    public final List<Integer> LIZ;

    @SerializedName("day_remind_title")
    public final String LIZIZ;

    @SerializedName("night_button_configs")
    public final List<Integer> LIZJ;

    @SerializedName("night_remind_title")
    public final String LIZLLL;

    @SerializedName("day_text")
    public final List<C2246471CpW> LJ;

    @SerializedName("night_text")
    public final List<C2246471CpW> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777070UTm)) {
            return false;
        }
        C777070UTm c777070UTm = (C777070UTm) obj;
        return Intrinsics.areEqual(this.LIZ, c777070UTm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777070UTm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c777070UTm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c777070UTm.LIZLLL) && Intrinsics.areEqual(this.LJ, c777070UTm.LJ) && Intrinsics.areEqual(this.LJFF, c777070UTm.LJFF);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Integer> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AntiAddictionPushTextStruct(dayButtonConfigs=");
        sb.append(this.LIZ);
        sb.append(", dayRemindTitle=");
        sb.append(this.LIZIZ);
        sb.append(", nightButtonConfigs=");
        sb.append(this.LIZJ);
        sb.append(", nightRemindTitle=");
        sb.append(this.LIZLLL);
        sb.append(", dayTextList=");
        sb.append(this.LJ);
        sb.append(", nightTextList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C2246471CpW> LIZJ() {
        return this.LJ;
    }

    public final List<Integer> LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final List<C2246471CpW> LJFF() {
        return this.LJFF;
    }

    public C777070UTm() {
        this(CollectionsKt__CollectionsKt.emptyList(), "", CollectionsKt__CollectionsKt.emptyList(), "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C777070UTm(List<Integer> list, String str, List<Integer> list2, String str2, List<C2246471CpW> dayTextList, List<C2246471CpW> nightTextList) {
        Intrinsics.checkNotNullParameter(dayTextList, "dayTextList");
        Intrinsics.checkNotNullParameter(nightTextList, "nightTextList");
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = list2;
        this.LIZLLL = str2;
        this.LJ = dayTextList;
        this.LJFF = nightTextList;
    }
}
