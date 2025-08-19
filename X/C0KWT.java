package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper;

/* renamed from: X.0KWT, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0KWT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BDXFileSelectionMethodHelper.FeatureType.values().length];
        try {
            iArr[BDXFileSelectionMethodHelper.FeatureType.PICK_VIDEO_FROM_ALBUM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.BDXFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BDXFileSelectionMethodHelper.FeatureType.TAKE_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.ut.BDXFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BDXFileSelectionMethodHelper.FeatureType.TAKE_PHOTO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.ut.BDXFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BDXFileSelectionMethodHelper.FeatureType.PICK_PHOTO_FROM_ALBUM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.xb.ut.BDXFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
