package X;

import O.O;
import android.os.StatFs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;

/* renamed from: X.07WX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07WX {
    public static final /* synthetic */ int LIZ = 0;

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
        extraInfo.setHashTokenValue(-1166582742);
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

    public static long LIZIZ(Function1 function1) {
        try {
            StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
            return statFs.getBlockSizeLong() * LIZ(statFs);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.ut.dev21", "gavasto2spa2", "java/lang/Exception", ProfileManager.VERSION);
            C1EWE.LIZIZ(6, "DeviceInfoUtil", O.C("getAvailableStorageSpace, error = ", e.getMessage()));
            if (function1 != null) {
                function1.invoke(e);
                return -1L;
            }
            return -1L;
        }
    }
}
