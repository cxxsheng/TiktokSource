package androidx.compose.ui.input.rotary;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C0FLW;
import X.C8222032z;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RotaryInputElement extends AbstractC389240F7v<C0FLW> {
    public final Function1<C8222032z, Boolean> LIZIZ;
    public final Function1<C8222032z, Boolean> LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        RotaryInputElement rotaryInputElement = (RotaryInputElement) obj;
        return Intrinsics.areEqual(this.LIZIZ, rotaryInputElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, rotaryInputElement.LIZJ);
    }

    public final int hashCode() {
        Function1<C8222032z, Boolean> function1 = this.LIZIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<C8222032z, Boolean> function12 = this.LIZJ;
        return iHashCode + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RotaryInputElement(onRotaryScrollEvent=");
        sb.append(this.LIZIZ);
        sb.append(", onPreRotaryScrollEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0FLW(this.LIZIZ, this.LIZJ);
    }

    public RotaryInputElement(Function1 function1) {
        this.LIZIZ = function1;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C0FLW c0flw = (C0FLW) c0fk7;
        c0flw.n = this.LIZIZ;
        c0flw.o = this.LIZJ;
    }
}
