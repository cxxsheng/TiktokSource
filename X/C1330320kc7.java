package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0kc7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1330320kc7 {
    public final int LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Unit> LIZJ;

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0UJz] */
    public final C774600UJz LIZ() {
        final int i = this.LIZ;
        final Function0<Unit> function0 = this.LIZIZ;
        final Function0<Unit> function02 = this.LIZJ;
        return new AbstractC785280UkV<Integer, Unit>(i, function0, function02) { // from class: X.0UJz
            public final int LIZIZ;
            public final Function0<Unit> LIZJ;
            public final Function0<Unit> LIZLLL;
            public final Function1<? super Unit, Unit> LJ = null;
            public int LJFF = -1;

            @Override // X.AbstractC785280UkV
            public final Function1<Unit, Unit> LIZ() {
                return this.LJ;
            }

            @Override // X.AbstractC785280UkV
            public final /* bridge */ /* synthetic */ boolean LIZJ(Integer num) {
                num.intValue();
                return false;
            }

            @Override // X.AbstractC785280UkV
            public final /* bridge */ /* synthetic */ Unit LIZLLL(Integer num) {
                num.intValue();
                return Unit.INSTANCE;
            }

            @Override // X.AbstractC785280UkV
            public final void LIZIZ(Integer num) {
                Function0<Unit> function03;
                int iIntValue = num.intValue();
                super.LIZIZ(Integer.valueOf(iIntValue));
                int i2 = this.LJFF;
                int i3 = this.LIZIZ;
                if (i2 <= i3 && iIntValue > i3) {
                    Function0<Unit> function04 = this.LIZJ;
                    if (function04 != null) {
                        function04.invoke();
                    }
                } else if (i2 >= i3 && iIntValue < i3 && (function03 = this.LIZLLL) != null) {
                    function03.invoke();
                }
                this.LJFF = iIntValue;
            }

            {
                this.LIZIZ = i;
                this.LIZJ = function0;
                this.LIZLLL = function02;
            }
        };
    }

    public C1330320kc7(int i) {
        this.LIZ = i;
    }
}
