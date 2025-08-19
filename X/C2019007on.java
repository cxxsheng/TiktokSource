package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07on, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2019007on {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("midnight_gap")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2019007on) {
            return CheckNpe.checkEqual(((C2019007on) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordCKBeautyConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C2019007on() {
        this(false, 15);
    }

    public C2019007on(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
