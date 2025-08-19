package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;

/* renamed from: X.0YfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C883970YfI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChunkStreamSignal.values().length];
        try {
            iArr[ChunkStreamSignal.FORECAST_HIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.pre1.PreloadResourceModule$onViewCreated$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.pre1.PreloadResourceModule$onViewCreated$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.pre1.PreloadResourceModule$onViewCreated$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.pre1.PreloadResourceModule$onViewCreated$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
