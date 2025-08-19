package X;

import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0z4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1886300z4r {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ECImageMultiSizeReuseOpt.CacheType.values().length];
        try {
            iArr[ECImageMultiSizeReuseOpt.CacheType.REUSE_CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ima2.ImageExtensionsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ECImageMultiSizeReuseOpt.CacheType.PRELOAD_REUSE_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.co.ima2.ImageExtensionsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
