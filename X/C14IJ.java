package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14IJ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14IJ implements InterfaceC534800KrT {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateVideoPlayablePosEvent:%s", this.LIZ);
    }

    public C14IJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14IJ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C14IJ) obj).LIZ}, new Object[]{this.LIZ});
    }
}
