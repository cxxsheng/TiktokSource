package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;

/* renamed from: X.0Qya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C692090Qya {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePhotoState.values().length];
        try {
            iArr[LivePhotoState.PRE_RECORDING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv219.StopPreRecordBeforePhoto$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
