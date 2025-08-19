package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_related_recommend_stable_entrance")
/* renamed from: X.19SK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19SK {
    public static final boolean LIZ;
    public static final Integer LIZIZ;
    public static final C21584919Sq LIZJ;
    public static final C21584919Sq LIZLLL;
    public static final C21584919Sq LJ;

    static {
        Integer numValueOf;
        C21584919Sq c21584919SqLIZJ;
        boolean z = true;
        C21584919Sq c21584919SqLIZLLL = null;
        C21584519Sm c21584519Sm = (C21584519Sm) ABManager.getInstance().getValueSafely(true, "feed_related_recommend_stable_entrance", 31744, C21584519Sm.class, null);
        if (c21584519Sm == null || c21584519Sm.LIZ() != 1) {
            z = false;
        }
        LIZ = z;
        C21584919Sq c21584919SqLIZIZ = null;
        if (c21584519Sm != null) {
            numValueOf = Integer.valueOf(c21584519Sm.LJ());
        } else {
            numValueOf = null;
        }
        LIZIZ = numValueOf;
        if (c21584519Sm != null) {
            c21584919SqLIZJ = c21584519Sm.LIZJ();
        } else {
            c21584919SqLIZJ = null;
        }
        LIZJ = c21584919SqLIZJ;
        if (c21584519Sm != null) {
            c21584919SqLIZLLL = c21584519Sm.LIZLLL();
        }
        LIZLLL = c21584919SqLIZLLL;
        if (c21584519Sm != null) {
            c21584919SqLIZIZ = c21584519Sm.LIZIZ();
        }
        LJ = c21584919SqLIZIZ;
    }

    public static boolean LIZ(Aweme aweme, String str) {
        boolean z;
        Integer num;
        Integer num2;
        if (!LIZ || !ComplianceServiceProvider.businessService().isPersonalRecommendOn() || !Intrinsics.areEqual(str, "homepage_hot") || aweme == null || aweme.isAd() || aweme.isMusicVideo() || C21629519e6.LJJJZ(aweme) || C21629519e6.LJJJJJ(aweme)) {
            return false;
        }
        if (aweme.getAwemeType() != 127 && aweme.getAwemeType() != 128) {
            z = false;
        } else {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme type = ");
        sb.append(aweme.getAwemeType());
        CrashlyticsWrapper.log("FeedRelatedRecommendStableEntranceExperiment", StringBuilderCache.release(sb));
        if ((!C21629519e6.LJJJIL(aweme) || ((num2 = LIZIZ) != null && num2.intValue() == 0)) && (!C21629519e6.LJJIIJZLJL(aweme) || ((num = LIZIZ) != null && num.intValue() == 1))) {
            if (!z || !C171000eP.LIZ) {
                return false;
            }
            Integer num3 = LIZIZ;
            if (num3 != null && num3.intValue() == 1) {
                return false;
            }
        }
        return true;
    }
}
