package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.bdinstall.RangersHttpException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.b;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.ss.videoarch.liveplayer.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.0GuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434780GuX {
    public static InterfaceC21665219jr LJIIZILJ;
    public b LIZ;
    public HashMap<String, Object> LIZIZ;
    public ExecutorService LIZJ;
    public ILiveListener LIZLLL;
    public x LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public long LJIILLIIL;
    public int LJIIIIZZ = 9099990;
    public int LJIILIIL = 1;

    public final void LJ(int i) {
        this.LJII = i;
    }

    public final void LJFF(int i) {
        this.LJIILJJIL = i;
    }

    public final void LIZLLL(b bVar) {
        this.LIZ = bVar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set IAppInfoFetcher: ");
        sb.append(this.LIZ);
        sb.append(", this: ");
        sb.append(this);
        MyLog.i("LiveApplog", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        if (LJIIZILJ != null) {
            return;
        }
        C21658919iq c21658919iq = new C21658919iq("1476", "Live-Player");
        c21658919iq.LJIIJ = "Live-Player";
        boolean z4 = true;
        if (this.LJIIJJI == 1) {
            c21658919iq.LJJIIJZLJL = true;
            C0I9R c0i9r = new C0I9R() { // from class: X.0GuY
                @Override // X.C0I9R
                public final void w(String str, Throwable th) {
                }

                @Override // X.C0I9R
                public final void LIZIZ(String str, Throwable th) {
                    MyLog.i("applogsdk", str);
                }

                @Override // X.C0I9R
                public final void LIZJ(String str, Throwable th) {
                    MyLog.i("applogsdk", str);
                }

                @Override // X.C0I9R
                public final void e(String str, Throwable th) {
                    MyLog.i("applogsdk", str);
                }

                @Override // X.C0I9R
                public final void LIZ(String str, Throwable th) {
                    if (TextUtils.isEmpty(str)) {
                        str = "null";
                    }
                    MyLog.d("applogsdk", str);
                }
            };
            c21658919iq.LJ = c0i9r;
            C466290IAe c466290IAe = C0IAF.LIZ;
            C0I9Q.LIZIZ = c0i9r;
        }
        long j = this.LJIIIIZZ;
        c21658919iq.LJIILJJIL = j;
        c21658919iq.LJIILL = j;
        c21658919iq.LJIJI = new InterfaceC444260HNl() { // from class: X.0HN6
            @Override // X.InterfaceC444260HNl
            public final String get(String str, Map<String, String> map) throws RangersHttpException {
                try {
                    return NetworkClient.getDefault().get(str, map, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveApplog$BDTrackerNetworkClientWrapper", "g", "java/lang/Exception", ProfileManager.VERSION);
                    if (e instanceof CommonHttpException) {
                        CommonHttpException commonHttpException = (CommonHttpException) e;
                        throw new RangersHttpException(commonHttpException.getResponseCode(), commonHttpException.getCause());
                    }
                    throw new RangersHttpException(400, e.getCause());
                }
            }

            @Override // X.InterfaceC444260HNl
            public final byte[] LIZ(String str, Map map, byte[] bArr) throws RangersHttpException {
                try {
                    return NetworkClient.getDefault().postDataStream(str, bArr, map, null);
                } catch (CommonHttpException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveApplog$BDTrackerNetworkClientWrapper", "postr1", "com/bytedance/common/utility/CommonHttpException", ProfileManager.VERSION);
                    throw new RangersHttpException(e.getResponseCode(), e.getCause());
                }
            }

            @Override // X.InterfaceC444260HNl
            public final String post(String str, Map map, byte[] bArr) throws RangersHttpException {
                try {
                    return NetworkClient.getDefault().post(str, bArr, (Map<String, String>) map, (NetworkClient.ReqContext) null);
                } catch (CommonHttpException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveApplog$BDTrackerNetworkClientWrapper", "po", "com/bytedance/common/utility/CommonHttpException", ProfileManager.VERSION);
                    throw new RangersHttpException(e.getResponseCode(), e.getCause());
                }
            }
        };
        c21658919iq.LIZIZ = true;
        if (this.LJIIL != 0) {
            z = true;
        } else {
            z = false;
        }
        c21658919iq.LJII = z;
        InterfaceC21665219jr interfaceC21665219jrNewInstance = AppLog.newInstance();
        LJIIZILJ = interfaceC21665219jrNewInstance;
        if (this.LJIILIIL != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        interfaceC21665219jrNewInstance.LLILZIL(z2);
        LJIIZILJ.LJJJZ(true);
        InterfaceC21665219jr interfaceC21665219jr = LJIIZILJ;
        if (this.LJIIJ == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        interfaceC21665219jr.LJJIFFI(z3);
        LJIIZILJ.LJJJLZIJ(true);
        LJIIZILJ.LLF(context, c21658919iq);
        InterfaceC21665219jr interfaceC21665219jr2 = LJIIZILJ;
        if (this.LJIIIZ != 1) {
            z4 = false;
        }
        interfaceC21665219jr2.LJJLI(z4, "https://log.snssdk.com");
    }

    public final HashMap<String, Object> LIZ(String str) throws NumberFormatException {
        b bVar;
        float fFloatValue;
        float fFloatValue2;
        int iIntValue;
        if ((this.LIZIZ == null || TextUtils.equals(str, "first_frame") || TextUtils.equals(str, "playing") || TextUtils.equals(str, "play_stop")) && (bVar = this.LIZ) != null) {
            HashMap<String, Object> appInfo = bVar.getAppInfo();
            this.LIZIZ = appInfo;
            if (appInfo.containsKey("live_base_new")) {
                Object obj = this.LIZIZ.get("live_base_new");
                new HashMap();
                if (obj instanceof Map) {
                    Map map = (Map) obj;
                    if (map.containsKey("resolution_ui_name")) {
                        this.LIZIZ.put("resolution_ui_name", map.get("resolution_ui_name"));
                    }
                    if (map.containsKey("cpu_rate")) {
                        this.LIZIZ.put("app_cpu_used_rate", map.get("cpu_rate"));
                    }
                    if (map.containsKey("gpu_usage")) {
                        Object obj2 = map.get("gpu_usage");
                        ArrayList arrayList = new ArrayList();
                        if (obj2 instanceof String) {
                            arrayList.add(Float.valueOf(Float.parseFloat((String) obj2)));
                        } else if (obj2 instanceof Float) {
                            arrayList.add(obj2);
                        }
                        if (arrayList.size() > 0) {
                            this.LIZIZ.put("app_gpu_used_rate", arrayList);
                        }
                    }
                    if (map.containsKey("mem_pss_total")) {
                        this.LIZIZ.put("app_mem_used_mb", map.get("mem_pss_total"));
                    }
                    if (map.containsKey("battery_state_android")) {
                        Object obj3 = map.get("battery_state_android");
                        if (obj3 instanceof String) {
                            iIntValue = Integer.parseInt((String) obj3);
                        } else if (obj3 instanceof Integer) {
                            iIntValue = ((Integer) obj3).intValue();
                        } else {
                            iIntValue = -1;
                        }
                        if (iIntValue == 1) {
                            this.LIZIZ.put("battery_state", -1);
                        } else if (iIntValue == 2) {
                            this.LIZIZ.put("battery_state", 1);
                        } else if (iIntValue == 3 || iIntValue == 4) {
                            this.LIZIZ.put("battery_state", 0);
                        } else if (iIntValue == 5) {
                            this.LIZIZ.put("battery_state", 2);
                        }
                    }
                    if (map.containsKey("battery_level")) {
                        this.LIZIZ.put("battery_level", map.get("battery_level"));
                    }
                    if (map.containsKey("temperature_android")) {
                        this.LIZIZ.put("temperature", map.get("temperature_android"));
                    }
                    if (map.containsKey("mem_device_total")) {
                        Object obj4 = map.get("mem_device_total");
                        if (obj4 instanceof String) {
                            fFloatValue = Float.parseFloat((String) obj4);
                        } else if (obj4 instanceof Float) {
                            fFloatValue = ((Float) obj4).floatValue();
                        } else {
                            fFloatValue = 0.0f;
                        }
                        this.LIZIZ.put("total_mem_device_mb", Float.valueOf(fFloatValue));
                        if (map.containsKey("mem_device_available")) {
                            Object obj5 = map.get("mem_device_available");
                            if (obj5 instanceof String) {
                                fFloatValue2 = Float.parseFloat((String) obj5);
                            } else if (obj5 instanceof Float) {
                                fFloatValue2 = ((Float) obj5).floatValue();
                            } else {
                                fFloatValue2 = 0.0f;
                            }
                            if (fFloatValue > 0.0f && fFloatValue2 > 0.0f) {
                                this.LIZIZ.put("total_mem_used_mb", Float.valueOf(fFloatValue - fFloatValue2));
                            }
                        }
                    }
                } else {
                    MyLog.i("LiveApplog", "live_base_new is not map");
                }
            }
        }
        return this.LIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013a A[Catch: JSONException -> 0x014a, TryCatch #2 {JSONException -> 0x014a, blocks: (B:65:0x012f, B:69:0x0136, B:71:0x013e, B:70:0x013a), top: B:94:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r23, org.json.JSONObject r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C434780GuX.LIZJ(java.lang.String, org.json.JSONObject):void");
    }
}
