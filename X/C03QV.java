package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03QV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03QV {

    @SerializedName("enable_native_search_middle_page_trait")
    public final Integer LIZ;

    @SerializedName("enable_new_hubble_homepage_trait")
    public final Integer LIZIZ;

    @SerializedName("enable_lynx_search_middle_page_trait")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03QV)) {
            return false;
        }
        C03QV c03qv = (C03QV) obj;
        return Intrinsics.areEqual(this.LIZ, c03qv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03qv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03qv.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchTraitSequenceSettings(enableNativeSearchMiddlePageTrait=");
        sb.append(this.LIZ);
        sb.append(", enableNewHubbleHomepageTrait=");
        sb.append(this.LIZIZ);
        sb.append(", enableLynxSearchMiddlePageTrait=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C03QV() {
        this(0, 0, 0);
    }

    public C03QV(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
