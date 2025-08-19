package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.livephoto.LivePhotoState;

/* renamed from: X.0QyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C692080QyZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePhotoState.values().length];
        try {
            iArr[LivePhotoState.SWITCHING_TO_LIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv219.PreRecordLivePhotoSuccessEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
