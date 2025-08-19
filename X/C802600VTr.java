package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VTr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802600VTr {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final int LJII;
    public final String LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Boolean.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C802600VTr) {
            return CheckNpe.checkEqual(((C802600VTr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountEmailMobHelper$SendEmailCodeParams:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C802600VTr(String enterFrom, String enterMethod, String sendMethod, String sendScene, String mailType, int i, boolean z, String errorMsg) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(sendMethod, "sendMethod");
        Intrinsics.checkNotNullParameter(sendScene, "sendScene");
        Intrinsics.checkNotNullParameter(mailType, "mailType");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = enterFrom;
        this.LIZIZ = enterMethod;
        this.LIZJ = sendMethod;
        this.LIZLLL = sendScene;
        this.LJ = "";
        this.LJFF = mailType;
        this.LJI = z;
        this.LJII = i;
        this.LJIIIIZZ = errorMsg;
    }
}
