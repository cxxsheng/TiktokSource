package X;

import android.content.Context;
import android.os.Looper;
import com.oplus.ocs.base.common.CapabilityInfo;
import com.oplus.ocs.base.common.Feature;
import com.oplus.ocs.base.common.api.Api;
import com.oplus.ocs.base.common.api.BaseClient;
import com.oplus.ocs.base.common.api.OplusApi;
import com.oplus.ocs.base.internal.ClientSettings;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1DlF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269301DlF extends OplusApi<Api.ApiOptions.NoOptions, C2269301DlF> {
    public static final List<Feature> LIZ = new ArrayList();
    public static final Api<Api.ApiOptions.NoOptions> LIZIZ = new Api<>("HyperBoostClient.API", new Api.AbstractClientBuilder() { // from class: X.1DlE
        @Override // com.oplus.ocs.base.common.api.Api.AbstractClientBuilder
        public final Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj) {
            return new BaseClient(context, looper) { // from class: X.1DlD
                @Override // com.oplus.ocs.base.common.api.BaseClient
                public final String getClientName() {
                    return "HYPER_BOOST_CLIENT";
                }
            };
        }
    }, new Api.ClientKey());
    public static C2269301DlF LIZJ = null;
    public static InterfaceC20165313oW LIZLLL = null;

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public final int getVersion() {
        return 100001;
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public final boolean hasFeature(String str) {
        return true;
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public final void init() {
    }

    @Override // com.oplus.ocs.base.common.api.OplusApi
    public final void checkAuthResult(CapabilityInfo capabilityInfo) {
        LIZLLL.LIZ(capabilityInfo.getAuthResult());
    }

    public C2269301DlF(Context context, InterfaceC20165313oW interfaceC20165313oW) {
        super(context, LIZIZ, (Api.ApiOptions) null, new ClientSettings(context.getPackageName(), 100001, LIZ));
        LIZLLL = interfaceC20165313oW;
        interfaceC20165313oW.a(context);
        checkCapability();
    }
}
