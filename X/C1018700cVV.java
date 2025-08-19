package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cVV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018700cVV {

    @SerializedName("imageVO")
    public final C1018660cVR LIZ;

    public final C1018660cVR LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HeadImageDitoData:%s", this.LIZ);
    }

    public C1018700cVV(C1018660cVR imageVO) {
        Intrinsics.checkNotNullParameter(imageVO, "imageVO");
        this.LIZ = imageVO;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1018700cVV)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1018700cVV) obj).LIZ}, new Object[]{this.LIZ});
    }
}
