package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GCI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GCI {
    public final String LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GCI) {
            return CheckNpe.checkEqual(((C0GCI) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftBoxSaveLocalViewModel$SaveLocalResult:%s,%s,%s,%s", LIZ());
    }

    public C0GCI(String creationId, boolean z, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = creationId;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = errorMsg;
    }
}
