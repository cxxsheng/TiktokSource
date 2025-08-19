package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EX6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EX6 implements C0F4O {
    public final float LIZIZ = 1.0f;

    public final Object[] LIZIZ() {
        return new Object[]{Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0EX6) {
            return CheckNpe.checkEqual(((C0EX6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FixedScale:%s", LIZIZ());
    }

    @Override // X.C0F4O
    public final long LIZ(long j, long j2) {
        float f = this.LIZIZ;
        return C0F4R.LIZ(f, f);
    }
}
