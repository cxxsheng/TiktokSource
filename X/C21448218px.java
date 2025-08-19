package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$ConsumeStatus;

/* renamed from: X.18px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21448218px {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConcurrentUploadConstants$ConsumeStatus.values().length];
        LIZ = iArr;
        try {
            iArr[ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ConcurrentUploadByFile$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ConcurrentUploadConstants$ConsumeStatus.CONSUME_END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.ConcurrentUploadByFile$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
