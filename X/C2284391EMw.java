package X;

import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1EMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public /* synthetic */ class C2284391EMw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BaseFeedRepository.ApiDataStatus.values().length];
        try {
            iArr[BaseFeedRepository.ApiDataStatus.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.LiveDrawerDurationHelper$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BaseFeedRepository.ApiDataStatus.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.f.LiveDrawerDurationHelper$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
