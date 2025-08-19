package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: X.17dB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21114217dB {
    public final C21118917dw LIZ;
    public final Function2<C21116117dU, Map<Object, ? extends C21109417cP<?>>, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21114217dB) {
            return CheckNpe.checkEqual(((C21114217dB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MutateExternalCallback:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21114217dB(C21118917dw c21118917dw, Function2<? super C21116117dU, ? super Map<Object, ? extends C21109417cP<?>>, Unit> function2, Function0<Unit> function0) {
        this.LIZ = c21118917dw;
        this.LIZIZ = function2;
        this.LIZJ = function0;
    }
}
