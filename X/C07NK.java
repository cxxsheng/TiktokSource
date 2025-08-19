package X;

import android.os.StatFs;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.File;

/* renamed from: X.07NK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NK {
    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-1862857182);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
    }

    public static void LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }
}
