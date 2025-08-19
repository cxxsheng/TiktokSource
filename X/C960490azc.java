package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0azc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960490azc {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("all_component_delay")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960490azc) {
            return CheckNpe.checkEqual(((C960490azc) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LokiIncrementRenderConfigModel:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C960490azc() {
        this(false, false);
    }

    public C960490azc(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
