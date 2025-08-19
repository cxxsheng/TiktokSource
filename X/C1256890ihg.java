package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.application.AppTask;

/* renamed from: X.0ihg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1256890ihg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AppTask.values().length];
        try {
            iArr[AppTask.MAIN_ACTIVITY_PRELOAD_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.app24.arrange_default.DefaultAppArrangeProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
