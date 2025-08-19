package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;

/* renamed from: X.0tn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1683070tn4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DPlayerState.values().length];
        try {
            iArr[DPlayerState.STATE_PAUSED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ly.LongVideoForLynx$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DPlayerState.STATE_COMPLETED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ly.LongVideoForLynx$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DPlayerState.STATE_PLAYING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ly.LongVideoForLynx$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
