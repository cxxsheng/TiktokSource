package X;

import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R6E, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R6E extends C0RQ2 implements C0R6F {
    public final Function1<Effect, Unit> b;
    public final Function0<Unit> c;
    public Effect d;

    @Override // X.C0RQ2
    public final void LJ() {
        this.c.invoke();
        this.d = null;
    }

    @Override // X.C0R6F
    public final void LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.b.invoke(effect);
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Effect effect;
        Intrinsics.checkNotNullParameter(session, "session");
        if (!C699860RQn.LJIJJ(session.LIZ) || ((effect = session.LIZ) != null && C0R6P.LIZ(effect.getSdkExtra()))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0R6E(Function1<? super Effect, Unit> playMusic, Function0<Unit> stopMusic) {
        Intrinsics.checkNotNullParameter(playMusic, "playMusic");
        Intrinsics.checkNotNullParameter(stopMusic, "stopMusic");
        this.b = playMusic;
        this.c = stopMusic;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        if (this.d != null) {
            this.c.invoke();
        }
        LIZ(session.LIZ);
        this.d = session.LIZ;
    }
}
