package X;

import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HKW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKW implements C0HKX {
    public static volatile C0HKW b;
    public List<C0HKX> a = Collections.emptyList();

    @Override // X.C0HKX
    public final void LIZIZ() {
    }

    public static C0HKW LJ() {
        if (b == null) {
            synchronized (C0HKW.class) {
                if (b == null) {
                    b = new C0HKW();
                }
            }
        }
        return b;
    }

    @Override // X.C0HKY
    public final void LIZLLL() {
        List<C0HKX> list = this.a;
        if (list != null) {
            Iterator<C0HKX> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZLLL();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "onNotifyDestroy", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.C0HKX
    public final void onStart() {
        List<C0HKX> list = this.a;
        if (list != null) {
            Iterator<C0HKX> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().onStart();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "ost", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.C0HKX
    public final void LIZJ(Context context) {
        new C0HDM() { // from class: X.0HK4
            @Override // X.C0HDM
            public void onEvent(Context context2, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
                C0HZ3.LJIJI().onEvent(context2, str, str2, str3, j, j2, jSONObject);
            }
        };
        List<C0HKX> list = this.a;
        if (list != null) {
            for (C0HKX c0hkx : list) {
                try {
                    c0hkx.LIZIZ();
                    c0hkx.LIZJ(context);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "initOnApplication", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.C0HKY
    public final void LJFF(Intent intent) {
        List<C0HKX> list = this.a;
        if (list != null) {
            Iterator<C0HKX> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LJFF(intent);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "onNotifyServiceStart", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.C0HKY
    public final void LJII(Context context) {
        List<C0HKX> list = this.a;
        if (list != null) {
            Iterator<C0HKX> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LJII(context);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "onNotifyServiceCreate", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.C0HKX
    public final void LIZ(Context context, Map<String, String> map) {
        List<C0HKX> list = this.a;
        if (list != null) {
            Iterator<C0HKX> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LIZ(context, map);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "handleAppLogUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }

    @Override // X.C0HKX
    public final void LJI(Context context, JSONObject jSONObject) {
        List<C0HKX> list = this.a;
        if (list != null) {
            Iterator<C0HKX> it = list.iterator();
            while (it.hasNext()) {
                try {
                    it.next().LJI(context, jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.thi2.PushLifeManager", "onSetSettingsData", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
