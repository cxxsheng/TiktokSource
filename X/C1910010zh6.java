package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.LinearOrientation;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1910010zh6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LinearOrientation.values().length];
        try {
            iArr[LinearOrientation.ORIENTATION_BOTTOM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_RIGHT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_LEFT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_RIGHT_BOTTOM.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_RIGHT_TOP.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_LEFT_BOTTOM.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LinearOrientation.ORIENTATION_LEFT_TOP.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.ie.u.aw.dit.ut.DitoStyleParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
