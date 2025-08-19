package X;

import Y.ACallableS108S0200000_10;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Api;
import com.bytedance.bdinstall.BaseWorker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9K {
    public C0I9L LIZ;
    public C0I9M LIZIZ;
    public volatile String LIZJ;

    public final void LIZIZ(C466050I9g c466050I9g, C0I9W c0i9w) throws ExecutionException, InterruptedException, TimeoutException {
        long j;
        if (this.LIZ == null) {
            this.LIZ = (C0I9L) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdinstall.ticket.TicketGuardAdapter").getConstructor(C466050I9g.class).newInstance(c466050I9g);
        }
        Future futureSubmit = C442550HGw.LIZJ(C442550HGw.LIZ(C442550HGw.LIZIZ)).submit(new ACallableS108S0200000_10(c0i9w, this, 6));
        int i = C0IAF.LIZIZ.LJI.LIZIZ;
        if (i > 0) {
            j = i;
        } else {
            j = 200;
        }
        futureSubmit.get(j, TimeUnit.MILLISECONDS);
    }

    public final void LIZ(C0HNE c0hne, C0I9F c0i9f, List<Map<String, String>> list) {
        if (c0i9f != null && this.LIZ != null) {
            final Map<String, String> map = null;
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    Map<String, String> map2 = list.get(i);
                    if (map2 != null) {
                        c0i9f.LIZIZ("ticket", map2.get("ticket"));
                        c0i9f.LIZIZ("ts_sign", map2.get("ts_sign"));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("TicketGuard# parse ticketData by response ");
                        sb.append(map2);
                        C0I9Q.LIZ(StringBuilderCache.release(sb));
                        map = map2;
                    }
                }
            }
            if (this.LIZIZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TicketGuard# TicketParseResultCallback , ");
                sb2.append(map);
                C0I9Q.LIZ(StringBuilderCache.release(sb2));
                final C0I9N c0i9n = (C0I9N) this.LIZIZ;
                c0i9n.getClass();
                if (map != null) {
                    new Runnable() { // from class: X.0I9s
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r4v0, types: [X.0I9a, com.bytedance.bdinstall.BaseWorker] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0I9X c0i9x = c0i9n.LIZ.LIZIZ;
                            ?? r4 = new BaseWorker(c0i9x.a, c0i9x.e, c0i9x.b, map) { // from class: X.0I9a
                                public final C466050I9g LJII;
                                public final C0IBU LJIIIIZZ;
                                public final C0I9B LJIIIZ;
                                public final Map<String, String> LJIIJ;
                                public final C466150I9q LJIIJJI;

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final String LIZJ() {
                                    return "ticketGuard";
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final void LJ() {
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final void LJFF() {
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final long LJI() {
                                    return 0L;
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final long[] LIZLLL() {
                                    return C0I9Y.LJIILIIL;
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final void LIZ() {
                                    Map<String, Long> map3;
                                    C0I9L c0i9l = this.LJIIIZ.LJIILLIIL.LIZ;
                                    if (c0i9l != null) {
                                        map3 = c0i9l.getTimestamp();
                                    } else {
                                        map3 = new HashMap<>();
                                    }
                                    if (map3.size() > 0) {
                                        this.LJIIJJI.LIZIZ = map3;
                                    }
                                    C466050I9g c466050I9g = this.LJII;
                                    if (C0IAF.LIZ().LJ) {
                                        C466080I9j.LIZIZ().LJ(c466050I9g.LIZ).onEvent(c466050I9g, "dr_verify_result");
                                    }
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final boolean LIZIZ() {
                                    boolean z;
                                    boolean z2;
                                    List<Pair<String, String>> arrayList;
                                    boolean zLJI = false;
                                    try {
                                        JSONObject jSONObjectLJIIJ = LJIIJ();
                                        String string = Uri.parse(this.LJIIIIZZ.b.c).buildUpon().appendQueryParameter("req_id", C0IB9.LIZ()).build().toString();
                                        if (!TextUtils.isEmpty(jSONObjectLJIIJ.optString("device_id")) && !TextUtils.isEmpty(jSONObjectLJIIJ.optString("install_id"))) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        String strOptString = this.LJIIIZ.LJIIIIZZ.optString("klink_eii");
                                        C466050I9g c466050I9g = this.LJII;
                                        InterfaceC444260HNl interfaceC444260HNl = c466050I9g.LIZIZ;
                                        C0HNG c0hng = C0IAF.LIZIZ.LJI.LIZ;
                                        if (c466050I9g.LJIIZILJ) {
                                            z2 = c466050I9g.LJJII;
                                        } else {
                                            z2 = true;
                                        }
                                        InterfaceC444250HNk interfaceC444250HNk = c466050I9g.LJIJ;
                                        C0I9K c0i9k = this.LJIIIZ.LJIILLIIL;
                                        String str = this.LJIIJ.get("ts_sign");
                                        C0I9L c0i9l = c0i9k.LIZ;
                                        if (c0i9l != null) {
                                            arrayList = c0i9l.consumerTicketData(string, str, strOptString, false);
                                        } else {
                                            arrayList = new ArrayList<>();
                                        }
                                        zLJI = Api.LJI(interfaceC444260HNl, c0hng, string, jSONObjectLJIIJ, z2, interfaceC444250HNk, z, arrayList);
                                        if (zLJI) {
                                            this.LJFF = true;
                                        }
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("TicketGuard# [after verify] response result ");
                                        sb3.append(zLJI);
                                        C0I9Q.LIZ(StringBuilderCache.release(sb3));
                                        return zLJI;
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bdinstall.VerifyTicketWorker", "dowor", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return zLJI;
                                    }
                                }

                                public final JSONObject LJIIJ() throws JSONException {
                                    JSONObject jSONObject = new JSONObject();
                                    JSONObject jSONObject2 = new JSONObject();
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        JSONObject jSONObject4 = this.LJIIIZ.LJIIIIZZ;
                                        jSONObject2.put("device_id", jSONObject4.optString("device_id"));
                                        jSONObject2.put("installation_id", jSONObject4.optString("install_id"));
                                        jSONObject2.put(Constants.APP_ID, jSONObject4.optString("aid"));
                                        jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, jSONObject4.optString(Constants.EXTRA_KEY_APP_VERSION));
                                        jSONObject2.put("sdk_version", jSONObject4.optString("sdk_version"));
                                        jSONObject3.put("klink_edi", jSONObject4.optString("klink_edi"));
                                        jSONObject3.put("klink_eii", jSONObject4.optString("klink_eii"));
                                        jSONObject.put("basic_context", jSONObject2);
                                        jSONObject.put("security_context", jSONObject3);
                                        C0I9Q.LIZ("TicketGuard# [before verify] doVerify request body is " + jSONObject);
                                        return jSONObject;
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.bdinstall.VerifyTicketWorker", "buildBody", "org/json/JSONException", ProfileManager.VERSION);
                                        throw new RuntimeException(e);
                                    }
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final void LJII(boolean z) {
                                    this.LJIIJJI.LIZLLL = !z ? 1 : 0;
                                }

                                @Override // com.bytedance.bdinstall.BaseWorker
                                public final void LJIIIIZZ(int i2) {
                                    this.LJIIJJI.LIZJ = i2;
                                }

                                {
                                    super(c466050I9g.LIZJ, c466050I9g);
                                    this.LJII = c466050I9g;
                                    this.LJIIIIZZ = c0ibu;
                                    this.LJIIIZ = c0i9b;
                                    this.LJIIJ = map;
                                    this.LJIIJJI = C466080I9j.LIZIZ().LJ(c466050I9g.LIZ);
                                }
                            };
                            C0I9Q.LIZ("dispatcher# verifyTicketWorker");
                            C465990I9a c465990I9a = c0i9x.k;
                            if (c465990I9a != null) {
                                c465990I9a.LJFF = true;
                                QmiHandler.removeMessages2(c0i9x.c, 1235, c465990I9a);
                            }
                            c0i9x.k = r4;
                            c0i9x.LJII(r4, false);
                        }
                    }.run();
                }
            }
        }
    }
}
