package X;

import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0a9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928420a9t {
    public InterfaceC928430a9u LIZ;

    @Subscribe
    public final void onEvent(FollowStatus followStatus) {
        if (this.LIZ != null && followStatus != null) {
            String userId = followStatus.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
            C928410a9s c928410a9s = new C928410a9s(userId, followStatus.getFollowStatus());
            InterfaceC928430a9u interfaceC928430a9u = this.LIZ;
            if (interfaceC928430a9u != null) {
                interfaceC928430a9u.LIZ(c928410a9s);
            }
        }
    }

    @Subscribe
    public final void onEvent(C928630aAE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZ != null) {
            Object obj = event.LIZIZ;
            if (obj instanceof User) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
                String uid = ((User) obj).getUid();
                if (uid == null) {
                    uid = "";
                }
                C928410a9s c928410a9s = new C928410a9s(uid, event.LIZ);
                InterfaceC928430a9u interfaceC928430a9u = this.LIZ;
                if (interfaceC928430a9u != null) {
                    interfaceC928430a9u.LIZ(c928410a9s);
                }
            }
        }
    }
}
