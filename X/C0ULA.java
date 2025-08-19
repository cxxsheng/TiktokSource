package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.components.video.model.MediaAlignPosition;

/* renamed from: X.0ULA, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MediaAlignPosition.values().length];
        try {
            iArr[MediaAlignPosition.LEFT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.com7.vi.pre.VideoAlignPositionPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MediaAlignPosition.RIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.com7.vi.pre.VideoAlignPositionPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
