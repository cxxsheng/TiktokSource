package X;

import com.ss.android.ugc.aweme.o.focusplay.OScrollStateHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC991670bnu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C991710bny a;

    public RunnableC991670bnu(C991710bny c991710bny) {
        this.a = c991710bny;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OScrollStateHelper oScrollStateHelper = this.a.LIZLLL;
        if (oScrollStateHelper != null) {
            oScrollStateHelper.LJ(CardContextState.TriggerReason.SCROLL);
        }
    }
}
