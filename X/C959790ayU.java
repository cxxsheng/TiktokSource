package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ayU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959790ayU {

    @SerializedName("days")
    public final int LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C959790ayU) {
            return CheckNpe.checkEqual(((C959790ayU) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LostUserBigRedPacketPopupConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C959790ayU() {
        this(30, false);
    }

    public C959790ayU(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
