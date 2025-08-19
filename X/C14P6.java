package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14P6, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14P6 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderView:%s", this.LIZ);
    }

    public C14P6(String linkerID) {
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        this.LIZ = linkerID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14P6)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C14P6) obj).LIZ}, new Object[]{this.LIZ});
    }
}
