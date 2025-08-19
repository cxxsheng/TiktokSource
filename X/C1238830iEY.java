package X;

import com.ss.android.ugc.aweme.experiment.IMInitOptAB;
import com.ss.android.ugc.aweme.launch.IMInitOptManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238830iEY implements C15EJ {
    public final IMInitOptManager LIZ = IMInitOptManager.LIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public final boolean LJIILLIIL() {
        IMInitOptManager iMInitOptManager = IMInitOptManager.LIZ;
        if ((((C1238820iEX) IMInitOptAB.LIZIZ.getValue()).LIZIZ() & 1) > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIJZLJL() {
        IMInitOptManager iMInitOptManager = IMInitOptManager.LIZ;
        Lazy lazy = IMInitOptAB.LIZIZ;
        if ((((C1238820iEX) lazy.getValue()).LIZIZ() & 1) > 0 && (((C1238820iEX) lazy.getValue()).LIZIZ() & 2) > 0) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL(Runnable work) {
        Intrinsics.checkNotNullParameter(work, "work");
        IMInitOptManager iMInitOptManager = IMInitOptManager.LIZ;
        long jLIZ = IMInitOptAB.LIZ("config_preload");
        IMInitOptManager.LIZ().LIZLLL(IMInitOptManager.LIZ().LJII(work, "config_preload", true), jLIZ);
    }
}
