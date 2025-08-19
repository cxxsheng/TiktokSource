package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.repository.ArgusConfigType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524830pfq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ArgusConfigType.values().length];
        try {
            iArr[ArgusConfigType.GLOBAL_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.rep.GeckoConfigFetcherKt$asyncFetchCdnConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ArgusConfigType.CONTAINER_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.rep.GeckoConfigFetcherKt$asyncFetchCdnConfig$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
