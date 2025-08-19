package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0jcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292400jcx {
    public static final void LIZIZ(JSONObject extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        String strOptString = extra.optString("url", "");
        if (!TextUtils.isEmpty(strOptString)) {
            Intrinsics.checkNotNull(strOptString);
            if (!StringsKt__StringsJVMKt.endsWith$default(strOptString, "jpeg", false, 2, null)) {
                if (StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "/aweme/v", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "/tfe/api/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "/user/info/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "/passport/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) strOptString, (CharSequence) "/ies/speed/", false, 2, (Object) null)) {
                    TerminalMonitor.monitorCommonLog("api_libra", extra);
                }
            }
        }
    }

    public static final void LIZ(JSONObject extra, Object status, Object duration, Object url, Object traceCode) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(traceCode, "traceCode");
        try {
            int intValue = ABManager.getInstance().getIntValue(true, "enable_api_libra", 31744, 0);
            if (intValue > 0) {
                extra.put("libra_id", intValue);
                extra.put("status", status);
                extra.put("duration", duration);
                extra.put("url", url);
                extra.put("trace_code", traceCode);
                LIZIZ(extra);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.api28", "rlib5api", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
