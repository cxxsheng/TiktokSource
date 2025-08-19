package X;

import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.ies.abmock.ABManager;
import com.ss.ugc.aweme.large_font_mode_api.enums.FeedFontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.FeedLargeFontServiceImpl;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.19cX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21619819cX {
    public static FeedFontMode LIZIZ() {
        return FeedLargeFontServiceImpl.LJII().LIZIZ();
    }

    public static boolean LIZ() {
        boolean zLIZLLL = FeedLargeFontServiceImpl.LJII().LIZLLL();
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "feed_co_creator_large_font_adaptation", 31744, false);
        if (zLIZLLL && booleanValue) {
            return true;
        }
        return false;
    }

    public static int LIZJ(int i, boolean z) {
        double dp;
        int i2 = C2180908Zo.LIZ[FeedLargeFontServiceImpl.LJII().LIZIZ().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (z) {
                    dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i)) * 1.3d;
                } else {
                    dp = ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i)) * 1.15d;
                }
                return MathKt__MathJVMKt.roundToInt(dp);
            }
            return MathKt__MathJVMKt.roundToInt(ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i)) * 1.15d);
        }
        return ECDensityUtil.INSTANCE.getDp(Integer.valueOf(i));
    }
}
