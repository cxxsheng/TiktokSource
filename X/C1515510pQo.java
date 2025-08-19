package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.BaseConfigImpl;
import com.bytedance.ies.android.rifle.initializer.IBaseConfig;
import com.bytedance.ies.bullet.service.base.lynx.ILynxConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;

/* renamed from: X.0pQo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515510pQo {
    public static InterfaceC1526700pir LIZ;
    public static InterfaceC1526670pio LIZIZ;
    public static InterfaceC1514920pPr LIZJ;

    public static InterfaceC1526700pir LIZ() {
        Object obj;
        Object objNewInstance;
        IBaseConfig baseConfigImpl;
        InterfaceC1526700pir interfaceC1526700pir = LIZ;
        if (interfaceC1526700pir != null) {
            return interfaceC1526700pir;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.rifle.RifleLynxImplProvider").getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.RifleImplProviders", "getLynxImplProvider", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (objNewInstance != null) {
            InterfaceC1526700pir interfaceC1526700pir2 = (InterfaceC1526700pir) objNewInstance;
            interfaceC1526700pir2.setDepend(new InterfaceC1515550pQs() { // from class: X.0pQp
            });
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBaseConfig.class, false);
            if (serviceFromMap != null) {
                baseConfigImpl = (IBaseConfig) serviceFromMap;
            } else {
                baseConfigImpl = new BaseConfigImpl();
            }
            ILynxConfig iLynxConfigLIZ = baseConfigImpl.LIZ();
            if (iLynxConfigLIZ != null) {
                interfaceC1526700pir2.initLynx(iLynxConfigLIZ);
            }
            Result.m1866constructorimpl(interfaceC1526700pir2);
            obj = interfaceC1526700pir2;
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            InterfaceC1526700pir interfaceC1526700pir3 = (InterfaceC1526700pir) obj2;
            LIZ = interfaceC1526700pir3;
            return interfaceC1526700pir3;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.lynx.IRifleLynxImplProvider");
    }

    public static InterfaceC1526670pio LIZIZ() {
        Object obj;
        Object objNewInstance;
        InterfaceC1526670pio interfaceC1526670pio = LIZIZ;
        if (interfaceC1526670pio != null) {
            return interfaceC1526670pio;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.rifle.RifleWebImplProvider").getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.RifleImplProviders", "getWebImplProvider", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (objNewInstance != null) {
            InterfaceC1526670pio interfaceC1526670pio2 = (InterfaceC1526670pio) objNewInstance;
            interfaceC1526670pio2.setDepend(new InterfaceC1526640pil() { // from class: X.0pQq
                @Override // X.InterfaceC1526640pil
                public final boolean LIZ(Context context, String str) {
                    return C1557890qXA.LIZJ(context, str, null, null, null);
                }
            });
            Result.m1866constructorimpl(interfaceC1526670pio2);
            obj = interfaceC1526670pio2;
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            InterfaceC1526670pio interfaceC1526670pio3 = (InterfaceC1526670pio) obj2;
            LIZIZ = interfaceC1526670pio3;
            return interfaceC1526670pio3;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.web.IRifleWebImplProvider");
    }

    public static InterfaceC1514920pPr LIZJ() {
        Object obj;
        Object objNewInstance;
        InterfaceC1514920pPr interfaceC1514920pPr = LIZJ;
        if (interfaceC1514920pPr != null) {
            return interfaceC1514920pPr;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.android.rifle.xbridge.RifleXBridgeImplProvider").getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.RifleImplProviders", "getXbridgeProvider", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (objNewInstance != null) {
            InterfaceC1514920pPr interfaceC1514920pPr2 = (InterfaceC1514920pPr) objNewInstance;
            interfaceC1514920pPr2.setDepend(new InterfaceC1513460pNV() { // from class: X.0pQr
                @Override // X.InterfaceC1513460pNV
                public final boolean LIZ(Context context, String str) {
                    return C1557890qXA.LIZJ(context, str, null, null, null);
                }
            });
            Result.m1866constructorimpl(interfaceC1514920pPr2);
            obj = interfaceC1514920pPr2;
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            InterfaceC1514920pPr interfaceC1514920pPr3 = (InterfaceC1514920pPr) obj2;
            LIZJ = interfaceC1514920pPr3;
            return interfaceC1514920pPr3;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.android.rifle.bridge.IRifleXBridgeProvider");
    }
}
