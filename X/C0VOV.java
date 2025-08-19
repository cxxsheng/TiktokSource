package X;

import android.util.Pair;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;

/* renamed from: X.0VOV, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VOV implements InterfaceC799200VGp {
    public final C0VTE LIZ() {
        Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.account.service.BaseAccountService$1$1
            public final /* synthetic */ boolean LIZ = true;

            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return !this.LIZ ? 1 : 0;
            }
        });
        return new C0VTE((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second);
    }
}
