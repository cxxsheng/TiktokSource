package X;

import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1452440nn5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Command.values().length];
        try {
            iArr[Command.CMD_LINK_MIC_MSG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.wi.LiveGameLinkMicFloatWindow$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
