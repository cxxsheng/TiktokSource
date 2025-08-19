package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03XQ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XQ implements IAccountUserService.IAccountUserChangeListener {
    public final String a;
    public final Function1<User, Unit> b;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C03XQ(String tag, Function1<? super User, Unit> onUpdate) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        this.a = tag;
        this.b = onUpdate;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        if (!Intrinsics.areEqual(newUser.getUid(), AccountProxyService.userService().getCurUserId())) {
            return;
        }
        this.b.invoke(newUser);
    }
}
