package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.ml.ab.SmartFeedLoadMoreStrategyConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import java.util.HashMap;

@ABKey("feed_load_more_strategy")
/* renamed from: X.0jff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294080jff {
    public static final C1294080jff LIZ = new C1294080jff();
    public static SmartFeedLoadMoreStrategyConfig LIZIZ;
    public static boolean LIZJ;
    public static boolean LIZLLL;
    public static HashMap<Boolean, String> LJ;

    public static SmartFeedLoadMoreStrategyConfig LIZ() {
        if (!LIZJ) {
            IABParcelWrapperService.LIZ.getClass();
            SmartFeedLoadMoreStrategyConfig smartFeedLoadMoreStrategyConfig = (SmartFeedLoadMoreStrategyConfig) C887703Se.LIZ().LIZIZ(false, C1294080jff.class, SmartFeedLoadMoreStrategyConfig.class, null);
            if (smartFeedLoadMoreStrategyConfig == null) {
                smartFeedLoadMoreStrategyConfig = (SmartFeedLoadMoreStrategyConfig) ABManager.getInstance().getValueSafely(true, "feed_load_more_strategy", 31744, SmartFeedLoadMoreStrategyConfig.class, null);
            }
            LIZIZ = smartFeedLoadMoreStrategyConfig;
            LIZJ = true;
        }
        return LIZIZ;
    }
}
