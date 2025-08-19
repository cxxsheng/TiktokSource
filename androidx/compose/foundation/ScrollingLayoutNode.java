package androidx.compose.foundation;

import X.C0F11;
import X.C0F3U;
import X.C0F43;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C0FQP;
import X.C0FR4;
import X.C387430F0w;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.foundation.gestures.Orientation;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS62S0201000_8;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class ScrollingLayoutNode extends C0FK7 implements C0FI0 {
    public ScrollState n;
    public boolean o;
    public boolean p;

    public ScrollingLayoutNode(ScrollState scrollState, boolean z, boolean z2) {
        this.n = scrollState;
        this.o = z;
        this.p = z2;
    }

    @Override // X.C0FI0
    public final int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (this.p) {
            return c0f4z.LJIIIIZZ(i);
        }
        return c0f4z.LJIIIIZZ(UserPublishActiveness.INVALID_VALUE);
    }

    @Override // X.C0FI0
    public final int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (this.p) {
            return c0f4z.LJIILL(UserPublishActiveness.INVALID_VALUE);
        }
        return c0f4z.LJIILL(i);
    }

    @Override // X.C0FI0
    public final int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (this.p) {
            return c0f4z.LJ(UserPublishActiveness.INVALID_VALUE);
        }
        return c0f4z.LJ(i);
    }

    @Override // X.C0FI0
    public final int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        if (this.p) {
            return c0f4z.LJIILJJIL(i);
        }
        return c0f4z.LJIILJJIL(UserPublishActiveness.INVALID_VALUE);
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        Orientation orientation;
        int iLJI;
        int i;
        if (this.p) {
            orientation = Orientation.Vertical;
        } else {
            orientation = Orientation.Horizontal;
        }
        C387430F0w.LIZ(j, orientation);
        boolean z = this.p;
        int iLJII = UserPublishActiveness.INVALID_VALUE;
        if (z) {
            iLJI = UserPublishActiveness.INVALID_VALUE;
        } else {
            iLJI = C0F43.LJI(j);
        }
        if (this.p) {
            iLJII = C0F43.LJII(j);
        }
        C0FCX c0fcxLJJI = c0f3u.LJJI(C0F43.LIZ(j, 0, iLJII, 0, iLJI, 5));
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(c0fcxLJJI.a, C0F43.LJII(j));
        int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost(c0fcxLJJI.b, C0F43.LJI(j));
        int i2 = c0fcxLJJI.b - iCoerceAtMost2;
        int i3 = c0fcxLJJI.a - iCoerceAtMost;
        if (!this.p) {
            i2 = i3;
        }
        ScrollState scrollState = this.n;
        scrollState.LIZLLL.LJ(i2);
        C0FR4 c0fr4LIZ = C0FQP.LIZ();
        try {
            C0FR4 c0fr4LJIIIZ = c0fr4LIZ.LJIIIZ();
            try {
                if (scrollState.LJFF() > i2) {
                    scrollState.LIZ.LJ(i2);
                }
                c0fr4LIZ.LIZJ();
                ScrollState scrollState2 = this.n;
                if (this.p) {
                    i = iCoerceAtMost2;
                } else {
                    i = iCoerceAtMost;
                }
                scrollState2.LIZIZ.LJ(i);
                return interfaceC387420F0v.LJJIL(iCoerceAtMost, iCoerceAtMost2, MapsKt__MapsKt.emptyMap(), new ALambdaS62S0201000_8(this, i2, c0fcxLJJI, 0));
            } finally {
                C0FR4.LJIILL(c0fr4LJIIIZ);
            }
        } catch (Throwable th) {
            c0fr4LIZ.LIZJ();
            throw th;
        }
    }
}
