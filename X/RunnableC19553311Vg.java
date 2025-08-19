package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.11Vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class RunnableC19553311Vg implements Runnable {
    public CallbackRunnable _d_p;
    public final long a;
    public final int b;
    public final long c;
    public int d;
    public long e;
    public final BaseException f;

    public RunnableC19553311Vg() {
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (LIZIZ()) {
                C11X9 c11x9LJIILIIL = C11X9.LJIILIIL();
                final long j = this.a;
                int i = this.b;
                c11x9LJIILIIL.getClass();
                long jOptLong = DownloadSetting.obtain(i).optLong("check_install_finish_hijack_delay_time", 900000L);
                if (jOptLong >= 0) {
                    C11L7.LIZ.LJ(new Runnable() { // from class: X.11Um
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            JSONObject jSONObject;
                            C11X9 c11x9LJIILIIL2 = C11X9.LJIILIIL();
                            long j2 = j;
                            c11x9LJIILIIL2.getClass();
                            try {
                                C11XA c11xaLJFF = C11MF.LIZ.LJFF(j2);
                                if (c11xaLJFF != null && !C11ZL.LJJII(c11xaLJFF) && !c11xaLJFF.LJIJ.get()) {
                                    if (c11xaLJFF.LJIL.compareAndSet(false, true) && c11xaLJFF.LJJ.get() && c11xaLJFF.LJJI.get() && (jSONObject = c11xaLJFF.LJJIIJZLJL) != null) {
                                        C19531211Mt.LIZ.getClass();
                                        AdEventHandler.LJIIJJI(null, "install_finish_hijack", jSONObject, c11xaLJFF);
                                        return;
                                    }
                                    JSONObject jSONObjectLJIIJJI = C11X9.LJIIJJI(c11xaLJFF, 0);
                                    if (jSONObjectLJIIJJI != null) {
                                        int iOptInt = jSONObjectLJIIJJI.optInt("install_hijack_error_code", -1);
                                        if (iOptInt != -1) {
                                            jSONObjectLJIIJJI.put("error_code", iOptInt);
                                            C11XB.LIZ(jSONObjectLJIIJJI, c11xaLJFF.LJFF);
                                            C19531211Mt.LIZ.getClass();
                                            AdEventHandler.LJIIJJI(null, "install_finish_hijack", jSONObjectLJIIJJI, c11xaLJFF);
                                            return;
                                        }
                                        C19531211Mt.LIZ.getClass();
                                        AdEventHandler.LJIIJJI(null, "install_finish_may_hijack", jSONObjectLJIIJJI, c11xaLJFF);
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl", "trySendInstallFinishHijack", "java/lang/Throwable", ProfileManager.VERSION);
                                C1303280juV.LIZ.monitorException(true, true, th, "trySendInstallFinishHijack");
                            }
                        }
                    }, Math.max(jOptLong, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.AdDownloadCompletedEventHandlerImpl$CheckInstallFailedRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final boolean LIZIZ() {
        final C11XA c11xaLJFF = C11MF.LIZ.LJFF(this.a);
        JSONObject jSONObject = new JSONObject();
        if (c11xaLJFF == null || C11ZL.LJJII(c11xaLJFF) || c11xaLJFF.LJIJ.get()) {
            return false;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xaLJFF.LJFF);
        if (downloadInfo == null) {
            C11ZL.LJJIIJ(jSONObject, "before_check_error_message", "no downloadInfo");
            C11ZL.LJJIIJ(jSONObject, "fail_status", Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            C11YS.LJIIZILJ(c11xaLJFF, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
            C19531211Mt.LIZ.getClass();
            AdEventHandler.LJIIJJI(null, "install_failed", jSONObject, c11xaLJFF);
            final C19550011Tz c19550011TzLJIIIIZZ = C19550011Tz.LJIIIIZZ();
            final int i = this.d;
            c19550011TzLJIIIIZZ.LIZ.post(new Runnable() { // from class: X.11Q0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<InterfaceC19539611Pz> listLJII = C19550011Tz.LJII(c11xaLJFF);
                    if (listLJII != null) {
                        Iterator it = ((ArrayList) listLJII).iterator();
                        while (it.hasNext()) {
                            InterfaceC19539611Pz interfaceC19539611Pz = (InterfaceC19539611Pz) it.next();
                            C19550011Tz c19550011Tz = c19550011TzLJIIIIZZ;
                            C11XA c11xa = c11xaLJFF;
                            c19550011Tz.getClass();
                            interfaceC19539611Pz.LJII(C19550011Tz.LJI(c11xa), i);
                        }
                    }
                }
            });
            return false;
        }
        JSONObject jSONObjectLIZLLL = C11UP.LIZLLL(jSONObject, LIZ(c11xaLJFF, downloadInfo));
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIIJJI(null, "install_failed", jSONObjectLIZLLL, c11xaLJFF);
        final C19550011Tz c19550011TzLJIIIIZZ2 = C19550011Tz.LJIIIIZZ();
        final int i2 = this.d;
        c19550011TzLJIIIIZZ2.LIZ.post(new Runnable() { // from class: X.11Q0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC19539611Pz> listLJII = C19550011Tz.LJII(c11xaLJFF);
                if (listLJII != null) {
                    Iterator it = ((ArrayList) listLJII).iterator();
                    while (it.hasNext()) {
                        InterfaceC19539611Pz interfaceC19539611Pz = (InterfaceC19539611Pz) it.next();
                        C19550011Tz c19550011Tz = c19550011TzLJIIIIZZ2;
                        C11XA c11xa = c11xaLJFF;
                        c19550011Tz.getClass();
                        interfaceC19539611Pz.LJII(C19550011Tz.LJI(c11xa), i2);
                    }
                }
            }
        });
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0249 A[Catch: Exception -> 0x026d, TryCatch #1 {Exception -> 0x026d, blocks: (B:89:0x01ae, B:91:0x01d7, B:96:0x01eb, B:99:0x01f8, B:104:0x0206, B:108:0x0216, B:110:0x0249), top: B:117:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d7 A[Catch: Exception -> 0x026d, TryCatch #1 {Exception -> 0x026d, blocks: (B:89:0x01ae, B:91:0x01d7, B:96:0x01eb, B:99:0x01f8, B:104:0x0206, B:108:0x0216, B:110:0x0249), top: B:117:0x01ae }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZ(X.C11XA r26, com.ss.android.socialbase.downloader.model.DownloadInfo r27) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19553311Vg.LIZ(X.11XA, com.ss.android.socialbase.downloader.model.DownloadInfo):org.json.JSONObject");
    }

    public RunnableC19553311Vg(long j, int i, long j2, int i2, BaseException baseException) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = i2;
        this.f = baseException;
    }
}
