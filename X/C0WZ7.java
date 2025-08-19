package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;

/* renamed from: X.0WZ7, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0WZ7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AlbumPageStatus.values().length];
        try {
            iArr[AlbumPageStatus.LOOK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.fra.PoiAlbumContainerFragment$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AlbumPageStatus.ERROR_REPORT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.pho28.fra.PoiAlbumContainerFragment$initListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
