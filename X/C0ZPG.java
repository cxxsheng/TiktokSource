package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPG, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPG {
    public final C0ZPO LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ZPG) {
            return CheckNpe.checkEqual(((C0ZPG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerMultiInput:%s,%s", LIZ());
    }

    public C0ZPG(C0ZPO rect, boolean z) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.LIZ = rect;
        this.LIZIZ = z;
    }
}
