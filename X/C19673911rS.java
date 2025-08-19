package X;

import X.InterfaceC19618211iT;
import X.InterfaceC19626311jm;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function2;

/* renamed from: X.11rS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19673911rS<S extends InterfaceC19626311jm, A extends InterfaceC19618211iT> {
    public final String LIZ;
    public final Function2<S, A, S> LIZIZ;
    public final C19676911rw<InterfaceC19626311jm> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19673911rS) {
            return CheckNpe.checkEqual(((C19673911rS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StoreModule:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19673911rS(String str, Function2<? super S, ? super A, ? extends S> function2, C19676911rw<InterfaceC19626311jm> c19676911rw) {
        this.LIZ = str;
        this.LIZIZ = function2;
        this.LIZJ = c19676911rw;
    }
}
