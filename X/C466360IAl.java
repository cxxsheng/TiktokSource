package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.constant.DTraitEnum;

/* renamed from: X.0IAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C466360IAl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DTraitEnum.values().length];
        LIZ = iArr;
        try {
            iArr[DTraitEnum.COLLECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitLoaderHandlerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[DTraitEnum.FACTOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.dtrait.ha.DTraitLoaderHandlerFactory$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
