package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.diff.DiffMatchPatch;

/* renamed from: X.14au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20335714au {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DiffMatchPatch.Operation.values().length];
        LIZ = iArr;
        try {
            iArr[DiffMatchPatch.Operation.INSERT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.diff.DiffMatchPatch$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DiffMatchPatch.Operation.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sy.diff.DiffMatchPatch$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DiffMatchPatch.Operation.EQUAL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sy.diff.DiffMatchPatch$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
