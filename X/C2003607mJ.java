package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003607mJ {

    @SerializedName("banner_list")
    public final List<C1012850cM4> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2003607mJ) && Intrinsics.areEqual(this.LIZ, ((C2003607mJ) obj).LIZ);
    }

    public final int hashCode() {
        List<C1012850cM4> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyFeedBannerResource(banner=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1012850cM4> LIZ() {
        return this.LIZ;
    }

    public C2003607mJ() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C2003607mJ(List<C1012850cM4> list) {
        this.LIZ = list;
    }
}
