package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.03Bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C843203Bb {

    @SerializedName("enable")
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
        if (obj instanceof C843203Bb) {
            return CheckNpe.checkEqual(((C843203Bb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StatsConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public C843203Bb() {
        this(false, 1.0f);
    }

    public C843203Bb(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
