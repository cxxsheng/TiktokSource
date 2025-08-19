package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.anchor.framework.visibility.AnchorInfoValidityCheckResultMsg;

/* renamed from: X.0vj4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1757470vj4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnchorInfoValidityCheckResultMsg.values().length];
        try {
            iArr[AnchorInfoValidityCheckResultMsg.CommonAnchorIsNull.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.visibility.FeedAnchorFrameworkVisibilityManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
