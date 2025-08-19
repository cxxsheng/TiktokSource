package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttapkdiffpatch.applier.DiffType;

/* renamed from: X.19wW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21743719wW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DiffType.values().length];
        LIZ = iArr;
        try {
            iArr[DiffType.ArchivePatcher.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ttapkdiffpatch.diffapplier.AndroidDiffApplierProvider$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DiffType.HDiffPatch.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ttapkdiffpatch.diffapplier.AndroidDiffApplierProvider$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
