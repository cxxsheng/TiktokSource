package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Message;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329721G1f {
    public static volatile C2329721G1f LJIIIIZZ;
    public Pair<Long, Long> LIZ;
    public long LIZIZ;
    public HandlerC2329711G1e LIZLLL;
    public boolean LJFF;
    public boolean LJI;
    public int LIZJ = -1;
    public final C2329761G1j LJII = new InterfaceC21298218Gj() { // from class: X.1G1j
        @Override // X.InterfaceC21298218Gj
        public final void LIZ() {
            C444500HOj.LIZIZ("onAppToForeground");
            C441910HEk.LIZ = true;
            C441910HEk.LIZIZ = System.currentTimeMillis();
            try {
                this.LIZ.LIZLLL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.MobileDataCalculator$1", "onAppToForeground", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @Override // X.InterfaceC21298218Gj
        public final void LIZIZ() {
            C444500HOj.LIZIZ("onAppToBackground");
            C441910HEk.LIZ = false;
            C441910HEk.LIZIZ = System.currentTimeMillis();
            try {
                C2329721G1f c2329721G1f = this.LIZ;
                if (c2329721G1f.LJI) {
                    c2329721G1f.LIZ(true);
                } else {
                    c2329721G1f.LIZ(false);
                }
                this.LIZ.LIZLLL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.MobileDataCalculator$1", "onAppToBackground", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    };
    public final Context LJ = C1G1S.LIZIZ();

    public static C2329721G1f LIZIZ() {
        if (LJIIIIZZ == null) {
            synchronized (C2329721G1f.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C2329721G1f();
                }
            }
        }
        return LJIIIIZZ;
    }

    public final void LIZJ() {
        if (this.LIZLLL == null) {
            TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.1G1e
                public final SoftReference<C2329721G1f> r;

                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                {
                    super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    this.r = new SoftReference<>(this);
                }

                public final void LJI(Message message) {
                    SoftReference<C2329721G1f> softReference = this.r;
                    if (softReference != null && softReference.get() != null) {
                        C2329721G1f c2329721G1f = this.r.get();
                        c2329721G1f.getClass();
                        if (message != null) {
                            int i = message.what;
                            if (i != 16) {
                                if (i == 17) {
                                    c2329721G1f.LIZIZ = 0L;
                                    C2329701G1d c2329701G1dLIZ = C2329701G1d.LIZ();
                                    long j = c2329721G1f.LIZIZ;
                                    SharedPreferences sharedPreferences = c2329701G1dLIZ.LIZ;
                                    if (sharedPreferences != null) {
                                        sharedPreferences.edit().putLong("mobile_data_usage", j).apply();
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                                    C2329701G1d c2329701G1dLIZ2 = C2329701G1d.LIZ();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(jCurrentTimeMillis);
                                    sb.append("");
                                    c2329701G1dLIZ2.LIZJ("mobile_data_usage_start_time", StringBuilderCache.release(sb));
                                    return;
                                }
                                return;
                            }
                            c2329721G1f.LIZ(true);
                            c2329721G1f.LIZLLL.sendEmptyMessageDelayed(16, C1G1S.LJI().LJI * 1000);
                        }
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "MobileDataCalculator_start_mHandler");
            this.LIZLLL = (HandlerC2329711G1e) transmitHandler;
        }
        SharedPreferences sharedPreferences = C2329701G1d.LIZ().LIZ;
        long j = 0;
        if (sharedPreferences != null) {
            j = sharedPreferences.getLong("mobile_data_usage", 0L);
        }
        this.LIZIZ = j;
        int iLIZJ = C454620HlR.LIZJ(this.LJ, false, true);
        if ((C1G1S.LIZ() && C1G1S.LIZ.LIZIZ && C1G1S.LIZ.LIZJ && iLIZJ == 6) || iLIZJ == 1) {
            LIZ(false);
            HandlerC2329711G1e handlerC2329711G1e = this.LIZLLL;
            if (handlerC2329711G1e != null) {
                handlerC2329711G1e.sendEmptyMessage(16);
            }
            this.LJI = true;
        }
        try {
            LIZLLL();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.mobiledata.MobileDataCalculator", "st", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [X.1G1h] */
    public final void LIZLLL() {
        int i;
        String strLIZJ;
        final ArrayList arrayList;
        if (!C1G1S.LJI().LJIIJ) {
            return;
        }
        if (C1G1S.LIZ()) {
            i = C1G1S.LIZ.LJIIJ;
        } else {
            i = 1024;
        }
        if (this.LIZIZ < i) {
            if (C1G1S.LJIIIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("未上报流量：");
                sb.append(this.LIZIZ);
                sb.append("KB，小于");
                sb.append(i);
                sb.append("KB，不上报");
                C444500HOj.LIZIZ(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (C1G1S.LJIIIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("上报流量：");
            sb2.append(this.LIZIZ);
            sb2.append("KB，统计开始时间：");
            sb2.append(C2329701G1d.LIZ().LIZIZ("mobile_data_usage_start_time"));
            C444500HOj.LIZIZ(StringBuilderCache.release(sb2));
        }
        C1G22 c1g22 = C1G23.LIZ;
        Context context = this.LJ;
        long j = this.LIZIZ;
        String strLIZIZ = C2329701G1d.LIZ().LIZIZ("mobile_data_usage_start_time");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(jCurrentTimeMillis);
        sb3.append("");
        String strRelease = StringBuilderCache.release(sb3);
        String strLIZIZ2 = C2329701G1d.LIZ().LIZIZ("mobile_token");
        String strLIZIZ3 = C2329701G1d.LIZ().LIZIZ("telecom_token");
        final ?? r4 = new C0I64<Boolean>() { // from class: X.1G1h
            @Override // X.C0I64
            public final void onFail(Exception exc) throws JSONException {
                if (exc != null) {
                    C1G1Z.LIZLLL(C444850HPs.LJ(C1G1S.LIZIZ(), false), "upload_mobile_data_usage", GeckoXAdapter.INVALID_BUCKET_ID, exc.getMessage());
                }
                this.LIZ.LJFF = false;
            }

            @Override // X.C0I64
            public final void onSuccess(Boolean bool) {
                if (bool.booleanValue() && this.LIZ.LIZLLL != null) {
                    if (C1G1S.LJIIIZ()) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("流量上报成功：");
                        sb4.append(this.LIZ.LIZIZ);
                        sb4.append("KB");
                        C444500HOj.LIZIZ(StringBuilderCache.release(sb4));
                    }
                    sendEmptyMessage(17);
                }
                this.LIZ.LJFF = false;
            }
        };
        c1g22.getClass();
        if (C1G1S.LJI().LJIILJJIL && C444850HPs.LJ(context, false) != 3) {
            strLIZJ = "";
        } else {
            strLIZJ = C443990HMk.LIZJ(context);
        }
        C1G2A c1g2a = c1g22.LIZ;
        String strLIZJ2 = C444850HPs.LIZJ(context, false);
        c1g2a.getClass();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(j);
        sb4.append("");
        String strRelease2 = StringBuilderCache.release(sb4);
        final HashMap map = new HashMap();
        map.put("consumption", strRelease2);
        map.put("carrier", strLIZJ2);
        map.put("user_pseudo_code", strLIZIZ2);
        map.put("telecom_openid_data", strLIZIZ3);
        map.put("unicom_pip", strLIZJ);
        map.put("start_time", strLIZIZ);
        map.put("end_time", strRelease);
        C2329691G1c.LIZ(map);
        if (C1G1S.LJFF() != null) {
            arrayList = new ArrayList();
            arrayList.add(C1G1S.LJFF().getRequestTagHeader());
        } else {
            arrayList = null;
        }
        C465200I5z.LIZ().LIZIZ(new AbstractC465160I5v<Boolean>(map, arrayList, r4) { // from class: X.0I6j
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC465190I5y
            public final Object LIZJ(String str) {
                if (C1G1S.LJIIIZ()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("流量上报结果:");
                    sb5.append(str);
                    C444500HOj.LIZIZ(StringBuilderCache.release(sb5));
                }
                return Boolean.valueOf("0".equals(new JSONObject(str).optString("success")));
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r14) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2329721G1f.LIZ(boolean):void");
    }
}
