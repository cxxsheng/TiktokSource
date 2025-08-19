package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784120Uid {

    @SerializedName("not_use_aweme_field")
    public boolean LIZ;

    @SerializedName("relation_label_black_list")
    public List<Integer> LIZIZ;

    @SerializedName("other_label_black_list")
    public List<String> LIZJ;

    @SerializedName("android_special_black_list")
    public List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C784120Uid)) {
            return false;
        }
        C784120Uid c784120Uid = (C784120Uid) obj;
        return this.LIZ == c784120Uid.LIZ && Intrinsics.areEqual(this.LIZIZ, c784120Uid.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c784120Uid.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c784120Uid.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZLLL;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(notUseAwemeField=");
        sb.append(this.LIZ);
        sb.append(", relationLabelBlackList=");
        sb.append(this.LIZIZ);
        sb.append(", otherLabelBlackList=");
        sb.append(this.LIZJ);
        sb.append(", specialBlackList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZLLL;
    }

    public C784120Uid() {
        this(false, CollectionsKt__CollectionsJVMKt.listOf(75), CollectionsKt__CollectionsJVMKt.listOf("watch_later_info_tag"), CollectionsKt__CollectionsJVMKt.listOf("reverse_exp_recommend_guide"));
    }

    public C784120Uid(boolean z, List<Integer> list, List<String> list2, List<String> list3) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
    }
}
