package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playlet.cinema.common.OperatorType;

/* renamed from: X.1AAL, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AAL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[OperatorType.values().length];
        try {
            iArr[OperatorType.REPLACE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.reducer.ChangePageUIStateReducer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[OperatorType.APPEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.cin.reducer.ChangePageUIStateReducer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
