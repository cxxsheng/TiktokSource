package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.SplashAdGradeRepertory;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18W5, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18W5 {
    public static volatile C18W5 LIZ;

    public static boolean LJFF(long[] jArr) {
        if (jArr != null) {
            for (long j : jArr) {
                if (j != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZLLL(C18YD c18yd, long[][] jArr, int i) {
        if (c18yd == null) {
            return false;
        }
        long jLJIIZILJ = c18yd.LJIIZILJ();
        long jLJJIL = c18yd.LJJIL();
        for (long[] jArr2 : jArr) {
            if (jArr2.length >= 2) {
                long j = jArr2[0];
                if (jLJIIZILJ <= jArr2[1] && jLJJIL >= j) {
                    c18yd.E = i;
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LJ(JSONObject jSONObject, long[][] jArr, int i) throws JSONException {
        if (jSONObject == null) {
            return false;
        }
        long jOptLong = jSONObject.optLong("model_fetch_time") + (jSONObject.optLong("display_after") * 1000);
        long jOptLong2 = (jSONObject.optLong("expire_seconds") * 1000) + jOptLong;
        for (long[] jArr2 : jArr) {
            if (jArr2.length >= 2) {
                long j = jArr2[0];
                if (jOptLong <= jArr2[1] && jOptLong2 >= j) {
                    try {
                        jSONObject.putOpt("callback_code", Integer.valueOf(i));
                        return true;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.spl22", "cal1ftiper7fosp", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return false;
                    }
                }
            }
        }
        return false;
    }

    public final void LIZ(final long[] jArr, final long[][] jArr2, final int i) {
        synchronized (C18WS.class) {
            LIZIZ(C18W1.LIZIZ().LIZ, jArr, jArr2, i);
            LIZIZ(C18W1.LIZIZ().LIZJ, jArr, jArr2, i);
            if (LJFF(jArr) || (jArr2 != null && jArr2.length > 0 && LJFF(jArr2[0]))) {
                SplashAdLogger.DEFAULT.aLogI("SplashUDPTask", "【导流开屏】返回停投信息，清空导流数据", 0L);
                C18W1.LIZIZ().LJIILIIL = null;
            }
        }
        C18WZ.LIZIZ().execute(new Runnable() { // from class: X.18W4
            @Override // java.lang.Runnable
            public final void run() {
                C18W5 c18w5 = this.a;
                long[] jArr3 = jArr;
                long[][] jArr4 = jArr2;
                int i2 = i;
                c18w5.getClass();
                try {
                    C18W5.LIZJ(C18WR.LJII().LJIIJJI(), jArr3, jArr4, false, i2);
                    C18W5.LIZJ(C18WR.LJII().LIZ.getString("splash_ad_first_show_data", ""), jArr3, jArr4, true, i2);
                    if (C18W5.LJFF(jArr3) || (jArr4 != null && jArr4.length > 0 && C18W5.LJFF(jArr4[0]))) {
                        C18WR.LJII().LIZ.storeString("splash_marketing_data", null);
                        Lazy<SplashAdGradeRepertory> lazy = SplashAdGradeRepertory.LIZIZ;
                        C21324818Qp.LIZ().LIZLLL(null);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl22", "lam115bacspadandtiper20", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }

    public static void LIZIZ(List list, long[] jArr, long[][] jArr2, int i) {
        if (!C18XM.LIZ(list)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C18YD c18yd = (C18YD) it.next();
                if (jArr != null) {
                    for (long j : jArr) {
                        if (c18yd != null) {
                            if (c18yd.k == j) {
                                c18yd.E = i;
                                break;
                            } else if (!C18XM.LIZ(c18yd.y)) {
                                Iterator it2 = ((ArrayList) c18yd.y).iterator();
                                while (it2.hasNext()) {
                                    C18YD c18yd2 = (C18YD) it2.next();
                                    if (c18yd2 != null && c18yd2.k == j) {
                                        c18yd2.E = i;
                                    }
                                }
                            }
                        }
                    }
                }
                if (jArr2 != null && !LIZLLL(c18yd, jArr2, i) && c18yd != null && !C18XM.LIZ(c18yd.y)) {
                    Iterator it3 = ((ArrayList) c18yd.y).iterator();
                    while (it3.hasNext()) {
                        LIZLLL((C18YD) it3.next(), jArr2, i);
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[PHI: r20
      0x0068: PHI (r20v3 boolean) = (r20v2 boolean), (r20v2 boolean), (r20v9 boolean) binds: [B:9:0x0023, B:10:0x0025, B:31:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r20, long[] r21, long[][] r22, boolean r23, int r24) throws org.json.JSONException {
        /*
            java.lang.String r7 = "id"
            r1 = r20
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto Lb
            return
        Lb:
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch: java.lang.Exception -> Lb9
            r6.<init>(r1)     // Catch: java.lang.Exception -> Lb9
            int r5 = r6.length()     // Catch: java.lang.Exception -> Lb9
            r4 = 0
            r20 = 0
        L17:
            if (r4 >= r5) goto L93
            org.json.JSONObject r13 = r6.optJSONObject(r4)     // Catch: java.lang.Exception -> Lb9
            java.lang.String r12 = "interval_creative"
            r8 = r24
            r14 = r21
            if (r14 == 0) goto L68
            if (r13 == 0) goto L68
            int r11 = r14.length     // Catch: java.lang.Exception -> Lb9
            r10 = 0
        L29:
            if (r10 >= r11) goto L63
            r18 = r14[r10]     // Catch: java.lang.Exception -> Lb9
            long r2 = r13.optLong(r7)     // Catch: java.lang.Exception -> Lb9
            int r1 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            r0 = 1
            java.lang.String r9 = "callback_code"
            if (r1 != 0) goto L39
            goto L5f
        L39:
            org.json.JSONArray r3 = r13.optJSONArray(r12)     // Catch: java.lang.Exception -> Lb9
            if (r3 == 0) goto L5c
            int r2 = r3.length()     // Catch: java.lang.Exception -> Lb9
            r1 = 0
        L44:
            if (r1 >= r2) goto L5c
            org.json.JSONObject r0 = r3.optJSONObject(r1)     // Catch: java.lang.Exception -> Lb9
            if (r0 == 0) goto L59
            long r16 = r0.optLong(r7)     // Catch: java.lang.Exception -> Lb9
            int r15 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r15 != 0) goto L59
            r0.put(r9, r8)     // Catch: java.lang.Exception -> Lb9
            r20 = 1
        L59:
            int r1 = r1 + 1
            goto L44
        L5c:
            int r10 = r10 + 1
            goto L29
        L5f:
            r13.put(r9, r8)     // Catch: java.lang.Exception -> Lb9
            goto L64
        L63:
            r0 = 0
        L64:
            r20 = r20 | r0
            if (r0 != 0) goto L90
        L68:
            r9 = r22
            if (r9 == 0) goto L90
            boolean r0 = LJ(r13, r9, r8)     // Catch: java.lang.Exception -> Lb9
            r20 = r20 | r0
            if (r0 != 0) goto L90
            if (r13 == 0) goto L90
            org.json.JSONArray r3 = r13.optJSONArray(r12)     // Catch: java.lang.Exception -> Lb9
            if (r3 == 0) goto L90
            int r2 = r3.length()     // Catch: java.lang.Exception -> Lb9
            r1 = 0
        L81:
            if (r1 >= r2) goto L90
            org.json.JSONObject r0 = r3.optJSONObject(r1)     // Catch: java.lang.Exception -> Lb9
            boolean r0 = LJ(r0, r9, r8)     // Catch: java.lang.Exception -> Lb9
            r20 = r20 | r0
            int r1 = r1 + 1
            goto L81
        L90:
            int r4 = r4 + 1
            goto L17
        L93:
            if (r20 == 0) goto Lb8
            if (r23 == 0) goto Laa
            X.18WR r3 = X.C18WR.LJII()     // Catch: java.lang.Exception -> Lb9
            java.lang.String r2 = r6.toString()     // Catch: java.lang.Exception -> Lb9
            X.18Xz r1 = r3.LIZ     // Catch: java.lang.Exception -> Lb9
            java.lang.String r0 = "splash_ad_first_show_data"
            r1.storeString(r0, r2)     // Catch: java.lang.Exception -> Lb9
            r3.LIZJ()     // Catch: java.lang.Exception -> Lb9
            return
        Laa:
            X.18WR r1 = X.C18WR.LJII()     // Catch: java.lang.Exception -> Lb9
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lb9
            r1.LJIILLIIL(r0)     // Catch: java.lang.Exception -> Lb9
            r1.LIZJ()     // Catch: java.lang.Exception -> Lb9
        Lb8:
            return
        Lb9:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.ad.spl.co.spl22"
            java.lang.String r2 = "calbacspcid1andtiper7fsp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18W5.LIZJ(java.lang.String, long[], long[][], boolean, int):void");
    }
}
