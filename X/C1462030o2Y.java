package X;

import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0o2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1462030o2Y {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XplayScene.values().length];
        try {
            iArr[XplayScene.Video.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.XplaySceneConfigurator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XplayScene.TalkRoom.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.xpl.XplaySceneConfigurator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XplayScene.RevenueLink.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.xpl.XplaySceneConfigurator$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
