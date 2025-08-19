package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21550519Fk extends AbstractC21550019Ff {
    public final C21551219Fr LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21550519Fk) {
            return CheckNpe.checkEqual(((C21550519Fk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryState$Show:%s,%s", LIZ());
    }

    public C21550519Fk(C21551219Fr component, long j) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZIZ = j;
    }
}
