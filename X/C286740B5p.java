package X;

import com.bytedance.android.live.broadcast.model.VideoInteractMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0B5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C286740B5p {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoInteractMode.values().length];
        try {
            iArr[VideoInteractMode.CHATROOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.PreviewVideoInteractModeChooserWidget$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoInteractMode.KTV.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.PreviewVideoInteractModeChooserWidget$onCreate$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
