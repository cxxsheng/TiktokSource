package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HMS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HMS {
    public final C0HMQ LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0HMS) {
            return CheckNpe.checkEqual(((C0HMS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ZaidConfig:%s,%s", LIZ());
    }

    public C0HMS() {
        this(new C0HMQ(), false);
    }

    public C0HMS(C0HMQ uaidConfig, boolean z) {
        Intrinsics.checkNotNullParameter(uaidConfig, "uaidConfig");
        this.LIZ = uaidConfig;
        this.LIZIZ = z;
    }
}
