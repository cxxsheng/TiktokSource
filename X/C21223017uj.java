package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.17uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21223017uj {

    @SerializedName("tab_position")
    public final int LIZ;

    @SerializedName("gift_position")
    public final int LIZIZ;

    @SerializedName("tab_type")
    public int LIZJ;

    @SerializedName("gift_id")
    public long LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21223017uj) {
            return CheckNpe.checkEqual(((C21223017uj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftPositionInfo:%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C21223017uj(int i, int i2, int i3, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = j;
    }
}
