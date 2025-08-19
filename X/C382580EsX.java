package X;

import com.ss.android.ugc.aweme.socialrelation.model.SRException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382580EsX {
    public static final void LIZIZ(C382600EsZ c382600EsZ, Function1 block) {
        Intrinsics.checkNotNullParameter(c382600EsZ, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Object objLIZIZ = c382600EsZ.LIZIZ();
        if (c382600EsZ.LIZJ() && objLIZIZ != null) {
            block.invoke(objLIZIZ);
        }
    }

    public static final void LIZ(C382600EsZ c382600EsZ, Function1 block) {
        Intrinsics.checkNotNullParameter(c382600EsZ, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        SRException sRExceptionLIZ = c382600EsZ.LIZ();
        if (c382600EsZ.LIZ instanceof C382590EsY) {
            if (sRExceptionLIZ == null) {
                C382550EsU c382550EsU = SRException.Companion;
                RuntimeException runtimeException = new RuntimeException("unknown");
                c382550EsU.getClass();
                sRExceptionLIZ = C382550EsU.LIZ(runtimeException);
            }
            block.invoke(sRExceptionLIZ);
        }
    }
}
