package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import com.bytedance.kmp.live.service.LiveKmpFollowService;
import com.bytedance.kmp.live.service.model.KmpFollowPair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1485440oeJ {
    public static void LIZ(IFollowPair pair, String logMsg) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        Intrinsics.checkNotNullParameter(logMsg, "logMsg");
        if (C1130304Nm.LIZ.getValue().booleanValue()) {
            ALogger.d("LIVE_COMMUNITY_KMP", logMsg);
            KLiveDataFlow<KmpFollowPair> kLiveDataFlow = LiveKmpFollowService.LIZ;
            String userIdString = pair.getUserIdString();
            Intrinsics.checkNotNullExpressionValue(userIdString, "getUserIdString(...)");
            LiveKmpFollowService.LIZ(pair.getFollowStatus(), Boolean.FALSE, userIdString);
        }
    }
}
