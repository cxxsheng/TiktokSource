package X;

import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0HXJ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HXJ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Uri a;
    public final /* synthetic */ C446690HWu b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C0HXN d;
    public final /* synthetic */ String e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ JSONObject g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ C446540HWf i;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.i.a.getContentResolver(), this.a, null, null, null, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
            }
            this.i.getClass();
            C0HTH.LIZ("WakeUpService", "wakeupProvider query success");
            if (this.h) {
                C446540HWf c446540HWf = this.i;
                String str = this.d.LIZ;
                c446540HWf.getClass();
                if (C446540HWf.LJIIJ(str)) {
                    this.i.b.postDelayed(new Runnable() { // from class: X.0HXL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2;
                            C0HXJ c0hxj = this.a;
                            boolean zLIZIZ = c0hxj.i.LIZIZ(c0hxj.b.LIZ);
                            this.a.i.getClass();
                            C0HTH.LIZ("WakeUpService", "wakeupProvider extra success");
                            JSONObject jSONObject = this.a.g;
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
                                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService$20$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (zLIZIZ) {
                                C0HLL c0hllLJII = C443700HLh.LIZ.LJII();
                                C0HXJ c0hxj2 = this.a;
                                ((C0HWL) c0hllLJII).LJIILLIIL(C0HWN.LIZJ(c0hxj2.b, c0hxj2.c, "query_provider", c0hxj2.d.LIZ, c0hxj2.e, c0hxj2.f, jSONObject));
                                return;
                            }
                            C0HLL c0hllLJII2 = C443700HLh.LIZ.LJII();
                            C0HXJ c0hxj3 = this.a;
                            ((C0HWL) c0hllLJII2).LJIILLIIL(C0HWN.LIZ(c0hxj3.b, c0hxj3.c, "query_provider", c0hxj3.d.LIZ, "bind service return false", c0hxj3.e, c0hxj3.f, jSONObject));
                        }
                    }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    return;
                }
            }
            ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZJ(this.b, this.c, "query_provider", this.d.LIZ, this.e, this.f, this.g));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService$20", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            ((C0HWL) C443700HLh.LIZ.LJII()).LJIILLIIL(C0HWN.LIZ(this.b, this.c, "query_provider", this.d.LIZ, th.toString(), this.e, this.f, this.g));
            this.i.getClass();
            C0HTH.LIZJ("WakeUpService", "wakeupProvider query error", th);
        }
    }

    public C0HXJ(C446540HWf c446540HWf, Uri uri, C446690HWu c446690HWu, int i, C0HXN c0hxn, String str, boolean z, JSONObject jSONObject, boolean z2) {
        this.i = c446540HWf;
        this.a = uri;
        this.b = c446690HWu;
        this.c = i;
        this.d = c0hxn;
        this.e = str;
        this.f = z;
        this.g = jSONObject;
        this.h = z2;
    }
}
