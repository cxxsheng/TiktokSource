package X;

import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ze5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908140ze5 {
    public static void LIZ(DitoDataCenter ditoDataCenter, String key, String str) {
        Intrinsics.checkNotNullParameter(ditoDataCenter, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", key);
                jSONObject.put("value", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.plu.dit29", "ufppro1", "org/json/JSONException", ProfileManager.VERSION);
                Dito dito = Dito.LIZ;
                Intrinsics.checkNotNullParameter(dito, "<this>");
                InterfaceC1912690zlQ interfaceC1912690zlQLIZLLL = C1912680zlP.LIZLLL(dito);
                if (interfaceC1912690zlQLIZLLL != null) {
                    interfaceC1912690zlQLIZLLL.LIZIZ();
                    C1507350pDe c1507350pDe = C1507350pDe.LIZ;
                    if (c1507350pDe != null) {
                        c1507350pDe.LIZJ(e);
                    }
                }
            }
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                ditoDataCenter.LJJJJZI(1, "dito_fps_update_property").setValue(jSONObject);
            } else {
                ditoDataCenter.LJJJJZI(1, "dito_fps_update_property").postValue(jSONObject);
            }
        }
    }
}
