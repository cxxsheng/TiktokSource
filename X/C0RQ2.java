package X;

import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQ2, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RQ2 implements InterfaceC700170RRs {
    public Effect a;

    public void LIZJ(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
    }

    public abstract boolean LIZLLL(C700330RSi c700330RSi);

    public abstract void LJ();

    public abstract void LJFF(StickerHandleResponse stickerHandleResponse, C700330RSi c700330RSi);

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    @Override // X.InterfaceC700170RRs
    public StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (session instanceof C700330RSi) {
            C700330RSi c700330RSi = (C700330RSi) session;
            if (LIZLLL(c700330RSi)) {
                if (!(chain instanceof C700210RRw)) {
                    LIZJ(c700330RSi);
                }
                StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(c700330RSi);
                LJFF(stickerHandleResponseLIZ, c700330RSi);
                this.a = c700330RSi.LIZ;
                return stickerHandleResponseLIZ;
            }
            if (this.a != null) {
                LJ();
                this.a = null;
            }
            StickerHandleResponse result = chain.LIZ(session);
            if (chain instanceof C700210RRw) {
                return result;
            }
            Intrinsics.checkNotNullParameter(result, "result");
            return result;
        }
        if (session instanceof C700320RSh) {
            if (this.a != null) {
                LJ();
                this.a = null;
            }
            StickerHandleResponse result2 = chain.LIZ(session);
            if (chain instanceof C700210RRw) {
                return result2;
            }
            Intrinsics.checkNotNullParameter(result2, "result");
            return result2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
