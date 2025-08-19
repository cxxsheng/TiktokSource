package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11wR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19704811wR {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameStrategyUIStyle.values().length];
        try {
            iArr[GameStrategyUIStyle.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.gam18.str.com3.AudienceGameDetailStrategyWidget$onUpdate$14$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameStrategyUIStyle.EMPTY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.gam18.str.com3.AudienceGameDetailStrategyWidget$onUpdate$14$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameStrategyUIStyle.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.gam18.str.com3.AudienceGameDetailStrategyWidget$onUpdate$14$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
