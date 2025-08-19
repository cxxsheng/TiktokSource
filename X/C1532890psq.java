package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.PoolResult;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0psq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1532890psq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoolResult.values().length];
        try {
            iArr[PoolResult.FAIL_EXISTS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.br.BulletPreloadBridge$doRealRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoolResult.FAIL_LOAD_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.tem1.im.br.BulletPreloadBridge$doRealRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoolResult.FAIL_INVALID.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.tem1.im.br.BulletPreloadBridge$doRealRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoolResult.FAIL_EXCEPTION.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.tem1.im.br.BulletPreloadBridge$doRealRender$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
