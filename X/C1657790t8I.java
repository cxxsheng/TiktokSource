package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0t8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1657790t8I {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IFeedSlidesPhotosVM.PhotoScaleMoment.values().length];
        try {
            iArr[IFeedSlidesPhotosVM.PhotoScaleMoment.BEFORE_PAUSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.pho.log.AdPhotoFeedLogController$onScaleChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IFeedSlidesPhotosVM.PhotoScaleMoment.AFTER_RESUME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.f.pho.log.AdPhotoFeedLogController$onScaleChangeEvent$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
