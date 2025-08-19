package X;

import com.ss.android.ugc.aweme.account.business.common.LoginMethodManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.network.UserApi;
import java.util.concurrent.Callable;

/* renamed from: X.0VM2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VM2 implements Callable {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c = false;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        User userLIZIZ = UserApi.LIZIZ(UserApi.LIZJ(this.b, this.a, this.c), this.c, this.b);
        if (userLIZIZ != null) {
            if (this.a) {
                LoginMethodManager loginMethodManager = LoginMethodManager.LIZ;
                String uid = userLIZIZ.getUid();
                loginMethodManager.getClass();
                LoginMethodManager.LJIILIIL(uid);
            }
            userLIZIZ.setUpdateUserFrom(this.b);
        }
        return userLIZIZ;
    }

    public C0VM2(boolean z, String str) {
        this.a = z;
        this.b = str;
    }
}
