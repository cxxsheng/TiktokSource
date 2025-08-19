package X;

import android.os.Environment;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadMonitorListener;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Vk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19553711Vk extends AbsAppDownloadMonitorListener {
    public static final String b = C19553711Vk.class.getSimpleName();
    public final TransmitHandler a;

    @Override // com.ss.android.socialbase.appdownloader.depend.AbsAppDownloadMonitorListener, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    public C19553711Vk() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseDownloadMonitorListener_<init>_mMainHandler");
        this.a = transmitHandler;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener
    public final void onAppDownloadMonitorSend(final DownloadInfo downloadInfo, final BaseException baseException, int i) {
        if (downloadInfo == null) {
            return;
        }
        if (i == -1 && baseException != null) {
            JSONObject jSONObject = new JSONObject();
            C11XB.LJIIJ(downloadInfo, jSONObject);
            C11X9.LJIILJJIL(jSONObject, downloadInfo);
            C11ZL.LJJIIJ(jSONObject, "fail_status", Integer.valueOf(baseException.getErrorCode()));
            C11ZL.LJJIIJ(jSONObject, "fail_msg", baseException.getErrorMessage());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            JSONObject jSONObject2 = C11XO.LIZ;
            C11W1.LJFF(b, "onAppDownloadMonitorSend", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        C11UL c11ul = C11MF.LIZ;
        final C11XA c11xaLJI = c11ul.LJI(downloadInfo);
        if (c11xaLJI == null) {
            return;
        }
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        BaseException baseException2 = null;
        try {
            if (i == -1) {
                if (baseException != null) {
                    if (DownloadSetting.obtain(downloadInfo.getId()).optInt("toast_without_network", 0) == 1 && baseException.getErrorCode() == 1049) {
                        this.a.post(new Runnable() { // from class: X.11Vi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                                if (interfaceC19564511Zo2 != null) {
                                    interfaceC19564511Zo2.LIZ(5, C11XO.LIZ(), null, "无网络，请检查网络设置", 0);
                                }
                            }
                        });
                    }
                    if (DownloadUtils.isInsufficientSpaceError(baseException)) {
                        JSONObject jSONObject3 = C11XO.LIZ;
                        C19531211Mt.LIZ.getClass();
                        AdEventHandler.LJIILL(c11xaLJI, "download_failed_for_space");
                        if (!c11xaLJI.LJJJIL) {
                            AdEventHandler.LJIILL(c11xaLJI, "download_can_restart");
                            if (C11X4.LJIIIIZZ(downloadInfo.getId())) {
                                C11L7.LIZ.LIZLLL(new Runnable(downloadInfo) { // from class: X.11Vq
                                    public CallbackRunnable _d_p;
                                    public final DownloadInfo a;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        C11XA c11xaLJI2;
                                        DownloadInfo downloadInfo2 = this.a;
                                        if (downloadInfo2 == null || (c11xaLJI2 = C11MF.LIZ.LJI(downloadInfo2)) == null) {
                                            return;
                                        }
                                        C19531211Mt.LIZ.getClass();
                                        AdEventHandler.LJIILL(c11xaLJI2, "cleanspace_task");
                                        long jLongValue = Double.valueOf((DownloadSetting.obtain(this.a.getId()).optDouble("clean_min_install_size", 0.0d) + 1.0d) * this.a.getTotalBytes()).longValue() - this.a.getCurBytes();
                                        long jLJIILL = C11ZL.LJIILL();
                                        JSONObject jSONObject4 = C11XO.LIZ;
                                        C19557711Wy.LIZJ();
                                        C19557711Wy.LIZIZ();
                                        boolean z = true;
                                        if (DownloadSetting.obtain(c11xaLJI2.LJFF).optInt("clean_app_cache_dir", 0) == 1) {
                                            C19557711Wy.LIZ(C11XO.LIZ());
                                        }
                                        long jLJIILL2 = C11ZL.LJIILL();
                                        if (jLJIILL2 < jLongValue) {
                                            z = false;
                                        }
                                        if (z) {
                                            c11xaLJI2.LJJJ = ProfileManager.VERSION;
                                            C11L4.LIZ.LIZJ(c11xaLJI2);
                                            JSONObject jSONObject5 = new JSONObject();
                                            try {
                                                jSONObject5.putOpt("quite_clean_size", Long.valueOf(jLJIILL2 - jLJIILL));
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.opt.CleanSpaceTask", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                            C19531211Mt.LIZ.getClass();
                                            AdEventHandler.LJIILJJIL(0, c11xaLJI2, "cleanspace_download_after_quite_clean", jSONObject5);
                                            Downloader.getInstance(C11XO.LIZ()).restart(this.a.getId());
                                            return;
                                        }
                                        JSONObject jSONObject6 = new JSONObject();
                                        try {
                                            jSONObject6.putOpt("show_dialog_result", 3);
                                        } catch (JSONException e2) {
                                            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.opt.CleanSpaceTask", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                        }
                                        C19531211Mt.LIZ.getClass();
                                        AdEventHandler.LJIILJJIL(0, c11xaLJI2, "cleanspace_window_show", jSONObject6);
                                    }

                                    {
                                        this.a = downloadInfo;
                                    }
                                }, false);
                            }
                        }
                        final C11UM c11umLIZJ = c11ul.LIZJ(c11xaLJI.LIZ.LIZ);
                        if (c11umLIZJ != null && c11umLIZJ.isShowToast()) {
                            final DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
                            if (downloadSettingObtain.optInt("show_no_enough_space_toast", 0) == 1) {
                                this.a.post(new Runnable() { // from class: X.11Vl
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        String strOptString = downloadSettingObtain.optString("no_enough_space_toast_text", "您的存储空间不足，请清理后再试");
                                        InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                                        if (interfaceC19564511Zo2 != null) {
                                            interfaceC19564511Zo2.LIZ(2, C11XO.LIZ(), c11umLIZJ, strOptString, 0);
                                        }
                                    }
                                });
                            }
                        }
                    }
                    int iOptInt = LivePhotoEditExperiments.DEFAULT;
                    if (c11pa != null) {
                        iOptInt = c11pa.getTTDownloaderAdSettings().optInt("exception_msg_length", LivePhotoEditExperiments.DEFAULT);
                    }
                    String message = baseException.getMessage();
                    if (iOptInt == 0) {
                        message = "";
                    } else if (!TextUtils.isEmpty(message) && message.length() > iOptInt) {
                        message = message.substring(0, iOptInt);
                    }
                    baseException2 = new BaseException(baseException.getErrorCode(), message);
                }
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJI(downloadInfo, baseException2);
                final C19550011Tz c19550011TzLJIIIIZZ = C19550011Tz.LJIIIIZZ();
                c19550011TzLJIIIIZZ.LIZ.post(new Runnable() { // from class: X.11Pu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Iterator<Object> it = c19550011TzLJIIIIZZ.LIZLLL.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if (next instanceof InterfaceC19539211Pv) {
                                ((InterfaceC19539211Pv) next).LIZJ(downloadInfo, baseException);
                            } else if (next instanceof SoftReference) {
                                SoftReference softReference = (SoftReference) next;
                                if (softReference.get() instanceof InterfaceC19539211Pv) {
                                    ((InterfaceC19539211Pv) softReference.get()).LIZJ(downloadInfo, baseException);
                                }
                            }
                        }
                    }
                });
                return;
            }
            if (i == -3) {
                C11X9.LJIIZILJ(c11xaLJI, downloadInfo);
                return;
            }
            if (i == 2001) {
                C11X9.LJIILIIL().LJIILLIIL(downloadInfo, c11xaLJI, 2001, baseException);
                return;
            }
            if (i == 11) {
                C11X9.LJIILIIL().LJIILLIIL(downloadInfo, c11xaLJI, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, null);
                final long jLJIIL = C11ZL.LJIIL(Environment.getDataDirectory(), -1L);
                long jMin = Math.min(524288000L, C11ZL.LJIJJ(Environment.getDataDirectory()) / 10);
                final long totalBytes = downloadInfo.getTotalBytes();
                final double d = jMin + (totalBytes * 2.5d);
                if (jLJIIL > -1 && totalBytes > -1) {
                    double d2 = jLJIIL;
                    if (d2 < d) {
                        double d3 = d - d2;
                        JSONObject jSONObject4 = C11XO.LIZ;
                        if (d3 > 0) {
                            C11X4.LJIIIIZZ(downloadInfo.getId());
                        }
                    }
                }
                AppStatusManager.getInstance().registerAppSwitchListener(new AppStatusManager.AppStatusChangeListener() { // from class: X.11Vm
                    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
                    public final void onAppBackground() {
                    }

                    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
                    public final void onAppForeground() throws JSONException {
                        if (!C11ZL.LJJII(c11xaLJI)) {
                            long j = jLJIIL;
                            if (j > -1 && totalBytes > -1 && j < d) {
                                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                                JSONObject jSONObject5 = new JSONObject();
                                try {
                                    jSONObject5.putOpt("clean_space_install_params", "install_no_enough_space");
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.CleanSpaceHelper", "getInstallExtJson", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                C11XA c11xa = c11xaLJI;
                                adEventHandler.getClass();
                                AdEventHandler.LJIILJJIL(0, c11xa, "clean_space_install", jSONObject5);
                                if (C11X4.LJIIIIZZ(downloadInfo.getId())) {
                                    JSONObject jSONObject6 = C11XO.LIZ;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        AppStatusManager.getInstance().unregisterAppSwitchListener(this);
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.BaseDownloadMonitorListener", "oappdowmosen", "java/lang/Exception", ProfileManager.VERSION);
            C11XO.LIZJ().monitorException(e, "onAppDownloadMonitorSend");
        }
    }
}
