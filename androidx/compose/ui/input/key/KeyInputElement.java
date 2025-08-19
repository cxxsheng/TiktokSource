package androidx.compose.ui.input.key;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C371710Eb0;
import X.C371720Eb1;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class KeyInputElement extends AbstractC389240F7v<C371720Eb1> {
    public final Function1<C371710Eb0, Boolean> LIZIZ;
    public final Function1<C371710Eb0, Boolean> LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return Intrinsics.areEqual(this.LIZIZ, keyInputElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, keyInputElement.LIZJ);
    }

    public final int hashCode() {
        Function1<C371710Eb0, Boolean> function1 = this.LIZIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function1<C371710Eb0, Boolean> function12 = this.LIZJ;
        return iHashCode + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyInputElement(onKeyEvent=");
        sb.append(this.LIZIZ);
        sb.append(", onPreKeyEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C371720Eb1(this.LIZIZ, this.LIZJ);
    }

    public KeyInputElement(Function1 function1) {
        this.LIZIZ = function1;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C371720Eb1 c371720Eb1 = (C371720Eb1) c0fk7;
        c371720Eb1.n = this.LIZIZ;
        c371720Eb1.o = this.LIZJ;
    }
}
