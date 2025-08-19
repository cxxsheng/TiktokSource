package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411300Fxl {

    @SerializedName("spu_id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C411300Fxl) {
            return CheckNpe.checkEqual(((C411300Fxl) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiSpu:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C411300Fxl(String spuId, String name) {
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = spuId;
        this.LIZIZ = name;
    }
}
