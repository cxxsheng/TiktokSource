package X;

import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GSZ, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GSZ {
    public final AICreationLoraImageCheckResult LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GSZ) {
            return CheckNpe.checkEqual(((C0GSZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationLoraUploadResultAdapter$ImageUploadResultWrapper:%s,%s,%s,%s", LIZ());
    }

    public C0GSZ(AICreationLoraImageCheckResult result, int i, String contentSource, int i2) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        this.LIZ = result;
        this.LIZIZ = i;
        this.LIZJ = contentSource;
        this.LIZLLL = i2;
    }
}
