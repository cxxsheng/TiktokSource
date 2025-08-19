package X;

import com.bytedance.android.live.room.api.messagewindow.state.CardAction;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471820oIL {
    public final C1626160sJH LIZ;

    public final void LIZ() {
        C1626160sJH c1626160sJH = this.LIZ;
        c1626160sJH.getClass();
        RxBus.LIZJ().LIZ(new C1471830oIM(CardAction.DESTROY, c1626160sJH));
    }

    public final void LIZIZ() {
        C1626160sJH c1626160sJH = this.LIZ;
        c1626160sJH.getClass();
        RxBus.LIZJ().LIZ(new C1471830oIM(CardAction.DESTROY_WITHOUT_DESTROY, c1626160sJH));
    }

    public C1471820oIL(C1626160sJH commonCard) {
        Intrinsics.checkNotNullParameter(commonCard, "commonCard");
        this.LIZ = commonCard;
    }

    public final void LIZJ(String str) {
        C1626160sJH c1626160sJH = this.LIZ;
        c1626160sJH.LJFF = str;
        RxBus.LIZJ().LIZ(new C1471830oIM(CardAction.REFRESH, c1626160sJH));
    }
}
