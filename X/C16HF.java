package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.16HF, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C16HF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CustomAlbumViewModel.RequestStatus.values().length];
        try {
            iArr[CustomAlbumViewModel.RequestStatus.FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.al.pag.PictureAlbumFragment$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CustomAlbumViewModel.RequestStatus.LOADING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.pd.al.pag.PictureAlbumFragment$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CustomAlbumViewModel.RequestStatus.SUCCESS.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.lo.pd.al.pag.PictureAlbumFragment$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
