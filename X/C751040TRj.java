package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751040TRj {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public static C751040TRj LIZ(int i, int i2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new C751040TRj(i, i2, msg);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C751040TRj) {
            return CheckNpe.checkEqual(((C751040TRj) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniUploadFrameChecker$ResultData:%s,%s,%s", LIZIZ());
    }

    public C751040TRj(int i, int i2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = msg;
    }
}
