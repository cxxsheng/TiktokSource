package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533040Kod {

    @SerializedName("auto")
    public final int LIZ;

    @SerializedName("screen")
    public final float LIZIZ;

    @SerializedName("env")
    public final float LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C533040Kod) {
            return CheckNpe.checkEqual(((C533040Kod) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BrightnessInfo:%s,%s,%s", LIZ());
    }

    public C533040Kod() {
        this(-1, -1.0f, -1.0f);
    }

    public C533040Kod(int i, float f, float f2) {
        this.LIZ = i;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
