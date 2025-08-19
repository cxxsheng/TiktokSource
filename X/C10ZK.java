package X;

import android.widget.TextView;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ZK, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10ZK extends C10TV {
    public boolean d;
    public User e;
    public final boolean f = !TiktokSkinHelper.isNightMode();
    public boolean g;

    public abstract List<TextView> LJJLJ();

    public void LJJLJLI() {
    }

    public void LJJZ() {
    }

    public void LJJZZIII(User user, FollowStatus followStatus, boolean z) {
    }

    public int LJL() {
        return 0;
    }

    public abstract void LJLI(float f);

    public abstract void LJLIIIL();

    public abstract void LJLIIL(boolean z);

    public abstract boolean canShow();

    @Override // X.C10TV
    public void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.e = user;
        this.d = false;
    }

    @Override // X.C10TV
    public void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.e = user;
        this.d = true;
    }

    public void LJLIL(User user, boolean z) {
        this.e = user;
        this.d = z;
    }
}
