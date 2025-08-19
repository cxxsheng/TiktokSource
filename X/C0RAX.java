package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RAX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RAX {

    @SerializedName("ids")
    public final List<String> LIZ;

    @SerializedName("labels")
    public final List<String> LIZIZ;

    @SerializedName("types")
    public final List<String> LIZJ;

    @SerializedName("tags")
    public final List<String> LIZLLL;

    @SerializedName("model_names")
    public final List<String> LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final List<String> LJFF;

    @SerializedName("sdk_extra")
    public final List<String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RAX)) {
            return false;
        }
        C0RAX c0rax = (C0RAX) obj;
        return Intrinsics.areEqual(this.LIZ, c0rax.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0rax.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0rax.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0rax.LIZLLL) && Intrinsics.areEqual(this.LJ, c0rax.LJ) && Intrinsics.areEqual(this.LJFF, c0rax.LJFF) && Intrinsics.areEqual(this.LJI, c0rax.LJI);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<String> list7 = this.LJI;
        return iHashCode6 + (list7 != null ? list7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(ids=");
        sb.append(this.LIZ);
        sb.append(", labels=");
        sb.append(this.LIZIZ);
        sb.append(", types=");
        sb.append(this.LIZJ);
        sb.append(", tags=");
        sb.append(this.LIZLLL);
        sb.append(", model_names=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", sdk_extra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LJFF;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LJ;
    }

    public final List<String> LJ() {
        return this.LJI;
    }

    public final List<String> LJFF() {
        return this.LIZLLL;
    }

    public final List<String> LJI() {
        return this.LIZJ;
    }

    public C0RAX() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C0RAX(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = list5;
        this.LJFF = list6;
        this.LJI = list7;
    }
}
