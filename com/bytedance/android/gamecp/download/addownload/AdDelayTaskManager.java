package com.bytedance.android.gamecp.download.addownload;

import X.C11MF;
import X.C11WH;
import X.C11WI;
import X.C11WM;
import X.C11WO;
import X.C11XA;
import X.C11XC;
import X.C11XO;
import X.C11ZL;
import X.C19531211Mt;
import X.C19565611Zz;
import X.C19567811aL;
import X.HandlerC470250IPk;
import X.InterfaceC470260IPl;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdDelayTaskManager implements InterfaceC470260IPl {
    public static AdDelayTaskManager LIZJ;
    public final HandlerC470250IPk LIZ;
    public long LIZIZ;

    public AdDelayTaskManager() {
        HandlerC470250IPk handlerC470250IPk = new HandlerC470250IPk(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(handlerC470250IPk, "AdDelayTaskManager_<init>_mHandler");
        this.LIZ = handlerC470250IPk;
    }

    @Override // X.InterfaceC470260IPl
    public final void handleMsg(Message message) throws JSONException {
        int i;
        if (message.what == 200) {
            C11WI c11wi = (C11WI) message.obj;
            int i2 = message.arg1;
            if (C11XO.LJI != null) {
                C19567811aL c19567811aL = C19565611Zz.LIZ;
                C11WO c11wo = (C11WO) C19565611Zz.LIZIZ(C11WO.class);
                if ((c11wo != null && c11wo.isAppBackground()) || c11wi == null) {
                    return;
                }
                if (2 == i2) {
                    C11XA c11xaLJFF = C11MF.LIZ.LJFF(c11wi.LIZIZ);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ttdownloader_type", "miui_silent_install");
                        if (C11ZL.LJJI(C11XO.LIZ(), c11wi.LIZLLL)) {
                            jSONObject.put("ttdownloader_message", "miui_silent_install_succeed");
                            i = 4;
                        } else {
                            jSONObject.put("ttdownloader_message", "miui_silent_install_failed: has started service");
                            i = 5;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.AdDelayTaskManager", "handleStartInstallMsg", "java/lang/Exception", ProfileManager.VERSION);
                        i = -1;
                    }
                    BaseException baseException = new BaseException(i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    if (C11XO.LJII == null) {
                        C11XO.LJII = new C11WM();
                    }
                    C11XO.LJII.onAppDownloadMonitorSend(null, baseException, i);
                    C19531211Mt.LIZ.getClass();
                    AdEventHandler.LJIIJJI("embeded_ad", "ah_result", jSONObject, c11xaLJFF);
                }
                if (C11ZL.LJJI(C11XO.LIZ(), c11wi.LIZLLL)) {
                    AdEventHandler adEventHandler = C19531211Mt.LIZ;
                    long j = c11wi.LIZIZ;
                    adEventHandler.getClass();
                    AdEventHandler.LJIIIZ("delayinstall_installed", j);
                    C11XC.LJII("delayinstall_installed", c11wi.LIZIZ);
                    return;
                }
                String str = c11wi.LJI;
                if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                    C11WH c11whLIZ = C11WH.LIZ();
                    if (TextUtils.equals(c11whLIZ.LIZIZ, c11wi.LIZLLL)) {
                        AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
                        long j2 = c11wi.LIZIZ;
                        adEventHandler2.getClass();
                        AdEventHandler.LJIIIZ("delayinstall_conflict_with_back_dialog", j2);
                        C11XC.LJII("delayinstall_conflict_with_back_dialog", c11wi.LIZIZ);
                        return;
                    }
                    AdEventHandler adEventHandler3 = C19531211Mt.LIZ;
                    long j3 = c11wi.LIZIZ;
                    adEventHandler3.getClass();
                    AdEventHandler.LJIIIZ("delayinstall_install_start", j3);
                    C11XC.LJII("delayinstall_install_start", c11wi.LIZIZ);
                    AppDownloader.startInstall(C11XO.LIZ(), (int) c11wi.LIZ);
                    return;
                }
                AdEventHandler adEventHandler4 = C19531211Mt.LIZ;
                long j4 = c11wi.LIZIZ;
                adEventHandler4.getClass();
                AdEventHandler.LJIIIZ("delayinstall_file_lost", j4);
                C11XC.LJII("delayinstall_file_lost", c11wi.LIZIZ);
            }
        }
    }
}
