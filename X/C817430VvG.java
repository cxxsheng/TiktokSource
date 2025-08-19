package X;

import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817430VvG {
    public static final ILargeFontModeService LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;

    public static final float LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return LIZIZ(number);
    }

    static {
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        LIZ = iLargeFontModeServiceLIZ;
        LIZIZ = iLargeFontModeServiceLIZ.isViewZoomEnable();
        LIZJ = iLargeFontModeServiceLIZ.getHomepageZoomType();
    }

    public static float LIZIZ(Number number) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(number, "<this>");
        C807130Vee c807130VeeLJIJJ = C21620319cc.LIZIZ.LIZJ().LJIJJ();
        if (c807130VeeLJIJJ != null && (numValueOf = Integer.valueOf(c807130VeeLJIJJ.LIZ)) != null) {
            return numValueOf.intValue();
        }
        if (LIZIZ) {
            if (LIZJ == 3) {
                return ViewZoomApiKt.LIZ(number);
            }
            return number.floatValue();
        }
        ILargeFontModeService iLargeFontModeService = LIZ;
        if (iLargeFontModeService.isLargeFontMode()) {
            return number.floatValue() * iLargeFontModeService.getFontMode().getFontScale();
        }
        return number.floatValue();
    }
}
