package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.123f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197352123f {
    public final C197358123l LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C197352123f) {
            return CheckNpe.checkEqual(((C197352123f) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CGInstanceManagerV2$InstanceWrapper:%s,%s", LIZ());
    }

    public C197352123f(C197358123l instance, String suffix) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        this.LIZ = instance;
        this.LIZIZ = suffix;
    }
}
