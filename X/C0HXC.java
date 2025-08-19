package X;

import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HXC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXC implements Runnable {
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
        try {
            Uri uri = Uri.parse(this.a.LIZIZ);
            if (uri != null) {
                C446540HWf c446540HWf = this.i;
                String str = this.b.LIZ;
                List<String> list = this.a.LJI;
                c446540HWf.getClass();
                if (!C446540HWf.LIZJ(str, list)) {
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "query_provider", this.a.LIZIZ, "not wakeup because partner is alive", this.d, this.e, this.f));
                    return;
                }
                C446540HWf c446540HWf2 = this.i;
                Map map = this.g;
                c446540HWf2.getClass();
                try {
                    Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.i.a.getContentResolver(), C446540HWf.LIZ(uri, map), null, null, null, null);
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                        cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    }
                    this.i.getClass();
                    C0HTH.LIZ("WakeUpService", "wakeupComponent query success");
                    if (this.h) {
                        C446540HWf c446540HWf3 = this.i;
                        String str2 = this.a.LIZIZ;
                        c446540HWf3.getClass();
                        if (C446540HWf.LJIIJ(str2)) {
                            this.i.b.postDelayed(new Runnable() { // from class: X.0HXS
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str3;
                                    C0HXC c0hxc = this.a;
                                    boolean zLIZIZ = c0hxc.i.LIZIZ(c0hxc.b.LIZ);
                                    JSONObject jSONObject = this.a.f;
                                    if (jSONObject == null) {
                                        jSONObject = new JSONObject();
                                    }
                                    if (zLIZIZ) {
                                        str3 = ProfileManager.VERSION;
                                    } else {
                                        str3 = "0";
                                    }
                                    try {
                                        jSONObject.put("is_real_success", str3);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService$8$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    if (zLIZIZ) {
                                        C0HLL c0hllLJII = C443700HLh.LIZ.LJII();
                                        C0HXC c0hxc2 = this.a;
                                        ((C0HWL) c0hllLJII).LJIILLIIL(C0HWN.LIZJ(c0hxc2.b, c0hxc2.c, "query_provider", c0hxc2.a.LIZIZ, c0hxc2.d, c0hxc2.e, jSONObject));
                                        return;
                                    }
                                    C0HLL c0hllLJII2 = C443700HLh.LIZ.LJII();
                                    C0HXC c0hxc3 = this.a;
                                    ((C0HWL) c0hllLJII2).LJIILLIIL(C0HWN.LIZ(c0hxc3.b, c0hxc3.c, "query_provider", c0hxc3.a.LIZIZ, "bind service return false", c0hxc3.d, c0hxc3.e, jSONObject));
                                }
                            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                            return;
                        }
                    }
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZJ(this.b, this.c, "query_provider", this.a.LIZIZ, this.d, this.e, this.f));
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "query_provider", this.a.LIZIZ, th.toString(), this.d, this.e, this.f));
                    this.i.getClass();
                    C0HTH.LIZJ("WakeUpService", "wakeupComponent query error", th);
                    return;
                }
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.all.ser.im.WakeUpService$8", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            this.i.getClass();
            C0HTH.LIZJ("WakeUpService", "wakeupComponent query parse uri failed", th2);
        }
        ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "query_provider", this.a.LIZIZ, "partner.component.uri parse uri failed", this.d, this.e, this.f));
    }

    public C0HXC(C446540HWf c446540HWf, C0HX2 c0hx2, C446690HWu c446690HWu, int i, String str, boolean z, JSONObject jSONObject, Map map, boolean z2) {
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
