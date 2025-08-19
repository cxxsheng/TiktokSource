package com.bytedance.android.gamecp.common.utils;

import X.C826900WPd;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS21S1001000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ToastUtil {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i) {
        Context contextLIZLLL = C826900WPd.LIZLLL();
        if (contextLIZLLL != null) {
            String string = contextLIZLLL.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            LIZIZ(string, 0);
        }
    }

    @JvmStatic
    public static final void LIZIZ(String str, int i) {
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS21S1001000_20(str, i, 0));
            return;
        }
        Context contextLIZLLL = C826900WPd.LIZLLL();
        if (contextLIZLLL != null && !TextUtils.isEmpty(str)) {
            HostProxy.getHostService().getHostAppService().centerToast(contextLIZLLL, str, i);
        }
    }
}
