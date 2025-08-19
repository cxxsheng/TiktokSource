package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.TrafficStats;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329781G1l implements C1G25, C1G26 {
    public final C2329841G1r LIZ;
    public final HandlerC2329771G1k LIZIZ;
    public final Context LIZJ;
    public final C2329701G1d LIZLLL;
    public int LJ;
    public C2329791G1m LJFF;
    public String LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public Pair<Long, Long> LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;

    public C2329781G1l() {
        this(null);
    }

    public final void LJIIIIZZ() {
        if (this.LJIIIIZZ < 3) {
            QmiHandler.removeMessages2(this.LIZIZ, 4);
            sendEmptyMessageDelayed(4, this.LJIIIIZZ * 30 * 1000);
            this.LJIILLIIL = 3;
            this.LJIIIIZZ++;
        }
    }

    public final void LIZLLL() {
        if (this.LJI != null) {
            C2329701G1d c2329701G1d = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key_sp_flow_show_threshold_tips");
            sb.append(this.LJI);
            String strRelease = StringBuilderCache.release(sb);
            SharedPreferences sharedPreferences = c2329701G1d.LIZ;
            if (sharedPreferences != null) {
                sharedPreferences.getBoolean(strRelease, false);
            }
            C2329701G1d c2329701G1d2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_sp_flow_show_all_tips");
            sb2.append(this.LJI);
            String strRelease2 = StringBuilderCache.release(sb2);
            SharedPreferences sharedPreferences2 = c2329701G1d2.LIZ;
            if (sharedPreferences2 != null) {
                sharedPreferences2.getBoolean(strRelease2, false);
            }
        }
    }

    public final void LJFF() {
        int i = C1G1S.LJI().LJ;
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开始轮询流量信息，");
            sb.append(i);
            sb.append("秒后发起下一次查询流量信息请求");
            C444500HOj.LIZIZ(StringBuilderCache.release(sb));
        }
        sendEmptyMessageDelayed(1, i * 1000);
    }

    public final void LJIIJ() {
        QmiHandler.removeMessages2(this.LIZIZ, 1);
        sendEmptyMessageDelayed(1, (long) (Math.pow(2.0d, this.LJIIJ) * 6000.0d));
        this.LJIILL = 5;
        this.LJIIJ++;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.1G1n] */
    public final boolean LJI() {
        long j;
        final C1G27 c1g27;
        final int iLIZIZ = C454620HlR.LIZIZ(this.LIZJ, true);
        if (iLIZIZ == -1 || (this.LJFF.LIZJ && !C454620HlR.LJ(iLIZIZ))) {
            if (C1G1S.LJIIIZ()) {
                C444500HOj.LIZIZ("无网络或免流状态下非移动网络，停止轮询流量信息");
            }
            onQueryFlowEvent(false, false, iLIZIZ, "first condition!");
            return false;
        }
        int iLJ = C444850HPs.LJ(this.LIZJ, false);
        if (iLJ != 1 && iLJ != 2) {
            if (iLJ == 3 && !C454620HlR.LJ(iLIZIZ)) {
                if (C1G1S.LJIIIZ()) {
                    C444500HOj.LIZIZ("联通非移动网络下请求，停止轮询流量信息");
                }
                onQueryFlowEvent(false, false, iLIZIZ, "unicom card, not mobile type!");
                return false;
            }
        } else if (C454620HlR.LJ(iLIZIZ) && LJIIJJI()) {
            if (C1G1S.LJIIIZ()) {
                C444500HOj.LIZIZ("移动/电信移动网络下先获取token");
            }
            this.LJIIIIZZ = 0;
            sendEmptyMessage(4);
            onQueryFlowEvent(false, false, iLIZIZ, "mobile/telecom card, is mobile type and get token!");
            return false;
        }
        C2329671G1a.LIZJ(this.LJIILL, "flow_query_info_request");
        SharedPreferences sharedPreferences = this.LIZLLL.LIZ;
        long j2 = -1;
        if (sharedPreferences != null) {
            j = sharedPreferences.getLong("key_last_show_popup_time", -1L);
        } else {
            j = -1;
        }
        SharedPreferences sharedPreferences2 = this.LIZLLL.LIZ;
        if (sharedPreferences2 != null) {
            j2 = sharedPreferences2.getLong("key_last_show_toast_time", -1L);
        }
        if (C1G1S.LIZ()) {
            c1g27 = C1G1S.LIZ.LJIILL;
        } else {
            c1g27 = null;
        }
        final C1G22 c1g22 = C1G23.LIZ;
        final Context context = this.LIZJ;
        final String strLIZIZ = this.LIZLLL.LIZIZ("mobile_token");
        final String strLIZIZ2 = this.LIZLLL.LIZIZ("telecom_token");
        final String strValueOf = String.valueOf(j);
        final String strValueOf2 = String.valueOf(j2);
        final ?? r1 = new C0I64<C2329791G1m>() { // from class: X.1G1n
            @Override // X.C0I64
            public final void onFail(Exception exc) throws JSONException {
                String message;
                C2329781G1l c2329781G1l = this.LIZJ;
                int i = iLIZIZ;
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = "network error!";
                }
                c2329781G1l.onQueryFlowEvent(true, false, i, message);
                this.LIZJ.LJIIJ();
                if (exc != null) {
                    C1G1Z.LIZLLL(C444850HPs.LJ(C1G1S.LIZIZ(), false), "get_flow_info", GeckoXAdapter.INVALID_BUCKET_ID, exc.getMessage());
                    C2329671G1a.LIZLLL(this.LIZJ.LJIILL, -1, "flow_query_info_response", exc.getMessage(), false);
                }
                C1G27 c1g272 = c1g27;
                if (c1g272 != null) {
                    if (exc != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("查询失败，免流请求异常, 错误=");
                        sb.append(exc.getMessage());
                        StringBuilderCache.release(sb);
                    }
                    c1g272.LIZ(-1, false);
                }
            }

            @Override // X.C0I64
            public final void onSuccess(C2329791G1m c2329791G1m) throws JSONException {
                C2329791G1m c2329791G1m2 = c2329791G1m;
                this.LIZJ.onQueryFlowEvent(true, true, iLIZIZ, "");
                if (c2329791G1m2 != null) {
                    C1G27 c1g272 = c1g27;
                    if (c1g272 != null) {
                        c1g272.LIZ(c2329791G1m2.LIZLLL, c2329791G1m2.LIZJ);
                    }
                    long j3 = c2329791G1m2.LJIILLIIL * 1000;
                    if (j3 != 0) {
                        long j4 = c2329791G1m2.LJIILL;
                        if (j4 != 0) {
                            Long.signum(j4);
                            if (j3 - (j4 * 1000) > C1G1S.LJI().LJII && this.LIZJ.LJFF.LJIJI) {
                                return;
                            }
                        }
                    }
                    C2329781G1l c2329781G1l = this.LIZJ;
                    c2329781G1l.LJIIJ = 0;
                    if (c2329791G1m2.LIZJ) {
                        if (c2329781G1l.LIZJ(c2329791G1m2.LJIILLIIL * 1000)) {
                            this.LIZJ.LIZLLL();
                        }
                        C2329781G1l c2329781G1l2 = this.LIZJ;
                        long j5 = c2329781G1l2.LJFF.LJFF;
                        c2329781G1l2.LJFF = c2329791G1m2;
                        c2329781G1l2.LIZ(j5);
                    } else {
                        c2329781G1l.LJFF = c2329791G1m2;
                        QmiHandler.removeMessages2(c2329781G1l.LIZIZ, 1);
                        QmiHandler.removeMessages2(this.LIZJ.LIZIZ, 2);
                        if (C1G1S.LJIIIZ()) {
                            C444500HOj.LIZIZ("未开通流量服务，停止轮询流量信息");
                        }
                    }
                    C2329781G1l c2329781G1l3 = this.LIZJ;
                    c2329781G1l3.LJFF.LJIJI = true;
                    c2329781G1l3.LJIILIIL();
                    C2329781G1l c2329781G1l4 = this.LIZJ;
                    boolean z = c2329781G1l4.LJFF.LJIILIIL;
                    SharedPreferences sharedPreferences3 = c2329781G1l4.LIZLLL.LIZ;
                    if (sharedPreferences3 != null) {
                        sharedPreferences3.edit().putBoolean("should_show_popup", z).apply();
                    }
                    C2329701G1d c2329701G1d = this.LIZJ.LIZLLL;
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    SharedPreferences sharedPreferences4 = c2329701G1d.LIZ;
                    if (sharedPreferences4 != null) {
                        sharedPreferences4.edit().putLong("key_last_request_time", jCurrentTimeMillis).apply();
                    }
                    if (C1G1S.LIZLLL() != null && C454620HlR.LJ(this.LIZJ.LJ)) {
                        C1G1S.LIZLLL().LIZ(new C1G1N(this.LIZJ.LJFF));
                    }
                    C2329671G1a.LIZLLL(this.LIZJ.LJIILL, c2329791G1m2.LIZ, "flow_query_info_response", null, true);
                    if (!c2329791G1m2.LIZJ) {
                        return;
                    }
                    this.LIZJ.LJIILL = 4;
                    return;
                }
                this.LIZJ.LJIIJ();
                C1G1Z.LIZLLL(C444850HPs.LJ(C1G1S.LIZIZ(), false), "get_flow_info", GeckoXAdapter.INVALID_BUCKET_ID, "result == null");
                C2329671G1a.LIZLLL(this.LIZJ.LJIILL, -1, "flow_query_info_response", "result == null", false);
                C1G27 c1g273 = c1g27;
                if (c1g273 == null) {
                    return;
                }
                c1g273.LIZ(-1, false);
            }
        };
        c1g22.getClass();
        C465200I5z c465200I5zLIZ = C465200I5z.LIZ();
        c465200I5zLIZ.LIZ.submit(new Runnable() { // from class: X.1G1g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLIZJ;
                C1G1X c1g1x;
                if (!C1G1S.LJI().LJIILJJIL || C444850HPs.LJ(context, false) == 3) {
                    strLIZJ = C443990HMk.LIZJ(context);
                } else {
                    strLIZJ = "";
                }
                C1G2A c1g2a = c1g22.LIZ;
                String strLIZJ2 = C444850HPs.LIZJ(context, false);
                String strLIZLLL = C454620HlR.LIZLLL(context);
                String str = strLIZIZ;
                String str2 = strLIZIZ2;
                String str3 = strValueOf;
                String str4 = strValueOf2;
                final C0I64 c0i64 = r1;
                c1g2a.getClass();
                if (C1G1S.LJIIIZ()) {
                    Context contextLIZIZ = C1G1S.LIZIZ();
                    if (C444850HPs.LJ(contextLIZIZ, false) == 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("联通私网ip:");
                        sb.append(C443990HMk.LIZJ(contextLIZIZ));
                        C444500HOj.LIZIZ(StringBuilderCache.release(sb));
                    }
                }
                final HashMap map = new HashMap();
                map.put("carrier", strLIZJ2);
                map.put("ac", strLIZLLL);
                map.put("user_pseudo_code", str);
                map.put("telecom_openid_data", str2);
                map.put("unicom_pip", strLIZJ);
                map.put("last_popup_time", String.valueOf(str3));
                map.put("last_toast_time", String.valueOf(str4));
                int iLJFF = C444850HPs.LJFF(strLIZJ2);
                final ArrayList arrayList = null;
                if (iLJFF == 1 && C1G1S.LIZ() && (c1g1x = C1G1S.LIZ.LJFF) != null && !TextUtils.isEmpty(c1g1x.LIZ)) {
                    map.put("channelid", c1g1x.LIZ);
                }
                C2329691G1c.LIZ(map);
                if (C1G1S.LJFF() != null) {
                    arrayList = new ArrayList();
                    arrayList.add(C1G1S.LJFF().getRequestTagHeader());
                }
                C465200I5z.LIZ().LIZIZ(new AbstractC465160I5v<C2329791G1m>(map, arrayList, c0i64) { // from class: X.1G1i
                    public CallbackRunnable _d_p;

                    @Override // X.AbstractRunnableC465190I5y
                    public final Object LIZJ(String str5) {
                        C2329791G1m c2329791G1mLIZ = C2329791G1m.LIZ(str5);
                        if (C1G1S.LJIIIZ()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("流量信息:");
                            sb2.append(str5);
                            C444500HOj.LIZIZ(StringBuilderCache.release(sb2));
                        }
                        C2329701G1d c2329701G1dLIZ = C2329701G1d.LIZ();
                        if (c2329701G1dLIZ.LIZ != null && !TextUtils.isEmpty(str5)) {
                            c2329701G1dLIZ.LIZ.edit().putString("mobile_status_string", str5).apply();
                        }
                        return c2329791G1mLIZ;
                    }
                });
            }
        });
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI() {
        /*
            r11 = this;
            android.content.Context r0 = r11.LIZJ
            r6 = 1
            java.lang.String r5 = X.C444850HPs.LIZJ(r0, r6)
            android.content.Context r0 = r11.LIZJ
            java.lang.String r4 = X.C444850HPs.LIZIZ(r0)
            long r9 = java.lang.System.currentTimeMillis()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 / r0
            X.1G1V r0 = X.C1G1S.LJI()
            int r8 = r0.LJIIJJI
            X.1G1d r0 = r11.LIZLLL
            android.content.SharedPreferences r3 = r0.LIZ
            r0 = 0
            if (r3 == 0) goto L98
            java.lang.String r2 = "receive_token_time"
            long r2 = r3.getLong(r2, r0)
        L28:
            long r9 = r9 - r2
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            java.lang.String r3 = "sim_iccid"
            java.lang.String r2 = "sim_operator"
            if (r7 <= 0) goto L8e
            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r7 < 0) goto L8e
            long r0 = (long) r8
            int r7 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r7 > 0) goto L8e
            android.content.Context r0 = r11.LIZJ
            boolean r0 = X.C441910HEk.LIZIZ(r0)
            if (r0 == 0) goto L6f
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L6f
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L8c
            X.1G1d r0 = r11.LIZLLL
            java.lang.String r0 = r0.LIZIZ(r3)
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L8c
            java.lang.String r0 = "sim卡更换"
            X.C444500HOj.LIZIZ(r0)
            r11.LJIILIIL = r6
            r0 = 4
            r11.LJIILLIIL = r0
        L64:
            X.1G1d r0 = r11.LIZLLL
            r0.LIZJ(r2, r5)
            X.1G1d r0 = r11.LIZLLL
            r0.LIZJ(r3, r4)
            return r6
        L6f:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L8c
            X.1G1d r0 = r11.LIZLLL
            java.lang.String r0 = r0.LIZIZ(r2)
            boolean r0 = r0.equals(r5)
            if (r0 != 0) goto L8c
            java.lang.String r0 = "运营商更换"
            X.C444500HOj.LIZIZ(r0)
            r11.LJIILJJIL = r6
            r0 = 2
            r11.LJIILLIIL = r0
            goto L64
        L8c:
            r6 = 0
            goto L64
        L8e:
            java.lang.String r0 = "token超过缓存时间"
            X.C444500HOj.LIZIZ(r0)
            r11.LJIIL = r6
            r11.LJIILLIIL = r6
            goto L64
        L98:
            r2 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329781G1l.LJIIJJI():boolean");
    }

    public final void LJIILIIL() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C2329701G1d c2329701G1d = this.LIZLLL;
        C2329791G1m c2329791G1m = this.LJFF;
        c2329791G1m.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status_code", c2329791G1m.LIZ);
            jSONObject.put("prompt", c2329791G1m.LIZIZ);
            jSONObject.put("is_order_flow", c2329791G1m.LIZJ);
            jSONObject.put("order_type", c2329791G1m.LIZLLL);
            jSONObject.put("is_support", c2329791G1m.LJ);
            jSONObject.put("flow", c2329791G1m.LJFF);
            jSONObject.put("threshold", c2329791G1m.LJI);
            jSONObject.put("order_flow_button", c2329791G1m.LJII);
            jSONObject.put("order_flow_button_style", c2329791G1m.LJIIIIZZ);
            jSONObject.put("flow_reminder_msg", c2329791G1m.LJIIIZ);
            jSONObject.put("flow_reminder_color", c2329791G1m.LJIIJ);
            jSONObject.put("continue_play_button", c2329791G1m.LJIIJJI);
            jSONObject.put("continue_play_button_style", c2329791G1m.LJIIL);
            jSONObject.put("show_popup", c2329791G1m.LJIILIIL);
            jSONObject.put("no_popup_duration", c2329791G1m.LJIILJJIL);
            jSONObject.put("cache_time", c2329791G1m.LJIILL);
            jSONObject.put("current_time", (c2329791G1m.LJIILLIIL * 1000) / 1000);
            jSONObject.put("source", c2329791G1m.LJIIZILJ);
            jSONObject.put("ip", c2329791G1m.LJIJ);
            jSONObject.put("has_get_mobile_status_success", c2329791G1m.LJIJI);
            jSONObject.put("show_freeflow_toast", c2329791G1m.LJIJJ);
            jSONObject.put("no_toast_duration", c2329791G1m.LJIJJLI);
            JSONObject jSONObject2 = c2329791G1m.LJIL;
            if (jSONObject2 != null) {
                jSONObject.put("freeflow_toast_msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            jSONObject.put("experiments", c2329791G1m.LJJ);
            jSONObject.put("order_flow_url", c2329791G1m.LJJI);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.ent1.MobileDataStatus", "tjstr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (c2329701G1d.LIZ != null && !TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            c2329701G1d.LIZ.edit().putString("mobile_status_string", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019e A[Catch: Exception -> 0x01d0, TryCatch #0 {Exception -> 0x01d0, blocks: (B:68:0x0158, B:70:0x0166, B:71:0x016b, B:74:0x0177, B:76:0x017d, B:79:0x018d, B:83:0x019a, B:81:0x0193, B:84:0x019e, B:86:0x01a4, B:88:0x01aa, B:90:0x01b0, B:92:0x01b6, B:94:0x01bc, B:96:0x01c3, B:98:0x01c9), top: B:105:0x0158 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL() {
        /*
            Method dump skipped, instructions count: 501
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329781G1l.LJIIL():void");
    }

    public final boolean LIZJ(long j) {
        long j2 = j / 86400000;
        if (j2 == this.LJII || j <= 0) {
            return false;
        }
        Date date = new Date(j);
        int year = date.getYear();
        int month = date.getMonth() + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_");
        sb.append(year);
        sb.append("_");
        sb.append(month);
        this.LJI = StringBuilderCache.release(sb);
        this.LJII = j2;
        return true;
    }

    public final void LIZ(long j) {
        long j2 = C1G1S.LJI().LJFF;
        if (j > j2 && this.LJFF.LJFF <= j2) {
            if (C1G1S.LIZLLL() != null) {
                C1G1S.LIZLLL().LIZ(new Object() { // from class: X.1G29
                });
            }
        } else {
            if (j <= 0 || this.LJFF.LJFF > 0 || C1G1S.LIZLLL() == null) {
                return;
            }
            C1G1S.LIZLLL().LIZ(new Object() { // from class: X.1G29
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2329781G1l(final android.os.Looper r7) {
        /*
            r6 = this;
            r6.<init>()
            java.lang.String r4 = ""
            r6.LJI = r4
            android.content.Context r1 = X.C1G1S.LIZIZ()
            r6.LIZJ = r1
            X.1G1d r3 = X.C2329701G1d.LIZ()
            r6.LIZLLL = r3
            X.1G1r r0 = new X.1G1r
            r0.<init>()
            r6.LIZ = r0
            r0.LIZLLL = r6
            r0.LJI = r6
            r5 = 1
            int r0 = X.C454620HlR.LIZIZ(r1, r5)
            r6.LJ = r0
            java.lang.String r2 = "FreeMobileDataServiceImpl_<init>_mHandler"
            if (r7 != 0) goto L4a
            X.1G1k r1 = new X.1G1k
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r6, r0)
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r2)
            X.1G1k r1 = (X.HandlerC2329771G1k) r1
            r6.LIZIZ = r1
        L39:
            android.content.SharedPreferences r1 = r3.LIZ
            if (r1 == 0) goto L6b
            java.lang.String r0 = "mobile_status_string"
            java.lang.String r1 = r1.getString(r0, r4)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6b
            goto L57
        L4a:
            X.1G1k r0 = new X.1G1k
            r0.<init>(r6, r7)
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r0, r2)
            X.1G1k r0 = (X.HandlerC2329771G1k) r0
            r6.LIZIZ = r0
            goto L39
        L57:
            X.1G1m r0 = X.C2329791G1m.LIZ(r1)     // Catch: java.lang.Exception -> L5c
            goto L6c
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.b.sd.mobiledata.sto1.LocalStorage"
            java.lang.String r2 = "getMobileDataStatus"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L6b:
            r0 = 0
        L6c:
            r6.LJFF = r0
            if (r0 != 0) goto L77
            X.1G1m r0 = new X.1G1m
            r0.<init>()
            r6.LJFF = r0
        L77:
            X.1G1d r0 = r6.LIZLLL
            android.content.SharedPreferences r1 = r0.LIZ
            if (r1 == 0) goto L82
            java.lang.String r0 = "should_show_popup"
            r1.getBoolean(r0, r5)
        L82:
            X.1G1m r0 = r6.LJFF
            long r2 = r0.LJIILLIIL
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            boolean r0 = r6.LIZJ(r2)
            if (r0 == 0) goto L92
            r6.LIZLLL()
        L92:
            X.1G1b r0 = X.C1G1S.LIZJ()
            if (r0 == 0) goto Lca
            java.lang.String r3 = r0.getDeviceId()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto Lca
            X.1G1d r0 = r6.LIZLLL
            java.lang.String r0 = r0.LIZIZ(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto Lca
            X.1G1d r2 = r6.LIZLLL
            java.text.DateFormat r1 = java.text.SimpleDateFormat.getDateInstance()
            java.text.SimpleDateFormat r1 = (java.text.SimpleDateFormat) r1
            java.lang.String r0 = "yyyy-MM-dd"
            r1.applyPattern(r0)
            java.util.Calendar r0 = java.util.Calendar.getInstance()
            java.util.Date r0 = r0.getTime()
            java.lang.String r0 = r1.format(r0)
            r2.LIZJ(r3, r0)
        Lca:
            r6.LJIIL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329781G1l.<init>(android.os.Looper):void");
    }

    public final void LJII(boolean z) throws JSONException {
        try {
            Context context = this.LIZJ;
            if (context == null) {
                C444500HOj.LIZ("queryMobileDataUsageFromSystem(boolean isUpdate):context == null");
                return;
            }
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), this.LIZJ.getPackageName(), 128).uid;
            if (i >= 0) {
                long j = this.LJFF.LJFF;
                long uidRxBytes = TrafficStats.getUidRxBytes(i);
                long uidTxBytes = TrafficStats.getUidTxBytes(i);
                Pair<Long, Long> pair = this.LJIIJJI;
                if (pair != null && z) {
                    long jLongValue = (uidRxBytes - ((Long) pair.first).longValue()) + (uidTxBytes - ((Long) this.LJIIJJI.second).longValue());
                    long j2 = 0;
                    if (jLongValue >= 0) {
                        C2329791G1m c2329791G1m = this.LJFF;
                        long j3 = c2329791G1m.LJFF * 1024;
                        if (jLongValue <= j3) {
                            j2 = (j3 - jLongValue) / 1024;
                        }
                        c2329791G1m.LJFF = j2;
                        LJIILIIL();
                    }
                }
                this.LJIIJJI = Pair.create(Long.valueOf(uidRxBytes), Long.valueOf(uidTxBytes));
                LIZ(j);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.FreeMobileDataServiceImpl", "queryMobileDataUsageFromSystem", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1G1s] */
    public final void LIZIZ(final boolean z) {
        C1G1X c1g1x;
        C1G1X c1g1x2;
        final int iLJ = C444850HPs.LJ(this.LIZJ, true);
        if (iLJ != 3 && iLJ != 0) {
            C2329671G1a.LIZJ(this.LJIILLIIL, "flow_get_sign_request");
            final ?? r4 = new C0I64<C1757030viM>() { // from class: X.1G1s
                @Override // X.C0I64
                public final void onFail(Exception exc) throws JSONException {
                    String message;
                    if (z) {
                        C465260I6f.LIZ = false;
                        if (exc != null) {
                            message = exc.getMessage();
                        } else {
                            message = "get sign request error";
                        }
                        C465260I6f.LIZIZ = message;
                        C465260I6f.onEvent();
                    }
                    this.LIZJ.LJIIIIZZ();
                    if (exc != null) {
                        C1G1Z.LIZLLL(iLJ, "get_sign", GeckoXAdapter.INVALID_BUCKET_ID, exc.getMessage());
                        C2329671G1a.LIZLLL(this.LIZJ.LJIILLIIL, -1, "flow_get_sign_response", exc.getMessage(), false);
                    }
                }

                @Override // X.C0I64
                public final void onSuccess(C1757030viM c1757030viM) throws JSONException {
                    C1757030viM c1757030viM2 = c1757030viM;
                    if (c1757030viM2 != null) {
                        if (z) {
                            if (C465260I6f.LJ <= 0) {
                                C465260I6f.LJ = System.currentTimeMillis();
                            }
                            C465260I6f.LIZ = !TextUtils.isEmpty(c1757030viM2.LIZ);
                            C465260I6f.LIZJ = c1757030viM2.LIZ;
                            C1G1S.LIZLLL = true;
                            C465260I6f.onEvent();
                            if (C465270I6g.LIZJ <= 0) {
                                C465270I6g.LIZJ = System.currentTimeMillis();
                            }
                        }
                        Message messageObtain = Message.obtain();
                        messageObtain.obj = c1757030viM2;
                        messageObtain.arg1 = iLJ;
                        messageObtain.what = 5;
                        sendMessage(messageObtain);
                        C2329781G1l c2329781G1l = this.LIZJ;
                        c2329781G1l.LJIIIIZZ = 0;
                        C2329671G1a.LIZLLL(c2329781G1l.LJIILLIIL, 0, "flow_get_sign_response", null, true);
                        return;
                    }
                    if (z) {
                        C465260I6f.LIZ = false;
                        C465260I6f.LIZIZ = "request success, but sign is null";
                        C465260I6f.onEvent();
                    }
                    this.LIZJ.LJIIIIZZ();
                    C1G1Z.LIZLLL(iLJ, "get_sign", GeckoXAdapter.INVALID_BUCKET_ID, "result == null");
                    C2329671G1a.LIZLLL(this.LIZJ.LJIILLIIL, -1, "flow_get_sign_response", "result == null", true);
                }
            };
            if (iLJ == 1) {
                C1G22 c1g22 = C1G23.LIZ;
                c1g22.getClass();
                if (C1G1S.LIZ() && (c1g1x2 = C1G1S.LIZ.LJFF) != null) {
                    String str = c1g1x2.LIZ;
                    final TreeMap treeMap = new TreeMap();
                    treeMap.put("channelId", str);
                    treeMap.put("msgId", UUID.randomUUID().toString());
                    treeMap.put("userId", "");
                    treeMap.put("openType", ProfileManager.VERSION);
                    treeMap.put("message", "");
                    if (!TextUtils.isEmpty(null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("phoneNum=");
                        sb.append((String) null);
                        treeMap.put("expandParams", StringBuilderCache.release(sb));
                    } else {
                        treeMap.put("expandParams", "");
                    }
                    String strEncode = URLEncoder.encode(C441910HEk.LIZJ(treeMap));
                    c1g22.LIZ.getClass();
                    final TreeMap treeMap2 = new TreeMap();
                    treeMap2.put(MiPushMessage.KEY_CONTENT, strEncode);
                    C2329691G1c.LIZ(treeMap2);
                    C465200I5z.LIZ().LIZIZ(new AbstractC465170I5w<C1757030viM>(treeMap2, r4) { // from class: X.1G1w
                        public CallbackRunnable _d_p;

                        @Override // X.AbstractRunnableC465190I5y
                        public final Object LIZJ(String str2) {
                            C1757030viM c1757030viM = new C1757030viM();
                            c1757030viM.LIZ = new JSONObject(str2).optString("sign");
                            c1757030viM.LIZIZ = treeMap;
                            if (C1G1S.LJIIIZ()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("移动签名信息:");
                                sb2.append(str2);
                                C444500HOj.LIZIZ(StringBuilderCache.release(sb2));
                            }
                            return c1757030viM;
                        }
                    });
                    return;
                }
                return;
            }
            if (iLJ != 2) {
                return;
            }
            C1G22 c1g222 = C1G23.LIZ;
            c1g222.getClass();
            if (!C1G1S.LIZ() || (c1g1x = C1G1S.LIZ.LJFF) == null) {
                return;
            }
            String str2 = c1g1x.LIZIZ;
            final TreeMap treeMap3 = new TreeMap();
            treeMap3.put("clientId", str2);
            treeMap3.put("clientType", "30100");
            treeMap3.put("format", "json");
            treeMap3.put("version", "v1.5");
            treeMap3.put("timestamp", String.valueOf(System.currentTimeMillis()));
            treeMap3.put("state", "state");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) treeMap3.get("clientId"));
            sb2.append((String) treeMap3.get("clientType"));
            sb2.append((String) treeMap3.get("format"));
            sb2.append((String) treeMap3.get("state"));
            sb2.append((String) treeMap3.get("timestamp"));
            sb2.append((String) treeMap3.get("version"));
            String strEncode2 = URLEncoder.encode(StringBuilderCache.release(sb2));
            c1g222.LIZ.getClass();
            final TreeMap treeMap4 = new TreeMap();
            treeMap4.put(MiPushMessage.KEY_CONTENT, strEncode2);
            C2329691G1c.LIZ(treeMap4);
            C465200I5z.LIZ().LIZIZ(new AbstractC465160I5v<C1757030viM>(treeMap4, r4) { // from class: X.1G1x
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC465190I5y
                public final Object LIZJ(String str3) {
                    C1757030viM c1757030viM = new C1757030viM();
                    c1757030viM.LIZ = new JSONObject(str3).optString("sign");
                    c1757030viM.LIZIZ = treeMap3;
                    if (C1G1S.LJIIIZ()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("电信签名信息:");
                        sb3.append(str3);
                        C444500HOj.LIZIZ(StringBuilderCache.release(sb3));
                    }
                    return c1757030viM;
                }
            });
        }
    }

    public final void LJIIIZ(int i, C1757030viM c1757030viM) {
        if (this.LJIIIZ < 3) {
            QmiHandler.removeMessages2(this.LIZIZ, 5);
            Message messageObtain = Message.obtain();
            messageObtain.arg1 = i;
            messageObtain.obj = c1757030viM;
            messageObtain.what = 5;
            messageObtain.arg2 = 4;
            sendMessageDelayed(messageObtain, this.LJIIIZ * 30 * 1000);
            this.LJIILLIIL = 3;
            this.LJIIIZ++;
        }
    }

    public final void LJ(int i, int i2, String str) throws JSONException {
        SharedPreferences sharedPreferences;
        C1G1Z.LIZJ(i2, str, true);
        if (i == 1) {
            this.LIZLLL.LIZJ("mobile_token", str);
            if (C1G1S.LIZLLL && (sharedPreferences = this.LIZLLL.LIZ) != null) {
                sharedPreferences.edit().putBoolean("has_cache_mobile_token_for_wifi_and_cellular", true).apply();
            }
        } else if (i == 2) {
            this.LIZLLL.LIZJ("telecom_token", str);
        }
        C2329701G1d c2329701G1d = this.LIZLLL;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        SharedPreferences sharedPreferences2 = c2329701G1d.LIZ;
        if (sharedPreferences2 != null) {
            sharedPreferences2.edit().putLong("receive_token_time", jCurrentTimeMillis).apply();
        }
        this.LJIIIZ = 0;
        sendEmptyMessage(1);
        this.LJIILL = 6;
    }

    public void onQueryFlowEvent(boolean z, boolean z2, int i, String str) {
        C453140Hj3.LIZLLL = this.LJFF.LIZJ;
        C453140Hj3.LJFF = z;
        C453140Hj3.LJ = C454620HlR.LJ(i);
        C453140Hj3.LIZ = z2;
        if (!TextUtils.isEmpty(str)) {
            C453140Hj3.LIZIZ = str;
        }
        try {
            C453140Hj3.LIZJ = C444850HPs.LJ(this.LIZJ, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.FreeMobileDataServiceImpl", "onQueryFlowEvent", "java/lang/Exception", ProfileManager.VERSION);
        }
        C453140Hj3.onEvent();
    }
}
