package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970350bFW {
    public static C1855690yHU LIZ(String conversationId) {
        C1855690yHU c1855690yHUCreateFailure;
        String localKV;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Object obj = null;
        try {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII == null || (localKV = conversationLJII.getLocalKV("incentive_chat_group_indicator_show_data")) == null || (c1855690yHUCreateFailure = (C1855690yHU) GsonUtil.LIZ(localKV, C1855690yHU.class)) == null) {
                IMKevaConfig.Companion.getClass();
                Map<String, C1855690yHU> incentiveChatGroupIndicatorShowDataMap = C1750190vXK.LIZ().getIncentiveChatGroupIndicatorShowDataMap();
                if (incentiveChatGroupIndicatorShowDataMap != null) {
                    c1855690yHUCreateFailure = incentiveChatGroupIndicatorShowDataMap.get(conversationId);
                } else {
                    c1855690yHUCreateFailure = null;
                }
            }
            Result.m1866constructorimpl(c1855690yHUCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.inc.gr.mo.inc21", "gsd", "java/lang/Throwable", ProfileManager.VERSION);
            c1855690yHUCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(c1855690yHUCreateFailure);
        }
        if (!Result.m1872isFailureimpl(c1855690yHUCreateFailure)) {
            obj = c1855690yHUCreateFailure;
        }
        return (C1855690yHU) obj;
    }
}
