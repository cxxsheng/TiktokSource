package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.functions.Consumer;
import java.util.List;
import java.util.Map;

/* renamed from: X.02Sx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C634802Sx<T> implements Consumer {
    public final /* synthetic */ List<User> a;

    /* JADX WARN: Multi-variable type inference failed */
    public C634802Sx(List<? extends User> list) {
        this.a = list;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Map map = (Map) obj;
        if (map != null && !map.isEmpty()) {
            for (User user : this.a) {
                try {
                    String uid = user.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    Long l = (Long) map.get(Long.valueOf(Long.parseLong(uid)));
                    if (l == null) {
                        if (user.roomId != 0) {
                            user.roomId = 0L;
                            C941240aUZ.LIZJ(user);
                        }
                    } else if (user.roomId != l.longValue()) {
                        user.roomId = l.longValue();
                        C941240aUZ.LIZJ(user);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec23.se.ProfileRecommendServiceImpl$tryRefreshLiveStatus$1", "accept", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
