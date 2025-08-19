package X;

import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;

/* renamed from: X.13jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20133913jS {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ() {
        Integer num;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL == null || (num = (Integer) iLiveOuterServiceLLLLLLIL.LLLLIIIILLL(0, "weak_net_sensitive_opt")) == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean LIZ() {
        if (LIZIZ() != 1) {
            if (LIZIZ() != 2) {
                int effectiveConnectionType = TTNetInit.getEffectiveConnectionType();
                ABConfig.LIZ.getClass();
                if (effectiveConnectionType > ((Number) ABConfig.LJIILL.getValue()).intValue()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
