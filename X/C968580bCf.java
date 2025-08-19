package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968580bCf {

    @SerializedName("show_time")
    public final int LIZ;

    @SerializedName("click_time")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968580bCf) {
            return CheckNpe.checkEqual(((C968580bCf) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiSupplementFrequency:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C968580bCf() {
        this(0, 0);
    }

    public C968580bCf(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
