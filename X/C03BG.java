package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03BG, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BG {

    @SerializedName("monitor")
    public final boolean LIZ;

    @SerializedName("sample_rate")
    public final float LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C03BG) {
            return CheckNpe.checkEqual(((C03BG) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NitaInflateConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C03BG() {
        this(true, 0.05f);
    }

    public C03BG(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
