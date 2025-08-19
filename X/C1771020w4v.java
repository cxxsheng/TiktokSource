package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.camera.MomentCameraRatio;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;

/* renamed from: X.0w4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1771020w4v {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[MomentCameraRatio.values().length];
        try {
            iArr[MomentCameraRatio.One2One.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentCameraRatio.Four2Three.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentCameraRatio.Full.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[PublishMediaType.values().length];
        try {
            iArr2[PublishMediaType.CONTENT_TYPE_SHOOT_PICTURE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PublishMediaType.CONTENT_TYPE_TEXT.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PublishMediaType.CONTENT_TYPE_UPLOAD_SINGLE_PICTURE.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PublishMediaType.CONTENT_TYPE_BRUSH_PICTURE.ordinal()] = 4;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PublishMediaType.CONTENT_TYPE_NORMAL.ordinal()] = 5;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PublishMediaType.CONTENT_TYPE_LOCATION.ordinal()] = 6;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.clo.cam1.ui.imc24.ImPublishView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
