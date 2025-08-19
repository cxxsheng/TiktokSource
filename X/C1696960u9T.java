package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.commonfeed.PlayletHighlightContinuePlayService;

/* renamed from: X.0u9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1696960u9T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PlayletHighlightContinuePlayService.PlayletHighlightRecordType.values().length];
        try {
            iArr[PlayletHighlightContinuePlayService.PlayletHighlightRecordType.TYPE_ENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.com12.PlayletHighlightContinuePlayService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PlayletHighlightContinuePlayService.PlayletHighlightRecordType.TYPE_EXIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.com12.PlayletHighlightContinuePlayService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
