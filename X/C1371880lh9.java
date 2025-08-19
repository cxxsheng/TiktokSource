package X;

import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lh9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371880lh9 extends AbstractC1371870lh8 {
    public final Throwable LIZ;
    public final RecognitionStage LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1371880lh9) {
            return CheckNpe.checkEqual(((C1371880lh9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Result$Failure:%s,%s", LIZ());
    }

    public C1371880lh9(RecognitionStage stage, Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ = exception;
        this.LIZIZ = stage;
    }
}
