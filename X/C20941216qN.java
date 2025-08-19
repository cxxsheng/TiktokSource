package X;

import com.bytedance.android.live.revlink.impl.model.BizType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941216qN {
    public static C20899416jd LIZ(C20962016tj params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new C20899416jd(0, 0, 0, params.LIZ, params.LJI, params.LJFF, 0, null, null, null, null, 4039);
    }

    public static C20899416jd LIZJ(C20987116xm params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20941516qQ c20941516qQ = params.LJIIIZ;
        return new C20899416jd(c20941516qQ.LIZ, c20941516qQ.LIZIZ, c20941516qQ.LIZJ, params.LIZ, c20941516qQ.LJII, params.LJ, 0, null, null, null, null, 4032);
    }

    public static C20899416jd LIZIZ(C20986916xk params) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.LJ;
        int i2 = params.LIZLLL;
        int i3 = params.LJIILIIL;
        int i4 = params.LIZ;
        String strValueOf = String.valueOf(params.LJIJ);
        int i5 = params.LJIIIIZZ;
        BizType bizType = BizType.PK;
        if (i5 != bizType.ordinal()) {
            bizType = BizType.OpenGame;
            if (i5 != bizType.ordinal()) {
                bizType = BizType.AnchorLink;
                if (i5 != bizType.ordinal()) {
                    bizType = BizType.None;
                }
            }
        }
        return new C20899416jd(i, i2, i3, i4, null, 0, 0, strValueOf, null, null, bizType, 1904);
    }
}
