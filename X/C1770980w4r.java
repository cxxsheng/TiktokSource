package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;

/* renamed from: X.0w4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1770980w4r {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentCameraRatio.values().length];
        try {
            iArr[MomentCameraRatio.Full.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.sho34.al.MomentAlbumWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
