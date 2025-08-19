package X;

import com.bytedance.android.window.shop.eventcard.handler.LynxPreferenceHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C613790Nva {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LynxPreferenceHandler.LynxPreferenceOperation.values().length];
        try {
            iArr[LynxPreferenceHandler.LynxPreferenceOperation.GET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.eve18.ha.LynxPreferenceHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxPreferenceHandler.LynxPreferenceOperation.SET.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.eve18.ha.LynxPreferenceHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LynxPreferenceHandler.LynxPreferenceOperation.REMOVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.wi.sho1.eve18.ha.LynxPreferenceHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
