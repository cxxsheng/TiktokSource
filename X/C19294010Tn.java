package X;

import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* renamed from: X.10Tn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final /* synthetic */ class C19294010Tn implements InterfaceC19294610Tt {
    public final /* synthetic */ List LIZ;
    public final /* synthetic */ User LIZIZ;

    public /* synthetic */ C19294010Tn(List list, User user) {
        this.LIZ = list;
        this.LIZIZ = user;
    }

    public final boolean LIZ(int i, boolean z) {
        List list = this.LIZ;
        User user = this.LIZIZ;
        if ((list != null && list.contains(Integer.valueOf(i))) || z) {
            return false;
        }
        C192369107o.LIZ(user, "home");
        return true;
    }
}
