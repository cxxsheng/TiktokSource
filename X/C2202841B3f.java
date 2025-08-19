package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;

/* renamed from: X.1B3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2202841B3f {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MLVideoChannelType.values().length];
        try {
            iArr[MLVideoChannelType.PAD_HISTORY_SECOND_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.com3.ViewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.com3.ViewComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
