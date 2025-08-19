package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dVj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057280dVj extends AbstractC1058070dX0 {
    public final View LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LifeCycleEvent$OnViewCreated:%s", this.LIZ);
    }

    public C1057280dVj(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1057280dVj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1057280dVj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
