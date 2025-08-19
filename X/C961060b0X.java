package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961060b0X {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("threshold_settings")
    public final int LIZIZ;

    @SerializedName("enable_cold_start_fetch")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961060b0X) {
            return CheckNpe.checkEqual(((C961060b0X) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImBanInfoNoticeConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C961060b0X() {
        this(0, 1440, 1);
    }

    public C961060b0X(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
