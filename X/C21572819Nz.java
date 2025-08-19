package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21572819Nz {

    @SerializedName("material_type")
    public final int LIZ;

    @SerializedName("ad_info")
    public final C19O2 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21572819Nz) {
            return CheckNpe.checkEqual(((C21572819Nz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDrawAdFeedApi$QueryInfo:%s,%s", LIZ());
    }

    public C21572819Nz() {
        this(4, new C19O2(28069, 0, 4, 0, 94349566656L, ""));
    }

    public C21572819Nz(int i, C19O2 adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        this.LIZ = i;
        this.LIZIZ = adInfo;
    }
}
