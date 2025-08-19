package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023670cdW {
    public static final Map<String, String> LIZ = new LinkedHashMap();

    static {
        AccountProxyService.get().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0cdV
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "FamiliarAlienCardManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (i != 2 && i != 3) {
                    return;
                }
                Map<String, String> map = C1023670cdW.LIZ;
                ((LinkedHashMap) C1023670cdW.LIZ).clear();
            }
        });
    }

    public static void LIZ(int i, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (!TextUtils.isEmpty(businessId) && i != -1) {
            Map<String, String> map = LIZ;
            if (!map.containsKey(businessId)) {
                map.put(businessId, String.valueOf(i));
            }
        }
    }
}
