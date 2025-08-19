package com.bytedance.android.ecom.bcm.track.impl.spi;

import X.C2303171Eym;
import com.bytedance.android.bcm.api.provider.IBcmConfigBusinessProvider;
import com.bytedance.android.ecom.bcm.track.api.provider.EcomDefaultConfigProvider;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class BcmConfigBusinessProviderImpl implements IBcmConfigBusinessProvider {
    public static final BcmConfigBusinessProviderImpl LIZ = new BcmConfigBusinessProviderImpl();

    public static BcmConfigBusinessProviderImpl LIZIZ() {
        return new BcmConfigBusinessProviderImpl();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmConfigBusinessProvider
    public final boolean isLazyOpt() {
        return EcomDefaultConfigProvider.LIZ();
    }

    @Override // com.bytedance.android.bcm.api.provider.IBcmConfigBusinessProvider
    public final Map<String, C2303171Eym> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2303171Eym c2303171Eym = new C2303171Eym();
        c2303171Eym.LIZ = true;
        linkedHashMap.put("ecom_entrance", c2303171Eym);
        C2303171Eym c2303171Eym2 = new C2303171Eym();
        c2303171Eym2.LIZ = true;
        linkedHashMap.put("ecom_sec", c2303171Eym2);
        return linkedHashMap;
    }
}
