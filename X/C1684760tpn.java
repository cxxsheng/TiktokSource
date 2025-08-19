package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayerScene;

/* renamed from: X.0tpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1684760tpn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoTranscodePlayerScene.values().length];
        try {
            iArr[VideoTranscodePlayerScene.TRANSCODE_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.tra3.vi.pl.VideoTranscodePlayerScene$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoTranscodePlayerScene.ORIGIN_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.tra3.vi.pl.VideoTranscodePlayerScene$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
