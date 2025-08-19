package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.goldbooster_api.popup.LoginActionParams;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fnA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1144970fnA implements InterfaceC1145030fnG {
    public final Context LIZ;
    public final PopupAction LIZIZ;

    public C1144970fnA(Context context, PopupAction action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = context;
        this.LIZIZ = action;
    }

    @Override // X.InterfaceC1145030fnG
    public final void LIZ(final Function1<? super String, Unit> onSuccess, final Function1<? super String, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        if (this.LIZIZ.getType() == 0 && (this.LIZIZ.getParams() instanceof LoginActionParams)) {
            if (AccountProxyService.userService().isLogin()) {
                onSuccess.invoke(this.LIZIZ.getSuccessAction());
                return;
            }
            C1144960fn9 params = this.LIZIZ.getParams();
            Intrinsics.checkNotNull(params, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.LoginActionParams");
            String jumpLoginSource = ((LoginActionParams) params).getJumpLoginSource();
            if (jumpLoginSource == null) {
                jumpLoginSource = "";
            }
            Bundle bundle = new Bundle();
            bundle.putInt("red_packet_login_style", 0);
            AccountProxyService.showLogin(this.LIZ, "click_big_red_packet", jumpLoginSource, bundle, new AccountProxyService.OnLoginCallback() { // from class: X.0fnB
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    onSuccess.invoke(this.LIZIZ.getSuccessAction());
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle2) {
                    onFailed.invoke(this.LIZIZ.getFailAction());
                }
            });
        }
    }
}
