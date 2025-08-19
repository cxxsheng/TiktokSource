package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.db.splitdb.migrate.DirectUseState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774670UKg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DirectUseState.values().length];
        try {
            iArr[DirectUseState.SINGLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.i.co.in.db.sp.mig1.SplitDBMigrateManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectUseState.SPLIT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.i.co.in.db.sp.mig1.SplitDBMigrateManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DirectUseState.ROLLBACK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.i.co.in.db.sp.mig1.SplitDBMigrateManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
