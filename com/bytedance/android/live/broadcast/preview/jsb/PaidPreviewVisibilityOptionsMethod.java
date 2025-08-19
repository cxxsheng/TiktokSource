package com.bytedance.android.live.broadcast.preview.jsb;

import X.AbstractC1440810nUK;
import X.C1440800nUJ;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.base.PaidPreviewVisibilityOptionsResultModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS108S0400000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class PaidPreviewVisibilityOptionsMethod extends AbstractC1440810nUK<C1440800nUJ, PaidPreviewVisibilityOptionsResultModel> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        C1440800nUJ params = (C1440800nUJ) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if (currentUser instanceof User) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            User user = (User) currentUser;
            boolean z = true;
            if (user.getSecret() != 1) {
                z = false;
            }
            booleanRef.element = z;
            Disposable disposable = this.a;
            if (disposable != null) {
                disposable.dispose();
            }
            this.a = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().queryUserWithIdExt(user.getIdStr()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS108S0400000_30(booleanRef, this, params, context, 0), 119), new AConsumerS117S0100000_30((Function1) new ALambdaS108S0400000_30(this, params, context, booleanRef, 1), 119));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(X.C1440800nUJ r9, com.bytedance.ies.web.jsbridge2.CallContext r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.jsb.PaidPreviewVisibilityOptionsMethod.LJIIIIZZ(X.0nUJ, com.bytedance.ies.web.jsbridge2.CallContext, boolean):void");
    }
}
