package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OHI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OHI implements InterfaceC374030Eek {
    public final boolean LIZ;
    public final C0OHG LIZIZ;

    public C0OHI() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OHI) {
            return CheckNpe.checkEqual(((C0OHI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECScrollProductCardState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C0OHI(int i) {
        this(false, new C0OHG(0));
    }

    public C0OHI(boolean z, C0OHG select) {
        Intrinsics.checkNotNullParameter(select, "select");
        this.LIZ = z;
        this.LIZIZ = select;
    }

    public static C0OHI LIZ(C0OHI c0ohi, boolean z, C0OHG select, int i) {
        if ((i & 1) != 0) {
            z = c0ohi.LIZ;
        }
        if ((i & 2) != 0) {
            select = c0ohi.LIZIZ;
        }
        c0ohi.getClass();
        Intrinsics.checkNotNullParameter(select, "select");
        return new C0OHI(z, select);
    }
}
