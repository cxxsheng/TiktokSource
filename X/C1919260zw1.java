package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919260zw1 {

    @SerializedName("interval_hour")
    public final float LIZ;

    @SerializedName("display_times")
    public final int LIZIZ;

    @SerializedName("exit_day")
    public final float LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Float.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919260zw1) {
            return CheckNpe.checkEqual(((C1919260zw1) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Receiver:%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final float LIZIZ() {
        return this.LIZJ;
    }

    public final float LIZJ() {
        return this.LIZ;
    }

    public C1919260zw1() {
        this(12.0f, 3, 3.0f);
    }

    public C1919260zw1(float f, int i, float f2) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = f2;
    }
}
