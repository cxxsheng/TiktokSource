package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.ugc.android.editor.core.EditorCoreInitializer;
import com.ss.ugc.android.editor.core.monitor.MonitorState;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0SLL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SLL implements InvocationHandler {
    public final Object a;
    public final Gson b;

    public C0SLL(Object target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.a = target;
        EditorCoreInitializer.LIZIZ.getValue().getClass();
        this.b = new Gson();
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws JSONException {
        Object[] objArr2;
        MonitorState monitorState = MonitorState.OK;
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
        long jCurrentTimeMillis = 0;
        try {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (method != null) {
                Object obj2 = this.a;
                if (objArr == null) {
                    objArr2 = new Object[0];
                } else {
                    objArr2 = objArr;
                }
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, Arrays.copyOf(objArr2, objArr2.length));
            }
            jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
            C721270SAw.LIZIZ("DynamicProxy", "invoke-->after, costMills = " + jCurrentTimeMillis);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ed.co.pro15.dyn34", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C721270SAw.LIZ.getClass();
            MonitorState monitorState2 = MonitorState.OK;
        }
        if (method != null) {
            JSONObject jSONObject = new JSONObject();
            if (objArr != null) {
                jSONObject.put("parameters", GsonProtectorUtils.toJson(this.b, objArr));
            }
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                jSONObject.put("return_value", GsonProtectorUtils.toJson(this.b, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke));
            }
            jSONObject.put("elapsed_time", jCurrentTimeMillis);
        }
        return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
    }
}
