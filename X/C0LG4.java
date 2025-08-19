package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LG4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LG4 extends C0LG7 {

    @SerializedName("data")
    public C0LGD LIZJ;

    public final boolean LJ() {
        C0LGD c0lgd;
        Integer numLIZ = LIZ();
        if (numLIZ == null || numLIZ.intValue() != 0 || (c0lgd = this.LIZJ) == null || !Intrinsics.areEqual(c0lgd.LIZ(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    public final void LJFF(C0LGD c0lgd) {
        this.LIZJ = c0lgd;
    }
}
