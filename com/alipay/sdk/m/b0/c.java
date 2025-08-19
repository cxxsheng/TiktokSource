package com.alipay.sdk.m.b0;

import com.GlobalProxyLancet;
import java.io.File;

/* loaded from: classes3.dex */
public final class c {
    public static String a(String str) {
        try {
            if (!a()) {
                return null;
            }
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath(), str);
            if (!file.exists()) {
                return null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            return "";
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a() {
        String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
        if (strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState == null || strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState.length() <= 0) {
            return false;
        }
        return (strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState.equals("mounted") || strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState.equals("mounted_ro")) && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory() != null;
    }
}
