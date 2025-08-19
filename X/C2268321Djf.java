package X;

import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Djf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2268321Djf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FormatLiveEvent$FormatCommonEvent.CODE.values().length];
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_SWIPE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.pl.FormatLiveConvContentPlayerLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CLOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.for.l.ri.int1.nocleanscreen.pl.FormatLiveConvContentPlayerLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CALL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.for.l.ri.int1.nocleanscreen.pl.FormatLiveConvContentPlayerLogic$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
