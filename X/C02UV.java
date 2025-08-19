package X;

import android.content.Intent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.ab.link_proxy.UGLinkProxyManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "ug_link_proxy_exposure_experiment")
/* renamed from: X.02UV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02UV {
    @JvmStatic
    public static final boolean LIZ(Intent deeplinkIntent) {
        Intrinsics.checkNotNullParameter(deeplinkIntent, "deeplinkIntent");
        if (!UGLinkProxyManager.LIZIZ(deeplinkIntent)) {
            return false;
        }
        int intValue = ABManager.getInstance().getIntValue(true, "ug_link_proxy_exposure_experiment", 31744, 0);
        ALog.i("UGLinkProxyManager", "UGLinkProxyExperiment isOpen is called, result = " + intValue + '.');
        if (intValue != 1) {
            return false;
        }
        return true;
    }
}
