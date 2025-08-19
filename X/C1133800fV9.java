package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0fV9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133800fV9 {

    @SerializedName("widget_state")
    public final int LIZ;

    @SerializedName("coin_push_state")
    public final int LIZIZ;

    @SerializedName("luck_bag_state")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1133800fV9) {
            return CheckNpe.checkEqual(((C1133800fV9) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoinEntrance:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C1133800fV9() {
        this(0, 0, 0);
    }

    public C1133800fV9(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
