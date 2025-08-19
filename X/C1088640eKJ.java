package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0eKJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088640eKJ {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("position")
    public int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1088640eKJ) {
            return CheckNpe.checkEqual(((C1088640eKJ) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PCResumeLongPressPanelEntranceExp$Config:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1088640eKJ() {
        this(0, 1);
    }

    public C1088640eKJ(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
