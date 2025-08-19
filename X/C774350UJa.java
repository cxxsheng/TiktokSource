package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.group.IMCustomUiModeActivity;

/* renamed from: X.0UJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774350UJa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMCustomUiModeActivity.Mode.values().length];
        try {
            iArr[IMCustomUiModeActivity.Mode.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.IMCustomUiModeActivity$contextWithUiMode$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMCustomUiModeActivity.Mode.DARK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.gr.IMCustomUiModeActivity$contextWithUiMode$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
