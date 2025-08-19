package X;

import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.kite_device.constants.WorkerStatusEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0I4Z, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I4Z implements InterfaceC444820HPp {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ AbstractC464700I4b LIZIZ;
    public final /* synthetic */ InterfaceC464760I4h LIZJ;
    public final /* synthetic */ C464690I4a LIZLLL;

    public final void LIZ(C444810HPo c444810HPo, WorkerStatusEnum workerStatusEnum) {
        C464710I4c c464710I4c = C0I5G.LIZ().LJII;
        c464710I4c.getClass();
        c464710I4c.LJIIIIZZ = System.currentTimeMillis();
        if (c444810HPo != null && c444810HPo.LIZLLL == InterfaceC444840HPr.LIZ.intValue()) {
            StringBuilder sb = StringBuilderCache.get();
            this.LIZLLL.getClass();
            sb.append("uaid# ");
            sb.append("Worker请求成功，开始上报数据~");
            C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb));
            this.LIZLLL.LJFF = true;
            C0I5G.LIZ().LJII.LJIIJJI = !TextUtils.isEmpty(c444810HPo.LIZJ);
            C464750I4g c464750I4g = this.LIZLLL.LJII;
            String str = this.LIZ;
            String str2 = c444810HPo.LIZJ;
            String strLIZJ = this.LIZIZ.LIZJ();
            String str3 = c444810HPo.LJFF;
            InterfaceC464760I4h interfaceC464760I4h = this.LIZJ;
            c464750I4g.getClass();
            C464710I4c c464710I4c2 = C0I5G.LIZ().LJII;
            c464710I4c2.getClass();
            c464710I4c2.LJIIIZ = System.currentTimeMillis();
            HashMap map = new HashMap();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            try {
                try {
                    String deviceId = "";
                    C0I4Y c0i4y = c464750I4g.LIZ.LJIIIIZZ;
                    if (c0i4y != null) {
                        deviceId = c0i4y.getDeviceId();
                    }
                    jSONObject.put("appid", c464750I4g.LIZ.LIZIZ);
                    jSONObject.put("did", deviceId);
                    jSONObject.put("slot_id", C444830HPq.LIZ());
                    jSONObject3.put("token", str2);
                    jSONObject3.put("carrier", str);
                    jSONObject3.put("vendor", strLIZJ);
                    jSONObject3.put("province", str3);
                    jSONObject.put("token_info", jSONObject3);
                    if (C0HQY.LJ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("uaid# ");
                        sb2.append("UAID# 上报阶段请求参数=");
                        sb2.append(jSONObject);
                        C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb2));
                    }
                    jSONObject2.put("data", C0I4V.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8")));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("uaid# ");
                    sb3.append("UAID# 上报阶段,加密body=");
                    sb3.append(jSONObject2);
                    C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb3));
                    C0I4S c0i4sLIZJ = C0I4S.LIZJ();
                    NetworkMethodEnum networkMethodEnum = NetworkMethodEnum.POST;
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    C0HQV c0hqv = c0i4sLIZJ.LIZ;
                    c0hqv.getClass();
                    C0HO1 c0ho1LIZIZ = c0hqv.LIZIZ(new C0HQR("https://relation.zijieapi.com/uaid/token", networkMethodEnum, C0HQV.LIZ(), map, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    if (c0ho1LIZIZ != null && !TextUtils.isEmpty(c0ho1LIZIZ.LIZLLL)) {
                        JSONObject jSONObject4 = new JSONObject(c0ho1LIZIZ.LIZLLL);
                        int iOptInt = jSONObject4.optInt("code");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("uaid# ");
                        sb4.append("UAID# 解析response成功，code=");
                        sb4.append(iOptInt);
                        C0HQY.LIZLLL("[uaid] ", StringBuilderCache.release(sb4));
                        if (iOptInt == 0) {
                            C0I5G.LIZ().LJII.LJIIL = true;
                            ((C464990I5e) interfaceC464760I4h).LIZIZ();
                        } else {
                            C0I5G.LIZ().LJII.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("uaid# ");
                            sb5.append("UAID# 解析response成功，code!=0,重试");
                            C0HQY.LJFF("[uaid] ", StringBuilderCache.release(sb5));
                            ((C464990I5e) interfaceC464760I4h).LIZ();
                        }
                    } else {
                        StringBuilder sb52 = StringBuilderCache.get();
                        sb52.append("uaid# ");
                        sb52.append("UAID# 解析response成功，code!=0,重试");
                        C0HQY.LJFF("[uaid] ", StringBuilderCache.release(sb52));
                        ((C464990I5e) interfaceC464760I4h).LIZ();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.uaid.UAIDHandler", "handleReportUAID", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("uaid# ");
                    sb6.append("UAID# 上报期间抛出异常，重试");
                    C0HQY.LJFF("[uaid] ", StringBuilderCache.release(sb6));
                    ((C464990I5e) interfaceC464760I4h).LIZ();
                    C464710I4c c464710I4c3 = C0I5G.LIZ().LJII;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("report uaid error:");
                    sb7.append(Log.getStackTraceString(e));
                    c464710I4c3.LJI = StringBuilderCache.release(sb7);
                }
                return;
            } finally {
                C0I5G.LIZ().LJII.LJ();
                C0I5G.LIZ().LJII.LJFF();
                C0I5G.LIZ().LJII.LIZLLL();
            }
        }
        if (workerStatusEnum != null) {
            StringBuilder sb8 = StringBuilderCache.get();
            this.LIZLLL.getClass();
            sb8.append("uaid# ");
            sb8.append("Worker网络状态异常，开启网络监听~");
            C0HQY.LJFF("[worker] ", StringBuilderCache.release(sb8));
            C464690I4a c464690I4a = this.LIZLLL;
            c464690I4a.LJI = workerStatusEnum;
            c464690I4a.LJFF = false;
            ((C464990I5e) this.LIZJ).LIZ();
            if (c444810HPo != null) {
                C0I5G.LIZ().LJII.LJFF = c444810HPo.toString();
            }
            C0I5G.LIZ().LJII.LJFF();
            C0I5G.LIZ().LJII.LIZLLL();
            return;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        this.LIZLLL.getClass();
        sb9.append("uaid# ");
        sb9.append("Worker请求失败，进入重试，结果:");
        sb9.append(c444810HPo);
        C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb9));
        this.LIZLLL.LJFF = true;
        ((C464990I5e) this.LIZJ).LIZ();
        C0I5G.LIZ().LJII.LJFF();
        if (c444810HPo != null) {
            C0I5G.LIZ().LJII.LJFF = c444810HPo.toString();
        }
        C0I5G.LIZ().LJII.LIZLLL();
    }

    public C0I4Z(C464690I4a c464690I4a, String str, AbstractC464700I4b abstractC464700I4b, C464990I5e c464990I5e) {
        this.LIZLLL = c464690I4a;
        this.LIZ = str;
        this.LIZIZ = abstractC464700I4b;
        this.LIZJ = c464990I5e;
    }
}
