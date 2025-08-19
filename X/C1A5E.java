package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider;
import com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient;
import com.bytedance.frameworks.baselib.network.http.cronet.TTNetThreadConfig;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.HttpURLConnection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: X.1A5E, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A5E extends AbstractC2177321A3b implements ICronetClient.ICronetBootFailureCheckerProvider, ICronetClient.ICronetThreadStackOptFailureCheckerProvider {
    public static volatile int LIZ = 0;
    public static Context LIZIZ = null;
    public static ICronetClient LIZJ = null;
    public static volatile C1A5E LIZLLL = null;
    public static volatile boolean LJ = true;
    public static volatile String LJFF;
    public static volatile String LJI;
    public static final ConcurrentHashMap<String, Integer> LJII = new ConcurrentHashMap<>();
    public static final Map<String, Integer> LJIIIIZZ = new ConcurrentHashMap();
    public static volatile ICronetAppProvider LJIIIZ;
    public static InterfaceC2177721A4p LJIIJ;
    public static InterfaceC2177731A4q LJIIJJI;
    public static InterfaceC2177741A4r LJIIL;
    public static InterfaceC2177751A4s LJIILIIL;

    public static void LIZ() {
        if (LIZJ != null) {
        } else {
            throw new UnsupportedOperationException("CronetEngine has not been initialized.");
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient.ICronetThreadStackOptFailureCheckerProvider
    public final String getThreadStackInitReason() {
        InterfaceC2177741A4r interfaceC2177741A4r = LJIIL;
        if (interfaceC2177741A4r == null) {
            return null;
        }
        return ((C1A5G) interfaceC2177741A4r).LJIIJJI.toString();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient.ICronetBootFailureCheckerProvider
    public final boolean isCronetBootFailureExpected() {
        InterfaceC2177721A4p interfaceC2177721A4p = LJIIJ;
        if (interfaceC2177721A4p == null) {
            return false;
        }
        return interfaceC2177721A4p.isCronetBootFailureExpected();
    }

    public static void LJ() {
        if (LIZJ == null) {
            String str = "";
            if (StringUtils.isEmpty("")) {
                str = "org.chromium.CronetClient";
            }
            try {
                Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
                if (objNewInstance instanceof ICronetClient) {
                    LIZJ = (ICronetClient) objNewInstance;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.ss", "trres5imp", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.ICronetClient.ICronetThreadStackOptFailureCheckerProvider
    public final boolean isCronetThreadStackOptFailureExpected() {
        InterfaceC2177741A4r interfaceC2177741A4r = LJIIL;
        if (interfaceC2177741A4r != null) {
            C1A5G c1a5g = (C1A5G) interfaceC2177741A4r;
            c1a5g.getClass();
            try {
                if (c1a5g.LJIIIIZZ) {
                    c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.CALLED_MULIT_TIMES;
                    return false;
                }
                String strLIZIZ = ProcessUtils.LIZIZ(c1a5g.LJIIJ);
                c1a5g.LJII = strLIZIZ;
                if (TextUtils.isEmpty(strLIZIZ)) {
                    c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.PROCESS_NAME_NULL;
                    return false;
                }
                c1a5g.LJIIIIZZ = true;
                c1a5g.LIZIZ = c1a5g.LJI.getBoolean("enable_stack_opt", false);
                c1a5g.LIZJ = c1a5g.LJI.getBoolean("enable_stack_opt_fallback_fix", true);
                c1a5g.LJFF = c1a5g.LJI.getLong("stack_opt_fallback_fix_interval_s", 10800L);
                c1a5g.LIZLLL = c1a5g.LJI.getInt(c1a5g.LIZ("stack_opt_failures"), 0);
                c1a5g.LJ = c1a5g.LJI.getLong(c1a5g.LIZ("stack_opt_failure_timestamp"), 0L);
                if (c1a5g.LIZJ && c1a5g.LIZLLL > 0 && System.currentTimeMillis() - c1a5g.LJ > TimeUnit.SECONDS.toMillis(c1a5g.LJFF)) {
                    c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.FALLBACK_FIX;
                    c1a5g.LIZLLL = 0;
                }
                if (c1a5g.LIZIZ && c1a5g.LIZLLL == 0) {
                    c1a5g.LJI.storeInt(c1a5g.LIZ("stack_opt_failures"), c1a5g.LIZLLL + 1);
                    c1a5g.LJI.storeLong(c1a5g.LIZ("stack_opt_failure_timestamp"), System.currentTimeMillis());
                    c1a5g.LJIIIZ = true;
                    if (c1a5g.LJIIJJI != TTNetThreadConfig.ThreadStackInitReason.FALLBACK_FIX) {
                        c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.OPT_EFFECTIVE;
                        return true;
                    }
                    return true;
                }
                if (!c1a5g.LIZIZ) {
                    c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.TNC_DISABLED;
                    return false;
                }
                c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.CRASH_HAPPENED;
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ttn.con1.MultiProcStackOptConfig", "isCronetThreadStackOptFailureExpected", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                c1a5g.LJIIJJI = TTNetThreadConfig.ThreadStackInitReason.HAS_EXCEPTION;
            }
        }
        return false;
    }

    public C1A5E(Context context) {
        LIZIZ = context.getApplicationContext();
    }

    public static C1A5E LIZIZ(Context context) {
        if (LIZLLL == null) {
            synchronized (C1A5E.class) {
                if (LIZLLL == null) {
                    LIZLLL = new C1A5E(context);
                    LJ();
                }
            }
        }
        return LIZLLL;
    }

    public static void LJI(JSONObject jSONObject) {
        int iOptInt;
        ((ConcurrentHashMap) LJIIIIZZ).clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next) && (iOptInt = jSONObject.optInt(next)) > 0 && iOptInt <= 20971520) {
                ((ConcurrentHashMap) LJIIIIZZ).put(next, Integer.valueOf(iOptInt));
            }
        }
    }

    public static void LJII(JSONObject jSONObject) {
        LJII.clear();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            int iOptInt = jSONObject.optInt(next);
            if (!TextUtils.isEmpty(next) && iOptInt >= 16384 && iOptInt <= 10485760) {
                LJII.put(next, Integer.valueOf(iOptInt));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x005b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a A[SYNTHETIC] */
    @Override // com.bytedance.retrofit2.client.Client
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.client.SsCall newSsCall(final com.bytedance.retrofit2.client.Request r11) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A5E.newSsCall(com.bytedance.retrofit2.client.Request):com.bytedance.retrofit2.client.SsCall");
    }

    public static HttpURLConnection LIZJ(String str, BaseHttpRequestInfo baseHttpRequestInfo) {
        boolean zLIZIZ;
        LJ();
        ICronetClient iCronetClient = LIZJ;
        if (iCronetClient != null) {
            iCronetClient.setCronetBootFailureCheckerProvider(LIZLLL);
            LIZJ.setCronetThreadStackOptFailureCheckerProvider(LIZLLL);
            ICronetClient iCronetClient2 = LIZJ;
            Context context = LIZIZ;
            InterfaceC2177731A4q interfaceC2177731A4q = LJIIJJI;
            if (interfaceC2177731A4q == null) {
                zLIZIZ = false;
            } else {
                zLIZIZ = interfaceC2177731A4q.LIZIZ();
            }
            return iCronetClient2.openConnection(context, str, zLIZIZ, NetworkParams.getUserAgent(), baseHttpRequestInfo, LJIIIZ);
        }
        throw new IllegalArgumentException("CronetClient is null");
    }

    public static void LJFF(JSONObject jSONObject, SharedPreferences sharedPreferences) {
        if (jSONObject != null) {
            LIZ = jSONObject.optInt("cronet_inputstream_buff_size", 0);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("post_body_buffer_size");
                if (jSONObjectOptJSONObject != null) {
                    LJII(jSONObjectOptJSONObject);
                    LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                } else {
                    LJII.clear();
                    LJFF = "";
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("path_cronet_inputstream_buff_size");
                if (jSONObjectOptJSONObject2 != null) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
                    if (LJI != null && strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.equals(LJI)) {
                        return;
                    }
                    LJI(jSONObjectOptJSONObject2);
                    LJI = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                } else {
                    ((ConcurrentHashMap) LJIIIIZZ).clear();
                    LJI = "";
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.ss", "trubobufsicon", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (sharedPreferences != null) {
            LIZ = sharedPreferences.getInt("cronet_inputstream_buff_size", 0);
            String string = sharedPreferences.getString("post_body_buffer_size", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    LJII(new JSONObject(string));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.fr.bas.n.ht.cro.im.ss", "trubobufsicon", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            String string2 = sharedPreferences.getString("path_cronet_inputstream_buff_size", "");
            if (!TextUtils.isEmpty(string2)) {
                try {
                    LJI(new JSONObject(string2));
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.fr.bas.n.ht.cro.im.ss", "trubobufsicon", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public final void LIZLLL(boolean z, boolean z2, boolean z3, ICronetAppProvider iCronetAppProvider) {
        LJ();
        ICronetClient iCronetClient = LIZJ;
        if (iCronetClient != null) {
            iCronetClient.setCronetBootFailureCheckerProvider(this);
            LIZJ.setCronetThreadStackOptFailureCheckerProvider(this);
            LIZJ.tryCreateCronetEngine(LIZIZ, false, z, false, z2, NetworkParams.getUserAgent(), z3, iCronetAppProvider);
        }
    }
}
