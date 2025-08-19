package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HQI, reason: invalid class name */
/* loaded from: classes3.dex */
public /* synthetic */ class C0HQI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FileUtils.ImageType.values().length];
        LIZ = iArr;
        try {
            iArr[FileUtils.ImageType.JPG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ima.BaseImageManager$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[FileUtils.ImageType.PNG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ima.BaseImageManager$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[FileUtils.ImageType.GIF.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.ima.BaseImageManager$4", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
