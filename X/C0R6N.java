package X;

import com.ss.android.ugc.aweme.sticker.presenter.handler.MicStickerAudioController;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R6N, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R6N extends C0RQ2 {
    public final MicStickerAudioController b;

    @Override // X.C0RQ2
    public final void LJ() {
        this.b.LIZ(C0R6U.LIZ);
    }

    public C0R6N(MicStickerAudioController micStickerAudioController) {
        Intrinsics.checkNotNullParameter(micStickerAudioController, "micStickerAudioController");
        this.b = micStickerAudioController;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (C0RQX.LJJJI(session.LIZ) && !C0RQX.LJIILLIIL(session.LIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.C0RQ2
    public final void LJFF(StickerHandleResponse result, C700330RSi session) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(session, "session");
        MicStickerAudioController.LJ(this.b, session.LIZ, C0R6Y.LIZ, false, 28);
    }
}
