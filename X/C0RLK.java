package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLK, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLK implements InterfaceC700170RRs {
    public final InterfaceC700230RRy a;

    @Override // X.InterfaceC700170RRs
    public final int getPriority() {
        return C700190RRu.LIZ();
    }

    public C0RLK(InterfaceC700230RRy actualGuide) {
        Intrinsics.checkNotNullParameter(actualGuide, "actualGuide");
        this.a = actualGuide;
    }

    @Override // X.InterfaceC700170RRs
    public final StickerHandleResponse LJJIJLIJ(C0RFV chain, C0R8K session) {
        C700330RSi c700330RSi;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(chain, "chain");
        StickerHandleResponse stickerHandleResponseLIZ = chain.LIZ(session);
        if ((session instanceof C700330RSi) && ((bundle = (c700330RSi = (C700330RSi) session).LJ) == null || !bundle.getBoolean("share_from_green_screen_kit"))) {
            this.a.Ro(c700330RSi.LIZ);
        }
        if (session instanceof C700320RSh) {
            this.a.PU0();
        }
        return stickerHandleResponseLIZ;
    }
}
