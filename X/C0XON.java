package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0XON, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XON {

    @SerializedName("width")
    public final int LIZ;

    @SerializedName("height")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XON) {
            return CheckNpe.checkEqual(((C0XON) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SideBarRectangleAnimSizeExp$SideBarEntryAnimImageSize:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C0XON() {
        this(45, 60);
    }

    public C0XON(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
