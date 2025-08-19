package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08h5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2226008h5 {

    @SerializedName("divide_line_desc")
    public final String LIZ;

    @SerializedName("coi_display_strategy")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2226008h5) {
            return CheckNpe.checkEqual(((C2226008h5) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCoiHeaderData:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C2226008h5(String dividerLineDesc, int i) {
        Intrinsics.checkNotNullParameter(dividerLineDesc, "dividerLineDesc");
        this.LIZ = dividerLineDesc;
        this.LIZIZ = i;
    }
}
