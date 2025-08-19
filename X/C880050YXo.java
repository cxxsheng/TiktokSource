package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;

/* renamed from: X.0YXo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C880050YXo {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadState.values().length];
        try {
            iArr[LoadState.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.perform.PerformanceEventModule$onAllModulesAttached$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadState.FINISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.perform.PerformanceEventModule$onAllModulesAttached$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
