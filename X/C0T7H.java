package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;

/* renamed from: X.0T7H, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0T7H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InfiniPackMode.values().length];
        try {
            iArr[InfiniPackMode.SINGLE_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.com.ut.cov.InfiniPublishCoverProducer$mobPackCoverProduceResult$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniPackMode.SINGLE_IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ui.com.ut.cov.InfiniPublishCoverProducer$mobPackCoverProduceResult$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InfiniPackMode.MULTI.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.ui.com.ut.cov.InfiniPublishCoverProducer$mobPackCoverProduceResult$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
