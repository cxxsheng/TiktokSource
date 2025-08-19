package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806260wzl {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AbsClipManager$ClipResult:%s", this.LIZ);
    }

    public C1806260wzl(String generateVideoPath) {
        Intrinsics.checkNotNullParameter(generateVideoPath, "generateVideoPath");
        this.LIZ = generateVideoPath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1806260wzl)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1806260wzl) obj).LIZ}, new Object[]{this.LIZ});
    }
}
