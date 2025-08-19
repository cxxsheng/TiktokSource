package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.preview.DisplayStatus;

/* renamed from: X.0QVI, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0QVI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DisplayStatus.values().length];
        try {
            iArr[DisplayStatus.FILE_DELETED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.pre2.PreviewLivePhotoScene$onActivityCreated$1$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
