package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.15e4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20610115e4 {
    public InterfaceC1485590oeY LIZ;

    @Subscribe
    public void onEvent(FollowStatus followStatus) {
        if (this.LIZ != null && followStatus != null) {
            C1485210odw c1485210odw = new C1485210odw();
            c1485210odw.LJFF = followStatus.getFollowStatus();
            String userId = followStatus.getUserId();
            if (userId != null) {
                try {
                    UserIdCompat userIdCompat = UserIdCompat.CC.userIdCompat(userId, userId);
                    c1485210odw.LIZ = userIdCompat.getAwemeUserId();
                    c1485210odw.LIZIZ = userIdCompat.getOpenUserId();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.liv353", "oe", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.LIZ.LIZ(c1485210odw);
        }
    }

    @Subscribe
    public void onEvent(C928630aAE c928630aAE) {
        if (this.LIZ != null && (c928630aAE.LIZIZ instanceof User)) {
            C1485210odw c1485210odw = new C1485210odw();
            c1485210odw.LJFF = c928630aAE.LIZ;
            String uid = ((User) c928630aAE.LIZIZ).getUid();
            if (uid != null) {
                UserIdCompat userIdCompat = UserIdCompat.CC.userIdCompat(uid, uid);
                c1485210odw.LIZ = userIdCompat.getAwemeUserId();
                c1485210odw.LIZIZ = userIdCompat.getOpenUserId();
            }
            this.LIZ.LIZ(c1485210odw);
        }
    }
}
