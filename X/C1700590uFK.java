package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;

/* renamed from: X.0uFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1700590uFK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MLVideoChannelType.values().length];
        try {
            iArr[MLVideoChannelType.PAD_LONG_VIDEO_MAIN_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v1.car.recommendUser.PadRecommendUserCardHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
