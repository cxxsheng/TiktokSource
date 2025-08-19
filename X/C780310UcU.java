package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780310UcU {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("level")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C780310UcU) {
            return CheckNpe.checkEqual(((C780310UcU) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdANRDetectConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C780310UcU() {
        this(0, 5);
    }

    public C780310UcU(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
