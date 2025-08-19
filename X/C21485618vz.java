package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.model.parser.ParserType;

/* renamed from: X.18vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21485618vz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ParserType.values().length];
        try {
            iArr[ParserType.RAW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.mo.par.AdParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ParserType.DYNAMIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.exc.mo.par.AdParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ParserType.ONE_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.exc.mo.par.AdParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
