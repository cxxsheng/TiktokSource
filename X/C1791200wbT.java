package X;

import com.bytedance.android.gamecp.base.core.service.depend.GameRelatePackageSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1791200wbT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameRelatePackageSource.values().length];
        try {
            iArr[GameRelatePackageSource.IN_PROMOTE_ICON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.uti.GameRelatedPkgInfoUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameRelatePackageSource.OUT_PROMOTE_ICON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.do.uti.GameRelatedPkgInfoUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameRelatePackageSource.VIDEO_ANCHOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.do.uti.GameRelatedPkgInfoUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameRelatePackageSource.PROMOTE_DETAIL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.g.bu.do.uti.GameRelatedPkgInfoUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameRelatePackageSource.CLOUD_GAME.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.g.bu.do.uti.GameRelatedPkgInfoUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
