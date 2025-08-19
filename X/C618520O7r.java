package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618520O7r implements IAccountUserService.IAccountUserChangeListener {
    public final InterfaceC618530O7s a;
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "ECHostUser.AccountUserChangeListener";
    }

    public C618520O7r(InterfaceC618530O7s interfaceC618530O7s) {
        this.a = interfaceC618530O7s;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        String uid;
        this.b.postValue(Boolean.TRUE);
        InterfaceC618530O7s interfaceC618530O7s = this.a;
        if (interfaceC618530O7s != null) {
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            interfaceC618530O7s.LIZIZ(uid);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.b.postValue(Boolean.FALSE);
        InterfaceC618530O7s interfaceC618530O7s = this.a;
        if (interfaceC618530O7s != null) {
            interfaceC618530O7s.LIZJ(user.getUid());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        this.b.postValue(Boolean.TRUE);
        InterfaceC618530O7s interfaceC618530O7s = this.a;
        if (interfaceC618530O7s != null) {
            interfaceC618530O7s.LIZ(newUser.getUid());
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        this.b.postValue(Boolean.TRUE);
        InterfaceC618530O7s interfaceC618530O7s = this.a;
        if (interfaceC618530O7s != null) {
            interfaceC618530O7s.LIZLLL(oldUser.getUid(), newUser.getUid());
        }
    }
}
