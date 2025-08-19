package X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.LogUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ICE, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0ICE {
    public static volatile C0ICE LJII;
    public final InterfaceC467160IDn LIZ;
    public final C0ICC LIZIZ;
    public final boolean LIZJ;
    public final Context LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public Future<C0ICB> LJFF;
    public C0ICB LJI;

    public final void LIZIZ() {
        if (this.LJ.compareAndSet(false, true)) {
            this.LJFF = TTExecutors.getIOThreadPool().submit(new Callable<C0ICB>() { // from class: X.0ICD
                @Override // java.util.concurrent.Callable
                public final C0ICB call() {
                    Long lValueOf;
                    Long lValueOf2;
                    Integer numValueOf;
                    Long lValueOf3;
                    C0ICB c0icb;
                    C0ICB c0icb2;
                    C0IDP c0idpLIZ;
                    String string;
                    C0ICE c0ice = this.a;
                    c0ice.getClass();
                    C0ICA c0ica = C466420IAr.LIZ().LIZJ;
                    c0ica.getClass();
                    c0ica.LIZJ = System.currentTimeMillis();
                    LogUtils.d(LogUtils.TAG, "Oaid#initOaid");
                    LogUtils.d(LogUtils.TAG, "Oaid#initOaid exec");
                    String string2 = c0ice.LIZIZ.LIZ.getString("oaid", "");
                    int iIntValue = -1;
                    Boolean boolValueOf = null;
                    if (!TextUtils.isEmpty(string2)) {
                        try {
                            JSONObject jSONObject = new JSONObject(string2);
                            String strOptString = jSONObject.optString("id", null);
                            String strOptString2 = jSONObject.optString("req_id", null);
                            if (jSONObject.has("is_track_limited")) {
                                boolValueOf = Boolean.valueOf(jSONObject.optBoolean("is_track_limited"));
                            }
                            if (jSONObject.has("take_ms")) {
                                lValueOf = Long.valueOf(jSONObject.optLong("take_ms", -1L));
                            } else {
                                lValueOf = null;
                            }
                            if (jSONObject.has("time")) {
                                lValueOf2 = Long.valueOf(jSONObject.optLong("time", -1L));
                            } else {
                                lValueOf2 = null;
                            }
                            if (jSONObject.has("query_times")) {
                                numValueOf = Integer.valueOf(jSONObject.optInt("query_times", -1));
                            } else {
                                numValueOf = null;
                            }
                            if (jSONObject.has("hw_id_version_code")) {
                                lValueOf3 = Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L));
                            } else {
                                lValueOf3 = null;
                            }
                            c0icb = new C0ICB(strOptString, strOptString2, boolValueOf, lValueOf, lValueOf2, numValueOf, lValueOf3);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.OaidModel", "c", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } else {
                        c0icb = null;
                    }
                    String str = LogUtils.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Oaid#initOaid fetch=");
                    sb.append(c0icb);
                    LogUtils.d(str, StringBuilderCache.release(sb));
                    if (c0icb != null) {
                        c0ice.LJI = c0icb;
                    }
                    Context context = c0ice.LIZLLL;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    InterfaceC467160IDn interfaceC467160IDn = c0ice.LIZ;
                    if (interfaceC467160IDn != null && (c0idpLIZ = interfaceC467160IDn.LIZ(context)) != null) {
                        int i = 1;
                        if (c0icb != null) {
                            string = c0icb.LIZIZ;
                            iIntValue = c0icb.LJFF.intValue() + 1;
                        } else {
                            string = null;
                        }
                        if (TextUtils.isEmpty(string)) {
                            string = UUID.randomUUID().toString();
                        }
                        if (iIntValue > 0) {
                            i = iIntValue;
                        }
                        c0icb2 = new C0ICB(c0idpLIZ.LIZ, string, Boolean.valueOf(c0idpLIZ.LIZIZ), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i), Long.valueOf(c0idpLIZ.LIZJ));
                        c0ice.LIZIZ.LIZ.edit().putString("oaid", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c0icb2.LIZ())).apply();
                        c0ice.LJI = c0icb2;
                        C0ID2.LIZIZ().LIZ(c0icb2.LIZ);
                    } else {
                        c0icb2 = null;
                    }
                    String str2 = LogUtils.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Oaid#initOaid oaidModel=");
                    sb2.append(c0icb2);
                    LogUtils.d(str2, StringBuilderCache.release(sb2));
                    C0ICA c0ica2 = C466420IAr.LIZ().LIZJ;
                    c0ica2.getClass();
                    c0ica2.LIZLLL = System.currentTimeMillis();
                    return c0icb2;
                }
            });
        }
    }

    public final String LIZ() {
        String str;
        LIZIZ();
        C0ICB c0icb = this.LJI;
        if (c0icb != null) {
            str = c0icb.LIZ;
        } else {
            str = null;
        }
        String str2 = LogUtils.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Oaid#getOaidId sOaidId = ");
        sb.append(str);
        LogUtils.d(str2, StringBuilderCache.release(sb));
        return str;
    }

    public static C0ICE LIZJ(Context context) {
        if (LJII == null) {
            synchronized (C0ICE.class) {
                if (LJII == null) {
                    LJII = new C0ICE(context);
                }
            }
        }
        return LJII;
    }

    public static long LIZLLL(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.OaidWrapper", "safpalon", "java/lang/NumberFormatException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return -1L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0ICE(android.content.Context r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ICE.<init>(android.content.Context):void");
    }

    public static <K, V> void LJFF(Map<K, V> map, K k, V v) {
        if (v != null) {
            ((HashMap) map).put(k, v);
        }
    }

    public static void LJ(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(str) && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.ba.OaidWrapper", "safePutNonEmptyValue", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
