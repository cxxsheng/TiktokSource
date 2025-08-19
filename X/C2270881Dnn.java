package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1Dnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270881Dnn {
    public static boolean LIZLLL;
    public final Context LIZ;
    public InterfaceC2270901Dnp LIZIZ;
    public String LIZJ;

    public static void LIZIZ(InterfaceC2270911Dnq interfaceC2270911Dnq) {
        if (interfaceC2270911Dnq != null) {
            C2270891Dno c2270891Dno = (C2270891Dno) interfaceC2270911Dnq;
            C2270881Dnn c2270881Dnn = c2270891Dno.LIZIZ;
            InterfaceC2270911Dnq interfaceC2270911Dnq2 = c2270891Dno.LIZ;
            c2270881Dnn.getClass();
            LIZIZ(interfaceC2270911Dnq2);
        }
    }

    public static InterfaceC2270901Dnp LIZ(String str) {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).newInstance();
            if (objNewInstance instanceof InterfaceC2270901Dnp) {
                return (InterfaceC2270901Dnp) objNewInstance;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.map.api.plu.MapPluginManager", "gins1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static void LIZJ(InterfaceC2270911Dnq interfaceC2270911Dnq) {
        if (interfaceC2270911Dnq != null) {
            C2270891Dno c2270891Dno = (C2270891Dno) interfaceC2270911Dnq;
            C2270881Dnn c2270881Dnn = c2270891Dno.LIZIZ;
            c2270881Dnn.LIZIZ.loadLocalPlugin(c2270881Dnn.LIZ, c2270881Dnn.LIZJ);
            C2270881Dnn c2270881Dnn2 = c2270891Dno.LIZIZ;
            InterfaceC2270911Dnq interfaceC2270911Dnq2 = c2270891Dno.LIZ;
            c2270881Dnn2.getClass();
            LIZJ(interfaceC2270911Dnq2);
            LIZLLL = true;
        }
    }

    public C2270881Dnn(Context context) {
        this.LIZ = context;
        this.LIZIZ = null;
        InterfaceC2270901Dnp interfaceC2270901DnpLIZ = LIZ("com.bytedance.map.aweme.plugin.AwemePluginServiceImpl");
        this.LIZIZ = interfaceC2270901DnpLIZ;
        if (interfaceC2270901DnpLIZ == null) {
            this.LIZIZ = LIZ("com.ss.android.ugc.aweme.poi_map");
        }
        InterfaceC2270901Dnp interfaceC2270901Dnp = this.LIZIZ;
        if (interfaceC2270901Dnp != null) {
            this.LIZJ = interfaceC2270901Dnp.getPluginPackageName();
        }
    }
}
