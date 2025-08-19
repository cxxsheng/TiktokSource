package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGesturesApi;

/* renamed from: X.0Svd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C741220Svd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniGesturesApi.GesturesMode.values().length];
        try {
            iArr[InfiniGesturesApi.GesturesMode.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.ges4.InfiniGesturesComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniGesturesApi.GesturesMode.STICKER_ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.ges4.InfiniGesturesComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniGesturesApi.GesturesMode.DEALER_VIEW_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.ges4.InfiniGesturesComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniGesturesApi.GesturesMode.DISABLE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.ges4.InfiniGesturesComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
