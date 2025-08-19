package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0851, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0851 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final long LIZJ;

    public AnonymousClass0851() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0851) {
            return CheckNpe.checkEqual(((AnonymousClass0851) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelAnimConfig:%s,%s,%s", LIZ());
    }

    public AnonymousClass0851(int i) {
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.LIZ = true;
        this.LIZIZ = iRoundToInt;
        this.LIZJ = 400L;
    }
}
