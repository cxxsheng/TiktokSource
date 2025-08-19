package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12rS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19928712rS {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_message")
    public final String LIZIZ;

    @SerializedName("img_config")
    public final C21438218oL LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19928712rS) {
            return CheckNpe.checkEqual(((C19928712rS) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TokenResponse:%s,%s,%s", LIZIZ());
    }

    public final C21438218oL LIZ() {
        return this.LIZJ;
    }

    public C19928712rS(int i, String statusString, C21438218oL imgConfig) {
        Intrinsics.checkNotNullParameter(statusString, "statusString");
        Intrinsics.checkNotNullParameter(imgConfig, "imgConfig");
        this.LIZ = i;
        this.LIZIZ = statusString;
        this.LIZJ = imgConfig;
    }
}
