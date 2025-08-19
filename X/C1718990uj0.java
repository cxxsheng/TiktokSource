package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718990uj0 extends C1708580uSD {
    public final boolean b;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.b)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1718990uj0) {
            return CheckNpe.checkEqual(((C1718990uj0) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopBarStateDataClass:%s", LIZIZ());
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1718990uj0() {
        this(false);
    }

    public C1718990uj0(boolean z) {
        super(z);
        this.b = z;
    }
}
