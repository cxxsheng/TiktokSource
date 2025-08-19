package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C642270P1a {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoPipelineType.values().length];
        try {
            iArr[VideoPipelineType.VIDEO_RTC_PUBLISH_PIPELINE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.liv92.km.im.co.vi.CommonVideoManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.liv92.km.im.co.vi.CommonVideoManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
