package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286770B5s {
    public final HashSet<String> LIZ;
    public final Function1<? super Map<String, C286750B5q>, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C286770B5s) {
            return CheckNpe.checkEqual(((C286770B5s) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PerfAbilityCB:%s,%s", LIZ());
    }

    public C286770B5s(HashSet<String> abilityKeys, Function1<? super Map<String, C286750B5q>, Unit> cb) {
        Intrinsics.checkNotNullParameter(abilityKeys, "abilityKeys");
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LIZ = abilityKeys;
        this.LIZIZ = cb;
    }
}
