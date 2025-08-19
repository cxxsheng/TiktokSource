package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2164308Te extends AbstractC2309208uV {
    public final View LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2164308Te) {
            return CheckNpe.checkEqual(((C2164308Te) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InputEditEvent$OnFocusChangeEvent:%s,%s", LIZ());
    }

    public C2164308Te(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = z;
    }
}
