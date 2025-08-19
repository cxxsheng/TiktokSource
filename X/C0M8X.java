package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.repo.QueryMediaTypes;

/* renamed from: X.0M8X, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0M8X {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QueryMediaTypes.values().length];
        try {
            iArr[QueryMediaTypes.OnlyPhotos.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.rep3.MediaRepoManager$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueryMediaTypes.OnlyVideos.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.rep3.MediaRepoManager$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QueryMediaTypes.All.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.al.rep3.MediaRepoManager$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
