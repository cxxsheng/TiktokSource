package X;

import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10mW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19388510mW implements IAccountService.ILoginOrLogoutListener, InterfaceC19388710mY {
    public final InterfaceC19388710mY a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "AccountUserChangeListenerProxy";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        this.a.onAccountResult(i, z, i2, user);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AccountUserChangeListenerProxyKt$unwrap$LoginOrLogoutListenerInternal:%s", this.a);
    }

    public C19388510mW(InterfaceC19388710mY real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19388510mW)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C19388510mW) obj).a}, new Object[]{this.a});
    }
}
