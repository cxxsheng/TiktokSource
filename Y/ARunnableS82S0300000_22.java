package Y;

import X.C04YW;
import X.C1621630sBy;
import X.C1885700z3t;
import X.C904680ZUh;
import X.C918050ZtA;
import X.C936980aNh;
import X.C937400aON;
import X.InterfaceC936920aNb;
import X.InterfaceC936930aNc;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.request.ImageRequest;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ARunnableS82S0300000_22 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, JSONException, IllegalArgumentException, InvocationTargetException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS82S0300000_22 aRunnableS82S0300000_22) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C904680ZUh c904680ZUh = (C904680ZUh) aRunnableS82S0300000_22.l0;
        Method method = (Method) aRunnableS82S0300000_22.l1;
        Object[] objArr = (Object[]) aRunnableS82S0300000_22.l2;
        c904680ZUh.getClass();
        try {
            String name = method.getName();
            if ("positionChanged".equals(name)) {
                C904680ZUh.LJIJ.invoke(c904680ZUh.LIZ, objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            if ("positionLost".equals(name)) {
                C904680ZUh.LJIJI.invoke(c904680ZUh.LIZ, objArr[0]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.pre2.sur.sur3", "lam49poschalis12", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$1(ARunnableS82S0300000_22 aRunnableS82S0300000_22) throws JSONException {
        Throwable th = (Throwable) aRunnableS82S0300000_22.l0;
        ImageRequest imageRequest = (ImageRequest) aRunnableS82S0300000_22.l1;
        InterfaceC936920aNb interfaceC936920aNb = (InterfaceC936920aNb) aRunnableS82S0300000_22.l2;
        Context contextLJI = C1621630sBy.LJI();
        if (NetworkUtils.LJ(contextLJI)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errorDesc", th.toString());
                jSONObject.put("url", imageRequest.getSourceUri());
                InterfaceC936930aNc interfaceC936930aNc = (InterfaceC936930aNc) C937400aON.LIZ(InterfaceC936930aNc.class);
                if (interfaceC936930aNc != null) {
                    jSONObject.put("userId", interfaceC936930aNc.get());
                }
                jSONObject.put("networkType", NetworkUtils.LIZ(contextLJI, C1885700z3t.LIZLLL));
                interfaceC936920aNb.monitorCommonLog("hotsoon_image_load_log", "image_error", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.fre.ima27", "lamrefai14", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            interfaceC936920aNb.monitorStatusRate("hotsoon_image_load_error_rate", 1, jSONObject);
            String string = imageRequest.getSourceUri().toString();
            String string2 = th.toString();
            boolean z = !C918050ZtA.LIZ.getValue().LIZ;
            HashMap map = new HashMap();
            map.put("url", string);
            map.put("error_msg", string2);
            map.put("load_duration", -1);
            map.put("cache_key_with_host", Boolean.valueOf(z));
            InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
            if (interfaceC936920aNbLJIIIZ != null) {
                interfaceC936920aNbLJIIIZ.monitorStatusAndDuration("ttlive_image_load_status_all", 1, C04YW.LIZ(0L), new JSONObject(map));
                interfaceC936920aNbLJIIIZ.monitorStatusAndDuration("ttlive_image_load_status_error", 1, C04YW.LIZ(0L), new JSONObject(map));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ImageLoadFail, url=");
                sb.append(string);
                sb.append(", msg=");
                sb.append(string2);
                ALogger.e("LiveImageMonitor", StringBuilderCache.release(sb));
            }
        }
    }

    public ARunnableS82S0300000_22(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
