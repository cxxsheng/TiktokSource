package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0306, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0306 {

    @SerializedName("relation_label_white_list")
    public final List<Integer> LIZ;

    @SerializedName("refactor_relation_label_white_list")
    public final List<String> LIZIZ;

    @SerializedName("other_label_white_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0306)) {
            return false;
        }
        AnonymousClass0306 anonymousClass0306 = (AnonymousClass0306) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0306.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0306.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0306.LIZJ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(relationLabelWhiteList=");
        sb.append(this.LIZ);
        sb.append(", refactorRelationLabelWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", otherLabelWhiteList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZJ() {
        return this.LIZ;
    }

    public AnonymousClass0306() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public AnonymousClass0306(List<Integer> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
