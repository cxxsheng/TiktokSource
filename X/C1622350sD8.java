package X;

import com.bytedance.android.livesdk.arch.lifecycle.ITbLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1622350sD8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ITbLifecycle.State.values().length];
        try {
            iArr[ITbLifecycle.State.Created.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.arc.plu.ha.Unfold2MorePanelPluginHandler$onRegister$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ITbLifecycle.State.Destroyed.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.arc.plu.ha.Unfold2MorePanelPluginHandler$onRegister$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
