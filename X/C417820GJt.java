package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;

/* renamed from: X.0GJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C417820GJt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyAIGCEditLoadingRetryState.values().length];
        try {
            iArr[UnifyAIGCEditLoadingRetryState.RETRY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.ai.log1.AIGCEffectLoadingBusinessImpl$actionConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingRetryState.REUPLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.ai.log1.AIGCEffectLoadingBusinessImpl$actionConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingRetryState.CANCEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.ai.log1.AIGCEffectLoadingBusinessImpl$actionConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
