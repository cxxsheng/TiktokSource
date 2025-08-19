package X;

import O.O;
import android.content.Context;
import android.net.Network;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0I5J, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I5J {
    public final C0HQW LIZ;

    public C0I5J(C0HQW c0hqw) {
        this.LIZ = c0hqw;
    }

    public static void LIZIZ(C0I5V c0i5v, C0HO1 c0ho1, Exception exc) {
        if (c0ho1 != null) {
            try {
                String strOptString = new JSONObject(c0ho1.LIZLLL).optString("sign");
                if (!TextUtils.isEmpty(strOptString)) {
                    c0i5v.LIZIZ = strOptString;
                    c0i5v.LIZ = InterfaceC444840HPr.LIZ;
                    C0I5G.LIZ().LIZJ.LIZIZ = true;
                    C0I5G.LIZ().LIZJ.LIZLLL = strOptString;
                } else {
                    c0i5v.LIZ = InterfaceC444840HPr.LIZIZ;
                    C0I5G.LIZ().LIZJ.LIZIZ = false;
                    C0I5G.LIZ().LIZJ.LIZJ = O.C("签名为空,response=", c0ho1.LIZLLL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.pseudo.PseudoCodeHandler", "handlePseudoCodeSign", "java/lang/Exception", ProfileManager.VERSION);
                c0i5v.LIZ = InterfaceC444840HPr.LIZIZ;
                C0I5G.LIZ().LIZJ.LIZIZ = false;
                C0I5G.LIZ().LIZJ.LIZJ = O.C("解析签名抛出异常=", exc.getMessage());
                return;
            }
        }
        if (exc != null) {
            c0i5v.LIZ = InterfaceC444840HPr.LIZIZ;
            C0I5G.LIZ().LIZJ.LIZIZ = false;
            C0I5G.LIZ().LIZJ.LIZJ = O.C("获取签名抛出异常=", exc.getMessage());
        }
    }

    public final void LIZ(boolean z, C0I5V c0i5v, final C0I5I c0i5i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pseudo# ");
        sb.append("---移动伪码Token请求的线程--- ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb));
        C0I5M c0i5m = C0I5G.LIZ().LIZLLL;
        c0i5m.getClass();
        c0i5m.LJ = System.currentTimeMillis();
        final Map<String, String> map = c0i5v.LIZJ;
        map.put("sign", c0i5v.LIZIZ);
        final String strLIZ = C01XD.LIZ(map);
        if (C0HQY.LJ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pseudo# ");
            sb2.append("移动伪码Token请求的参数=");
            sb2.append("http://wap.cmpassport.com/openapi/wabpGetUseInfo?");
            sb2.append("\n");
            sb2.append(strLIZ);
            C0HQY.LIZ("[worker] ", StringBuilderCache.release(sb2));
        }
        final C0I5W c0i5w = new C0I5W();
        if (!z) {
            try {
                C0HO1 c0ho1LIZ = C0I4S.LIZJ().LIZ(null, map, NetworkMethodEnum.GET, strLIZ);
                LIZJ(c0i5w, c0ho1LIZ, null, c0i5i);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pseudo# ");
                sb3.append("仅蜂窝# Token请求结果=");
                sb3.append(c0ho1LIZ.LIZLLL);
                C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb3));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.pseudo.PseudoCodeHandler", "fetchMobilToken", "java/lang/Exception", ProfileManager.VERSION);
                LIZJ(c0i5w, null, e, c0i5i);
                return;
            }
        }
        C0HQW c0hqw = this.LIZ;
        Context context = c0hqw.LIZ;
        C464880I4t c464880I4tLIZ = c0hqw.LIZ();
        if (c464880I4tLIZ.LJIIIIZZ <= 0) {
            c464880I4tLIZ.LJIIIIZZ = 30L;
        }
        C0I5S.LIZ(context, new C0I5X() { // from class: X.0I5K
            @Override // X.C0I5X
            public final void onError(Exception exc) {
                StringBuilder sb4 = StringBuilderCache.get();
                this.LJ.getClass();
                sb4.append("pseudo# ");
                sb4.append("蜂窝和WIFI# 获取Token# 强切失败~");
                C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb4));
                this.LJ.LIZJ(c0i5w, null, exc, c0i5i);
            }

            @Override // X.C0I5X
            public final void LIZ(Network network) {
                try {
                    StringBuilder sb4 = StringBuilderCache.get();
                    this.LJ.getClass();
                    sb4.append("pseudo# ");
                    sb4.append(ThreadMethodProxy.currentThread().getName());
                    sb4.append(" 蜂窝和WIFI# Token请求开始~~~");
                    C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb4));
                    C0HO1 c0ho1LIZ2 = C0I4S.LIZJ().LIZ(network, map, NetworkMethodEnum.GET, strLIZ);
                    this.LJ.LIZJ(c0i5w, c0ho1LIZ2, null, c0i5i);
                    StringBuilder sb5 = StringBuilderCache.get();
                    this.LJ.getClass();
                    sb5.append("pseudo# ");
                    sb5.append(ThreadMethodProxy.currentThread().getName());
                    sb5.append(" 蜂窝和WIFI# Token请求结果=");
                    sb5.append(c0ho1LIZ2.LIZLLL);
                    C0HQY.LIZLLL("[worker] ", StringBuilderCache.release(sb5));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.kite_device.wo.pseudo.PseudoCodeHandler$1", "ocom10", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb6 = StringBuilderCache.get();
                    this.LJ.getClass();
                    sb6.append("pseudo# ");
                    sb6.append("蜂窝和WIFI# Token请求抛异常");
                    sb6.append(e2.getMessage());
                    C0HQY.LIZIZ("[worker] ", StringBuilderCache.release(sb6));
                    this.LJ.LIZJ(c0i5w, null, e2, c0i5i);
                }
            }
        });
    }

    public final void LIZJ(C0I5W c0i5w, C0HO1 c0ho1, Exception exc, C0I5Y<C0I5W> c0i5y) {
        if (c0i5w == null) {
            ((C0I5I) c0i5y).LIZ(new C0I5W());
            return;
        }
        if (c0ho1 != null) {
            try {
                String strOptString = new JSONObject(c0ho1.LIZLLL).optString("pcId");
                if (!TextUtils.isEmpty(strOptString)) {
                    c0i5w.LIZIZ = strOptString;
                    c0i5w.LIZ = InterfaceC444840HPr.LIZ;
                    this.LIZ.LJI.edit().putString("mobile_pseudo_code_token", strOptString).apply();
                    C0HQY.LIZLLL("[worker] ", "pseudo# token解析成功，存储到SP~");
                    C0I5G.LIZ().LIZLLL.LIZLLL = strOptString;
                    C0I5G.LIZ().LIZLLL.LIZIZ = true;
                } else {
                    c0i5w.LIZ = InterfaceC444840HPr.LIZIZ;
                    C0I5G.LIZ().LIZLLL.LIZIZ = false;
                    C0I5G.LIZ().LIZLLL.LIZJ = O.C("token为空,response=", c0ho1.LIZLLL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.kite_device.wo.pseudo.PseudoCodeHandler", "handlePseudoCodeToken", "java/lang/Exception", ProfileManager.VERSION);
                c0i5w.LIZ = InterfaceC444840HPr.LIZIZ;
                C0I5G.LIZ().LIZLLL.LIZIZ = false;
                C0I5G.LIZ().LIZLLL.LIZJ = O.C("解析token抛出异常=", exc.getMessage());
            }
        }
        if (exc != null) {
            c0i5w.LIZ = InterfaceC444840HPr.LIZIZ;
            C0I5G.LIZ().LIZLLL.LIZIZ = false;
            C0I5G.LIZ().LIZLLL.LIZJ = O.C("获取token抛出异常=", exc.getMessage());
        }
        C0I5G.LIZ().LIZLLL.LJFF = System.currentTimeMillis();
        C0I5G.LIZ().LIZLLL.LIZLLL();
        ((C0I5I) c0i5y).LIZ(c0i5w);
    }
}
