package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.FeedPlayerCtrlModeAdaption;

/* renamed from: X.0UHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C773910UHi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedPlayerCtrlModeAdaption.ColorStyle.values().length];
        try {
            iArr[FeedPlayerCtrlModeAdaption.ColorStyle.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.FeedPlayerCtrlModeAdaption$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedPlayerCtrlModeAdaption.ColorStyle.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.FeedPlayerCtrlModeAdaption$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
