package X;

import com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oAv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1467220oAv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IXplayGameCastService.IGameCastSession.Event.values().length];
        try {
            iArr[IXplayGameCastService.IGameCastSession.Event.CastStarted.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.xpl.singlecast.XplayGameCastAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXplayGameCastService.IGameCastSession.Event.CastStopped.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.xpl.singlecast.XplayGameCastAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXplayGameCastService.IGameCastSession.Event.CastMinimized.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro2.xpl.singlecast.XplayGameCastAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXplayGameCastService.IGameCastSession.Event.CastResumed.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.bro2.xpl.singlecast.XplayGameCastAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IXplayGameCastService.IGameCastSession.Event.ResumeCastClicked.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.bro2.xpl.singlecast.XplayGameCastAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
