package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780130UcC {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("speed")
    public final float LIZIZ;

    @SerializedName("delay")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780130UcC) {
            return CheckNpe.checkEqual(((C780130UcC) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdVideoSpeedOptConfig:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final float LIZLLL() {
        return this.LIZIZ;
    }

    public C780130UcC() {
        this(false, 1.0f, 0L);
    }

    public C780130UcC(boolean z, float f, long j) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = j;
    }
}
