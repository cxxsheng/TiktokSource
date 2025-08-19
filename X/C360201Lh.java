package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C360201Lh {

    @SerializedName("entrances")
    public List<String> LIZ;

    @SerializedName("exclude_ad")
    public Boolean LIZIZ;

    @SerializedName("fix_no_view_crash")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C360201Lh)) {
            return false;
        }
        C360201Lh c360201Lh = (C360201Lh) obj;
        return Intrinsics.areEqual(this.LIZ, c360201Lh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c360201Lh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c360201Lh.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePreviewMixEntranceConfig(entrances=");
        sb.append(this.LIZ);
        sb.append(", excludeAd=");
        sb.append(this.LIZIZ);
        sb.append(", fixNoViewCrash=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public C360201Lh() {
        this(CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"), Boolean.FALSE, Boolean.FALSE);
    }

    public C360201Lh(List<String> entrances, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(entrances, "entrances");
        this.LIZ = entrances;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
    }
}
