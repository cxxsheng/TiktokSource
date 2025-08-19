package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* renamed from: X.0I5I, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5I implements C0I5Y<C0I5W> {
    public final /* synthetic */ InterfaceC464760I4h LIZ;
    public final /* synthetic */ C0I5H LIZIZ;

    public final void LIZ(Object obj) {
        C0I5W c0i5w = (C0I5W) obj;
        if (c0i5w != null) {
            Integer num = c0i5w.LIZ;
            Integer num2 = InterfaceC444840HPr.LIZ;
            if (Objects.equals(num, num2) && !TextUtils.isEmpty(c0i5w.LIZIZ)) {
                C0I5J c0i5j = this.LIZIZ.LJII;
                c0i5j.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pseudo# ");
                sb.append("---移动伪码上报请求的线程--- ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
                C0I5O c0i5o = C0I5G.LIZ().LJ;
                c0i5o.getClass();
                c0i5o.LJ = System.currentTimeMillis();
                C0I5U c0i5u = new C0I5U();
                if (Objects.equals(c0i5w.LIZ, num2) && !TextUtils.isEmpty(c0i5w.LIZIZ)) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    HashMap map = new HashMap();
                    try {
                        jSONObject.put("AppID", c0i5j.LIZ.LIZIZ);
                        jSONObject.put("AC", C0HMC.LIZLLL(c0i5j.LIZ.LIZ));
                        jSONObject.put("CarrierCode", C444830HPq.LIZIZ(c0i5j.LIZ.LIZ));
                        jSONObject.put("UserPseudoCode", c0i5w.LIZIZ);
                        jSONObject.put("OS", "android");
                        jSONObject.put("Time", System.currentTimeMillis());
                        jSONObject.put("VersionCode", "0.0.3-rc.10-kite");
                        C0I4Y c0i4y = c0i5j.LIZ.LJIIIIZZ;
                        if (c0i4y != null) {
                            jSONObject.put("DeviceID", c0i4y.getDeviceId());
                            c0i4y.LIZ();
                            jSONObject.put("Province", "");
                        }
                        if (C0HQY.LJ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("pseudo# ");
                            sb2.append("移动伪码上报请求的参数=");
                            sb2.append(jSONObject);
                            C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb2));
                        }
                        jSONObject2.put("data", C0I4V.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8")));
                        C0I4S c0i4sLIZJ = C0I4S.LIZJ();
                        NetworkMethodEnum networkMethodEnum = NetworkMethodEnum.POST;
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        C0HQV c0hqv = c0i4sLIZJ.LIZ;
                        c0hqv.getClass();
                        C0HO1 c0ho1LIZIZ = c0hqv.LIZIZ(new C0HQR("https://relation.zijieapi.com/cross/pseudo_code_wifi", networkMethodEnum, C0HQV.LIZ(), map, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        if (!TextUtils.isEmpty(c0ho1LIZIZ.LIZLLL)) {
                            JSONObject jSONObject3 = new JSONObject(c0ho1LIZIZ.LIZLLL);
                            int iOptInt = jSONObject3.optInt("code");
                            String strOptString = jSONObject3.optString("message");
                            if (iOptInt == 0) {
                                c0i5u.LIZ = num2;
                                C0I5G.LIZ().LJ.LIZIZ = true;
                            }
                            c0i5u.LIZIZ = strOptString;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("pseudo# ");
                        sb3.append("pseudocode上报完成，结果=");
                        sb3.append(c0i5u);
                        C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb3));
                        C0I5O c0i5o2 = C0I5G.LIZ().LJ;
                        c0i5o2.getClass();
                        c0i5o2.LJFF = System.currentTimeMillis();
                        C0I5G.LIZ().LJ.LIZLLL = c0ho1LIZIZ.LIZLLL;
                        C0I5G.LIZ().LJ.LIZLLL();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.pseudo.PseudoCodeHandler", "reportToken", "java/lang/Exception", ProfileManager.VERSION);
                        c0i5u.LIZ = InterfaceC444840HPr.LIZIZ;
                        c0i5u.LIZJ = e;
                        C0I5G.LIZ().LJ.LIZIZ = false;
                        C0I5G.LIZ().LJ.LIZJ = e.getMessage();
                        C0I5O c0i5o3 = C0I5G.LIZ().LJ;
                        c0i5o3.getClass();
                        c0i5o3.LJFF = System.currentTimeMillis();
                        C0I5G.LIZ().LJ.LIZLLL();
                    }
                } else {
                    c0i5u.LIZ = InterfaceC444840HPr.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("tokenResult error:");
                    sb4.append(c0i5w);
                    c0i5u.LIZIZ = StringBuilderCache.release(sb4);
                    C0I5G.LIZ().LJ.LIZIZ = false;
                    C0I5O c0i5o4 = C0I5G.LIZ().LJ;
                    c0i5o4.getClass();
                    c0i5o4.LJFF = System.currentTimeMillis();
                    C0I5G.LIZ().LJ.LIZJ = "token为空，不上报";
                    C0I5G.LIZ().LJ.LIZLLL();
                }
                if (Objects.equals(c0i5u.LIZ, InterfaceC444840HPr.LIZ)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    this.LIZIZ.getClass();
                    sb5.append("pseudo# ");
                    sb5.append("token上报到服务端成功, 回调给Worker...");
                    C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb5));
                    ((C464990I5e) this.LIZ).LIZIZ();
                    return;
                }
                StringBuilder sb6 = StringBuilderCache.get();
                this.LIZIZ.getClass();
                sb6.append("pseudo# ");
                sb6.append("token上报到服务端失败, 回调给Worker...");
                C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb6));
                ((C464990I5e) this.LIZ).LIZ();
                return;
            }
        }
        StringBuilder sb7 = StringBuilderCache.get();
        this.LIZIZ.getClass();
        sb7.append("pseudo# ");
        sb7.append("token获取失败，回调给Worker并开始重试...");
        C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb7));
        ((C464990I5e) this.LIZ).LIZ();
    }

    public C0I5I(C0I5H c0i5h, C464990I5e c464990I5e) {
        this.LIZIZ = c0i5h;
        this.LIZ = c464990I5e;
    }
}
