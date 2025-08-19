package Y;

import X.C119B;
import X.C1295430jhq;
import X.C2336111GPu;
import X.C2336131GPw;
import X.InterfaceC1295420jhp;
import com.GlobalProxyLancet;
import com.bytedance.android.ui.ec.widget.photodraweeview.ZoomableControllerImp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ARunnableS182S0200000_51 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$1(ARunnableS182S0200000_51 aRunnableS182S0200000_51) {
        ((ZoomableControllerImp) aRunnableS182S0200000_51.l0).lambda$zoomToPoint$1((Runnable) aRunnableS182S0200000_51.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS182S0200000_51 aRunnableS182S0200000_51) {
        com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp zoomableControllerImp = (com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp) aRunnableS182S0200000_51.l0;
        Runnable runnable = (Runnable) aRunnableS182S0200000_51.l1;
        zoomableControllerImp.LJIJJLI = false;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void run$0(ARunnableS182S0200000_51 aRunnableS182S0200000_51) throws JSONException {
        InterfaceC1295420jhp interfaceC1295420jhp = (InterfaceC1295420jhp) aRunnableS182S0200000_51.l0;
        C1295430jhq c1295430jhq = (C1295430jhq) aRunnableS182S0200000_51.l1;
        C2336111GPu c2336111GPu = (C2336111GPu) interfaceC1295420jhp;
        c2336111GPu.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - c2336111GPu.LIZ;
        try {
            new JSONObject().putOpt("request_time", Long.valueOf(jCurrentTimeMillis));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.sma15.SmartPhoneManager$1", "osu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ((C2336131GPw) C119B.LJ).LIZ("service_smartphone_network");
        c2336111GPu.LIZJ.LJFF(c2336111GPu.LIZIZ, c1295430jhq);
    }

    public ARunnableS182S0200000_51(com.bytedance.android.livesdk.interactivity.publicscreen.preview.ZoomableControllerImp zoomableControllerImp, int i) {
        this.$t = i;
        this.l0 = zoomableControllerImp;
        this.l1 = null;
    }

    public ARunnableS182S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
