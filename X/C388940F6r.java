package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0F6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388940F6r implements InterfaceC389080F7f {
    public boolean LIZIZ;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    @Override // X.InterfaceC389080F7f
    public final C388940F6r LJIIL() {
        return this;
    }

    public final Object[] LJIILJJIL() {
        return new Object[]{Boolean.valueOf(this.LIZIZ)};
    }

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ boolean LJIJI(Function1 function1) {
        return C387070Ezm.LIZ(this, function1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C388940F6r) {
            return CheckNpe.checkEqual(((C388940F6r) obj).LJIILJJIL(), LJIILJJIL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJIILJJIL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnimatedContentTransitionScopeImpl$ChildData:%s", LJIILJJIL());
    }

    public C388940F6r(boolean z) {
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC387190Ezy
    public final Object LJFF(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }
}
