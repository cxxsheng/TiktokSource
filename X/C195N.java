package X;

import Y.ARunnableS380S0100000_44;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import t.TimonTransmit;

/* renamed from: X.195N, reason: invalid class name */
/* loaded from: classes40.dex */
public class C195N implements C195Z {
    public final /* synthetic */ AnonymousClass1955 LIZ;

    @Override // X.C195Z
    public final void onClick() {
    }

    @Override // X.C195Z
    public final void onShow() {
        TimonTransmit.android_view_View_postDelayed(this.LIZ.LJI, new ARunnableS380S0100000_44(this, 45), 200L);
        AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
        if (adCardDependManager.LIZ() != null) {
            adCardDependManager.LIZ().LJIJJLI(false);
        }
    }

    public C195N(AnonymousClass1955 anonymousClass1955) {
        this.LIZ = anonymousClass1955;
    }

    @Override // X.C195Z
    public final void onDismiss(boolean z) {
        if (this.LIZ.LJ == 0 && z) {
            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
            if (adCardDependManager.LIZ() != null) {
                adCardDependManager.LIZ().resumePlay();
            }
        }
        AdCardDependManager adCardDependManager2 = AdCardDependManager.LIZIZ;
        if (adCardDependManager2.LIZ() != null) {
            adCardDependManager2.LIZ().LJIJJLI(true);
        }
    }
}
