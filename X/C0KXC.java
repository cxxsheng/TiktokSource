package X;

import com.bytedance.android.sif.feature.XFileSelectionMethodHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0KXC, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0KXC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XFileSelectionMethodHelper.FeatureType.values().length];
        try {
            iArr[XFileSelectionMethodHelper.FeatureType.PICK_VIDEO_FROM_ALBUM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sif.fea.XFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XFileSelectionMethodHelper.FeatureType.TAKE_VIDEO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sif.fea.XFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XFileSelectionMethodHelper.FeatureType.TAKE_PHOTO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.sif.fea.XFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XFileSelectionMethodHelper.FeatureType.PICK_PHOTO_FROM_ALBUM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.sif.fea.XFileSelectionMethodHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
