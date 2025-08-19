package com.bytedance.android.live.browser.gecko;

import X.C461001k5;
import X.InterfaceC1429040nBL;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;

@GeckoRegister(boeAccessKey = "68f927652a5370ec9f4ae1dbaf56fd85", prodAccessKey = "5fb33cde3ebff01c8433ddc22aac0816", testAccessKey = "36723dc3e85a23e701d1697d57de07ed")
/* loaded from: classes26.dex */
public final class SaaSGeckoAppRegister implements IGeckoRegister {
    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        final int iLIZ = C461001k5.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (iLIZ > 0) {
            linkedHashMap.put("ecomSaaSVersion", new OptionCheckUpdateParams.CustomValue() { // from class: X.0q4o
                @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
                public final Object getValue() {
                    return Integer.valueOf(iLIZ);
                }
            });
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        String strN2;
        InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
        if (interfaceC1429040nBL == null || (strN2 = interfaceC1429040nBL.N2()) == null || strN2.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(GeckoGlobalManager.inst().getContext()).getAbsolutePath());
            sb.append(File.separator);
            sb.append("offlineX");
            return StringBuilderCache.release(sb);
        }
        return strN2;
    }
}
