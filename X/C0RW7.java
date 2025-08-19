package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RW7, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RW7 {
    public final C0RW4 LIZ;
    public final C0RW4 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RW7) {
            return CheckNpe.checkEqual(((C0RW7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiStickerChangeEvent:%s,%s", LIZ());
    }

    public C0RW7() {
        this(new C0RW4(0), new C0RW4(0));
    }

    public C0RW7(C0RW4 from, C0RW4 to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        this.LIZ = from;
        this.LIZIZ = to;
    }
}
