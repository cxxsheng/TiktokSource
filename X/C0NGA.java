package X;

import com.bytedance.android.ec.host.api.search.MALLSCENE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0NGA, reason: invalid class name */
/* loaded from: classes7.dex */
public /* synthetic */ class C0NGA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MALLSCENE.values().length];
        try {
            iArr[MALLSCENE.MALLSCENE_NATIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MALLSCENE.MALLSCENE_HALF_LYNX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MALLSCENE.MALLSCENE_FULL_NATIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MALLSCENE.MALLSCENE_UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MALLSCENE.MALLSCENE_ORDER_LIST.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MALLSCENE.MALLSCENE_PROFILE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
