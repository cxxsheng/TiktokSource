package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910250Zga {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C910250Zga) {
            return CheckNpe.checkEqual(((C910250Zga) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageFeatureResponse:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        if (this.LIZ == 100000) {
            return true;
        }
        return false;
    }

    public C910250Zga(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = i;
        this.LIZIZ = message;
    }
}
