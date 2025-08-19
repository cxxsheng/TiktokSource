package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.PixelPlasticAlbumChosenImpl;

/* renamed from: X.0ypk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1876930ypk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PixelPlasticAlbumChosenImpl.DownloadResult.values().length];
        try {
            iArr[PixelPlasticAlbumChosenImpl.DownloadResult.DOWNLOAD_SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.pix.PixelPlasticAlbumChosenImpl$processImageTemplate$1$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PixelPlasticAlbumChosenImpl.DownloadResult.HIT_CACHE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ser1.pix.PixelPlasticAlbumChosenImpl$processImageTemplate$1$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
