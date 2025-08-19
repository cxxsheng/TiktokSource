package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TXA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXA {
    public final String LIZ;
    public String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0TXA) {
            return CheckNpe.checkEqual(((C0TXA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSingleVideoPublishNetInfo$VEDirectUploadParams:%s,%s", LIZ());
    }

    public C0TXA(String metadata, String sourceFilePath) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(sourceFilePath, "sourceFilePath");
        this.LIZ = metadata;
        this.LIZIZ = sourceFilePath;
    }
}
