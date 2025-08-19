package X;

import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19614411hr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GamePlatformType.values().length];
        try {
            iArr[GamePlatformType.MINI_GAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.tit.mi.TitleMiniGameButtonWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GamePlatformType.MINI_PLAY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.gam2.com3.tit.mi.TitleMiniGameButtonWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
