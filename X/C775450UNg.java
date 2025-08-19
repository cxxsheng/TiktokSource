package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.jsb.CloudGameSecondaryPanelAction;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UNg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775450UNg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CloudGameSecondaryPanelAction.values().length];
        try {
            iArr[CloudGameSecondaryPanelAction.SWITCH_DEFINITION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.js.XplaySecondaryPanelEventMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
