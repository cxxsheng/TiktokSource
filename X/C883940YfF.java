package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;

/* renamed from: X.0YfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public /* synthetic */ class C883940YfF {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ChunkStreamSignal.values().length];
        try {
            iArr[ChunkStreamSignal.ON_FORECAST_DATA_RECEIVED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_PATCH_DATA_RECEIVED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.FORECAST_MISS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.FORECAST_HIT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[ResponseType.values().length];
        try {
            iArr2[ResponseType.COMMON.ordinal()] = 1;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ResponseType.CHUNK_STREAM.ordinal()] = 2;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.amb.SearchAmbientModule$onAllModulesAttached$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
