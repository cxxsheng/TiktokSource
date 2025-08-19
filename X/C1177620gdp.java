package X;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177620gdp implements C0ZDS {
    public final View LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1177620gdp) {
            return CheckNpe.checkEqual(((C1177620gdp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScrollHeadBgHelper$ScrollHeaderData:%s,%s", LIZ());
    }

    public C1177620gdp(View scrollView, boolean z) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        this.LIZ = scrollView;
        this.LIZIZ = z;
    }
}
