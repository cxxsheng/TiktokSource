package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1HwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378241HwZ {
    public static volatile String LJLIIIL = "unknown";
    public static volatile String LJLIIL = "unknown";
    public static C445690HSy LJLIL;
    public static String LJLILLLLZI;
    public InterfaceC2378251Hwa LIZ;
    public C2372241Hmt LIZIZ;
    public WeakReference<InterfaceC445700HSz> LIZJ;
    public String LIZLLL;
    public ArrayList<String> LJII;
    public String LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJLI;
    public String LJIL;
    public int LJJ;
    public int LJJIII;
    public int LJJIIJ;
    public int LJJIIJZLJL;
    public String LJJJIL;
    public String LJJJJ;
    public float LJJJJJ;
    public Map LJJJJL;
    public IVideoModel LJJJJLI;
    public final Context LJJJJZ;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;
    public boolean LJJL;
    public final C2378361Hwl LJJLIIIJILLIZJL;
    public final C2378361Hwl LJJLIIIJJI;
    public int LJJLIIIJJIZ;
    public int LJJLIIIJL;
    public String LJJLIIIJLJLI;
    public Map LJJLIIIJLLLLLLLZ;
    public int LJJLIIJ;
    public int LJJLIL;
    public int LJJLJ;
    public int LJJLJLI;
    public int LJJLL;
    public Map<String, Object> LJJZ;
    public int LJJZZI;
    public boolean LJJZZIII;
    public Map LJL;
    public int LJLI;
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public String LJIJJ = "";
    public String LJJI = "";
    public String LJJIFFI = "";
    public String LJJII = "";
    public int LJJIIZ = Integer.MIN_VALUE;
    public long LJJIIZI = -2147483648L;
    public String LJJIJ = "";
    public String LJJIJIIJI = "";
    public int LJJIJIIJIL = Integer.MIN_VALUE;
    public int LJJIJIL = Integer.MIN_VALUE;
    public int LJJIJL = Integer.MIN_VALUE;
    public String LJJIJLIJ = "";
    public String LJJIL = "";
    public String LJJIZ = "";
    public String LJJJ = "";
    public int LJJJI = Integer.MIN_VALUE;
    public int LJJJJI = Integer.MIN_VALUE;
    public String LJJJJIZL = "";
    public String LJJJJJL = "";
    public String LJJJJLL = "";
    public String LJJJJZI = "";
    public String LJJJLIIL = "";
    public String LJJJLL = "";
    public volatile int LJJLI = -1;
    public int LJJLIIIIJ = -1;
    public int LJJLIIIJ = -1;

    public static String LIZ(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unknown" : "excellent" : "good" : "medium" : "weak";
    }

    public static String LIZIZ(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? "unknown" : "5G" : "3G" : "2G" : "4G" : "WIFI";
    }

    public static String LJIIIZ() {
        C445690HSy c445690HSy;
        if (LJLIIIL.equals("unknown") && (c445690HSy = LJLIL) != null) {
            LJLIIIL = LIZIZ(c445690HSy.LIZ);
        }
        return LJLIIIL;
    }

    public final float LIZLLL() {
        float fFloatValue = -1.0f;
        if (!this.LJJJZ) {
            return -1.0f;
        }
        Context context = this.LJJJJZ;
        if (context != null) {
            try {
                if (C2371431Hla.LJI == null) {
                    C2371431Hla.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.thor.ThorUtils");
                }
                if (C2371431Hla.LJII == null) {
                    C2371431Hla.LJII = C2371431Hla.LJI.getMethod("getGalvanicNow", Context.class);
                }
                fFloatValue = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LJII, null, new Object[]{context})).floatValue();
                return fFloatValue;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.dev6", "ggal2now", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startThorMonitor failed:");
                    sb.append(e);
                    TTVideoEngineLog.d("DeviceMonitorUtils", StringBuilderCache.release(sb));
                }
            }
        }
        return fFloatValue;
    }

    public final HashMap<String, Object> LJI() {
        Context context;
        Intent intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver;
        int i;
        if (!this.LJJJZ || (context = this.LJJJJZ) == null || (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null) {
            return null;
        }
        int intExtra = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("status", -1);
        if (intExtra != 2 && intExtra != 5) {
            i = 0;
        } else {
            i = 1;
        }
        int intExtra2 = intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("plugged", -1);
        int intExtra3 = (intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("level", -1) * 100) / intentCom_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver.getIntExtra("scale", -1);
        HashMap<String, Object> map = new HashMap<>(3);
        map.put("isCharging", Integer.valueOf(i));
        map.put("chargePlug", Integer.valueOf(intExtra2));
        map.put("power", Integer.valueOf(intExtra3));
        return map;
    }

    public final JSONObject LJIIIIZZ() {
        String strLJII;
        if (this.LIZ != null) {
            synchronized (this) {
                strLJII = this.LIZ.LJII();
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("VideoEventBase", O.C("update mdl info: ", strLJII));
            }
            if (!TextUtils.isEmpty(strLJII)) {
                try {
                    return new JSONObject(strLJII);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.log.vid70", "gmdli", "org/json/JSONException", ProfileManager.VERSION);
                    TTVideoEngineLog.e("VideoEventBase", e.toString());
                }
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1Hmt] */
    public final void LJIIJ() {
        if (this.LJJJJZ != null) {
            synchronized ("VideoEventBase") {
                if (LJLIL == null) {
                    C445690HSy c445690HSyLJFF = C445690HSy.LJFF();
                    LJLIL = c445690HSyLJFF;
                    c445690HSyLJFF.LJIIIZ(this.LJJJJZ);
                }
                if (!C0HKT.LJ(EngineGlobalConfig.getInstance().LJIIL, 64L)) {
                    this.LIZIZ = new InterfaceC445700HSz() { // from class: X.1Hmt
                        @Override // X.InterfaceC445700HSz
                        public final /* synthetic */ void LIZIZ(int i, int i2) {
                        }

                        @Override // X.InterfaceC445700HSz
                        public final void LIZ(int i, int i2, int i3) {
                            if (i != 0) {
                                if (i == 1) {
                                    this.LIZ.getClass();
                                    String strLIZ = C2378241HwZ.LIZ(i2);
                                    String strLIZ2 = C2378241HwZ.LIZ(i3);
                                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                        TTVideoEngineLog.d("VideoEventBase", String.format("receive signal strength changed, from:%s to:%s", strLIZ, strLIZ2));
                                    }
                                    C2378241HwZ.LJLIIL = strLIZ2;
                                    return;
                                }
                                return;
                            }
                            this.LIZ.getClass();
                            String strLIZIZ = C2378241HwZ.LIZIZ(i2);
                            String strLIZIZ2 = C2378241HwZ.LIZIZ(i3);
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.d("VideoEventBase", String.format("receive network type changed, from:%s to:%s", strLIZIZ, strLIZIZ2));
                            }
                            C2378241HwZ.LJLIIIL = strLIZIZ2;
                        }
                    };
                    WeakReference<InterfaceC445700HSz> weakReference = new WeakReference<>(this.LIZIZ);
                    this.LIZJ = weakReference;
                    LJLIL.LJIIJ(weakReference);
                    LJLIIIL = LIZIZ(LJLIL.LIZ);
                    LJLIIL = LIZ(LJLIL.LIZIZ);
                }
            }
        }
    }

    public final double LJ() {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Double dValueOf;
        double dDoubleValue = -1.0d;
        if (!this.LJJJZ) {
            return -1.0d;
        }
        try {
            if (C2371431Hla.LIZ == null) {
                C2371431Hla.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm6.cpu.ApmCpuManager");
            }
            if (C2371431Hla.LIZJ == null) {
                C2371431Hla.LIZJ = C2371431Hla.LIZ.getMethod("getInstance", new Class[0]);
            }
            if (C2371431Hla.LJ == null) {
                C2371431Hla.LJ = C2371431Hla.LIZ.getMethod("getCpuRate", new Class[0]);
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LIZJ, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LJ, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, new Object[0])) != null && (dValueOf = Double.valueOf(Double.parseDouble(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString()))) != null) {
                dDoubleValue = dValueOf.doubleValue();
                return dDoubleValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.dev6", "gcpurat", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DeviceMonitorUtils", "getCPURate:" + e);
            }
        }
        return dDoubleValue;
    }

    public final double LJFF() {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        Double dValueOf;
        double dDoubleValue = -1.0d;
        if (!this.LJJJZ) {
            return -1.0d;
        }
        try {
            if (C2371431Hla.LIZ == null) {
                C2371431Hla.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm6.cpu.ApmCpuManager");
            }
            if (C2371431Hla.LIZJ == null) {
                C2371431Hla.LIZJ = C2371431Hla.LIZ.getMethod("getInstance", new Class[0]);
            }
            if (C2371431Hla.LJFF == null) {
                C2371431Hla.LJFF = C2371431Hla.LIZ.getMethod("getCpuSpeed", new Class[0]);
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LIZJ, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 != null && (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LJFF, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, new Object[0])) != null && (dValueOf = Double.valueOf(Double.parseDouble(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString()))) != null) {
                dDoubleValue = dValueOf.doubleValue();
                return dDoubleValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.dev6", "gcpuspe1", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DeviceMonitorUtils", "getCPUSpeed:" + e);
            }
        }
        return dDoubleValue;
    }

    public final C2371421HlZ LJII() throws NoSuchFieldException {
        if (!this.LJJJZ) {
            return null;
        }
        C2371421HlZ c2371421HlZ = new C2371421HlZ();
        try {
            if (C2371431Hla.LIZ == null) {
                C2371431Hla.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm6.cpu.ApmCpuManager");
            }
            if (C2371431Hla.LIZJ == null) {
                C2371431Hla.LIZJ = C2371431Hla.LIZ.getMethod("getInstance", new Class[0]);
            }
            if (C2371431Hla.LIZLLL == null) {
                C2371431Hla.LIZLLL = C2371431Hla.LIZ.getMethod("getCurrentCpuRate", new Class[0]);
            }
            if (C2371431Hla.LIZIZ == null) {
                C2371431Hla.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.apm.perf.entity.CpuInfo");
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LIZJ, null, new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke != null) {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C2371431Hla.LIZLLL, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[0]);
                if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 != null && C2371431Hla.LIZIZ.isInstance(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2)) {
                    Field declaredField = C2371431Hla.LIZIZ.getDeclaredField("cpuAppRate");
                    if (declaredField != null) {
                        c2371421HlZ.LIZ = declaredField.getDouble(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
                    }
                    Field declaredField2 = C2371431Hla.LIZIZ.getDeclaredField("cpuAppSpeed");
                    if (declaredField2 != null) {
                        c2371421HlZ.LIZIZ = declaredField2.getDouble(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2);
                        return c2371421HlZ;
                    }
                } else {
                    TTVideoEngineLog.i("DeviceMonitorUtils", "is not instance");
                    return c2371421HlZ;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.dev6", "gcucpui", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DeviceMonitorUtils", "getCurrentCPUInfo:" + e);
            }
        }
        return c2371421HlZ;
    }

    public final void LJIIL() {
        boolean z;
        JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ();
        if (jSONObjectLJIIIIZZ != null) {
            try {
                if (!jSONObjectLJIIIIZZ.isNull("audio")) {
                    this.LJJLIIIJJI.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJIIIIZZ, "audio"));
                    z = true;
                } else {
                    z = false;
                }
                if (!jSONObjectLJIIIIZZ.isNull(UGCMonitor.TYPE_VIDEO)) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("VideoEventBase", O.C("found video: ", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJIIIIZZ, UGCMonitor.TYPE_VIDEO))));
                    }
                    this.LJJLIIIJILLIZJL.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJIIIIZZ, UGCMonitor.TYPE_VIDEO));
                } else if (!z) {
                    this.LJJLIIIJILLIZJL.LIZ(jSONObjectLJIIIIZZ);
                }
                if (!jSONObjectLJIIIIZZ.isNull("cur_task_num")) {
                    this.LJJLIIIJJIZ = ((Integer) jSONObjectLJIIIIZZ.get("cur_task_num")).intValue();
                }
                if (!jSONObjectLJIIIIZZ.isNull("conc_count")) {
                    this.LJJLIIIJL = ((Integer) jSONObjectLJIIIIZZ.get("conc_count")).intValue();
                }
                if (!jSONObjectLJIIIIZZ.isNull("mdl_preload_info")) {
                    this.LJJLIIIJLJLI = jSONObjectLJIIIIZZ.get("mdl_preload_info").toString();
                }
                if (!jSONObjectLJIIIIZZ.isNull("dns_type")) {
                    int iIntValue = ((Integer) jSONObjectLJIIIIZZ.get("dns_type")).intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 2) {
                            if (iIntValue != 3) {
                                if (iIntValue == 4) {
                                    InterfaceC2378251Hwa interfaceC2378251Hwa = this.LIZ;
                                    if (interfaceC2378251Hwa != null && interfaceC2378251Hwa.LJIIIZ(85) == 1) {
                                        this.LJIJJ = "customDNSInnerByteDanceHTTPDNS";
                                    } else {
                                        this.LJIJJ = "customDNS";
                                    }
                                }
                            } else {
                                this.LJIJJ = "httpDNS_google";
                            }
                        } else {
                            this.LJIJJ = "httpDNS_own";
                        }
                    } else {
                        this.LJIJJ = "localDNS";
                    }
                }
                if (!jSONObjectLJIIIIZZ.isNull("mdl_features")) {
                    LJIILIIL(JSONObjectProtectorUtils.getJSONObject(jSONObjectLJIIIIZZ, "mdl_features"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vid70", "umdli", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
        }
    }

    public final void LJIILJJIL() {
        Map<String, String> mapLJI;
        Map map;
        Object obj;
        Object obj2;
        long jLongValue;
        long jLongValue2;
        Object obj3;
        Map map2 = this.LJJJJL;
        if (map2 != null) {
            if (this.LJJIIZ <= 0) {
                this.LJJIIZ = ((Integer) ((HashMap) map2).get("duration")).intValue() * 1000;
            }
            if (this.LJJIIZI <= 0) {
                Object obj4 = ((Map) ((HashMap) this.LJJJJL).get("size")).get(this.LJJJ);
                if (obj4 != null) {
                    jLongValue = ((Number) obj4).longValue();
                } else {
                    jLongValue = 0;
                }
                Map map3 = (Map) ((HashMap) this.LJJJJL).get("audio_size");
                if (map3 != null && map3.size() > 0 && this.LJJLI != -1 && (obj3 = map3.get(Integer.valueOf(this.LJJLI))) != null) {
                    jLongValue2 = ((Number) obj3).longValue();
                } else {
                    jLongValue2 = 0;
                }
                this.LJJIIZI = jLongValue + jLongValue2;
            }
            if (TextUtils.isEmpty(this.LJJIJ)) {
                Map map4 = (Map) ((HashMap) this.LJJJJL).get("codec");
                if (map4.get(this.LJJJ) != null) {
                    obj2 = map4.get(this.LJJJ);
                } else {
                    obj2 = "";
                }
                this.LJJIJ = (String) obj2;
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("brian codec_type:");
                    sb.append(this.LJJIJ);
                    sb.append(", for resolution:");
                    sb.append(this.LJJJ);
                    sb.append(", quality desc:");
                    sb.append(this.LJJJLL);
                    TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb));
                }
            }
            if (TextUtils.isEmpty(this.LJJIJLIJ) && (map = (Map) ((HashMap) this.LJJJJL).get("vtype")) != null && (obj = map.get(this.LJJJ)) != null) {
                this.LJJIJLIJ = (String) obj;
            }
        }
        if (this.LIZ != null) {
            String str = this.LJ;
            if ((str == null || str.isEmpty()) && (mapLJI = this.LIZ.LJI()) != null) {
                this.LJ = mapLJI.get("pv");
                this.LJFF = mapLJI.get("pc");
                this.LJI = mapLJI.get("sv");
                this.LJIIIIZZ = mapLJI.get("sdk_version");
                this.LJIIIZ = mapLJI.get("ffv");
                this.LJIIJ = mapLJI.get("vcnv");
                this.LJIIJJI = mapLJI.get("trv");
                this.LJIILIIL = mapLJI.get("abrv");
                this.LJIILJJIL = mapLJI.get("prdtv");
                this.LJIIL = mapLJI.get("prldv");
            }
            if (TextUtils.isEmpty(this.LJJIJ)) {
                this.LJJIJ = this.LIZ.LJ(0);
            }
            if (TextUtils.isEmpty(this.LJJIJIIJI)) {
                this.LJJIJIIJI = this.LIZ.LJ(146);
            }
            String strLJ = this.LIZ.LJ(37);
            if (!TextUtils.isEmpty(strLJ)) {
                this.LJJJJZI = strLJ;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("video_type:");
                sb2.append(this.LJJIJLIJ);
                TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb2));
            }
            if (TextUtils.isEmpty(this.LJJIJLIJ)) {
                String strLJ2 = this.LIZ.LJ(65);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get video_type from player:");
                    sb3.append(strLJ2);
                    TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb3));
                }
                if (!TextUtils.isEmpty(strLJ2)) {
                    if (strLJ2.indexOf("mp4") > 0) {
                        this.LJJIJLIJ = "mp4";
                    } else {
                        int iIndexOf = strLJ2.indexOf(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (iIndexOf < 0) {
                            this.LJJIJLIJ = strLJ2;
                        } else {
                            this.LJJIJLIJ = strLJ2.substring(0, iIndexOf);
                        }
                    }
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("video_size :");
                sb4.append(this.LJJIIZI);
                TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb4));
            }
            if (this.LJJIIZI <= 0) {
                this.LJJIIZI = this.LIZ.LIZIZ(66);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("get video_size from player:");
                    sb5.append(this.LJJIIZI);
                    TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb5));
                }
            }
            this.LJJIJIL = this.LIZ.LJIIIZ(24);
            this.LJJIJIIJIL = this.LIZ.LJIIIZ(25);
            switch (this.LJJIJIL) {
                case 2:
                    this.LJJIII = 1;
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    this.LJJIII = 0;
                    break;
            }
            this.LJJIJL = this.LIZ.LJIIIZ(49);
        }
    }

    public final void LJIILIIL(JSONObject jSONObject) {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                int i = JSONObjectProtectorUtils.getInt(jSONObject, next);
                map.put(next, Integer.valueOf(i));
                if (this.LJLI == -1 && next.equals("mdl_p2p_loader")) {
                    this.LJLI = i;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.vid70", "umdlfea1", "org/json/JSONException", ProfileManager.VERSION);
            TTVideoEngineLog.d(e);
        }
        if (!map.isEmpty()) {
            this.LJL = map;
        }
    }

    public final void LJIIJJI(IVideoModel iVideoModel) {
        Object obj;
        List<VideoInfo> videoInfoList;
        if (iVideoModel == null) {
            return;
        }
        this.LJJJJLI = iVideoModel;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        HashMap map5 = new HashMap();
        HashMap map6 = new HashMap();
        HashMap map7 = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (iVideoModel.hasData() && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() > 0) {
            int i = 0;
            for (VideoInfo videoInfo : videoInfoList) {
                int mediatype = videoInfo.getMediatype();
                long valueLong = videoInfo.getValueLong(12);
                String valueStr = videoInfo.getValueStr(8);
                int valueInt = videoInfo.getValueInt(3);
                String string = videoInfo.getResolution().toString(mediatype);
                String valueStr2 = videoInfo.getValueStr(6);
                map.put(string, Long.valueOf(valueLong));
                map3.put(string, valueStr);
                map4.put(string, Integer.valueOf(valueInt));
                map5.put(Integer.valueOf(videoInfo.getValueInt(3)), videoInfo.getValueStr(15));
                map6.put(Integer.valueOf(videoInfo.getValueInt(3)), Integer.valueOf(i));
                map7.put(string, valueStr2);
                if (mediatype == 1) {
                    arrayList.add(Integer.valueOf(videoInfo.getValueInt(3)));
                } else {
                    arrayList2.add(Integer.valueOf(videoInfo.getValueInt(3)));
                }
                if (this.LJJJLZIJ && TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setVideoInfo i:");
                    sb.append(i);
                    sb.append(", resolution:");
                    sb.append(string);
                    sb.append(", size:");
                    sb.append(valueLong);
                    sb.append(",codec_type:");
                    sb.append(valueStr);
                    sb.append(", bitrate:");
                    sb.append(valueInt);
                    TTVideoEngineLog.i("VideoEventBase", StringBuilderCache.release(sb));
                }
                i++;
                int valueInt2 = videoInfo.getValueInt(42);
                if (mediatype == VideoRef.TYPE_AUDIO && ("dash".equals(valueStr2) || "bash".equals(valueStr2))) {
                    map2.put(Integer.valueOf(valueInt2), Long.valueOf(valueLong));
                }
            }
        }
        HashMap map8 = new HashMap();
        String dynamicType = iVideoModel.getDynamicType();
        map8.put("duration", Integer.valueOf(iVideoModel.getVideoRefInt(3)));
        map8.put("size", map);
        map8.put("audio_size", map2);
        map8.put("codec", map3);
        map8.put("vtype", map7);
        map8.put("dynamic_type", dynamicType);
        map8.put("bitrate", map4);
        map8.put("fileKey", map5);
        map8.put("bitrateMapTable", map6);
        map8.put("audio_bitrate", arrayList);
        map8.put("video_bitrate", arrayList2);
        this.LJJJJL = map8;
        if (!TextUtils.isEmpty(this.LJJJ) && (obj = map4.get(this.LJJJ)) != null) {
            this.LJJJI = ((Integer) obj).intValue();
        }
        this.LJJIL = dynamicType;
    }

    public final void LIZJ(String str, String str2) {
        Map map;
        Object obj;
        this.LJJIZ = str2;
        this.LJJJ = str;
        Map map2 = this.LJJJJL;
        if (map2 != null && (map = (Map) ((HashMap) map2).get("bitrate")) != null && (obj = map.get(this.LJJJ)) != null) {
            this.LJJJI = ((Integer) obj).intValue();
        }
    }

    public C2378241HwZ(InterfaceC2378251Hwa interfaceC2378251Hwa, boolean z, Context context) {
        this.LJJ = Integer.MIN_VALUE;
        this.LJJIII = Integer.MIN_VALUE;
        this.LJJIIJ = Integer.MIN_VALUE;
        this.LJJIIJZLJL = Integer.MIN_VALUE;
        this.LJJJIL = "";
        this.LJJJJ = "";
        this.LJJJJJ = Float.MIN_VALUE;
        C2378361Hwl c2378361Hwl = new C2378361Hwl();
        this.LJJLIIIJILLIZJL = c2378361Hwl;
        C2378361Hwl c2378361Hwl2 = new C2378361Hwl();
        this.LJJLIIIJJI = c2378361Hwl2;
        this.LJJLIIIJJIZ = Integer.MIN_VALUE;
        this.LJJLIIIJL = Integer.MIN_VALUE;
        this.LJJLIIIJLJLI = "";
        this.LJJLIIIJLLLLLLLZ = null;
        this.LJJLIL = Integer.MIN_VALUE;
        this.LJJLJ = Integer.MIN_VALUE;
        this.LJJZ = null;
        this.LJJZZI = Integer.MIN_VALUE;
        this.LJL = null;
        this.LJLI = -1;
        this.LIZ = interfaceC2378251Hwa;
        if (!PlayerSettingCenter.isTTUseNewTraceIdLogic()) {
            this.LJIILL = C0HKR.LIZ(null);
        }
        this.LJJZZIII = z;
        this.LJJJJZ = context;
        this.LJJ = 0;
        this.LJJIII = 0;
        this.LJJIIJ = 0;
        this.LJJIIJZLJL = 0;
        this.LJJJIL = "default";
        this.LJJJJ = "default";
        this.LJJJJJ = 1.0f;
        c2378361Hwl.LIZLLL = 0;
        c2378361Hwl2.LIZLLL = 0;
    }
}
