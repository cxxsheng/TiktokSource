package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07l8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1996307l8 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("mp3_prerender_request_size")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1996307l8) {
            return CheckNpe.checkEqual(((C1996307l8) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PrerenderConfigForMP3:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1996307l8() {
        this(false, 102400);
    }

    public C1996307l8(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
