package com.bytedance.android.ec.core.gecko;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.gecko.ECGeckoRegister;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.annotation.GeckoRegister;
import com.bytedance.geckox.settings.IGeckoRegister;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

@GeckoRegister(boeAccessKey = "c72b7611fbad48bc66a0c8814f20530d", prodAccessKey = "11f41d655db1c7dd83e5c59c5122ca5e", testAccessKey = "67f5c8c81d6fd7f0cf930563f4b520cc")
/* loaded from: classes26.dex */
public class ECGeckoRegister implements IGeckoRegister {
    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public final Map<String, OptionCheckUpdateParams.CustomValue> registerCustomParams() {
        HashMap map = new HashMap();
        map.put("business_version", new OptionCheckUpdateParams.CustomValue() { // from class: X.0qcC
            @Override // com.bytedance.geckox.OptionCheckUpdateParams.CustomValue
            public final Object getValue() {
                return ECGeckoRegister.LIZ();
            }
        });
        return map;
    }

    public static String LIZ() {
        String strC = "1.0.0";
        try {
            String string = Integer.toString(39600);
            int length = string.length();
            if (length >= 5) {
                int i = length - 4;
                String strSubstring = string.substring(0, i);
                int i2 = length - 3;
                String strSubstring2 = string.substring(i, i2);
                String strSubstring3 = string.substring(i2, length - 2);
                new StringBuilder();
                strC = O.C(strSubstring, ".", strSubstring2, ".", strSubstring3);
                return strC;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ge.ecg6", "gecve", "java/lang/Exception", ProfileManager.VERSION);
        }
        return strC;
    }

    @Override // com.bytedance.geckox.settings.IGeckoRegister
    public final String registerRootDir(Context context) {
        return new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "offlineX").getAbsolutePath();
    }
}
