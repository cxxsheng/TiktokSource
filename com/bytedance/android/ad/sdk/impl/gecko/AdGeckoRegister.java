package com.bytedance.android.ad.sdk.impl.gecko;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.api.gecko.AdGeckoUtils;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@GeckoRegister(boeAccessKey = "", prodAccessKey = "bcdd42d938cedc2f1ecff19aa408854b", testAccessKey = "fcf08185b444066e937c620e1a0d7beb")
/* loaded from: classes26.dex */
public final class AdGeckoRegister implements IGeckoRegister {
    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        return null;
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public String registerRootDir(Context context) {
        IAppContextDepend iAppContextDepend;
        if (context != null || ((iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null)) != null && (context = iAppContextDepend.getApplicationContext()) != null)) {
            String str = AdGeckoUtils.LIZ;
            String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), AdGeckoUtils.LIZ).getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "File(context.filesDir, ROOT_PATH).absolutePath");
            return absolutePath;
        }
        return "";
    }
}
