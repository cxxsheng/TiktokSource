package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.SimpleCacheType;

/* renamed from: X.0UJL, reason: invalid class name */
/* loaded from: classes13.dex */
public final /* synthetic */ class C0UJL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SimpleCacheType.values().length];
        try {
            iArr[SimpleCacheType.STATIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.SimpleCacheManagerKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SimpleCacheType.KEVA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.ut.SimpleCacheManagerKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
