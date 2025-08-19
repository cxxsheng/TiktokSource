package X;

import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.108n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192394108n {
    public InterfaceC1920090zxM LIZ;

    @Subscribe
    public final void onEvent(FollowStatus followStatus) {
        if (this.LIZ != null && followStatus != null) {
            String userId = followStatus.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
            C1920080zxL c1920080zxL = new C1920080zxL(userId, followStatus.getFollowStatus());
            InterfaceC1920090zxM interfaceC1920090zxM = this.LIZ;
            if (interfaceC1920090zxM != null) {
                interfaceC1920090zxM.LIZ(c1920080zxL);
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
                C1920080zxL c1920080zxL = new C1920080zxL(uid, event.LIZ);
                InterfaceC1920090zxM interfaceC1920090zxM = this.LIZ;
                if (interfaceC1920090zxM != null) {
                    interfaceC1920090zxM.LIZ(c1920080zxL);
                }
            }
        }
    }
}
