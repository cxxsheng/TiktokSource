package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.pad.Location;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.10MD, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10MD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Location.values().length];
        try {
            iArr[Location.CORNER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.pa.pad1.PadBottomSheetBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Location.BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.pa.pad1.PadBottomSheetBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Location.CENTER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.pa.pad1.PadBottomSheetBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
