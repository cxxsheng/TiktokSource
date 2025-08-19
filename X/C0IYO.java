package X;

import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IYO, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0IYO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MiniAppBaseBundleManager.OptType.values().length];
        try {
            iArr[MiniAppBaseBundleManager.OptType.FIX_VERSION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.bas3.MiniAppBaseBundleManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MiniAppBaseBundleManager.OptType.FIX_VERSION_AFTER_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.bas3.MiniAppBaseBundleManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MiniAppBaseBundleManager.OptType.MULTI_VERSION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.bas3.MiniAppBaseBundleManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
