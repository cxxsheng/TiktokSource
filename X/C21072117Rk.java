package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Rk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21072117Rk {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public C21072117Rk() {
        this(null, null, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21072117Rk) {
            return CheckNpe.checkEqual(((C21072117Rk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryUriConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C21072117Rk(String anchorLotteryDetailUri, String anchorLotteryResultlUri, String audienceLotteryWaitUri, String audienceLotteryResultUri, String lotteryAudienceResultWin, String lotteryAudienceResultFail, int i) {
        String anchorLotteryCreateUri;
        if ((i & 1) != 0) {
            anchorLotteryCreateUri = "";
        } else {
            anchorLotteryCreateUri = null;
        }
        anchorLotteryDetailUri = (i & 2) != 0 ? "" : anchorLotteryDetailUri;
        anchorLotteryResultlUri = (i & 4) != 0 ? "" : anchorLotteryResultlUri;
        audienceLotteryWaitUri = (i & 8) != 0 ? "" : audienceLotteryWaitUri;
        audienceLotteryResultUri = (i & 16) != 0 ? "" : audienceLotteryResultUri;
        lotteryAudienceResultWin = (i & 32) != 0 ? "" : lotteryAudienceResultWin;
        lotteryAudienceResultFail = (i & 64) != 0 ? "" : lotteryAudienceResultFail;
        Intrinsics.checkNotNullParameter(anchorLotteryCreateUri, "anchorLotteryCreateUri");
        Intrinsics.checkNotNullParameter(anchorLotteryDetailUri, "anchorLotteryDetailUri");
        Intrinsics.checkNotNullParameter(anchorLotteryResultlUri, "anchorLotteryResultlUri");
        Intrinsics.checkNotNullParameter(audienceLotteryWaitUri, "audienceLotteryWaitUri");
        Intrinsics.checkNotNullParameter(audienceLotteryResultUri, "audienceLotteryResultUri");
        Intrinsics.checkNotNullParameter(lotteryAudienceResultWin, "lotteryAudienceResultWin");
        Intrinsics.checkNotNullParameter(lotteryAudienceResultFail, "lotteryAudienceResultFail");
        this.LIZ = anchorLotteryCreateUri;
        this.LIZIZ = anchorLotteryDetailUri;
        this.LIZJ = anchorLotteryResultlUri;
        this.LIZLLL = audienceLotteryWaitUri;
        this.LJ = audienceLotteryResultUri;
        this.LJFF = lotteryAudienceResultWin;
        this.LJI = lotteryAudienceResultFail;
    }
}
