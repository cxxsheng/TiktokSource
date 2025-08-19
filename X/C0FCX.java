package X;

import androidx.compose.ui.layout.PlaceableKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FCX, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FCX {
    public int a;
    public int b;
    public long c = C386400Eyh.LIZ(0, 0);
    public long d = PlaceableKt.LIZIZ;
    public long e = C387380F0r.LIZIZ;

    public /* synthetic */ Object LJJJ() {
        return null;
    }

    public abstract void LJJJJLL(long j, float f, Function1<? super InterfaceC389360F8h, Unit> function1);

    public int LJJJJJL() {
        return C0F47.LIZIZ(this.c);
    }

    public int LJJJJL() {
        return (int) (this.c >> 32);
    }

    public final void LJJJJLI() {
        this.a = RangesKt___RangesKt.coerceIn((int) (this.c >> 32), C0F43.LJIIIZ(this.d), C0F43.LJII(this.d));
        int iCoerceIn = RangesKt___RangesKt.coerceIn(C0F47.LIZIZ(this.c), C0F43.LJIIIIZZ(this.d), C0F43.LJI(this.d));
        this.b = iCoerceIn;
        int i = this.a;
        long j = this.c;
        this.e = C371070EZy.LIZ((i - ((int) (j >> 32))) / 2, (iCoerceIn - C0F47.LIZIZ(j)) / 2);
    }

    public final void LJJJJZ(long j) {
        if (!C0F47.LIZ(this.c, j)) {
            this.c = j;
            LJJJJLI();
        }
    }

    public final void LJJJJZI(long j) {
        if (!C0F43.LIZIZ(this.d, j)) {
            this.d = j;
            LJJJJLI();
        }
    }
}
