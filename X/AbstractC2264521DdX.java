package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.innerstream.impl.extension.step.LoadStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2264521DdX<FROM, TO, PARM> {
    public AbstractC2264521DdX<TO, ?, PARM> LIZ;
    public AbstractC2264521DdX<?, FROM, PARM> LIZIZ;
    public C2264571Ddc<FROM> LIZJ;
    public LoadStatus LIZLLL = LoadStatus.INIT;

    public boolean LJII(C319450CXk c319450CXk, boolean z) {
        return true;
    }

    public void LJIIIIZZ() {
    }

    public boolean LJIIIZ() {
        return false;
    }

    public boolean LJIIJ() {
        return false;
    }

    public void LJIIJJI() {
    }

    public void LJIIL(C2264571Ddc<FROM> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
    }

    public void LJIILL(C2264571Ddc<FROM> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
    }

    public void LJIILLIIL(C2264571Ddc<FROM> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
    }

    public void LJIIZILJ(C2264571Ddc<FROM> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
    }

    public final void LJ() {
        LJIIJJI();
        AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
        if (abstractC2264521DdX != null) {
            abstractC2264521DdX.LJ();
        }
    }

    public final void LIZIZ() {
        LJIIIIZZ();
        AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
        if (abstractC2264521DdX != null) {
            abstractC2264521DdX.LIZIZ();
        }
        this.LIZ = null;
        this.LIZJ = null;
        this.LIZLLL = LoadStatus.INIT;
    }

    public final boolean LIZJ() {
        if (LJIIIZ()) {
            return true;
        }
        AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
        if (abstractC2264521DdX != null) {
            return abstractC2264521DdX.LIZJ();
        }
        return false;
    }

    public final boolean LIZLLL() {
        if (LJIIJ()) {
            return true;
        }
        AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
        if (abstractC2264521DdX != null) {
            return abstractC2264521DdX.LIZLLL();
        }
        return false;
    }

    public final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append(' ');
        sb.append(msg);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public void LJIILIIL(C2264571Ddc<FROM> inputData) {
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        this.LIZJ = inputData;
        LoadStatus loadStatus = inputData.LIZIZ;
        this.LIZLLL = loadStatus;
        int i = C2264621Ddh.LIZ[loadStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJIIZILJ(inputData);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                LJIILLIIL(inputData);
                return;
            }
            LJIILL(inputData);
            return;
        }
        LJIIL(inputData);
    }

    public void LJIJ(C2264571Ddc<TO> stepResult) {
        Intrinsics.checkNotNullParameter(stepResult, "stepResult");
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extData aweme chain process on loadsuccess ");
        sb.append(this);
        sb.append(", loadStep: ");
        sb.append(stepResult.LIZIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
        if (abstractC2264521DdX != null) {
            abstractC2264521DdX.LJIILIIL(stepResult);
        }
    }

    public final void LJFF(Exception e, LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        LJIILJJIL(e, loadStatus);
    }

    public void LJIILJJIL(Exception e, LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LIZLLL = loadStatus;
        LJIJI(e, loadStatus);
    }

    public final boolean LIZ(C319450CXk c319450CXk, boolean z) {
        boolean zLJII = LJII(c319450CXk, z);
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme chain process on delete ");
        sb.append(this);
        sb.append(", result = ");
        sb.append(zLJII);
        sb.append(", params = ");
        sb.append(c319450CXk);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zLJII) {
            AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
            if (abstractC2264521DdX == null || abstractC2264521DdX.LIZ(c319450CXk, zLJII)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void LJIJI(Exception e, LoadStatus loadStatus) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("extData aweme chain process on loadfailed ");
        sb.append(this);
        sb.append(", loadStep: ");
        sb.append(loadStatus);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        AbstractC2264521DdX<TO, ?, PARM> abstractC2264521DdX = this.LIZ;
        if (abstractC2264521DdX != null) {
            abstractC2264521DdX.LJFF(e, loadStatus);
        }
    }
}
