package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01HR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HR {

    @SerializedName("faceu_product")
    public final String LIZ;

    @SerializedName("faceu_stickerIds")
    public final List<Integer> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HR) {
            return CheckNpe.checkEqual(((C01HR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExemptionReportData:%s,%s", LIZ());
    }

    public C01HR() {
        this("", new ArrayList());
    }

    public C01HR(String faceuProduct, List<Integer> faceuStickerIds) {
        Intrinsics.checkNotNullParameter(faceuProduct, "faceuProduct");
        Intrinsics.checkNotNullParameter(faceuStickerIds, "faceuStickerIds");
        this.LIZ = faceuProduct;
        this.LIZIZ = faceuStickerIds;
    }
}
