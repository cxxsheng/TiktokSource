package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0alZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951780alZ {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_all")
    public final boolean LIZIZ;

    @SerializedName("enable_components")
    public final List<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C951780alZ) {
            return CheckNpe.checkEqual(((C951780alZ) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdBindDelay2SelectedAB$Config:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C951780alZ(boolean z, boolean z2, List<String> enableComponents) {
        Intrinsics.checkNotNullParameter(enableComponents, "enableComponents");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = enableComponents;
    }
}
