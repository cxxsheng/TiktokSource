package androidx.compose.ui;

import X.C0F0A;
import X.InterfaceC387150Ezu;
import X.InterfaceC387190Ezy;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class CombinedModifier implements InterfaceC387190Ezy {
    public final InterfaceC387190Ezy LIZIZ;
    public final InterfaceC387190Ezy LIZJ;

    @Override // X.InterfaceC387190Ezy
    public final /* synthetic */ InterfaceC387190Ezy LJIIIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return C0F0A.LIZ(this, interfaceC387190Ezy);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode() + (this.LIZJ.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append((String) LJFF("", AFLambdaS421S0000000_8.get$arr$(27)));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC387190Ezy
    public final boolean LJIJI(Function1<? super InterfaceC387150Ezu, Boolean> function1) {
        if (this.LIZIZ.LJIJI(function1) && this.LIZJ.LJIJI(function1)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof CombinedModifier) {
            CombinedModifier combinedModifier = (CombinedModifier) obj;
            if (Intrinsics.areEqual(this.LIZIZ, combinedModifier.LIZIZ) && Intrinsics.areEqual(this.LIZJ, combinedModifier.LIZJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public CombinedModifier(InterfaceC387190Ezy interfaceC387190Ezy, InterfaceC387190Ezy interfaceC387190Ezy2) {
        this.LIZIZ = interfaceC387190Ezy;
        this.LIZJ = interfaceC387190Ezy2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC387190Ezy
    public final <R> R LJFF(R r, Function2<? super R, ? super InterfaceC387150Ezu, ? extends R> function2) {
        return (R) this.LIZJ.LJFF(this.LIZIZ.LJFF(r, function2), function2);
    }
}
