package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.api.RemoveType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0baS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C983330baS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RemoveType.values().length];
        try {
            iArr[RemoveType.REMOVE_SELF.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.gue.v.fee279.GuessLikeAdapter$triggerRemoveViewModel$1$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RemoveType.REMOVE_RECOMMEND_AFTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.aw.groupon.gue.v.fee279.GuessLikeAdapter$triggerRemoveViewModel$1$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
