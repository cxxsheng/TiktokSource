package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1951907dy {
    public final String LIZ;
    public final int LIZIZ;

    public C1951907dy() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1951907dy) {
            return CheckNpe.checkEqual(((C1951907dy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyboardStyle:%s,%s", LIZ());
    }

    public /* synthetic */ C1951907dy(int i) {
        this("center", 0);
    }

    public C1951907dy(String mode, int i) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.LIZ = mode;
        this.LIZIZ = i;
    }
}
