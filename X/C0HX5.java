package X;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HX5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HX5 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0HX2 a;
    public final /* synthetic */ C446690HWu b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ JSONObject f;
    public final /* synthetic */ Map g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ C446540HWf i;

    @Override // java.lang.Runnable
    public final void run() {
        final String className;
        try {
            Intent uri = Intent.parseUri(this.a.LIZIZ, 0);
            if (uri != null) {
                C446540HWf c446540HWf = this.i;
                Map map = this.g;
                c446540HWf.getClass();
                C446540HWf.LJIIIIZZ(uri, map);
                if (uri.getComponent() != null) {
                    className = uri.getComponent().getClassName();
                } else {
                    className = "";
                }
                C446540HWf c446540HWf2 = this.i;
                String str = this.b.LIZ;
                List<String> list = this.a.LJI;
                c446540HWf2.getClass();
                if (!C446540HWf.LIZJ(str, list)) {
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "send_receiver", className, "not wakeup because partner is alive", this.d, this.e, this.f));
                    return;
                }
                try {
                    this.i.a.sendBroadcast(uri);
                    this.i.getClass();
                    C0HTH.LIZ("WakeUpService", "wakeupComponent sendBroadcast success");
                    if (this.h) {
                        this.i.b.postDelayed(new Runnable() { // from class: X.0HXU
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str2;
                                C0HX5 c0hx5 = this.b;
                                boolean zLIZIZ = c0hx5.i.LIZIZ(c0hx5.b.LIZ);
                                JSONObject jSONObject = this.b.f;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                if (zLIZIZ) {
                                    str2 = ProfileManager.VERSION;
                                } else {
                                    str2 = "0";
                                }
                                try {
                                    jSONObject.put("is_real_success", str2);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService$9$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (zLIZIZ) {
                                    C0HLL c0hllLJII = C443700HLh.LIZ.LJII();
                                    C0HX5 c0hx52 = this.b;
                                    ((C0HWL) c0hllLJII).LJIILLIIL(C0HWN.LIZJ(c0hx52.b, c0hx52.c, "send_receiver", className, c0hx52.d, c0hx52.e, jSONObject));
                                    return;
                                }
                                C0HLL c0hllLJII2 = C443700HLh.LIZ.LJII();
                                C0HX5 c0hx53 = this.b;
                                ((C0HWL) c0hllLJII2).LJIILLIIL(C0HWN.LIZ(c0hx53.b, c0hx53.c, "send_receiver", className, "bind service return false", c0hx53.d, c0hx53.e, jSONObject));
                            }
                        }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        return;
                    }
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZJ(this.b, this.c, "send_receiver", className, this.d, this.e, this.f));
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService$9", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "send_receiver", className, th.toString(), this.d, this.e, this.f));
                    this.i.getClass();
                    C0HTH.LIZJ("WakeUpService", "wakeupComponent sendBroadcast error", th);
                    return;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.WakeUpService$9", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            this.i.getClass();
            C0HTH.LIZJ("WakeUpService", "wakeupComponent send broadcast parse intent failed", th2);
        }
        ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "send_receiver", "unknown_component_name", "partner.component.uri parse intent failed", this.d, this.e, this.f));
    }

    public C0HX5(C446540HWf c446540HWf, C0HX2 c0hx2, C446690HWu c446690HWu, int i, String str, boolean z, JSONObject jSONObject, Map map, boolean z2) {
        this.i = c446540HWf;
        this.a = c0hx2;
        this.b = c446690HWu;
        this.c = i;
        this.d = str;
        this.e = z;
        this.f = jSONObject;
        this.g = map;
        this.h = z2;
    }
}
