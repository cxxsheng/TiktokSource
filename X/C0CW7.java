package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBannerStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CW7, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CW7 {

    @SerializedName("tags")
    public final List<PromotionProductBannerStruct> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0CW7) && Intrinsics.areEqual(this.LIZ, ((C0CW7) obj).LIZ);
    }

    public final int hashCode() {
        List<PromotionProductBannerStruct> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailTopTagComponent(tags=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PromotionProductBannerStruct> LIZ() {
        return this.LIZ;
    }

    public C0CW7() {
        this(null);
    }

    public C0CW7(List<PromotionProductBannerStruct> list) {
        this.LIZ = list;
    }
}
