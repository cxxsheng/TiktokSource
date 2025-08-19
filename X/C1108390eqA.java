package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;

/* renamed from: X.0eqA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1108390eqA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LaunchMode.values().length];
        try {
            iArr[LaunchMode.MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug.CoinStrategyParamsServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
