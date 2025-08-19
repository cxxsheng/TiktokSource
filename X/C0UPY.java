package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPY, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UPY {

    @SerializedName("enable_fmp_lynx_async_load")
    public final int LIZ;

    @SerializedName("enable_icon_async_load")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UPY) {
            return CheckNpe.checkEqual(((C0UPY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SimpleConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C0UPY() {
        this(0, 0);
    }

    public C0UPY(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
