package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033T, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C033T {

    @SerializedName("ecom_search_list_lynx_pre_render_number")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C033T) {
            return CheckNpe.checkEqual(((C033T) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchCommodityLynxViewHolderPreRenderConfig:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C033T() {
        this(6);
    }

    public C033T(int i) {
        this.LIZ = i;
    }
}
