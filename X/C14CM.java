package X;

import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.insertionad.state.CardState;

/* renamed from: X.14CM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CM implements InterfaceC20268214Cf {
    public CardState LIZ = CardState.IDLE;
    public long LIZIZ;

    public final void LIZIZ() {
        this.LIZ = CardState.IDLE;
        this.LIZIZ = 0L;
    }

    @Override // X.InterfaceC20268214Cf
    public final void onLoadFail() {
        AdALogHelper.LIZIZ("AdSpecialCardComponent", "InsertCardStateManager: onLoadFail");
        this.LIZ = CardState.CARD_FAIL;
    }

    @Override // X.InterfaceC20268214Cf
    public final void onLoadSuccess() {
        AdALogHelper.LIZIZ("AdSpecialCardComponent", "InsertCardStateManager: onLoadSuccess");
        this.LIZ = CardState.CARD_SUCCESS;
    }

    @Override // X.InterfaceC20268214Cf
    public final void LIZ() {
        AdALogHelper.LIZIZ("AdSpecialCardComponent", "InsertCardStateManager: onContainerReady");
        if (this.LIZ == CardState.CARD_SUCCESS) {
            this.LIZ = CardState.CARD_READY;
        }
    }
}
