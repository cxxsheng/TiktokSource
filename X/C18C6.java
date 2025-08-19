package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.18C6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18C6 {

    @SerializedName("sheet_type")
    public final int LIZ;

    @SerializedName("show_delay_time")
    public final long LIZIZ;

    @SerializedName("height_ratio")
    public int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18C6) {
            return CheckNpe.checkEqual(((C18C6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchAdXScreenSetting:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C18C6() {
        this(0, 300L, 68);
    }

    public final void LJ(int i) {
        this.LIZJ = i;
    }

    public C18C6(int i, long j, int i2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = i2;
    }
}
