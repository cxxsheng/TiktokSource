package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.preload.refactor.CacheVideoMethod;

/* renamed from: X.0UMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C775160UMd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CacheVideoMethod.values().length];
        try {
            iArr[CacheVideoMethod.FROM_VIDEO_CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pre1.re.FamiliarDownloaderCache$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CacheVideoMethod.DOWNLOAD_VIDEO_URL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pre1.re.FamiliarDownloaderCache$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
