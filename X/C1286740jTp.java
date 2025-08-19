package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.logging.Logger;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.apm.util.TopK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jTp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286740jTp implements InterfaceC1286800jTv {
    public boolean LIZ;
    public boolean LIZIZ;
    public Map<String, C405580FoX> LIZJ;
    public Map<String, C405580FoX> LIZLLL;
    public Map<String, C405580FoX> LJ;
    public Map<String, C405580FoX> LJFF;
    public Map<String, C405580FoX> LJI;
    public Map<String, C405580FoX> LJII;
    public TopK<C1286980jUD> LJIIIIZZ;
    public volatile long LJIIIZ;
    public Map<String, Map<String, C405580FoX>> LJIIJ;
    public double LJIIJJI = 102400.0d;
    public double LJIIL = 102400.0d;
    public final C1286910jU6 LJIILIIL = new InterfaceC1286460jTN() { // from class: X.0jU6
        @Override // X.InterfaceC1286460jTN
        public final void LIZ(String str, JSONObject jSONObject) {
            if (!this.LIZ.LIZ) {
                return;
            }
            if (ApmContext.isDebugMode()) {
                Logger.i("BizTrafficStats", "deliver ", str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            this.LIZ.LIZ(str, jSONObject);
        }
    };

    @Override // X.InterfaceC1286800jTv
    public final void LJIIIZ(JSONObject jSONObject) {
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LIZLLL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1286800jTv
    public final TopK<C1286980jUD> LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJFF() {
        return this.LJ;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJII() {
        return this.LJII;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIIJJI() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1286800jTv
    public final long LJIILIIL() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIILL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIILLIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1286800jTv
    public final void clear() {
        Map<String, C405580FoX> map = this.LIZJ;
        if (map != null) {
            ((HashMap) map).clear();
        }
        Map<String, C405580FoX> map2 = this.LJ;
        if (map2 != null) {
            ((HashMap) map2).clear();
        }
        Map<String, C405580FoX> map3 = this.LJFF;
        if (map3 != null) {
            ((HashMap) map3).clear();
        }
        Map<String, C405580FoX> map4 = this.LJI;
        if (map4 != null) {
            ((HashMap) map4).clear();
        }
        Map<String, C405580FoX> map5 = this.LJII;
        if (map5 != null) {
            ((HashMap) map5).clear();
        }
        TopK<C1286980jUD> topK = this.LJIIIIZZ;
        if (topK != null) {
            topK.clear();
        }
        this.LJIIIZ = 0L;
    }

    @Override // X.InterfaceC1286800jTv
    public final void start() {
        this.LIZ = true;
        this.LIZIZ = true;
        C1285410jRg.LIZ = true;
        C1284570jQK c1284570jQK = C1286200jSx.LIZ;
        C1286910jU6 c1286910jU6 = this.LJIILIIL;
        c1284570jQK.A = c1286910jU6;
        if (!((LinkedList) c1284570jQK.z).contains(c1286910jU6) && c1286910jU6 != null) {
            ((LinkedList) c1284570jQK.z).add(c1286910jU6);
        }
        C1284700jQX.LJI().i = new InterfaceC1286450jTM() { // from class: X.0jUH
            @Override // X.InterfaceC1286450jTM
            public final void LIZ(String str, JSONObject jSONObject) {
                if (this.LIZ.LIZ && "image_monitor_v2".equals(str)) {
                    this.LIZ.getClass();
                }
            }
        };
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIIIZZ(double d) {
        this.LJIIL = d;
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIIJ(double d) {
        this.LJIIJJI = d;
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJIILJJIL(String str) {
        Map<String, Map<String, C405580FoX>> map = this.LJIIJ;
        if (map == null) {
            return;
        }
        ((HashMap) map).remove(str);
    }

    @Override // X.InterfaceC1286800jTv
    public final void LJI(String str) {
        if (this.LJIIJ == null) {
            this.LJIIJ = new HashMap();
        }
        this.LJIIJ.put(str, new HashMap());
    }

    @Override // X.InterfaceC1286800jTv
    public final Map<String, C405580FoX> LJIIL(String str) {
        if (this.LJIIJ != null && !TextUtils.isEmpty(str)) {
            return (Map) ((HashMap) this.LJIIJ).get(str);
        }
        return null;
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZ(String str, JSONObject jSONObject) {
        long jOptLong;
        if (this.LIZ && !TextUtils.isEmpty(str) && jSONObject != null && jSONObject.length() != 0) {
            try {
                String path = new URL(str).getPath();
                if (TextUtils.isEmpty(path)) {
                    return;
                }
                String strOptString = jSONObject.optString("net_consume_type", "ttnet");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("request_log");
                if (jSONObjectOptJSONObject == null) {
                    String strOptString2 = jSONObject.optString("request_log");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        jSONObjectOptJSONObject = new JSONObject(strOptString2);
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("response");
                if (jSONObjectOptJSONObject2 != null) {
                    jOptLong = jSONObjectOptJSONObject2.optLong("received_bytes") + jSONObjectOptJSONObject2.optLong("sent_bytes");
                } else {
                    jOptLong = 0;
                }
                this.LJIIIZ += jOptLong;
                if (!TextUtils.isEmpty(str)) {
                    try {
                        str = Uri.parse(str).buildUpon().clearQuery().build().toString();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.MainProcessBizTrafficStats", "httpApiTrafficStats", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                LJIIZILJ(jOptLong, strOptString, str);
                C1287090jUO.LIZ.LIZ(jOptLong, path, strOptString);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.apm.per1.tra6.biz.MainProcessBizTrafficStats", "httpApiTrafficStats", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZJ(final long j, final String str, final String str2) {
        if (this.LIZ && !TextUtils.isEmpty(str2) && j >= 0) {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jTu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string;
                    try {
                        String path = new URL(str2).getPath();
                        if (TextUtils.isEmpty(path)) {
                            return;
                        }
                        this.d.LJIIIZ += j;
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                                string = Uri.parse(str2).buildUpon().clearQuery().build().toString();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.MainProcessBizTrafficStats$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        } else {
                            string = null;
                        }
                        this.d.LJIIZILJ(j, str, string);
                        C1287090jUO.LIZ.LIZ(j, path, str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm.per1.tra6.biz.MainProcessBizTrafficStats$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJIIZILJ(long j, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean zIsWifi = NetUtils.isWifi(ApmContext.getContext());
        boolean zIsForeground = ActivityLifeObserver.getInstance().isForeground();
        if (this.LIZIZ && j > this.LJIIL) {
            C1285410jRg.LIZIZ("APM-TrafficInfo", String.format("trafficBytes: %d, sourceId: %s, business: %s, isWifi: %b, isFront: %b", Long.valueOf(j), str2, str, Boolean.valueOf(zIsWifi), Boolean.valueOf(zIsForeground)));
        }
        if (ApmContext.isDebugMode()) {
            Logger.i("APM-TrafficInfo", String.format("recordTrafficBytes: %d, sourceId: %s, business: %s, isWifi: %b, isFront: %b", Long.valueOf(j), str2, str, Boolean.valueOf(zIsWifi), Boolean.valueOf(zIsForeground)));
            boolean zStartsWith = str.startsWith("sk__");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("bytes", j);
                jSONObject.put("sourceId", str2);
                jSONObject.put("isSocket", zStartsWith);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.per1.tra6.biz.MainProcessBizTrafficStats", "appendBizTraffic", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap();
        }
        if (this.LIZLLL == null) {
            this.LIZLLL = new HashMap();
        }
        if (this.LJ == null) {
            this.LJ = new HashMap();
        }
        if (this.LJFF == null) {
            this.LJFF = new HashMap();
        }
        if (this.LJI == null) {
            this.LJI = new HashMap();
        }
        if (this.LJII == null) {
            this.LJII = new HashMap();
        }
        LJIJ(j, str, str2, this.LIZJ);
        LJIJ(j, str, str2, this.LIZLLL);
        if (zIsWifi) {
            if (!zIsForeground) {
                LJIJ(j, str, str2, this.LJ);
            } else {
                LJIJ(j, str, str2, this.LJFF);
            }
        } else if (!zIsForeground) {
            LJIJ(j, str, str2, this.LJI);
        } else {
            LJIJ(j, str, str2, this.LJII);
        }
        Map<String, Map<String, C405580FoX>> map = this.LJIIJ;
        if (map != null) {
            Iterator it = ((HashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                LJIJ(j, str, str2, (Map) ((Map.Entry) it.next()).getValue());
            }
        }
        if (j > this.LJIIJJI) {
            if (this.LJIIIIZZ == null) {
                this.LJIIIIZZ = new TopK<>(30);
            }
            Uri uri = Uri.parse(str2);
            if (uri.getScheme() != null) {
                str2 = uri.getPath();
            }
            if (ApmContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("record topPathTraffic(path:");
                sb.append(str2);
                sb.append(", bytes:");
                sb.append(j);
                sb.append(", biz:");
                sb.append(str);
                sb.append(")");
                Logger.i("BizTrafficStats", StringBuilderCache.release(sb));
            }
            this.LJIIIIZZ.add(new C1286980jUD(str2, j, str));
        }
    }

    public static void LJIJ(long j, String str, String str2, Map map) {
        C405580FoX c405580FoX = (C405580FoX) map.get(str);
        if (c405580FoX == null) {
            c405580FoX = new C405580FoX(str);
            map.put(str, c405580FoX);
        }
        if (((HashMap) c405580FoX.LIZIZ).containsKey(str2)) {
            HashMap map2 = (HashMap) c405580FoX.LIZIZ;
            map2.put(str2, Long.valueOf(((Long) map2.get(str2)).longValue() + j));
        } else {
            ((HashMap) c405580FoX.LIZIZ).put(str2, Long.valueOf(j));
        }
        c405580FoX.LIZJ += j;
    }

    @Override // X.InterfaceC1286800jTv
    public final void LIZIZ(final long j, final String str, final String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str4;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
        if (!this.LIZ) {
            return;
        }
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jUL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.d.LJIIZILJ(j, str2, str);
            }
        });
        boolean zIsWifi = NetUtils.isWifi(ApmContext.getContext());
        boolean zIsForeground = ActivityLifeObserver.getInstance().isForeground();
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = "";
        if (this.LIZIZ && j > this.LJIIL) {
            Object[] objArr = new Object[8];
            objArr[0] = Long.valueOf(j);
            objArr[1] = str;
            objArr[2] = str2;
            if (str3 == null) {
                str4 = "";
            } else {
                str4 = str3;
            }
            objArr[3] = str4;
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            objArr[4] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            if (jSONObject2 == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            objArr[5] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3;
            objArr[6] = Boolean.valueOf(zIsWifi);
            objArr[7] = Boolean.valueOf(zIsForeground);
            C1285410jRg.LIZIZ("APM-TrafficInfo", String.format("trafficBytes: %d, sourceId: %s, business: %s, scene: %s, extraStatus: %s, extraLog: %s, isWifi: %b, isFront: %b", objArr));
        }
        if (ApmContext.isDebugMode()) {
            Object[] objArr2 = new Object[8];
            objArr2[0] = Long.valueOf(j);
            objArr2[1] = str;
            objArr2[2] = str2;
            if (str3 == null) {
                str3 = "";
            }
            objArr2[3] = str3;
            if (jSONObject == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            }
            objArr2[4] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            if (jSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            objArr2[5] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4;
            objArr2[6] = Boolean.valueOf(zIsWifi);
            objArr2[7] = Boolean.valueOf(zIsForeground);
            Logger.i("APM-TrafficInfo", String.format("trafficBytes: %d, sourceId: %s, business: %s, scene: %s, extraStatus: %s, extraLog: %s, isWifi: %b, isFront: %b", objArr2));
        }
        this.LJIIIZ += j;
    }
}
