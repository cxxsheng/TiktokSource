package androidx.compose.animation;

import X.AbstractC389020F6z;
import X.C0F1P;
import X.C0F24;
import X.C0F42;
import X.C0F47;
import X.C0F71;
import X.C0F79;
import X.C0F7X;
import X.C0F8D;
import X.C386500Eyr;
import X.C387380F0r;
import X.InterfaceC386160EyJ;
import X.InterfaceC386700EzB;
import androidx.compose.animation.core.Transition;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class EnterExitTransitionModifierNode extends C0F79 {
    public Transition<EnterExitState> n;
    public Transition<EnterExitState>.a<C0F47, C386500Eyr> o;
    public Transition<EnterExitState>.a<C387380F0r, C386500Eyr> p;
    public Transition<EnterExitState>.a<C387380F0r, C386500Eyr> q;
    public C0F71 r;
    public AbstractC389020F6z s;

    /* renamed from: t, reason: collision with root package name */
    public C0F8D f5058t;
    public long u = C0F7X.LIZ;
    public C0F1P v;
    public final Function1<InterfaceC386700EzB<EnterExitState>, InterfaceC386160EyJ<C0F47>> w;
    public final Function1<InterfaceC386700EzB<EnterExitState>, InterfaceC386160EyJ<C387380F0r>> x;

    @Override // X.C0FK7
    public final void LJLZ() {
        this.u = C0F7X.LIZ;
    }

    public final C0F24 LLFF() {
        if (this.n.LIZJ().LIZIZ(EnterExitState.PreEnter, EnterExitState.Visible)) {
            this.r.LIZ().getClass();
            this.s.LIZ().getClass();
            return null;
        }
        this.s.LIZ().getClass();
        this.r.LIZ().getClass();
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01a3  */
    @Override // X.C0FI0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC387300F0j LJ(X.InterfaceC387420F0v r23, X.C0F3U r24, long r25) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.EnterExitTransitionModifierNode.LJ(X.0F0v, X.0F3U, long):X.0F0j");
    }

    public EnterExitTransitionModifierNode(Transition<EnterExitState> transition, Transition<EnterExitState>.a<C0F47, C386500Eyr> aVar, Transition<EnterExitState>.a<C387380F0r, C386500Eyr> aVar2, Transition<EnterExitState>.a<C387380F0r, C386500Eyr> aVar3, C0F71 c0f71, AbstractC389020F6z abstractC389020F6z, C0F8D c0f8d) {
        this.n = transition;
        this.o = aVar;
        this.p = aVar2;
        this.q = aVar3;
        this.r = c0f71;
        this.s = abstractC389020F6z;
        this.f5058t = c0f8d;
        C0F42.LIZ(0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE);
        this.w = new ALambdaS892S0100000_8(this, 5);
        this.x = new ALambdaS892S0100000_8(this, 6);
    }
}
