package X;

import bolts.Task;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C115T implements IAccountUserService.IAccountUserChangeListener {
    public static final C115T a = new C115T();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "LocalBasicUserAccountObserver";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        Task.callInBackground(new Callable() { // from class: X.115S
            @Override // java.util.concurrent.Callable
            public final Object call() {
                synchronized (LocalBasicUserStorage.LIZ) {
                    LocalBasicUserStorage.LJFF().clear();
                }
                C1787890wW8.LIZ.LIZ();
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Task.callInBackground(new Callable() { // from class: X.115U
            @Override // java.util.concurrent.Callable
            public final Object call() {
                synchronized (LocalBasicUserStorage.LIZ) {
                    LocalBasicUserStorage.LJFF().clear();
                }
                C1787890wW8.LIZ.LIZ();
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Task.callInBackground(new Callable() { // from class: X.115V
            @Override // java.util.concurrent.Callable
            public final Object call() {
                synchronized (LocalBasicUserStorage.LIZ) {
                    LocalBasicUserStorage.LJFF().clear();
                }
                C1787890wW8.LIZ.LIZ();
                return Unit.INSTANCE;
            }
        });
    }
}
