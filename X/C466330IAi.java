package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;

/* renamed from: X.0IAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C466330IAi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DTraitRiskType.values().length];
        LIZ = iArr;
        try {
            iArr[DTraitRiskType.HIGH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.mo.DTraitInfo$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DTraitRiskType.LOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.mo.DTraitInfo$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
