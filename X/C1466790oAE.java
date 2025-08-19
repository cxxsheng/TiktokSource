package X;

import com.bytedance.android.live.profit.scoreboard.LinkMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oAE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1466790oAE {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LinkMode.values().length];
        try {
            iArr[LinkMode.TWIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.sco3.ScoreboardExternalServiceFacade$ScoreboardExternalServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
