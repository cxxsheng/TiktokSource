package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2022107pI {

    @SerializedName("sub_region")
    public final List<C400080Fff> LIZ;

    public final List<C400080Fff> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CountryData:%s", this.LIZ);
    }

    public C2022107pI(List<C400080Fff> provinceData) {
        Intrinsics.checkNotNullParameter(provinceData, "provinceData");
        this.LIZ = provinceData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2022107pI)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2022107pI) obj).LIZ}, new Object[]{this.LIZ});
    }
}
