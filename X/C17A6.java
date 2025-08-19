package X;

import com.bytedance.android.live.revlink.impl.behavior.PkPanelType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17A6, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C17A6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PkPanelType.values().length];
        try {
            iArr[PkPanelType.PK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.beh.ToolbarPkIconSwitch$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PkPanelType.Anchor.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.beh.ToolbarPkIconSwitch$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
