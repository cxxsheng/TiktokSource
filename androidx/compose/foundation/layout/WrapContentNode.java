package androidx.compose.foundation.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F42;
import X.C0F43;
import X.C0F45;
import X.C0F47;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C386400Eyh;
import X.C387380F0r;
import X.C391780FHp;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.ui.unit.LayoutDirection;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class WrapContentNode extends C0FK7 implements C0FI0 {
    public Direction n;
    public boolean o;
    public Function2<? super C0F47, ? super LayoutDirection, C387380F0r> p;

    @Override // X.C0FI0
    public final /* synthetic */ int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZLLL(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZJ(this, c0f11, c0f4z, i);
    }

    public WrapContentNode(Direction direction, boolean z, Function2<? super C0F47, ? super LayoutDirection, C387380F0r> function2) {
        this.n = direction;
        this.o = z;
        this.p = function2;
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(final InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        int iLJIIIZ;
        int iLJII;
        Direction direction = this.n;
        Direction direction2 = Direction.Vertical;
        int iLJIIIIZZ = 0;
        if (direction != direction2) {
            iLJIIIZ = 0;
        } else {
            iLJIIIZ = C0F43.LJIIIZ(j);
        }
        Direction direction3 = this.n;
        Direction direction4 = Direction.Horizontal;
        if (direction3 == direction4) {
            iLJIIIIZZ = C0F43.LJIIIIZZ(j);
        }
        Direction direction5 = this.n;
        int iLJI = UserPublishActiveness.INVALID_VALUE;
        if (direction5 != direction2 && this.o) {
            iLJII = UserPublishActiveness.INVALID_VALUE;
        } else {
            iLJII = C0F43.LJII(j);
        }
        if (this.n == direction4 || !this.o) {
            iLJI = C0F43.LJI(j);
        }
        final C0FCX c0fcxLJJI = c0f3u.LJJI(C0F42.LIZ(iLJIIIZ, iLJII, iLJIIIIZZ, iLJI));
        final int iCoerceIn = RangesKt___RangesKt.coerceIn(c0fcxLJJI.a, C0F43.LJIIIZ(j), C0F43.LJII(j));
        final int iCoerceIn2 = RangesKt___RangesKt.coerceIn(c0fcxLJJI.b, C0F43.LJIIIIZZ(j), C0F43.LJI(j));
        return interfaceC387420F0v.LJJIL(iCoerceIn, iCoerceIn2, MapsKt__MapsKt.emptyMap(), new Function1<C0F45, Unit>() { // from class: androidx.compose.foundation.layout.WrapContentNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0F45 c0f45) {
                Function2<? super C0F47, ? super LayoutDirection, C387380F0r> function2 = this.this$0.p;
                int i = iCoerceIn;
                C0FCX c0fcx = c0fcxLJJI;
                long j2 = function2.invoke(new C0F47(C386400Eyh.LIZ(i - c0fcx.a, iCoerceIn2 - c0fcx.b)), interfaceC387420F0v.getLayoutDirection()).LIZ;
                C0FCX c0fcx2 = c0fcxLJJI;
                c0f45.getClass();
                C0F45.LJ(c0fcx2, j2, 0.0f);
                return Unit.INSTANCE;
            }
        });
    }
}
