package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.feed.loki.bridges.LokiGetNativeItemMethod;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cTN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1017380cTN extends AbstractC1569050qpA {
    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return "setNativeItem";
    }

    public static boolean LJ(Object obj, String str, String str2) {
        if (str2 != null && obj != null) {
            Keva repo = Keva.getRepo(str);
            if (obj instanceof Boolean) {
                repo.storeBoolean(str2, ((Boolean) obj).booleanValue());
                return true;
            }
            if (obj instanceof String) {
                repo.storeString(str2, (String) obj);
                return true;
            }
            if (obj instanceof Long) {
                repo.storeLong(str2, ((Number) obj).longValue());
                return true;
            }
            if (obj instanceof Integer) {
                repo.storeInt(str2, ((Number) obj).intValue());
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) {
        boolean z;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            String strOptString = params.optString("repo_name");
            String key = JSONObjectProtectorUtils.getString(params, "key");
            if (strOptString == null || strOptString.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Lazy<Keva> lazy = LokiGetNativeItemMethod.LIZJ;
                Intrinsics.checkNotNull(key);
                String string = JSONObjectProtectorUtils.getString(params, "value");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    LokiGetNativeItemMethod.LIZJ.getValue().storeString(key, string);
                    iReturn.onSuccess(null);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.lok.bri.lok18", "sa", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (strOptString != null && strOptString.length() != 0 && LJ(params.opt("value"), strOptString, key)) {
                iReturn.onSuccess(null);
            } else {
                iReturn.onFailed(-1, "");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.f.lok.bri.lok26", "h", "java/lang/Exception", ProfileManager.VERSION);
            iReturn.onFailed(-1, "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
