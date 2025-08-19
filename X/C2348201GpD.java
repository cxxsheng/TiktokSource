package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture;

/* renamed from: X.1GpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public /* synthetic */ class C2348201GpD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniGeneralGesture.Listener.Direction.values().length];
        try {
            iArr[InfiniGeneralGesture.Listener.Direction.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.ent.InfiniSlideEntranceComponent$gesutre$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniGeneralGesture.Listener.Direction.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.ent.InfiniSlideEntranceComponent$gesutre$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniGeneralGesture.Listener.Direction.TOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.ent.InfiniSlideEntranceComponent$gesutre$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniGeneralGesture.Listener.Direction.BOTTOM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.ef.sli9.re.bu.ent.InfiniSlideEntranceComponent$gesutre$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
