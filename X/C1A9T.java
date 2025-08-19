package X;

import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A9T, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1A9T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePanelType.values().length];
        try {
            iArr[LivePanelType.RECOGNITION_CONTAINER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.mo.LivePanelEvent$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
