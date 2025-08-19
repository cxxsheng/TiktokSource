package androidx.compose.animation;

import X.AbstractC388970F6u;
import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F24;
import X.C0F3U;
import X.C0F47;
import X.C0F7E;
import X.C0F7H;
import X.C0FCX;
import X.C385960Exz;
import X.C386400Eyh;
import X.C386500Eyr;
import X.C386640Ez5;
import X.C388910F6o;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS37S0100100_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AnimatedContentTransitionScopeImpl<S> implements C0F7H<S> {
    public final Transition<S> LIZ;
    public C0F24 LIZIZ;
    public final ParcelableSnapshotMutableState LIZJ;
    public final Map<S, C0EV9<C0F47>> LIZLLL;
    public C0EV9<C0F47> LJ;

    @Override // X.InterfaceC386700EzB
    public final S LIZ() {
        return this.LIZ.LIZJ().LIZ();
    }

    @Override // X.InterfaceC386700EzB
    public final S LIZJ() {
        return this.LIZ.LIZJ().LIZJ();
    }

    @Override // X.InterfaceC386700EzB
    public final boolean LIZIZ(EnterExitState enterExitState, EnterExitState enterExitState2) {
        if (Intrinsics.areEqual(enterExitState, LIZ()) && Intrinsics.areEqual(enterExitState2, LIZJ())) {
            return true;
        }
        return false;
    }

    public AnimatedContentTransitionScopeImpl(Transition transition, C0F24 c0f24) {
        this.LIZ = transition;
        this.LIZIZ = c0f24;
        C0F47 c0f47 = new C0F47(0L);
        C388910F6o.LJIILIIL();
        this.LIZJ = C388910F6o.LJ(c0f47, C385960Exz.LIZ);
        this.LIZLLL = new LinkedHashMap();
    }

    public final class SizeModifier extends AbstractC388970F6u {
        public final Transition<S>.a<C0F47, C386500Eyr> LIZIZ;
        public final C0EV9<C0F7E> LIZJ;

        public SizeModifier(Transition.a aVar, AnonymousClass0974 anonymousClass0974) {
            this.LIZIZ = aVar;
            this.LIZJ = anonymousClass0974;
        }

        @Override // X.C0FKM
        public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
            C0FCX c0fcxLJJI = c0f3u.LJJI(j);
            C386640Ez5 c386640Ez5LIZ = this.LIZIZ.LIZ(new ALambdaS481S0200000_8(AnimatedContentTransitionScopeImpl.this, this, 1), new ALambdaS892S0100000_8((AnimatedContentTransitionScopeImpl) AnimatedContentTransitionScopeImpl.this, 1));
            AnimatedContentTransitionScopeImpl<S> animatedContentTransitionScopeImpl = AnimatedContentTransitionScopeImpl.this;
            animatedContentTransitionScopeImpl.LJ = c386640Ez5LIZ;
            long jLIZ = animatedContentTransitionScopeImpl.LIZIZ.LIZ(C386400Eyh.LIZ(c0fcxLJJI.a, c0fcxLJJI.b), ((C0F47) c386640Ez5LIZ.getValue()).LIZ, LayoutDirection.Ltr);
            return interfaceC387420F0v.LJJIL((int) (((C0F47) c386640Ez5LIZ.getValue()).LIZ >> 32), C0F47.LIZIZ(((C0F47) c386640Ez5LIZ.getValue()).LIZ), MapsKt__MapsKt.emptyMap(), new ALambdaS37S0100100_8(c0fcxLJJI, jLIZ, 0));
        }
    }
}
