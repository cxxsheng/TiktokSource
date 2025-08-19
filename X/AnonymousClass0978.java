package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.share.IMShareApi;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import java.util.List;

/* renamed from: X.0978, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0978 {
    public static final IMShareApi LIZ = (IMShareApi) PlatformAbility.LIZIZ.getNetwork().LJFF(IMShareApi.class, Constants.LIZ);

    public static void LIZ(List<C1845030y0I> list) {
        try {
            LIZ.reportRecentShare(new C2002507m8(list)).get();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.ims30", "rrec5sh", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LIZIZ(O.C("reportRecentShare exception ", e.getMessage()));
        }
    }
}
