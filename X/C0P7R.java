package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisTypeEnumParam;
import com.ss.avframework.engine.AudioDiagnosisType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P7R, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P7R {
    public static C0P7T LIZ(IAudioDiagnosisTypeEnumParam type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C0P7S.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return C0P7T.c;
            }
            throw new NoWhenBranchMatchedException();
        }
        return C0P7T.b;
    }

    public static C0P7T LIZIZ(AudioDiagnosisType real) {
        Intrinsics.checkNotNullParameter(real, "real");
        if (real == AudioDiagnosisType.AudioDiagnosisTypeLoop) {
            return LIZ(IAudioDiagnosisTypeEnumParam.AudioDiagnosisTypeLoop);
        }
        if (real == AudioDiagnosisType.AudioDiagnosisTypeOneShot) {
            return LIZ(IAudioDiagnosisTypeEnumParam.AudioDiagnosisTypeOneShot);
        }
        return null;
    }
}
