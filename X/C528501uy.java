package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C528501uy {
    public final Object LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenSearchAdFeedbackPanelEvent:%s", this.LIZ);
    }

    public C528501uy(Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C528501uy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C528501uy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
