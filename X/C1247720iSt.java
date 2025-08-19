package X;

import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0iSt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247720iSt implements InterfaceC1247650iSm {
    public static C1247720iSt f;
    public static final Object g = new Object();
    public static int h = 0;
    public String a;
    public final RenamedArrayMap b = new RenamedArrayMap();
    public final RenamedArrayMap c = new RenamedArrayMap();
    public final RenamedArrayMap d = new RenamedArrayMap();
    public C1247720iSt e;

    @Override // X.InterfaceC1247650iSm
    public final String getTag() {
        return "ApmEvent";
    }

    public final String toString() {
        return super.toString();
    }

    public final void LJ() {
        this.a = "";
        this.b.clear();
        this.c.clear();
        this.d.clear();
        synchronized (g) {
            int i = h;
            if (i < 50) {
                this.e = f;
                f = this;
                h = i + 1;
            }
        }
    }

    public C1247720iSt(String str) {
        this.a = str;
    }

    public static C1247720iSt LIZLLL(String str) {
        synchronized (g) {
            C1247720iSt c1247720iSt = f;
            if (c1247720iSt != null) {
                f = c1247720iSt.e;
                c1247720iSt.e = null;
                h--;
                c1247720iSt.a = str;
                return c1247720iSt;
            }
            return new C1247720iSt(str);
        }
    }

    public final void LIZ(Object obj, String str) {
        this.b.put(str, obj);
    }

    public static C1247720iSt LIZJ(long j, String str) {
        int i;
        C1247720iSt c1247720iStLIZLLL = LIZLLL("sky_eye_apm_log");
        c1247720iStLIZLLL.LIZ("MethodTimeCost", "EventName");
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            i = 1;
        } else {
            i = 0;
        }
        c1247720iStLIZLLL.LIZ(Integer.valueOf(i), "MainThread");
        c1247720iStLIZLLL.c.put(str, Long.valueOf(j));
        return c1247720iStLIZLLL;
    }

    public static C1247720iSt LIZIZ(long j, String str, String str2, boolean z) {
        C1247720iSt c1247720iStLIZLLL = LIZLLL("helios_api_statistics");
        c1247720iStLIZLLL.LIZ(str, "type");
        c1247720iStLIZLLL.LIZ(Boolean.valueOf(z), "is_front");
        c1247720iStLIZLLL.c.put(str2, Long.valueOf(j));
        C1247770iSy.LIZIZ("Helios-Frequency-Manager", super.toString());
        return c1247720iStLIZLLL;
    }
}
