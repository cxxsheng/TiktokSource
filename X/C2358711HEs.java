package X;

import com.bytedance.caijing.sdk.infra.base.api.phone.OnAuthTokenResult;
import com.bytedance.caijing.sdk.infra.base.api.phone.OnMaskedPhoneResult;
import com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.TelecomCarrierService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358711HEs implements PhoneCarrierService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService
    public final String getCurrentPhoneCarrier() {
        C02YY c02yyCarrierService;
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (c02yyCarrierService = iAccountServiceLIZLLL.carrierService()) != null) {
            return ((TelecomCarrierService) c02yyCarrierService).LIZIZ();
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService
    public final void getAuthToken(final OnAuthTokenResult callback) {
        C02YY c02yyCarrierService;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (c02yyCarrierService = iAccountServiceLIZLLL.carrierService()) != null) {
            ((TelecomCarrierService) c02yyCarrierService).LIZ(new InterfaceC2358611HEi() { // from class: X.1HEt
                @Override // X.InterfaceC2358611HEi
                public final void onResult(String str, String str2, String str3, String str4, String str5) {
                    callback.onResult(str, str2, str3, str4, str5);
                }
            });
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.phone.PhoneCarrierService
    public final void getMaskedPhoneInfo(final OnMaskedPhoneResult callback) {
        C02YY c02yyCarrierService;
        Intrinsics.checkNotNullParameter(callback, "callback");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null && (c02yyCarrierService = iAccountServiceLIZLLL.carrierService()) != null) {
            ((TelecomCarrierService) c02yyCarrierService).LIZJ(new InterfaceC2358681HEp() { // from class: X.1HEu
                @Override // X.InterfaceC2358681HEp
                public final void onResult(String str, String str2, String str3) {
                    callback.onResult(str, str2, str3);
                }
            });
        }
    }
}
