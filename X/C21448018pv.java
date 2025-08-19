package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus;

/* renamed from: X.18pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21448018pv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConcurrentUploadConstants$ConsumeStatus.values().length];
        try {
            iArr[ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.ConcurrentUploadByFile$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConcurrentUploadConstants$ConsumeStatus.CONSUME_END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.ConcurrentUploadByFile$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.ConcurrentUploadByFile$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
