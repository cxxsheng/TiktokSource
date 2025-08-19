package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.model.PublicScreenHeatState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UJ0, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UJ0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublicScreenHeatState.values().length];
        try {
            iArr[PublicScreenHeatState.COLD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dyn1.im.l.fac8.LivePublicScreenHotState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublicScreenHeatState.HOT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.dyn1.im.l.fac8.LivePublicScreenHotState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PublicScreenHeatState.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.dyn1.im.l.fac8.LivePublicScreenHotState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
