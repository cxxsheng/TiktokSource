package X;

import com.bytedance.helios.sdk.HeliosEnvImpl;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247660iSn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(long j, String str, boolean z) {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        if (heliosEnvImpl.LJIIL.LJIJJLI()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis >= 1 || z) {
            C1247720iSt c1247720iStLIZJ = C1247720iSt.LIZJ(jCurrentTimeMillis, str);
            Intrinsics.checkExpressionValueIsNotNull(c1247720iStLIZJ, "ApmEvent.createForPerf(methodName, methodTimeCost)");
            C1247580iSf.LIZIZ(c1247720iStLIZJ);
        }
    }
}
