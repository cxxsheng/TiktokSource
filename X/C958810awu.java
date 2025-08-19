package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958810awu {

    @SerializedName("intercept_start_time")
    public final int LIZ;

    @SerializedName("intercept_end_time")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958810awu) {
            return CheckNpe.checkEqual(((C958810awu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TeenPushInterceptConfigBean:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C958810awu() {
        this(1200, 480);
    }

    public C958810awu(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
