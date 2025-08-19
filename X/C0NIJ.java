package X;

import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NIJ, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NIJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ScaleType.values().length];
        try {
            iArr[ScaleType.CENTER_CROP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.sim16.ECVideoViewHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScaleType.FIT_CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.sim16.ECVideoViewHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
