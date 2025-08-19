package X;

import android.os.Bundle;
import androidx.core.view.KeyEventDispatcher;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1152, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1152 extends C852090XOa {
    @Override // X.C852090XOa
    public final Bundle LJJJJLI() {
        C0LNI c0lni;
        InterfaceC1296730jjw helper;
        User curUser = AccountProxyService.userService().getCurUser();
        KeyEventDispatcher.Component activity = this.a.LIZ.getActivity();
        if ((activity instanceof C0LNI) && (c0lni = (C0LNI) activity) != null && (helper = c0lni.getHelper()) != null) {
            helper.b();
        }
        Bundle bundle = new Bundle();
        C20701015sj c20701015sj = new C20701015sj();
        c20701015sj.LIZIZ(C10W6.LJII(curUser), "navigation_panel");
        c20701015sj.LIZ(C10W6.LJFF(curUser), C10W6.LJI(curUser), C192374107t.LIZJ(curUser));
        bundle.putSerializable("extra_params", c20701015sj.LIZ);
        return bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1152(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }
}
