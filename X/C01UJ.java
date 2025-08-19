package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: X.01UJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01UJ {
    public final int LIZ;
    public final Function1<String, Pair<Float, Object>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01UJ) {
            return CheckNpe.checkEqual(((C01UJ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KeyPathItemClassifier:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01UJ(int i, Function1<? super String, ? extends Pair<Float, ? extends Object>> function1) {
        this.LIZ = i;
        this.LIZIZ = function1;
    }
}
