package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Urp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789820Urp {
    public final Function0<Unit> LIZ;
    public boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C789820Urp) {
            return CheckNpe.checkEqual(((C789820Urp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServiceCenter$InitializeState:%s,%s", LIZ());
    }

    public C789820Urp(Function0 method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = method;
        this.LIZIZ = true;
    }
}
