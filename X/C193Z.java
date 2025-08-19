package X;

import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.193Z, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C193Z {
    public final AdIndicationStateContext LIZ;
    public Runnable LIZIZ;

    public abstract void LIZIZ();

    public void LIZJ() {
    }

    public void LIZLLL(C215196193n trackTimeInfo) {
        Intrinsics.checkNotNullParameter(trackTimeInfo, "trackTimeInfo");
    }

    public abstract void LJ();

    public final void LIZ() {
        this.LIZ.LIZJ(0);
    }

    public void LJFF() {
        Runnable runnable = this.LIZIZ;
        if (runnable != null) {
            TimonTransmit.android_view_View_removeCallbacks(this.LIZ.LIZ, runnable);
        }
        this.LIZIZ = null;
    }

    public C193Z(AdIndicationStateContext stateContext) {
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        this.LIZ = stateContext;
    }
}
