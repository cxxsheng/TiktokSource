package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LR5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LR5 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiFeedGotoPoiVideoEvent:%s", this.LIZ);
    }

    public C0LR5(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ = awemeId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LR5)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0LR5) obj).LIZ}, new Object[]{this.LIZ});
    }
}
