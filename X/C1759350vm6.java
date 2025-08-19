package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759350vm6 extends AbstractC1759330vm4 {
    public final C1771680w5z LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImageResult$Success:%s", this.LIZ);
    }

    public C1759350vm6(C1771680w5z imageData) {
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        this.LIZ = imageData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759350vm6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1759350vm6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
