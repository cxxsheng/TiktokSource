package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.preinflate.LiveNitaViewInfo;

/* renamed from: X.0aJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C934280aJL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveNitaViewInfo.values().length];
        try {
            iArr[LiveNitaViewInfo.LIVE_ACTIVITY_LIVE_PLAY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.preinflate.LiveNitaViewInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
