package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4B, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4B {

    @SerializedName("data")
    public final BusinessDataItem LIZ;

    @SerializedName("render_info")
    public final RenderInfoItem LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z4B)) {
            return false;
        }
        C0Z4B c0z4b = (C0Z4B) obj;
        return Intrinsics.areEqual(this.LIZ, c0z4b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z4b.LIZIZ);
    }

    public final int hashCode() {
        BusinessDataItem businessDataItem = this.LIZ;
        int iHashCode = (businessDataItem == null ? 0 : businessDataItem.hashCode()) * 31;
        RenderInfoItem renderInfoItem = this.LIZIZ;
        return iHashCode + (renderInfoItem != null ? renderInfoItem.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewestCommentModel(businessData=");
        sb.append(this.LIZ);
        sb.append(", renderInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BusinessDataItem LIZ() {
        return this.LIZ;
    }

    public final RenderInfoItem LIZIZ() {
        return this.LIZIZ;
    }

    public C0Z4B() {
        this(null, null);
    }

    public C0Z4B(BusinessDataItem businessDataItem, RenderInfoItem renderInfoItem) {
        this.LIZ = businessDataItem;
        this.LIZIZ = renderInfoItem;
    }
}
