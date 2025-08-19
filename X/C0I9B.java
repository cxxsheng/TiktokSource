package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9B, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I9B {
    public static final C453200Hj9 LJIJI;
    public C0IBU LIZLLL;
    public final Context LJ;
    public final C466050I9g LJFF;
    public final C0I9P LJI;
    public C0I9F LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public C0IBH LJIILIIL;
    public final C466410IAq LJIILJJIL;
    public C0I9C LJIILL;
    public final C0I9K LJIILLIIL;
    public C0I9J LJIIZILJ;
    public final Map<Class<?>, AbstractC453210HjA> LIZ = new LinkedHashMap(32);
    public final Object LIZIZ = new Object();
    public boolean LIZJ = false;
    public volatile boolean LJII = false;
    public final AtomicBoolean LJIIL = new AtomicBoolean(false);
    public int LJIJ = 0;
    public JSONObject LJIIIIZZ = new JSONObject();

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Hj9] */
    static {
        new AtomicBoolean(true);
        LJIJI = new AbstractC442510HGs<C453180Hj7>() { // from class: X.0Hj9
            @Override // X.AbstractC442510HGs
            public final C453180Hj7 LIZ(Object[] objArr) {
                return new C453180Hj7((Context) objArr[0], (C0IBU) objArr[2], (C466050I9g) objArr[1]);
            }
        };
    }

    public final String LIZJ() {
        C0I99 c0i99 = (C0I99) C465940I8v.LIZ(C0I99.class, this.LJFF.LIZ());
        if (c0i99 != null) {
            return c0i99.getDeviceId();
        }
        return this.LJIIIZ.LIZJ("", "");
    }

    public void LJIIJ() {
        if (!this.LJIIL.getAndSet(true)) {
            C465800I8h.LIZ(this.LJ, this.LIZLLL, this.LJFF);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0022 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJII() {
        /*
            r4 = this;
            android.content.Context r2 = r4.LJ
            r3 = 1
            X.0I9g r0 = r4.LJFF     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r0.LJIL     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L16
            java.lang.String r0 = "disable OneKeyMigrateDetect"
            X.C0I9Q.LIZ(r0)     // Catch: java.lang.Throwable -> L2e
        Le:
            X.0IBU r1 = r4.LIZLLL     // Catch: java.lang.Throwable -> L2e
            X.0I9g r0 = r4.LJFF     // Catch: java.lang.Throwable -> L2e
            X.C457280Hpj.LIZ(r2, r1, r0)     // Catch: java.lang.Throwable -> L2e
            goto L1f
        L16:
            X.0IBU r0 = r4.LIZLLL     // Catch: java.lang.Throwable -> L2e
            boolean r0 = r4.LIZIZ(r2, r0)     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L1f
            goto Le
        L1f:
            java.lang.Object r1 = r4.LIZIZ
            monitor-enter(r1)
            r4.LJII = r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L2b
            r0.notifyAll()     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            return
        L2b:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L2b
            throw r0
        L2e:
            r2 = move-exception
            java.lang.Object r1 = r4.LIZIZ
            monitor-enter(r1)
            r4.LJII = r3     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L3b
            r0.notifyAll()     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            throw r2
        L3b:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L3b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I9B.LJII():void");
    }

    public final void LJIIIZ() {
        C0IBH c0ibh;
        C466030I9e c466030I9eLIZLLL = LIZLLL();
        if (!TextUtils.isEmpty(c466030I9eLIZLLL.a) && !TextUtils.isEmpty(c466030I9eLIZLLL.b) && (c0ibh = this.LJIILIIL) != null) {
            c0ibh.LIZ(new C0I9H(c466030I9eLIZLLL));
        }
    }

    public final int LJ() {
        String strOptString = this.LJIIIIZZ.optString("device_id", "");
        String strOptString2 = this.LJIIIIZZ.optString("install_id", "");
        String strOptString3 = this.LJIIIIZZ.optString("bd_did", "");
        if ((C440250H8a.LIZIZ(strOptString) || C440250H8a.LIZIZ(strOptString3)) && C440250H8a.LIZIZ(strOptString2)) {
            if (C466460IAv.LIZ(this.LJ, this.LJFF).getLong("dr_install_vc", 0L) == this.LJIIIIZZ.optLong("version_code", -1L)) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public final C466030I9e LIZLLL() {
        synchronized (this.LIZIZ) {
            while (!this.LJII) {
                try {
                    this.LIZIZ.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.DeviceManager", "awaitLoadedLocked", "java/lang/InterruptedException", ProfileManager.VERSION);
                    C0I9Q.LJ(e);
                }
            }
        }
        String strLIZJ = LIZJ();
        String strLIZ = this.LJIIIZ.LIZ("install_id");
        String string = C466460IAv.LIZ(this.LJ, this.LJFF).getString("openudid", null);
        String string2 = C466460IAv.LIZ(this.LJ, this.LJFF).getString("clientudid", null);
        String strLIZ2 = this.LJIIIZ.LIZ("ssid");
        String string3 = C466460IAv.LIZ(this.LJ, this.LJFF).getString("klink_egdi", null);
        C466030I9e c466030I9e = new C466030I9e();
        if (TextUtils.isEmpty(strLIZJ)) {
            strLIZJ = "";
        }
        c466030I9e.a = strLIZJ;
        if (TextUtils.isEmpty(strLIZ)) {
            strLIZ = "";
        }
        c466030I9e.b = strLIZ;
        c466030I9e.d = string2;
        c466030I9e.c = string;
        c466030I9e.e = strLIZ2;
        c466030I9e.f = string3;
        return c466030I9e;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:17|(6:21|(1:26)(2:25|27)|(0)|49|(2:55|81)(2:54|82)|56)|78|29|43|(1:48)|49|(3:51|55|81)(0)|56|15) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x012a, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x012b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, "c.b.bdinstall.loa.DeviceManager", "lo", "java/lang/SecurityException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0138, code lost:
    
        if (r8.LIZIZ == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x013a, code lost:
    
        r5 = r5 + 1;
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("loadHeader, ");
        r1.append(r15.LJIJ);
        r9 = com.bytedance.memoryx.StringBuilderCache.release(r1);
        r7 = X.C0I9Q.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0150, code lost:
    
        if (r7 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0152, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("bdinstall# ");
        r1.append(r9);
        r7.w(com.bytedance.memoryx.StringBuilderCache.release(r1), r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0167, code lost:
    
        if (r8.LIZ == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x016d, code lost:
    
        r8.LIZ = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0170, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0171, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, "c.b.bdinstall.loa.DeviceManager", "lo", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        X.C0I9Q.LJ(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI() {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I9B.LJI():boolean");
    }

    public final C0I9F LIZ(Context context, C0IBU c0ibu) {
        C0I9S c0i9s = (C0I9S) C465940I8v.LIZ(C0I9S.class, String.valueOf(this.LJFF.LIZ));
        C0HLX c0hlx = new C0HLX(context, c0ibu.LIZ(this.LJFF), this.LJFF);
        if (c0i9s != null) {
            return (C0I9F) c0i9s.LIZIZ();
        }
        return c0hlx;
    }

    public final boolean LJIIJJI(Object obj, String str) {
        Object objOpt = this.LJIIIIZZ.opt(str);
        if (obj != null) {
            if (obj.equals(objOpt)) {
                return false;
            }
        } else if (objOpt == null) {
            return false;
        }
        synchronized (C0I9B.class) {
            try {
                JSONObject jSONObject = this.LJIIIIZZ;
                JSONObject jSONObject2 = new JSONObject();
                C440250H8a.LJ(jSONObject2, jSONObject);
                jSONObject2.put(str, obj);
                this.LJIIIIZZ = jSONObject2;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.DeviceManager", "uhea", "org/json/JSONException", ProfileManager.VERSION);
                C0I9Q.LJ(e);
            }
        }
        return true;
    }

    public final boolean LIZIZ(Context context, C0IBU c0ibu) {
        SharedPreferences sharedPreferencesLIZ;
        C0I9C c0i9c = new C0I9C(context, this.LJFF);
        this.LJIILL = c0i9c;
        boolean z = c0i9c.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is one key migrate：");
        sb.append(z);
        C0I9Q.LIZ(StringBuilderCache.release(sb));
        if (z) {
            C0I9C.LIZ(context, this.LJFF, LIZJ(), true);
            C466050I9g c466050I9g = this.LJFF;
            C466460IAv.LIZ(context, c466050I9g).edit().remove("google_aid").remove("gaid_limited").apply();
            C440250H8a.LJIIIZ(c466050I9g.LIZJ(), new String[]{"device_id", "bd_did", "install_id", "device_token"});
            if (c0ibu != null && (sharedPreferencesLIZ = c0ibu.LIZ(c466050I9g)) != null) {
                C440250H8a.LJIIIZ(sharedPreferencesLIZ, new String[]{"device_id", "bd_did", "install_id", "device_token"});
            }
            try {
                C440250H8a.LJIIIZ(KevaSpAopHook.getSharedPreferences(context, "snssdk_openudid", 0), new String[]{"clientudid", "openudid", "serial_number"});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.MigrateClear", "cle", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            C440250H8a.LJIIIZ(C466460IAv.LIZ(context, c466050I9g), new String[]{"clientudid", "openudid", "serial_number"});
            C454740Hld.LIZ(context, c466050I9g);
            C440250H8a.LJIIIZ(Oaid.instance(context).LIZIZ.LIZ, new String[]{"oaid"});
        }
        C0I9C c0i9c2 = this.LJIILL;
        c0i9c2.getClass();
        C0I9Q.LIZ("MigrateDetector#disableComponent");
        try {
            c0i9c2.LIZ.setComponentEnabledSetting(c0i9c2.LIZIZ, 2, 1);
            c0i9c2.LIZLLL.edit().putInt("component_state", 2).apply();
            return z;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bdinstall.mig1.MigrateDetector", "disableComponent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            C0I9Q.LIZJ("MigrateDetector#disableComponent error", e2);
            return z;
        }
    }

    public final void LJIIIIZZ(C0I99 c0i99, String str, String str2) throws JSONException {
        String strLIZJ = c0i99.LIZJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("old_id", str2);
        jSONObject.put("new_id", str);
        if (!this.LIZLLL.a) {
            jSONObject.put("openudid", c0i99.getOpenUdid());
        }
        jSONObject.put("clientudid", strLIZJ);
        C0I9G c0i9g = this.LJFF.LJJIIZ;
        if (c0i9g != null) {
            c0i9g.onEvent("did_change", jSONObject);
        }
    }

    public C0I9B(Context context, C0IBU c0ibu, C466050I9g c466050I9g) {
        this.LJIILJJIL = null;
        this.LJ = context;
        this.LIZLLL = c0ibu;
        this.LJFF = c466050I9g;
        this.LJI = new C0I9P(c466050I9g);
        this.LJIIIZ = LIZ(context, c0ibu);
        this.LJIILJJIL = C466190I9u.LJI(String.valueOf(c466050I9g.LIZ)).LJIIIZ;
        final C465950I8w c465950I8w = (C465950I8w) this;
        C442550HGw.LJ(new Runnable() { // from class: X.0I8y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c465950I8w.LJII();
            }
        }, c466050I9g.LIZ());
        this.LJIILLIIL = new C0I9K();
    }

    public final Pair<String, String> LJFF(String str, String str2, String str3, String str4, boolean z, boolean z2, C0HNE c0hne, SharedPreferences.Editor editor) throws JSONException {
        String str5;
        List<Map<String, String>> arrayList;
        int i;
        byte[] bArrDecryptTicket;
        byte[] bArrDecryptTicket2;
        String str6 = "";
        if (!C0IAF.LIZIZ.LJI.LJ) {
            return new Pair<>("", "");
        }
        try {
            C0I9K c0i9k = this.LJIILLIIL;
            String string = c0hne.LIZJ.toString();
            List<Pair<String, String>> list = c0hne.LIZJ;
            C0I9L c0i9l = c0i9k.LIZ;
            if (c0i9l != null) {
                arrayList = c0i9l.handleProviderResponse(0L, "ts_sign", string, false, list, c0i9k.LIZJ);
            } else {
                arrayList = new ArrayList<>();
            }
            C466150I9q c466150I9qLJ = C466080I9j.LIZIZ().LJ(this.LJFF.LIZ);
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                C0I9K c0i9k2 = this.LJIILLIIL;
                byte[] bArrDecode = Base64.decode(str3, 0);
                C0I9L c0i9l2 = c0i9k2.LIZ;
                if (c0i9l2 == null || (bArrDecryptTicket2 = c0i9l2.decryptTicket(bArrDecode)) == null) {
                    str5 = "";
                } else {
                    str5 = new String(bArrDecryptTicket2);
                }
                try {
                    C0I9K c0i9k3 = this.LJIILLIIL;
                    byte[] bArrDecode2 = Base64.decode(str4, 0);
                    C0I9L c0i9l3 = c0i9k3.LIZ;
                    if (c0i9l3 != null && (bArrDecryptTicket = c0i9l3.decryptTicket(bArrDecode2)) != null) {
                        str6 = new String(bArrDecryptTicket);
                    }
                } catch (Exception e) {
                    e = e;
                    str6 = null;
                    CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.DeviceManager", "handleTicketData", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return new Pair<>(str5, str6);
                }
            } else {
                str6 = null;
                str5 = null;
            }
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    boolean zEquals = str.equals(str5);
                    boolean zEquals2 = str2.equals(str6);
                    if (zEquals && zEquals2) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    c466150I9qLJ.LIZ = i;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TicketGuard# ");
                    sb.append(String.format("decrypt done: did %s, iid %s, decryptDid %s, decryptIid %s", str, str2, str5, str6));
                    C0I9Q.LIZ(StringBuilderCache.release(sb));
                }
                if (z && !str3.equals(this.LJIIIIZZ.optString("klink_edi"))) {
                    this.LJIIIIZZ.put("klink_edi", str3);
                    this.LJIIIZ.LIZIZ("klink_edi", str3);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("TicketGuard# update header encrypt did ");
                    sb2.append(this.LJIIIIZZ.optString("klink_edi"));
                    C0I9Q.LIZ(StringBuilderCache.release(sb2));
                }
                if (z2) {
                    this.LJIIIIZZ.put("klink_eii", str4);
                    this.LJIIIZ.LIZIZ("klink_eii", str4);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("TicketGuard# update header encrypt iid ");
                    sb3.append(this.LJIIIIZZ.optString("klink_eii"));
                    C0I9Q.LIZ(StringBuilderCache.release(sb3));
                }
                editor.putString("klink_edi", str3);
                editor.putString("klink_eii", str4);
                this.LJIILLIIL.LIZ(c0hne, this.LJIIIZ, arrayList);
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.DeviceManager", "handleTicketData", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return new Pair<>(str5, str6);
            }
        } catch (Exception e3) {
            e = e3;
            str5 = null;
        }
        return new Pair<>(str5, str6);
    }
}
