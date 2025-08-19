package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ojl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C631940Ojl {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("level")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C631940Ojl) {
            return CheckNpe.checkEqual(((C631940Ojl) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedAdLiveWidgetPowerDowngradeConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C631940Ojl() {
        this(false, 3);
    }

    public C631940Ojl(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
