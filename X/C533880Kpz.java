package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Kpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533880Kpz {
    public final boolean LIZ;
    public final float LIZIZ;

    public C533880Kpz() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C533880Kpz) {
            return CheckNpe.checkEqual(((C533880Kpz) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenerateLoadingProgress:%s,%s", LIZ());
    }

    public /* synthetic */ C533880Kpz(int i) {
        this(false, 0.0f);
    }

    public C533880Kpz(boolean z, float f) {
        this.LIZ = z;
        this.LIZIZ = f;
    }
}
