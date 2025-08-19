package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YGW, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YGW {
    @JvmStatic
    public static final void LIZ(Context context, User user, String str, Bundle bundle) {
        if (context != null && user != null) {
            String requestId = user.getRequestId();
            String str2 = "";
            if (requestId == null) {
                requestId = "";
            }
            String uid = user.getUid();
            if (uid != null) {
                str2 = uid;
            }
            C930890aDs.LJIILIIL(context, 1, str2, user.roomId, C930890aDs.LIZIZ(str, "head", requestId));
            C923160a1P c923160a1P = new C923160a1P(context, user);
            AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
            abstractC922680a0d.LJ = str;
            abstractC922680a0d.LJFF = "others_photo";
            abstractC922680a0d.LJIIIZ = str;
            if (bundle != null) {
                abstractC922680a0d.LJII = bundle;
            }
            LiveOuterService.LLLLLLIL().LJJLIL();
            C620150ODy.LIZ.LIZJ(c923160a1P);
        }
    }
}
