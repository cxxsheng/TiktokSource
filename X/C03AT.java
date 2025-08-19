package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.double_column.experiment.DoubleColumnEntranceExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03AT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AT {
    public static boolean LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!FeedPinchService.INSTANCE.isVideoPinchExperimentOn() || ((Number) DoubleColumnEntranceExperiment.LIZ.getValue()).intValue() == 0 || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        Keva keva = ViewOnTouchListenerC1079020e4n.j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_pinch_guide_shown_");
        sb.append(enterFrom);
        if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_has_enter_by_pinch_");
        sb2.append(enterFrom);
        if (keva.getBoolean(StringBuilderCache.release(sb2), false)) {
            return false;
        }
        return true;
    }
}
