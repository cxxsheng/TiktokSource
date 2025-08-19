package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.ROTATE_DEGREE;

/* renamed from: X.0Rxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final /* synthetic */ class C717170Rxw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ROTATE_DEGREE.values().length];
        try {
            iArr[ROTATE_DEGREE.ROTATE_90.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.eco1.i.edi.pre2.ECommerceIMMultiEditDataExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ROTATE_DEGREE.ROTATE_180.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.eco1.i.edi.pre2.ECommerceIMMultiEditDataExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ROTATE_DEGREE.ROTATE_270.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.eco1.i.edi.pre2.ECommerceIMMultiEditDataExtKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
