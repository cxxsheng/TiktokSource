package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.JumpReqType;

/* renamed from: X.0UIU, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JumpReqType.values().length];
        try {
            iArr[JumpReqType.JUMP_NEXT_HOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.ui.NearbyUgcDetailHeaderPresenter$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
