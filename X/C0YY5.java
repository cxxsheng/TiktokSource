package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;

/* renamed from: X.0YY5, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0YY5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChunkStreamSignal.values().length];
        try {
            iArr[ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.vi.VideoPreloadModule$onAllModulesAttached$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.vi.VideoPreloadModule$onAllModulesAttached$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.vi.VideoPreloadModule$onAllModulesAttached$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_BUSINESS_DATA_RECEIVED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.vi.VideoPreloadModule$onAllModulesAttached$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
