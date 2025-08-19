package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode;

/* renamed from: X.0M5Q, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0M5Q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Mode.values().length];
        try {
            iArr[Mode.ALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.MixMediaChooseFragment2$setPartContentShow$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Mode.VIDEO_ONLY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.MixMediaChooseFragment2$setPartContentShow$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[Mode.IMAGE_ONLY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.MixMediaChooseFragment2$setPartContentShow$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
