package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139690fee {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public int LJFF;
    public final int LJI;
    public int LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;

    public C1139690fee() {
        this(0L, null, null, null, null, 0, 4095);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, Long.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1139690fee) {
            return CheckNpe.checkEqual(((C1139690fee) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MobParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1139690fee(long j, String tag, String lottieUrl, String lottieMd5, String fileName, int i, int i2) {
        String errStage;
        j = (i2 & 1) != 0 ? 0L : j;
        tag = (i2 & 2) != 0 ? "" : tag;
        lottieUrl = (i2 & 4) != 0 ? "" : lottieUrl;
        lottieMd5 = (i2 & 8) != 0 ? "" : lottieMd5;
        fileName = (i2 & 16) != 0 ? "" : fileName;
        i = (i2 & 64) != 0 ? 0 : i;
        if ((i2 & 256) != 0) {
            errStage = "";
        } else {
            errStage = null;
        }
        String errMsg = (i2 & 512) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(lottieUrl, "lottieUrl");
        Intrinsics.checkNotNullParameter(lottieMd5, "lottieMd5");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(errStage, "errStage");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = j;
        this.LIZIZ = tag;
        this.LIZJ = lottieUrl;
        this.LIZLLL = lottieMd5;
        this.LJ = fileName;
        this.LJFF = 0;
        this.LJI = i;
        this.LJII = 0;
        this.LJIIIIZZ = errStage;
        this.LJIIIZ = errMsg;
        this.LJIIJ = 0L;
        this.LJIIJJI = 0L;
    }
}
