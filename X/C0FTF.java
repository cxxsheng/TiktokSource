package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionAction;

/* renamed from: X.0FTF, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0FTF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SubscriptionAction.values().length];
        try {
            iArr[SubscriptionAction.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionMessageBoxFragment$initEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SubscriptionAction.UN_FOLLOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.mod.sub12.SubscriptionMessageBoxFragment$initEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
