package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2061807vh {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("block_category")
    public final List<String> LIZIZ;

    @SerializedName("block_effect")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2061807vh)) {
            return false;
        }
        C2061807vh c2061807vh = (C2061807vh) obj;
        return Intrinsics.areEqual(this.LIZ, c2061807vh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2061807vh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2061807vh.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerPreviewResolutionConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", blockCategories=");
        sb.append(this.LIZIZ);
        sb.append(", blockEffects=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C2061807vh() {
        this(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C2061807vh(Boolean bool, List<String> list, List<String> list2) {
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
