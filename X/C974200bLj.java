package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.helper.VideoFrameHelper;

/* renamed from: X.0bLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C974200bLj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoFrameHelper.FrameLoadStrategy.values().length];
        try {
            iArr[VideoFrameHelper.FrameLoadStrategy.LOAD_MIDDLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.generictemplatecut.h.VideoFrameHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoFrameHelper.FrameLoadStrategy.LOAD_RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.generictemplatecut.h.VideoFrameHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
