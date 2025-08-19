package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;

/* renamed from: X.05Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public /* synthetic */ class C1377205Kl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMetadataCacheManager$MediaType.values().length];
        try {
            iArr[IMetadataCacheManager$MediaType.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.ima23.thu1.ImagePublishBigCoverContainer$ImageThumbnailAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMetadataCacheManager$MediaType.LIVEPHOTO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.ima23.thu1.ImagePublishBigCoverContainer$ImageThumbnailAdapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
