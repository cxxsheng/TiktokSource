package X;

import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17A7, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C17A7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PkPanelType.values().length];
        try {
            iArr[PkPanelType.PK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.beh.PkPanelType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkPanelType.Anchor.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.beh.PkPanelType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkPanelType.GAME.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.rev.im.beh.PkPanelType$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
