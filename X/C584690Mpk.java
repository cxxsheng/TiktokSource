package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mpk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584690Mpk {

    @SerializedName("keys")
    public final List<String> LIZ;

    @SerializedName("paths")
    public final List<String> LIZIZ;

    @SerializedName("page_names")
    public List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C584690Mpk)) {
            return false;
        }
        C584690Mpk c584690Mpk = (C584690Mpk) obj;
        return Intrinsics.areEqual(this.LIZ, c584690Mpk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c584690Mpk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c584690Mpk.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        return iHashCode2 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallChunkedApiConfig(keys=");
        sb.append(this.LIZ);
        sb.append(", paths=");
        sb.append(this.LIZIZ);
        sb.append(", pageNames=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C584690Mpk() {
        this(CollectionsKt__CollectionsJVMKt.listOf("homepage"), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/aweme/v2/commerce/bff/homepage", "/aweme/v2/commerce/bff/homepage/"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"xtab_homepage", "order_homepage", "popup_mall_homepage"}));
    }

    public C584690Mpk(List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
    }
}
