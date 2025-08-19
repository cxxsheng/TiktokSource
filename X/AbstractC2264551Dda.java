package X;

import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2264551Dda<FROM, TO, DURPARM> extends AbstractC2264521DdX<FROM, TO, DURPARM> {
    public final C2264501DdV LJ;
    public AbstractC2264521DdX<FROM, TO, DURPARM> LJFF;

    public boolean LJIJJ(C2264571Ddc<FROM> stepResult) {
        Intrinsics.checkNotNullParameter(stepResult, "stepResult");
        return true;
    }

    public AbstractC2264551Dda(C2264501DdV stepContext) {
        Intrinsics.checkNotNullParameter(stepContext, "stepContext");
        this.LJ = stepContext;
    }

    @Override // X.AbstractC2264521DdX
    public final void LJIJ(C2264571Ddc<TO> stepResult) {
        Intrinsics.checkNotNullParameter(stepResult, "stepResult");
        super.LJIJ(stepResult);
        AbstractC2264521DdX<FROM, TO, DURPARM> abstractC2264521DdX = this.LJFF;
        if (abstractC2264521DdX != null) {
            abstractC2264521DdX.LJIJ(stepResult);
        }
    }

    @Override // X.AbstractC2264521DdX
    public final void LJIJI(Exception e, LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        super.LJIJI(e, loadStatus);
        AbstractC2264521DdX<FROM, TO, DURPARM> abstractC2264521DdX = this.LJFF;
        if (abstractC2264521DdX != null) {
            abstractC2264521DdX.LJIJI(e, loadStatus);
        }
    }
}
