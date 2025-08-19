package X;

import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import java.util.Map;

/* renamed from: X.13U1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13U1 {
    public static final Object LIZ = new Object();
    public static IVideoPreloadManager LIZIZ = null;
    public static Map<String, String> LIZJ;

    public static IVideoPreloadManager LIZ() {
        IVideoPreloadManager iVideoPreloadManager = LIZIZ;
        if (iVideoPreloadManager != null) {
            return iVideoPreloadManager;
        }
        synchronized (LIZ) {
            IVideoPreloadManager iVideoPreloadManager2 = LIZIZ;
            if (iVideoPreloadManager2 != null) {
                return iVideoPreloadManager2;
            }
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
            LIZIZ = iVideoPreloadManagerLIZ;
            return iVideoPreloadManagerLIZ;
        }
    }
}
