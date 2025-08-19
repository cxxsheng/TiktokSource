package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;

/* renamed from: X.0FFy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C391350FFy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressPanelParams.Companion.StyleMode.DarkMode.values().length];
        try {
            iArr[LongPressPanelParams.Companion.StyleMode.DarkMode.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.im.LongPressPanelFragmentImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
