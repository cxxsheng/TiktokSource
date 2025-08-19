package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746880vRz {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StreamOutputData:%s", this.LIZ);
    }

    public C1746880vRz(String resultText) {
        Intrinsics.checkNotNullParameter(resultText, "resultText");
        this.LIZ = resultText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1746880vRz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1746880vRz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
