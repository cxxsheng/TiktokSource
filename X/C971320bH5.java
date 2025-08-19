package X;

import bolts.Task;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C971320bH5 implements IAccountUserService.IAccountUserChangeListener {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "RelationAccountObserver";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        Task.callInBackground(CallableC2255261D8v.a);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Task.callInBackground(CallableC2255261D8v.a);
    }
}
