package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UX0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UX0 {
    public final View LIZ;
    public final int LIZIZ;
    public Pair<Integer, Integer> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UX0) {
            return CheckNpe.checkEqual(((C0UX0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlexboxHelperExt$MeasureState:%s,%s", LIZ());
    }

    public C0UX0(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = i;
    }
}
