package X;

import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516010pRc {
    public final boolean LIZ;
    public final BaseException LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1516010pRc) {
            return CheckNpe.checkEqual(((C1516010pRc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StartInstallResult:%s,%s", LIZ());
    }

    public C1516010pRc(BaseException exception, boolean z) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZ = z;
        this.LIZIZ = exception;
    }
}
