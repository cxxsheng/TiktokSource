package X;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19554411Vr {
    public final Handler LIZ;
    public C11UM LIZIZ;
    public C11Z4 LIZJ;
    public C11Z1 LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final AtomicBoolean LJFF = new AtomicBoolean(false);

    public C19554411Vr(HandlerC470250IPk handlerC470250IPk) {
        this.LIZ = handlerC470250IPk;
    }

    public final void LIZ(int i, long j, long j2, final InterfaceC19554711Vu interfaceC19554711Vu) {
        boolean z;
        this.LJFF.set(false);
        if (C11X4.LJIIIIZZ(i) && DownloadSetting.obtain(i).optLong("clean_space_before_download_switch", 0L) == 1) {
            long jOptLong = DownloadSetting.obtain(i).optLong("clean_fetch_apk_head_time_out", 800L);
            this.LJ.set(false);
            String downloadUrl = this.LIZIZ.getDownloadUrl();
            C11UL c11ul = C11MF.LIZ;
            C11XA c11xaLJIIJ = c11ul.LJIIJ(downloadUrl);
            if (c11xaLJIIJ == null) {
                c11xaLJIIJ = new C11XA(this.LIZIZ, this.LIZJ, this.LIZLLL, 0);
                c11ul.LJIIJJI(c11xaLJIIJ);
            }
            c11xaLJIIJ.LJJJIL = false;
            JSONObject jSONObject = C11XO.LIZ;
            C19529711Me c19529711MeLIZIZ = C19529711Me.LIZIZ();
            String str = c11xaLJIIJ.LIZ.LJIIJ;
            c19529711MeLIZIZ.getClass();
            if (!TextUtils.isEmpty(str)) {
                c19529711MeLIZIZ.LIZIZ.remove(str);
            }
            if (DownloadSetting.obtain(i).optLong("clean_fetch_apk_switch", 0L) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (j2 > 0) {
                this.LJ.set(true);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("apk_size", Long.valueOf(j2));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.CleanSpaceHelper", "handleStorageSpace", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                long jLongValue = (Double.valueOf((DownloadSetting.obtain(i).optDouble("clean_min_install_size", 0.0d) + 1.0d) * j2).longValue() + DownloadSetting.obtain(i).optLong("storage_min_size", 0L)) - j;
                long jLJIILL = C11ZL.LJIILL();
                if (jLJIILL < jLongValue) {
                    try {
                        jSONObject2.putOpt("available_space", Long.valueOf(DownloadUtils.getReportableSpaceMB(jLJIILL)));
                        jSONObject2.putOpt("apk_download_need_size", Long.valueOf(jLongValue));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.CleanSpaceHelper", "sendSpaceNoEnoughEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILJJIL(0, c11xaLJIIJ, "clean_space_no_enough_for_download", jSONObject2);
                    long jLJIILL2 = C11ZL.LJIILL();
                    JSONObject jSONObject3 = C11XO.LIZ;
                    C19557711Wy.LIZJ();
                    C19557711Wy.LIZIZ();
                    if (DownloadSetting.obtain(c11xaLJIIJ.LJFF).optInt("clean_app_cache_dir", 0) == 1) {
                        C19557711Wy.LIZ(C11XO.LIZ());
                    }
                    long jLJIILL3 = C11ZL.LJIILL();
                    JSONObject jSONObject4 = new JSONObject();
                    try {
                        jSONObject4.putOpt("quite_clean_size", Long.valueOf(jLJIILL3 - jLJIILL2));
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.g.do.add1.CleanSpaceHelper", "cle1appca", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIILJJIL(0, c11xaLJIIJ, "clean_quite_finish", jSONObject4);
                    long jLJIILL4 = C11ZL.LJIILL();
                    if (jLJIILL4 < jLongValue) {
                        String str2 = c11xaLJIIJ.LIZ.LJIIJ;
                        C19529711Me c19529711MeLIZIZ2 = C19529711Me.LIZIZ();
                        Object obj = new Object() { // from class: X.11Vv
                        };
                        c19529711MeLIZIZ2.getClass();
                        if (!TextUtils.isEmpty(str2)) {
                            c19529711MeLIZIZ2.LIZIZ.put(str2, obj);
                        }
                        if (C11X4.LJIIIIZZ(i)) {
                            JSONObject jSONObject5 = C11XO.LIZ;
                            JSONObject jSONObject6 = new JSONObject();
                            try {
                                jSONObject6.putOpt("show_dialog_result", 3);
                            } catch (JSONException e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.a.g.do.add1.CleanSpaceHelper", "tryCleanStorageSpace", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            }
                            C19531211Mt.LIZ.getClass();
                            AdEventHandler.LJIILJJIL(0, c11xaLJIIJ, "cleanspace_window_show", jSONObject6);
                        }
                    } else {
                        c11xaLJIIJ.LJJJ = ProfileManager.VERSION;
                        C11L4.LIZ.LIZJ(c11xaLJIIJ);
                        try {
                            jSONObject2.putOpt("quite_clean_size", Long.valueOf(jLJIILL4 - jLJIILL));
                        } catch (JSONException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.a.g.do.add1.CleanSpaceHelper", "sendQuiteCleanEvent", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        }
                        C19531211Mt.LIZ.getClass();
                        AdEventHandler.LJIILJJIL(0, c11xaLJIIJ, "cleanspace_download_after_quite_clean", jSONObject2);
                    }
                }
                this.LIZ.post(new Runnable() { // from class: X.11Vt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC19554711Vu.invoke();
                    }
                });
            } else if (!z) {
                jOptLong = 0;
            }
            this.LIZ.postDelayed(new Runnable() { // from class: X.11Vs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.b.LJ.get()) {
                        return;
                    }
                    this.b.LJ.set(true);
                    interfaceC19554711Vu.invoke();
                }
            }, jOptLong);
            return;
        }
        interfaceC19554711Vu.invoke();
    }
}
