package com.bytedance.android.livesdk.gecko.offline;

import X.C442650HHg;
import X.InterfaceC1429040nBL;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.gecko.LiveGeckoConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OnlineConfig {
    public static final OnlineConfig INSTANCE = new OnlineConfig();

    public final String getAccessKey() {
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && iMiddleWareHostContext.isBoe()) {
            return "68f927652a5370ec9f4ae1dbaf56fd85";
        }
        return "5fb33cde3ebff01c8433ddc22aac0816";
    }

    public static String LIZ() {
        String strN2;
        String str;
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir;
        InterfaceC1429040nBL interfaceC1429040nBL = (InterfaceC1429040nBL) ServiceManager.getService(InterfaceC1429040nBL.class);
        String absolutePath = null;
        if (interfaceC1429040nBL != null) {
            strN2 = interfaceC1429040nBL.N2();
        } else {
            strN2 = null;
        }
        if (TextUtils.isEmpty(strN2)) {
            LiveGeckoConfig.LIZ.getClass();
            String value = new SettingKey<String>() { // from class: X.0UnQ
            }.getValue();
            if (TextUtils.isEmpty(value)) {
                if (new SettingKey<Boolean>() { // from class: X.0UnR
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    str = "offlineX/5fb33cde3ebff01c8433ddc22aac0816";
                } else {
                    str = "live_sdk_gecko";
                }
                StringBuilder sb = StringBuilderCache.get();
                Application applicationLIZ = C442650HHg.LIZ();
                if (applicationLIZ != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZ)) != null) {
                    absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
                }
                sb.append(absolutePath);
                sb.append(File.separator);
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNull(value);
            return value;
        }
        Intrinsics.checkNotNull(strN2);
        return strN2;
    }
}
