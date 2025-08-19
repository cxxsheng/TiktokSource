package X;

import Y.ARunnableS380S0100000_44;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import t.TimonTransmit;

/* renamed from: X.195L, reason: invalid class name */
/* loaded from: classes40.dex */
public class C195L implements C195Z {
    public final /* synthetic */ AnonymousClass1955 LIZ;

    @Override // X.C195Z
    public final void onClick() {
        C195J c195j = this.LIZ.LJJIJL;
        if (c195j != null) {
            c195j.o.setValue(Boolean.FALSE);
        }
    }

    @Override // X.C195Z
    public final void onShow() {
        TimonTransmit.android_view_View_postDelayed(this.LIZ.LJIILIIL, new ARunnableS380S0100000_44(this, 46), 200L);
    }

    public C195L(AnonymousClass1955 anonymousClass1955) {
        this.LIZ = anonymousClass1955;
    }

    @Override // X.C195Z
    public final void onDismiss(boolean z) {
        if (z) {
            AdCardDependManager adCardDependManager = AdCardDependManager.LIZIZ;
            if (adCardDependManager.LIZ() != null) {
                adCardDependManager.LIZ().resumePlay();
            }
        }
    }
}
