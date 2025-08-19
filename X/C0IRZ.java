package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.feature.portrait.nearline.SolariaNearLineConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0IRZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IRZ {
    public static final C0IRZ LIZ = new C0IRZ();
    public static final SolariaNearLineConfig LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static int LJ;
    public static String LJFF;
    public static final Keva LJI;
    public static final C0IRY LJII;
    public static boolean LJIIIIZZ;

    static {
        SolariaNearLineConfig solariaNearLineConfig = C470700IRd.LIZ;
        LIZIZ = C470700IRd.LIZ;
        LJFF = "";
        Keva keva = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("repo_client_ai_near_line", 0);
        LJI = keva;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        LJII = new C0IRY(keva);
    }

    public final void LIZ(long j) {
        if (LJIIIIZZ) {
            return;
        }
        synchronized (this) {
            if (LJIIIIZZ) {
                return;
            }
            LJIIIIZZ = true;
            C0IRY c0iry = LJII;
            final C0IRQ c0irq = c0iry.LIZJ;
            C0IRN c0irn = c0irq.LIZJ;
            String strLIZIZ = C19952112vE.LIZIZ(j);
            c0irn.getClass();
            Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
            c0irn.LJ = strLIZIZ;
            C0IRN c0irn2 = c0irq.LIZJ;
            c0irn2.LIZJ = 1;
            c0irn2.LIZ = j;
            C19946012uF.LIZ(new Runnable() { // from class: X.0IRO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string = c0irq.LIZ.getString("nearline_daily_cache", "");
                    if (string != null) {
                        if (string.length() > 0) {
                            JSONArray jSONArray = new JSONArray(string);
                            C0IRQ c0irq2 = c0irq;
                            synchronized (c0irq2.LIZIZ) {
                                int length = jSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                    C0IRN c0irn3 = new C0IRN();
                                    Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                                    c0irn3.LIZ(jSONObjectOptJSONObject);
                                    if (Intrinsics.areEqual(c0irn3.LJ, c0irq2.LIZJ.LJ)) {
                                        c0irq2.LIZJ.LJFF(c0irn3);
                                    } else {
                                        if (c0irn3.LIZJ == 2) {
                                            c0irn3.LIZJ = 1;
                                        }
                                        c0irq2.LIZIZ.add(c0irn3);
                                    }
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("daily init preList:");
                            sb.append(c0irq.LIZIZ.size());
                            sb.append(" dailyCacheString:");
                            sb.append(string);
                            StringBuilderCache.release(sb);
                        }
                    }
                }
            });
            final C0IRU c0iru = c0iry.LIZIZ;
            c0iru.LIZJ.LIZ = j;
            C19946012uF.LIZ(new Runnable() { // from class: X.0IRS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string = c0iru.LIZ.getString("nearline_session_cache", "");
                    if (string != null) {
                        if (string.length() > 0) {
                            JSONArray jSONArray = new JSONArray(string);
                            C0IRU c0iru2 = c0iru;
                            synchronized (c0iru2.LIZIZ) {
                                int length = jSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                    C0IRT c0irt = new C0IRT();
                                    Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                                    c0irt.LIZ(jSONObjectOptJSONObject);
                                    if (c0irt.LIZJ == 2) {
                                        c0irt.LIZJ = 1;
                                    }
                                    c0iru2.LIZIZ.add(c0irt);
                                }
                            }
                            c0iru.LIZIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("session init preList:");
                            sb.append(c0iru.LIZIZ.size());
                            sb.append(" sessionCacheString:");
                            sb.append(string);
                            StringBuilderCache.release(sb);
                        }
                    }
                }
            });
            final C0IRX c0irx = c0iry.LIZ;
            c0irx.LIZJ.LIZ = j;
            C19946012uF.LIZ(new Runnable() { // from class: X.0IRW
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string = c0irx.LIZ.getString("nearline_line_cache", "");
                    if (string != null) {
                        if (string.length() > 0) {
                            JSONArray jSONArray = new JSONArray(string);
                            C0IRX c0irx2 = c0irx;
                            synchronized (c0irx2.LIZIZ) {
                                int length = jSONArray.length();
                                for (int i = 0; i < length; i++) {
                                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                    C470670IRa c470670IRa = new C470670IRa();
                                    Intrinsics.checkNotNull(jSONObjectOptJSONObject);
                                    c470670IRa.LIZ(jSONObjectOptJSONObject);
                                    if (c470670IRa.LIZJ == 2) {
                                        c470670IRa.LIZJ = 1;
                                    }
                                    c0irx2.LIZIZ.add(c470670IRa);
                                }
                            }
                            c0irx.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("line init preList:");
                            sb.append(c0irx.LIZIZ.size());
                            sb.append(" lineCacheString:");
                            sb.append(string);
                            StringBuilderCache.release(sb);
                        }
                    }
                }
            });
            LJFF = c0iry.LIZJ.LIZJ.LJ;
            Keva keva = LJI;
            if (Intrinsics.areEqual(keva.getString("daily_rpt_date", "unknown"), LJFF)) {
                LJ = keva.getInt("daily_rpt_cnt", 0);
            } else {
                keva.storeInt("daily_rpt_cnt", LJ);
                keva.storeString("daily_rpt_date", LJFF);
            }
        }
    }

    public final void onEvent(long j, String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(j);
        if (Intrinsics.areEqual(event, "video_play")) {
            LJII.LIZ(1L, "vv_cnt");
            return;
        }
        if (!Intrinsics.areEqual(event, "play_time") || c19948512ue == null) {
            return;
        }
        long jLJII = c19948512ue.LJII("duration");
        C0IRY c0iry = LJII;
        c0iry.LIZ(jLJII, "play_time");
        if (jLJII >= 2000) {
            return;
        }
        c0iry.LIZ(1L, "skip_cnt");
    }
}
