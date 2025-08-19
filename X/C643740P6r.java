package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IVideoQualityEnumParam;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643740P6r {
    public static C643730P6q LIZIZ(IVideoQualityEnumParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        switch (C643750P6s.LIZ[param.ordinal()]) {
            case 1:
                return C643730P6q.b;
            case 2:
                return C643730P6q.c;
            case 3:
                return C643730P6q.d;
            case 4:
                return C643730P6q.e;
            case 5:
                return C643730P6q.f;
            case 6:
                return C643730P6q.g;
            case 7:
                return C643730P6q.h;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static C643730P6q LIZ(C640880OyB quality) {
        Intrinsics.checkNotNullParameter(quality, "quality");
        if (Intrinsics.areEqual(quality, C640880OyB.LJI)) {
            return LIZIZ(IVideoQualityEnumParam.MIN);
        }
        if (Intrinsics.areEqual(quality, C640880OyB.LJII)) {
            return LIZIZ(IVideoQualityEnumParam.GUEST_NORMAL);
        }
        if (Intrinsics.areEqual(quality, C640880OyB.LJIIIIZZ)) {
            return LIZIZ(IVideoQualityEnumParam.GUEST_HIGH);
        }
        if (Intrinsics.areEqual(quality, C640880OyB.LJIIIZ)) {
            return LIZIZ(IVideoQualityEnumParam.ANCHOR_NORMAL);
        }
        if (Intrinsics.areEqual(quality, C640880OyB.LJIIJ)) {
            return LIZIZ(IVideoQualityEnumParam.ANCHOR_HIGH);
        }
        return new C643730P6q(quality);
    }
}
