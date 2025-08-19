package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.internal.InfiniSaveLocalType;

/* renamed from: X.0KeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public /* synthetic */ class C526680KeN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniSaveLocalType.values().length];
        try {
            iArr[InfiniSaveLocalType.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.quicksave.mob.InfiniSaveLocalMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniSaveLocalType.ALL_PACKS_TO_LOCAL_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.quicksave.mob.InfiniSaveLocalMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniSaveLocalType.OPTIMIZED_ALL_PACKS_TO_LOCAL_VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.quicksave.mob.InfiniSaveLocalMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
