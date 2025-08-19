package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* renamed from: X.19in, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21658619in {
    public static final List<String> LIZ = Collections.singletonList("EventsSenderUtils");
    public static final Map<String, InterfaceC21654019i3> LIZIZ = new ConcurrentHashMap();
    public static final C0H2O LIZJ = new C0H2N<Boolean>() { // from class: X.0H2O
        @Override // X.C0H2N
        public final Boolean LIZ(Object[] objArr) {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            boolean z;
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.applog.et_verify.EventVerify");
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.app1.uti.ref14", "getClassByName", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    };

    public static boolean LIZIZ(String str) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ;
        if (!LIZJ.LIZIZ(new Object[0]).booleanValue() || (interfaceC21654019i3LIZ = LIZ(str)) == null) {
            return false;
        }
        return interfaceC21654019i3LIZ.isEnable();
    }

    public static InterfaceC21654019i3 LIZ(String str) {
        C0H2O c0h2o = LIZJ;
        InterfaceC21654019i3 interfaceC21654019i3 = null;
        if (!c0h2o.LIZIZ(new Object[0]).booleanValue()) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        if (!concurrentHashMap.containsKey(str)) {
            if (c0h2o.LIZIZ(new Object[0]).booleanValue()) {
                Object objLIZ = C21663019jV.LIZ(str);
                if (objLIZ == null) {
                    objLIZ = AppLog.getInstance();
                }
                try {
                    Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.applog.et_verify.EventVerify").getConstructor(C21664919jo.class);
                    constructor.setAccessible(true);
                    InterfaceC21654019i3 interfaceC21654019i32 = (InterfaceC21654019i3) constructor.newInstance(objLIZ);
                    if (interfaceC21654019i32 != null) {
                        C21668519kO.LJIJJ().LJIIL(LIZ, "found event sender: {}", interfaceC21654019i32);
                    } else {
                        C21668519kO.LJIJJ().LIZJ(LIZ, "can't find event verify, should compile with ET", new Object[0]);
                    }
                    interfaceC21654019i3 = interfaceC21654019i32;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.app1.uti.EventsSenderUtils", "findIEventsSender", "java/lang/Exception", ProfileManager.VERSION);
                    C21668519kO.LJIJJ().LIZJ(LIZ, "can't find event verify, should compile with ET", new Object[0]);
                } catch (Throwable th) {
                    C21668519kO.LJIJJ().LIZJ(LIZ, "can't find event verify, should compile with ET", new Object[0]);
                    throw th;
                }
            }
            ((ConcurrentHashMap) LIZIZ).put(str, interfaceC21654019i3);
            return interfaceC21654019i3;
        }
        return (InterfaceC21654019i3) concurrentHashMap.get(str);
    }

    public static void LJ(String str, String str2) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ = LIZ(str);
        if (interfaceC21654019i3LIZ != null) {
            interfaceC21654019i3LIZ.LIZJ(str2);
        } else {
            C21668519kO.LJIJJ().LJIIJJI(LIZ, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void LJFF(long j, String str) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ = LIZ(str);
        if (interfaceC21654019i3LIZ != null) {
            interfaceC21654019i3LIZ.LJFF(j);
        } else {
            C21668519kO.LJIJJ().LJIIJJI(LIZ, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void LJII(String str, List<String> list) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ = LIZ(str);
        if (interfaceC21654019i3LIZ != null) {
            interfaceC21654019i3LIZ.LIZIZ(list);
        } else {
            C21668519kO.LJIJJ().LJIIJJI(LIZ, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void LIZLLL(String str, JSONArray jSONArray, String str2) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ = LIZ(str);
        if (interfaceC21654019i3LIZ != null) {
            interfaceC21654019i3LIZ.LIZLLL(str2, jSONArray);
        }
    }

    public static void LIZJ(Context context, String str, String str2) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ = LIZ(str);
        if (interfaceC21654019i3LIZ != null) {
            interfaceC21654019i3LIZ.LIZ(str2, context);
        } else {
            C21668519kO.LJIJJ().LJIIJJI(LIZ, "can't find ET, should compile with ET", new Object[0]);
        }
    }

    public static void LJI(Context context, String str, boolean z) {
        InterfaceC21654019i3 interfaceC21654019i3LIZ = LIZ(str);
        if (interfaceC21654019i3LIZ != null) {
            interfaceC21654019i3LIZ.LJ(z, context);
        } else {
            C21668519kO.LJIJJ().LJIIJJI(LIZ, "can't find ET, should compile with ET", new Object[0]);
        }
    }
}
