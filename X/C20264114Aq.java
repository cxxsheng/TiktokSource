package X;

import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.ttvideoengine.Resolution;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20264114Aq {
    public static final Resolution LIZ(Quality quality) {
        Intrinsics.checkNotNullParameter(quality, "<this>");
        switch (C2199051AvE.LIZ[quality.ordinal()]) {
            case 1:
                return Resolution.FourK_50F;
            case 2:
                return Resolution.FourK_60F;
            case 3:
                return Resolution.Standard;
            case 4:
                return Resolution.High;
            case 5:
                return Resolution.H_High;
            case 6:
                return Resolution.SuperHigh;
            case 7:
                return Resolution.FourK;
            case 8:
                return Resolution.ExtremelyHigh;
            case 9:
                return Resolution.Undefine;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
