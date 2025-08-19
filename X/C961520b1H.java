package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0b1H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961520b1H {
    public final int LIZ;
    public final float LIZIZ;

    public C961520b1H() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C961520b1H) {
            return CheckNpe.checkEqual(((C961520b1H) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuWaitMessageState:%s,%s", LIZ());
    }

    public /* synthetic */ C961520b1H(int i) {
        this(0, 0.0f);
    }

    public C961520b1H(int i, float f) {
        this.LIZ = i;
        this.LIZIZ = f;
    }
}
