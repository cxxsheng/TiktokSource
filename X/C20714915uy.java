package X;

import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15uy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20714915uy {
    public String LIZ;
    public final int LIZIZ;
    public final ScanFrom LIZJ;
    public final int LIZLLL;
    public String LJ;
    public boolean LJFF;
    public String LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public String LJIIIZ;
    public boolean LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20714915uy) {
            return CheckNpe.checkEqual(((C20714915uy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProcessResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20714915uy(String result, int i, ScanFrom scanFrom, int i2) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(scanFrom, "scanFrom");
        this.LIZ = result;
        this.LIZIZ = i;
        this.LIZJ = scanFrom;
        this.LIZLLL = i2;
        this.LJ = "intercept";
        this.LJFF = false;
        this.LJI = "";
        this.LJIIIZ = "";
    }
}
