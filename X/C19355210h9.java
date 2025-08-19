package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.10h9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19355210h9 {
    public final String LIZ = "new_strategy";
    public final Function0<Boolean> LIZIZ;
    public final Function1<Boolean, Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19355210h9) {
            return CheckNpe.checkEqual(((C19355210h9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AutoGrantUidPermissionParam:%s,%s,%s", LIZ());
    }

    public C19355210h9(Function1 function1, Function0 function0) {
        this.LIZIZ = function0;
        this.LIZJ = function1;
    }
}
