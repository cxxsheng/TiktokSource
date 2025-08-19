package X;

import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C316720CMx {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RevPkState.values().length];
        try {
            iArr[RevPkState.PK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.w.LinkPkInteractAudienceGuestWidget$timeLeftObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RevPkState.PENAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv93.w.LinkPkInteractAudienceGuestWidget$timeLeftObserver$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
