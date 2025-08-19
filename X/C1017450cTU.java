package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pythia.PythiaPerfLevel;

/* renamed from: X.0cTU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public /* synthetic */ class C1017450cTU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PythiaPerfLevel.values().length];
        try {
            iArr[PythiaPerfLevel.INSTANT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pyt.PythiaHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PythiaPerfLevel.RECENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pyt.PythiaHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PythiaPerfLevel.STABLE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pyt.PythiaHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
