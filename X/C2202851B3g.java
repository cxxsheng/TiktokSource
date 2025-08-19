package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;

/* renamed from: X.1B3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2202851B3g {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MLVideoChannelType.values().length];
        try {
            iArr[MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v1.rec68.PadC2Adapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MLVideoChannelType.PAD_HISTORY_SECOND_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.pad1.v1.rec68.PadC2Adapter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
