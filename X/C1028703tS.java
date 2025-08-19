package X;

import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1028703tS implements IAccountService.ILoginOrLogoutListener {
    public final Function4<Integer, Boolean, Integer, User, Unit> a;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "TeenLoginLogoutListener";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1028703tS(Function4<? super Integer, ? super Boolean, ? super Integer, ? super User, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        this.a.invoke(Integer.valueOf(i), Boolean.valueOf(z), Integer.valueOf(i2), user);
    }
}
