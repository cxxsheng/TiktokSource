package X;

import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19388910ma implements IAccountUserService.IAccountUserChangeListener, InterfaceC19389010mb {
    public final InterfaceC19389010mb a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return this.a.getListenerTag();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.onUserInfoUpdate(user, p1);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        this.a.onUserLogin(user);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.a.onUserLogout(p0);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User p0, User p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.a.onUserSwitched(p0, p1);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountUserChangeListenerProxyKt$unwrap$AccountUserChangeListenerInternal:%s", this.a);
    }

    public C19388910ma(InterfaceC19389010mb real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19388910ma)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19388910ma) obj).a}, new Object[]{this.a});
    }
}
