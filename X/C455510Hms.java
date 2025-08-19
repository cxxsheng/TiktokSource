package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0Hms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455510Hms implements InterfaceC455570Hmy, InterfaceC455540Hmv, InterfaceC455550Hmw {
    @Override // X.InterfaceC455540Hmv
    public final void LIZJ(Application application) {
        ArrayList arrayList;
        ConcurrentHashMap<Class, Object> concurrentHashMap = C455520Hmt.LIZ;
        if (concurrentHashMap.values() == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(concurrentHashMap.values());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof InterfaceC455540Hmv) && !(next instanceof C455510Hms)) {
                try {
                    ((InterfaceC455540Hmv) next).LIZJ(application);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.use88.dat.com.UGDataSdkAdapter", "initInApplication", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.InterfaceC455550Hmw
    public final void LIZLLL(JSONObject jSONObject) {
        ArrayList arrayList;
        ConcurrentHashMap<Class, Object> concurrentHashMap = C455520Hmt.LIZ;
        if (concurrentHashMap.values() == null) {
            arrayList = new ArrayList();
        } else {
            arrayList = new ArrayList(concurrentHashMap.values());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof InterfaceC455550Hmw) && !(next instanceof C455510Hms)) {
                try {
                    ((InterfaceC455550Hmw) next).LIZLLL(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.use88.dat.com.UGDataSdkAdapter", "configWithSettings", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
