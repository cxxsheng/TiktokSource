package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19O4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19O4 {

    @SerializedName("material_type")
    public final int LIZ;

    @SerializedName("brush_times")
    public final int LIZIZ;

    @SerializedName("ad_info")
    public final C19O3 LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19O4) {
            return CheckNpe.checkEqual(((C19O4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShoppingDrawFeedApi$QueryInfo:%s,%s,%s", LIZ());
    }

    public C19O4() {
        this(4, 1, new C19O3(28051, 0, 4, 0, 142L, null));
    }

    public C19O4(int i, int i2, C19O3 adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = adInfo;
    }
}
