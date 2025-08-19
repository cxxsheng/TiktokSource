package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.RefreshSource;

/* renamed from: X.1B4H, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1B4H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RefreshSource.values().length];
        try {
            iArr[RefreshSource.CACHE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.dat.BannerInsertProcessorV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RefreshSource.FIRST_REQ.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.new9.dat.BannerInsertProcessorV2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
