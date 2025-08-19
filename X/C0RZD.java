package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;

/* renamed from: X.0RZD, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RZD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TENativeLibsLoader.LoadStatus.values().length];
        try {
            iArr[TENativeLibsLoader.LoadStatus.NOT_LOAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.StatusKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TENativeLibsLoader.LoadStatus.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.uti.StatusKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TENativeLibsLoader.LoadStatus.LOADED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.uti.StatusKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
