package X;

import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0gBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1160320gBv implements InvocationHandler {
    public final /* synthetic */ Object a;

    public C1160320gBv(Object obj) {
        this.a = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, final Method method, final Object[] objArr) {
        if (method == null) {
            return null;
        }
        C1158780g9R c1158780g9R = C1147940frx.LIZ;
        c1158780g9R.getClass();
        if (!C1158780g9R.LJ() && c1158780g9R.LIZJ()) {
            String name = method.getName();
            final boolean z = false;
            if (((HashSet) C1160330gBw.LIZ).contains(name)) {
                c1158780g9R.LIZLLL();
                String name2 = method.getName();
                if (!TextUtils.isEmpty(name2)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("method_name", name2);
                        if (objArr != null && objArr.length > 0) {
                            JSONObject jSONObject2 = new JSONObject();
                            for (int i = 0; i < objArr.length; i++) {
                                try {
                                    jSONObject2.put("method_params" + (i + 1), objArr[i].toString());
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyInitOptimizeHelper", "reportSDKInitEvent", "java/lang/Throwable", ProfileManager.VERSION);
                                    LuckyDogALog.LIZ("LuckyInitOptimizeHelper", th.getMessage(), th);
                                }
                            }
                            jSONObject.put("method_params", jSONObject2);
                        }
                        LuckyDogAppLog.onAppLogEvent("luckydog_sdk_init_reason", jSONObject);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc38.api.man.LuckyInitOptimizeHelper", "reportSDKInitEvent", "java/lang/Throwable", ProfileManager.VERSION);
                        LuckyDogALog.LIZ("LuckyInitOptimizeHelper", th2.getMessage(), th2);
                    }
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
            }
            if (((HashSet) C1160330gBw.LIZIZ).contains(name)) {
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    z = true;
                }
                InterfaceC1159900gBF interfaceC1159900gBF = new InterfaceC1159900gBF() { // from class: X.0gBx
                    @Override // X.InterfaceC1159900gBF
                    public final boolean LIZ() {
                        return z;
                    }

                    @Override // X.InterfaceC1159900gBF
                    public final void onInit() {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.LIZLLL.a, objArr);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.luc38.api.man.LuckyInitOptimizeHelper$1$1", "oin", "java/lang/Throwable", ProfileManager.VERSION);
                            th3.getMessage();
                        }
                    }
                };
                if (!TextUtils.isEmpty(name)) {
                    if (!C1158780g9R.LJ()) {
                        ((ConcurrentHashMap) c1158780g9R.LIZJ).put(name, interfaceC1159900gBF);
                    } else {
                        interfaceC1159900gBF.onInit();
                        return null;
                    }
                }
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this.a, objArr);
    }
}
