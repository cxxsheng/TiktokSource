package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Uch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780440Uch {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("duration")
    public long LIZIZ;

    @SerializedName("acu_threshold")
    public long LIZJ;

    @SerializedName("rate_threshold")
    public float LIZLLL;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780440Uch) {
            return CheckNpe.checkEqual(((C780440Uch) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighlevelNoMessageMonitorConfig:%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public C780440Uch() {
        this(true, 40L, 5000L, 0.5f);
    }

    public C780440Uch(boolean z, long j, long j2, float f) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = f;
    }
}
