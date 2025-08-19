package X;

import com.bytedance.android.live.broadcastgame.xplay.IXplayMainService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1467070oAg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IXplayMainService.State.values().length];
        try {
            iArr[IXplayMainService.State.Started.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.XplayExtensionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXplayMainService.State.StartingFailed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.xpl.XplayExtensionManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
