package X;

import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17JD, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C17JD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UILayout.values().length];
        try {
            iArr[UILayout.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ui.lay.MediaMultiAnchorGuestInfoLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UILayout.Enlarge.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.med2.ui.lay.MediaMultiAnchorGuestInfoLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
