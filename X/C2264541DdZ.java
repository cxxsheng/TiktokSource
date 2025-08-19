package X;

import com.ss.android.ugc.aweme.im.innerstream.impl.extension.AlreadyLoadingException;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264541DdZ {
    public final C2264501DdV LIZ;
    public LoadStatus LIZIZ;
    public final C2264591Dde LIZJ;

    public final void LIZ(LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        if (this.LIZ.LJI) {
            C2264591Dde c2264591Dde = this.LIZJ;
            Exception exc = new Exception("is loadding");
            c2264591Dde.getClass();
            c2264591Dde.LJIJI(exc, loadStatus);
            return;
        }
        this.LIZIZ = loadStatus;
        C2264591Dde c2264591Dde2 = this.LIZJ;
        C2264571Ddc c2264571Ddc = new C2264571Ddc(new Object(), loadStatus);
        c2264591Dde2.getClass();
        c2264591Dde2.LJIILIIL(c2264571Ddc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Dde] */
    public C2264541DdZ(AbstractC2264551Dda endStep, final C2264501DdV stepContext) {
        Intrinsics.checkNotNullParameter(endStep, "endStep");
        Intrinsics.checkNotNullParameter(stepContext, "stepContext");
        this.LIZ = stepContext;
        this.LIZIZ = LoadStatus.INIT;
        this.LIZJ = new AbstractC2264551Dda<Object, Object, C319450CXk>(stepContext) { // from class: X.1Dde
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(stepContext);
                Intrinsics.checkNotNullParameter(stepContext, "stepContext");
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILIIL(C2264571Ddc<Object> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                super.LJIILIIL(inputData);
                this.LJ.LJI = true;
                LJIJ(inputData);
            }
        };
        AbstractC2264521DdX abstractC2264521DdX = new AbstractC2264551Dda<Object, Object, C319450CXk>(stepContext) { // from class: X.1Ddb
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(stepContext);
                Intrinsics.checkNotNullParameter(stepContext, "stepContext");
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILIIL(C2264571Ddc<Object> inputData) {
                Intrinsics.checkNotNullParameter(inputData, "inputData");
                super.LJIILIIL(inputData);
                this.LJ.LJI = false;
            }

            @Override // X.AbstractC2264521DdX
            public final void LJIILJJIL(Exception e, LoadStatus loadStatus) {
                Intrinsics.checkNotNullParameter(e, "e");
                Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                if (!(e instanceof AlreadyLoadingException)) {
                    this.LJ.LJI = false;
                }
            }
        };
        endStep.LIZ = abstractC2264521DdX;
        abstractC2264521DdX.LIZIZ = endStep;
        while (true) {
            AbstractC2264521DdX abstractC2264521DdX2 = abstractC2264521DdX.LIZIZ;
            if (abstractC2264521DdX2 != null) {
                Intrinsics.checkNotNull(abstractC2264521DdX2);
                abstractC2264521DdX = abstractC2264521DdX2;
            } else {
                C2264591Dde c2264591Dde = this.LIZJ;
                Intrinsics.checkNotNull(abstractC2264521DdX, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStep<kotlin.Any, *, com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.DURParam>");
                c2264591Dde.getClass();
                c2264591Dde.LIZ = abstractC2264521DdX;
                abstractC2264521DdX.LIZIZ = c2264591Dde;
                return;
            }
        }
    }
}
