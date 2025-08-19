package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IAudioDiagnosisReasonEnumParam;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P8O, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P8O {
    public static C0P8N LIZ(IAudioDiagnosisReasonEnumParam type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (C0P8L.LIZ[type.ordinal()]) {
            case 1:
                return C0P8N.b;
            case 2:
                return C0P8N.c;
            case 3:
                return C0P8N.d;
            case 4:
                return C0P8N.e;
            case 5:
                return C0P8N.f;
            case 6:
                return C0P8N.g;
            case 7:
                return C0P8N.h;
            case 8:
                return C0P8N.i;
            case 9:
                return C0P8N.j;
            case 10:
                return C0P8N.k;
            case 11:
                return C0P8N.l;
            case 12:
                return C0P8N.f1943m;
            case 13:
                return C0P8N.n;
            case 14:
                return C0P8N.o;
            case 15:
                return C0P8N.p;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
