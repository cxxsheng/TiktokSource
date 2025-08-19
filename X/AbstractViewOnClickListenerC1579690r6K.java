package X;

import android.view.View;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractViewOnClickListenerC1579690r6K implements InterfaceC1579640r6F, View.OnClickListener, View.OnLongClickListener {
    public final User a;
    public final boolean b;

    public abstract String LJ();

    public abstract boolean LJFF();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strLJ;
        ViewEventTracker.onViewClick(view);
        User user = this.a;
        if (user == null || (strLJ = LJ()) == null) {
            return;
        }
        C1585950rGQ.LIZIZ(user, getId(), strLJ);
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        User user = this.a;
        if (user == null) {
            return false;
        }
        C1585950rGQ.LIZJ(user, getId(), getChannelId());
        return true;
    }

    public AbstractViewOnClickListenerC1579690r6K(User user) {
        String secUid;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        this.a = user;
        String secUid2 = null;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            secUid2 = currentUser.getSecUid();
        }
        this.b = Intrinsics.areEqual(secUid, secUid2);
    }
}
