package X;

import com.bytedance.android.ec.window.base.shop.screenAdapt.unit.WindowSubunits;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1E7F, reason: invalid class name */
/* loaded from: classes46.dex */
public /* synthetic */ class C1E7F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowSubunits.values().length];
        try {
            iArr[WindowSubunits.PT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSize$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowSubunits.MM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSize$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowSubunits.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSize$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowSubunits.IN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.wi.ba.sho1.scr4.WindowAutoSize$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
