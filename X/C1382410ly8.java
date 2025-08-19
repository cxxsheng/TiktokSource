package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ly8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382410ly8 {

    @SerializedName("device_name")
    public final String LIZ;

    @SerializedName("draft_num")
    public final int LIZIZ;

    @SerializedName("device_os")
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1382410ly8) {
            return CheckNpe.checkEqual(((C1382410ly8) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferInitBundle:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C1382410ly8() {
        this("", -1, "android");
    }

    public final boolean LIZLLL() {
        return Intrinsics.areEqual(this.LIZJ, "android");
    }

    public final boolean LJ() {
        if (this.LIZ.length() > 0 || this.LIZIZ >= 0) {
            return true;
        }
        return false;
    }

    public C1382410ly8(String deviceName, int i, String deviceOs) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(deviceOs, "deviceOs");
        this.LIZ = deviceName;
        this.LIZIZ = i;
        this.LIZJ = deviceOs;
    }
}
