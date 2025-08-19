package X;

import android.app.Application;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0So4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736530So4 {
    public final Application LIZ;
    public final String LIZIZ;
    public final C736460Snx LIZJ;
    public final C736460Snx LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C736530So4) {
            return CheckNpe.checkEqual(((C736530So4) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WindowSizeStrategyContext:%s,%s,%s,%s", LIZIZ());
    }

    public C736530So4(Application app2, String from, C736460Snx dealerViewSize, C736460Snx surfaceViewSize) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(dealerViewSize, "dealerViewSize");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        this.LIZ = app2;
        this.LIZIZ = from;
        this.LIZJ = dealerViewSize;
        this.LIZLLL = surfaceViewSize;
    }

    public static C736530So4 LIZ(C736530So4 c736530So4, C736460Snx dealerViewSize, C736460Snx surfaceViewSize, int i) {
        Application app2;
        String from = null;
        if ((i & 1) != 0) {
            app2 = c736530So4.LIZ;
        } else {
            app2 = null;
        }
        if ((i & 2) != 0) {
            from = c736530So4.LIZIZ;
        }
        if ((i & 4) != 0) {
            dealerViewSize = c736530So4.LIZJ;
        }
        if ((i & 8) != 0) {
            surfaceViewSize = c736530So4.LIZLLL;
        }
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(dealerViewSize, "dealerViewSize");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        return new C736530So4(app2, from, dealerViewSize, surfaceViewSize);
    }
}
