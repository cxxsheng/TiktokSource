package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.ugcfeed.data.JumpReqType;

/* renamed from: X.0UIT, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UIT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[JumpReqType.values().length];
        try {
            iArr[JumpReqType.JUMP_NEXT_HOT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.ugcfeed.ext1.NearbyUgcDetailDataExtension$initObservers$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
