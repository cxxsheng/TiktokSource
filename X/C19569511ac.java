package X;

import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11ac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19569511ac {
    public static final String LIZ = C19569511ac.class.getSimpleName();
    public static boolean LIZIZ = false;

    public static void LIZJ(int i, ITempAppInstallDownloadReceiverListener iTempAppInstallDownloadReceiverListener) {
        if (!LIZIZ) {
            AppDownloader.getInstance().setTempAppInstallDownloadReceiverListener(iTempAppInstallDownloadReceiverListener);
            LIZIZ = true;
        }
        String str = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前设置的动态广播监听持续时间为:");
        sb.append(i);
        C11W1.LJ(str, "registerMarketInstallFinishBroadcast", StringBuilderCache.release(sb));
        AppDownloader.getInstance().tryRegisterTempAppInstallDownloadReceiver(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.C11XA r14, boolean r15) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19569511ac.LIZ(X.11XA, boolean):void");
    }

    public static void LIZIZ(final C11XA c11xa, boolean z) {
        int iOptInt = C11XO.LIZIZ().optInt("market_install_finish_opt_switch", 0);
        String str = LIZ;
        if (iOptInt != 1 && C11X4.LJIILIIL(c11xa).optInt("market_install_finish_opt_switch", 0) != 1) {
            C11W1.LJ(str, "handleInstallFinishCheck", "尝试通过轮训线程获取安装完成事件,包括正常场景以及冷启兜底场景");
            LIZ(c11xa, z);
            return;
        }
        C11W1.LJ(str, "handleInstallFinishCheck", "开启了动态广播监听开关，执行动态广播监听方案");
        if (!z) {
            C11W1.LJ(str, "handleInstallFinishCheck", "正常场景下，执行动态广播监听策略");
            if (c11xa.LJJJJI) {
                C11W1.LJFF(str, "checkMarketInstallFinishEventByDynamicBroadcast", "正在监听中,不重复监听");
                return;
            }
            final JSONObject jSONObject = new JSONObject();
            try {
                C11W1.LJ(str, "checkMarketInstallFinishEventByDynamicBroadcast", "针对商店直投广告,检测安装完成事件");
                if (C11XO.LIZIZ().optInt("market_install_finish_opt_broadcast", 0) == 1 || C11X4.LJIILIIL(c11xa).optInt("market_install_finish_opt_broadcast", 0) == 1) {
                    C11W1.LJ(str, "checkMarketInstallFinishEventByDynamicBroadcast", "进行动态广播监听");
                    jSONObject.putOpt("market_broadcast_check_sign", 1);
                    int iOptInt2 = C11XO.LIZIZ().optInt("market_install_finish_check_time", 600);
                    if (c11xa.LJJIJLIJ != 0 && System.currentTimeMillis() - c11xa.LJJIJLIJ <= iOptInt2 * 1000) {
                        C11W1.LJ(str, "checkMarketInstallFinishEventByDynamicBroadcast", "目前仍在广播监听的生效期内,不进行重复注册");
                    } else {
                        if (c11xa.LJJIJLIJ > 0 && !C11ZL.LJJII(c11xa) && !c11xa.LJIJ.get()) {
                            int i = c11xa.LJJIL + 1;
                            jSONObject.putOpt("market_install_finish_check_rounds", Integer.valueOf(i));
                            jSONObject.putOpt("market_install_finish_check_time_duration", Long.valueOf(System.currentTimeMillis() - c11xa.LJJIL));
                            c11xa.LJJIL = i;
                        }
                        C11W1.LJ(str, "checkMarketInstallFinishEventByDynamicBroadcast", "调用底层库能力,注册广播监听");
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c11xa.LJJIJLIJ = jCurrentTimeMillis;
                        jSONObject.putOpt("market_install_finish_start_check_timestamp", Long.valueOf(jCurrentTimeMillis));
                        LIZJ(iOptInt2, new ITempAppInstallDownloadReceiverListener() { // from class: X.11ab
                            @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
                            public final void onRegister() {
                                String str2 = C19569511ac.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("注册广播监听成功,注册耗时");
                                sb.append(System.currentTimeMillis() - c11xa.LJJIJLIJ);
                                C11W1.LJ(str2, "checkMarketInstallFinishEventByDynamicBroadcast", StringBuilderCache.release(sb));
                                C11XA c11xa2 = c11xa;
                                c11xa2.LJJJJI = true;
                                C11MF.LIZ.LJIIJJI(c11xa2);
                            }

                            @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
                            public final void onUnRegister() {
                                C11W1.LJ(C19569511ac.LIZ, "checkMarketInstallFinishEventByDynamicBroadcast", "广播监听时间结束,主动解除了广播监听");
                                if (!C11ZL.LJJII(c11xa)) {
                                    C11ZL.LJJIIJ(jSONObject, "market_install_failed_source", 1);
                                    AdEventHandler adEventHandler = C19531211Mt.LIZ;
                                    JSONObject jSONObject2 = jSONObject;
                                    C11XA c11xa2 = c11xa;
                                    adEventHandler.getClass();
                                    AdEventHandler.LJIILLIIL(c11xa2, "bdal_market_download_install_failed", jSONObject2);
                                }
                                C11XA c11xa3 = c11xa;
                                c11xa3.LJJJJI = false;
                                C11MF.LIZ.LJIIJJI(c11xa3);
                            }
                        });
                    }
                }
                if (C11XO.LIZIZ().optInt("market_install_finish_opt_polling_thread", 0) == 1 || C11X4.LJIILIIL(c11xa).optInt("market_install_finish_opt_polling_thread", 0) == 1) {
                    C11W1.LJ(str, "checkMarketInstallFinishEventByDynamicBroadcast", "开启轮询线程能力,作为容灾手段");
                    jSONObject.putOpt("market_polling_thread_sign", 1);
                    LIZ(c11xa, false);
                }
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJIILLIIL(c11xa, "bdal_market_download_start_check_install_finish", jSONObject);
                C11L4.LIZ.LIZJ(c11xa);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.DownloadInstallFinishChecker", "checkMarketInstallFinishEventByDynamicBroadcast", "org/json/JSONException", ProfileManager.VERSION);
                C1303280juV.LIZ.getClass();
                C19555011Vx.LJ(false, true, "监听商店场景安装完成事件发生异常");
                return;
            }
        }
        if (C11XO.LIZIZ().optInt("market_install_finish_opt_broadcast_for_reboot", 0) != 1 && C11X4.LJIILIIL(c11xa).optInt("market_install_finish_opt_broadcast_for_reboot", 0) != 1) {
            C11W1.LJ(str, "handleInstallFinishCheck", "使用线程轮训策略，进行冷启兜底，正常场景依然是动态广播监听");
            LIZ(c11xa, true);
            return;
        }
        C11W1.LJ(str, "handleInstallFinishCheck", "开启了冷启兜底场景的动态监听策略，在冷启场景执行动态广播监听方法");
        if (c11xa.LJIJI.get() && System.currentTimeMillis() - c11xa.LJJIJLIJ > 30000) {
            C11W1.LJ(str, "checkMarketInstallFinishEventForReboot", "兜底过一次了,不进行重复兜底");
            return;
        }
        final JSONObject jSONObject2 = new JSONObject();
        if (C11XO.LIZIZ().optInt("market_install_finish_opt_broadcast", 0) != 1 && C11X4.LJIILIIL(c11xa).optInt("market_install_finish_opt_broadcast", 0) != 1) {
            return;
        }
        final long jOptInt = C11XO.LIZIZ().optInt("market_install_finish_check_time", 600) * 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("针对冷启兜底场景,后续广播生效持续时长暂时定为与正常场景一致");
        sb.append(jOptInt);
        C11W1.LJ(str, "checkMarketInstallFinishEventForReboot", StringBuilderCache.release(sb));
        LIZJ((int) (jOptInt / 1000), new ITempAppInstallDownloadReceiverListener() { // from class: X.11ae
            @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
            public final void onRegister() {
                C11W1.LJ(C19569511ac.LIZ, "checkMarketInstallFinishEventForReboot", "进程被杀,重新注册广播监听成功,正式执行冷启兜底逻辑");
                c11xa.LJIJI.compareAndSet(false, true);
                C11ZL.LJJIIJ(jSONObject2, "market_install_finish_start_check_timestamp", Long.valueOf(System.currentTimeMillis()));
                C11ZL.LJJIIJ(jSONObject2, "market_install_finish_reboot_check_time_duration", Long.valueOf(jOptInt));
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                JSONObject jSONObject3 = jSONObject2;
                C11XA c11xa2 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIILLIIL(c11xa2, "bdal_market_download_reboot_install_finish_check", jSONObject3);
                C11L4.LIZ.LIZJ(c11xa);
            }

            @Override // com.ss.android.socialbase.appdownloader.depend.ITempAppInstallDownloadReceiverListener
            public final void onUnRegister() {
                C11W1.LJ(C19569511ac.LIZ, "checkMarketInstallFinishEventForReboot", "兜底监听执行完毕,解除广播监听");
                if (!C11ZL.LJJII(c11xa)) {
                    C11ZL.LJJIIJ(jSONObject2, "market_install_failed_source", 1);
                    C11ZL.LJJIIJ(jSONObject2, "market_install_finish_reboot_check_sign", 1);
                    AdEventHandler adEventHandler = C19531211Mt.LIZ;
                    JSONObject jSONObject3 = jSONObject2;
                    C11XA c11xa2 = c11xa;
                    adEventHandler.getClass();
                    AdEventHandler.LJIILLIIL(c11xa2, "bdal_market_download_install_failed", jSONObject3);
                }
                c11xa.LJIJI.compareAndSet(true, false);
                C11XA c11xa3 = c11xa;
                c11xa3.LJJJJI = false;
                C11L4.LIZ.LIZJ(c11xa3);
            }
        });
    }
}
