package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276530jDM {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("sub_score")
    public final String LIZIZ;

    @SerializedName("perf_level")
    public final int LIZJ;

    @SerializedName("min")
    public final float LIZLLL;

    @SerializedName("max")
    public final float LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Float.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1276530jDM) {
            return CheckNpe.checkEqual(((C1276530jDM) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PythiaProfileConfig:%s,%s,%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            r5 = this;
            X.0jHR r4 = X.AnonymousClass1373.LIZ()
            r3 = 0
            if (r4 == 0) goto L45
            java.lang.String r2 = r5.LIZIZ
            int r1 = r2.hashCode()
            r0 = -1077756671(0xffffffffbfc2bd01, float:-1.521393)
            if (r1 == r0) goto L62
            r0 = 3343801(0x3305b9, float:4.685663E-39)
            if (r1 == r0) goto L55
            r0 = 106858757(0x65e8905, float:4.1854225E-35)
            if (r1 != r0) goto L6f
            java.lang.String r0 = "power"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6f
            X.0cMX r2 = r4.LIZLLL()
        L28:
            if (r2 == 0) goto L45
            int r1 = r5.LIZJ
            r0 = 1
            if (r1 == 0) goto L50
            if (r1 == r0) goto L4b
            r0 = 2
            if (r1 == r0) goto L46
            float r1 = r2.LIZ()
        L38:
            float r0 = r5.LIZLLL
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L45
            float r0 = r5.LJ
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L45
            r3 = 1
        L45:
            return r3
        L46:
            float r1 = r2.LIZ()
            goto L38
        L4b:
            float r1 = r2.LIZIZ()
            goto L38
        L50:
            float r1 = r2.LIZJ()
            goto L38
        L55:
            java.lang.String r0 = "main"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6f
            X.0cMX r2 = r4.LIZIZ()
            goto L28
        L62:
            java.lang.String r0 = "memory"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6f
            X.0cMX r2 = r4.getMemory()
            goto L28
        L6f:
            X.0cMX r2 = r4.LIZIZ()
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1276530jDM.LIZJ():boolean");
    }

    public C1276530jDM(boolean z, String subScore, int i, float f, float f2) {
        Intrinsics.checkNotNullParameter(subScore, "subScore");
        this.LIZ = z;
        this.LIZIZ = subScore;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = f2;
    }
}
