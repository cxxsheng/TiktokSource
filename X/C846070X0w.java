package X;

import android.widget.ImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0X0w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C846070X0w {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ImageView.ScaleType.values().length];
        try {
            iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageView.ScaleType.FIT_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageView.ScaleType.FIT_END.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageView.ScaleType.CENTER.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.ad.sd.im.ima.AdImageView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
