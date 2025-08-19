package X;

import android.graphics.Rect;
import com.bytedance.android.live.broadcast.api.utils.api.ICurrentRatioService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Otn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638160Otn {
    public static final int LIZ = UtilityKotlinExtentionsKt.LJIIJ(132);

    public static Integer LIZIZ() {
        Rect rectLIZ = LIZ();
        if (rectLIZ != null) {
            return Integer.valueOf(rectLIZ.bottom);
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Pair<Integer, Integer> pairLLLFFI;
        ICurrentRatioService iCurrentRatioService = (ICurrentRatioService) C1566205xx.LIZ.LIZIZ(ICurrentRatioService.class);
        if (iCurrentRatioService == null || (pairLLLFFI = iCurrentRatioService.LLLFFI()) == null || pairLLLFFI.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }

    public static Rect LIZ() {
        Pair<Integer, Integer> pairLLLFFI;
        ICurrentRatioService iCurrentRatioService = (ICurrentRatioService) C1566205xx.LIZ.LIZIZ(ICurrentRatioService.class);
        if (iCurrentRatioService != null && (pairLLLFFI = iCurrentRatioService.LLLFFI()) != null) {
            if (pairLLLFFI.getFirst().intValue() > 0 && pairLLLFFI.getSecond().intValue() > 0) {
                int screenWidth = ScreenUtils.getScreenWidth();
                int iIntValue = (pairLLLFFI.getSecond().intValue() * screenWidth) / pairLLLFFI.getFirst().intValue();
                int i = LIZ;
                Rect rect = new Rect(0, i, screenWidth, iIntValue + i);
                ALogger.i("LandscapeBroadcastUtils", "getPreviewBroadcastRenderRect rect is previewRect");
                return rect;
            }
            ALogger.i("LandscapeBroadcastUtils", "getPreviewBroadcastRenderRect cu");
            return null;
        }
        return null;
    }

    @JvmStatic
    public static final boolean LIZLLL(Pair<Integer, Integer> pair) {
        if (pair == null || pair.getFirst().intValue() <= 0) {
            return false;
        }
        return true;
    }
}
