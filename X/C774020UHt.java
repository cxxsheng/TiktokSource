package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.slides.model.SlidesClipsType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UHt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774020UHt {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SlidesClipsType.values().length];
        try {
            iArr[SlidesClipsType.CLIPS_REPO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.sli.rep.SlidesClipsRepositoryFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SlidesClipsType.MULTI_BITRATE_REPO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.sli.rep.SlidesClipsRepositoryFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
