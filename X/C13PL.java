package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.cache.ICacheManager;

/* renamed from: X.13PL, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C13PL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ICacheManager.CacheMode.values().length];
        try {
            iArr[ICacheManager.CacheMode.FromMemory.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.ca.CacheManagerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICacheManager.CacheMode.FromDisk.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.pla3.ca.CacheManagerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ICacheManager.CacheMode.FirstMemoryThenDisk.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.pla3.ca.CacheManagerV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
