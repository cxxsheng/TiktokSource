package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogTabViewUtil;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.bytedance.ug.sdk.luckydog.base.manager.LuckyDogSDKConfigManager;
import com.bytedance.ug.sdk.luckydog.business.tab.LuckyDogTabViewLayout;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* renamed from: X.1Gw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2352481Gw7 extends EmptyLifecycleCallback implements WeakHandler.IHandler {
    public volatile boolean a;
    public LuckyDogTabViewLayout b;
    public String c;
    public boolean d;
    public boolean e;
    public volatile long f;
    public volatile long g;
    public final WeakHandler h;
    public final Gson i;
    public volatile HandlerC2352501Gw9 j;

    public C2352481Gw7() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "LuckyDogTabViewManager_<init>_mHandler");
        this.h = weakHandler;
        this.i = new Gson();
    }

    public static boolean LJIJJLI(C2352471Gw6 c2352471Gw6) {
        if (c2352471Gw6 != null && c2352471Gw6.LJIIIIZZ() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        LuckyDogLogger.i("LuckyDogTabViewManager", "onEnterBackground() is called");
        this.e = true;
    }

    public static String LJIJI(String str) {
        int iLastIndexOf;
        if (!TextUtils.isEmpty(str) && str.endsWith(".json") && (iLastIndexOf = str.lastIndexOf("/")) > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, iLastIndexOf));
            sb.append("/images/");
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static String LJIJJ(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String geckoResPath = ResLoadManager.getGeckoResPath(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottieLocalPath is ");
        sb.append(geckoResPath);
        LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(geckoResPath)) {
            String strLJIJI = LJIJI(geckoResPath);
            if (!TextUtils.isEmpty(strLJIJI) && new File(strLJIJI).exists()) {
                return geckoResPath;
            }
        }
        return null;
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        if (this.e) {
            this.e = false;
            if (this.f > 0 || this.g > 0) {
                LuckyDogLogger.i("LuckyDogTabViewManager", "onEnterForeground()，检测底tab更新");
                LuckyDogSDKConfigManager luckyDogSDKConfigManager = C1146870fqE.LIZ;
                Runnable runnable = new Runnable() { // from class: X.1GwA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2352601GwJ c2352601GwJ;
                        this.a.getClass();
                        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
                        if (iLuckyDogCommonSettingsService != null && (c2352601GwJ = (C2352601GwJ) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "data.common_info.tab_info", C2352601GwJ.class)) != null) {
                            List<C2352521GwB> listLIZ = c2352601GwJ.LIZ();
                            if (listLIZ != null) {
                                long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
                                for (C2352521GwB c2352521GwB : listLIZ) {
                                    if (this.a.f == c2352521GwB.LJI()) {
                                        if (currentTimeStamp < c2352521GwB.LIZ()) {
                                            this.a.LJIL(c2352601GwJ, false, (c2352521GwB.LIZ() - currentTimeStamp) + 1000);
                                            C2352481Gw7 c2352481Gw7 = this.a;
                                            C2352471Gw6 c2352471Gw6LIZLLL = c2352521GwB.LIZLLL();
                                            c2352481Gw7.getClass();
                                            if (C2352481Gw7.LJIJJLI(c2352471Gw6LIZLLL)) {
                                                this.a.LJIJ(c2352521GwB);
                                                return;
                                            }
                                            return;
                                        }
                                        this.a.LJIL(c2352601GwJ, false, 0L);
                                        return;
                                    }
                                    if (this.a.g == c2352521GwB.LJI()) {
                                        if (currentTimeStamp < c2352521GwB.LJ()) {
                                            this.a.LJIL(c2352601GwJ, false, (c2352521GwB.LJ() - currentTimeStamp) + 1000);
                                            return;
                                        } else {
                                            this.a.LJIL(c2352601GwJ, false, 0L);
                                            return;
                                        }
                                    }
                                }
                            }
                            this.a.LJIL(c2352601GwJ, false, 0L);
                        }
                    }
                };
                luckyDogSDKConfigManager.getClass();
                LuckyDogSDKConfigManager.LIZ(runnable);
            }
        }
    }

    public final void LJJ(boolean z) {
        C2352601GwJ c2352601GwJ;
        ILuckyDogCommonSettingsService iLuckyDogCommonSettingsService = (ILuckyDogCommonSettingsService) ABServiceManager.get(ILuckyDogSettingsService.class);
        if (iLuckyDogCommonSettingsService != null) {
            c2352601GwJ = (C2352601GwJ) iLuckyDogCommonSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "data.common_info.tab_info", C2352601GwJ.class);
        } else {
            c2352601GwJ = null;
        }
        if (c2352601GwJ != null && c2352601GwJ.LIZ() != null && c2352601GwJ.LIZ().size() > 0) {
            LuckyDogLogger.i("LuckyDogTabViewManager", "updateTabOnWorkerThread()，底Tab != null");
            if (this.j == null) {
                LuckyDogLogger.i("LuckyDogTabViewManager", "createWorkerThread()，mWorkerHandler == null");
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("luckydog_tab_update");
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                final Looper looper = pthreadHandlerThreadV2.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1Gw9
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:54:0x013a, code lost:
                    
                        if (r9 != null) goto L42;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:69:0x017e  */
                    /* JADX WARN: Removed duplicated region for block: B:79:0x01a6  */
                    /* JADX WARN: Removed duplicated region for block: B:81:0x01b1  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LJI(android.os.Message r17) throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 541
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.HandlerC2352501Gw9.LJI(android.os.Message):void");
                    }
                };
                QmiHandler.setName2(transmitHandler, "LuckyDogTabViewManager_createWorkerThread_mWorkerHandler");
                this.j = (HandlerC2352501Gw9) transmitHandler;
            }
            LJIL(c2352601GwJ, z, 0L);
            return;
        }
        LuckyDogLogger.i("LuckyDogTabViewManager", "updateTabOnWorkerThread()，底Tab == null");
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = 0L;
        this.h.sendMessage(messageObtain);
    }

    public final void LJJI(final C2352521GwB c2352521GwB) throws JSONException {
        long jLJI;
        if (!this.a) {
            return;
        }
        LuckyDogLogger.i("LuckyDogTabViewManager", "doUpdateTabView() is called");
        if (c2352521GwB != null && c2352521GwB.LJFF() != null && !TextUtils.isEmpty(c2352521GwB.LJFF().LIZJ())) {
            LuckyDogEventHelper.onTabPrepareShowEvent(c2352521GwB.LJI());
            LuckyDogLogger.i("LuckyDogTabViewManager", "fetchImage() is called");
            ImagePreloadManager.getInstance().fetchImage(c2352521GwB.LJFF().LIZJ(), true, new ImagePreloadManager.Callback() { // from class: X.1Gw8
                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onError() throws JSONException {
                    long jLJI2 = c2352521GwB.LJI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch icon failed: ");
                    sb.append(c2352521GwB.LJFF().LIZJ());
                    LuckyDogEventHelper.onTabFailEvent(jLJI2, StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doUpdateTabView() 图片加载失败，url = ");
                    sb2.append(c2352521GwB.LJFF().LIZJ());
                    LuckyDogLogger.e("LuckyDogTabViewManager", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onSuccess(String str) throws JSONException {
                    Map map;
                    LuckyDogLogger.i("LuckyDogTabViewManager", "fetchImage() onSuccess");
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                    LuckyDogLogger.i("LuckyDogTabViewManager", "fetchImage() bitmap decode finish");
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                        if (this.LIZIZ.f == 0) {
                            return;
                        }
                        try {
                            map = (Map) this.LIZIZ.i.fromJson(c2352521GwB.LIZIZ(), new TypeToken<HashMap<String, Object>>() { // from class: X.01mF
                            }.getType());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.bu.tab.LuckyDogTabViewManager$4", "osu", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("tabEventParam parse error");
                            sb.append(e.toString());
                            LuckyDogLogger.e("LuckyDogTabViewManager", StringBuilderCache.release(sb));
                            map = null;
                        }
                        LuckyDogLogger.i("LuckyDogTabViewManager", "doUpdateTabView() 设置底tab图片");
                        C2352481Gw7 c2352481Gw7 = this.LIZIZ;
                        C2352521GwB c2352521GwB2 = c2352521GwB;
                        c2352481Gw7.getClass();
                        try {
                            String strLIZ = c2352521GwB2.LJFF().LIZ();
                            LuckyDogTabViewLayout luckyDogTabViewLayout = c2352481Gw7.b;
                            if (luckyDogTabViewLayout == null) {
                                C1146870fqE.LIZ.getClass();
                                LuckyDogTabViewLayout luckyDogTabViewLayout2 = new LuckyDogTabViewLayout(LuckyDogSDKConfigManager.LIZIZ(), map);
                                c2352481Gw7.b = luckyDogTabViewLayout2;
                                luckyDogTabViewLayout2.setTabName(strLIZ);
                                C1153810g1Q.LIZ.updateTabView(c2352481Gw7.b);
                                LuckyDogLogger.i("LuckyDogTabViewManager", "doUpdateTabView() 添加底tab");
                            } else if (!luckyDogTabViewLayout.getTabName().equals(strLIZ)) {
                                c2352481Gw7.b.setTabName(strLIZ);
                                C1153810g1Q.LIZ.updateTabView(c2352481Gw7.b);
                                LuckyDogLogger.i("LuckyDogTabViewManager", "doUpdateTabView() tabName change");
                            }
                            LuckyDogTabViewLayout luckyDogTabViewLayout3 = c2352481Gw7.b;
                            if (luckyDogTabViewLayout3 != null) {
                                luckyDogTabViewLayout3.setImageBitmap(str, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, c2352521GwB2.LJFF().LIZIZ());
                                LuckyDogTabViewUtil.getInstance().cacheTabData(str, strLIZ, c2352521GwB2.LIZ(), c2352521GwB2.LJFF().LIZIZ());
                                LuckyDogEventHelper.onTabShowEvent(map);
                                if (c2352481Gw7.d) {
                                    if (C2352481Gw7.LJIJJLI(c2352521GwB2.LIZLLL())) {
                                        c2352481Gw7.LJIJ(c2352521GwB2);
                                    } else {
                                        Message messageObtain = Message.obtain();
                                        messageObtain.what = 1;
                                        messageObtain.obj = c2352521GwB2;
                                        c2352481Gw7.h.sendMessageDelayed(messageObtain, 0L);
                                    }
                                }
                                if (TextUtils.isEmpty(strLIZ)) {
                                    strLIZ = "活动";
                                }
                                c2352481Gw7.b.setContentDescription(strLIZ);
                                return;
                            }
                            return;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.bu.tab.luc11", "utabv", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("update tabview crash: ");
                            sb2.append(e2.toString());
                            LuckyDogLogger.e("LuckyDogTabViewManager", StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                    long jLJI2 = c2352521GwB.LJI();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("bitmap decode failed: ");
                    sb3.append(str);
                    LuckyDogEventHelper.onTabFailEvent(jLJI2, StringBuilderCache.release(sb3));
                }
            });
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        if (c2352521GwB == null) {
            jLJI = 0;
        } else {
            jLJI = c2352521GwB.LJI();
        }
        messageObtain.obj = Long.valueOf(jLJI);
        this.h.sendMessage(messageObtain);
    }

    public final void LJIJ(C2352521GwB c2352521GwB) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRainTab() called, rainId = ");
        sb.append(c2352521GwB.LIZLLL().LJIIIIZZ());
        LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb));
        if (c2352521GwB.LIZLLL().LJIIL()) {
            LuckyDogLogger.i("LuckyDogTabViewManager", "rain need time correction or has compete");
            this.h.sendEmptyMessage(2);
            return;
        }
        QmiHandler.removeMessages2(this.h, 1);
        long currentTimeStamp = TimeManager.inst().getCurrentTimeStamp();
        long jLJIIIZ = (c2352521GwB.LIZLLL().LJIIIZ() - (c2352521GwB.LIZLLL().LJ() * 1000)) - currentTimeStamp;
        if (jLJIIIZ > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("delay to show rain tab, time interval = ");
            sb2.append(jLJIIIZ);
            LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb2));
            this.h.sendEmptyMessage(2);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = c2352521GwB;
            this.h.sendMessageDelayed(messageObtain, jLJIIIZ);
            return;
        }
        if (currentTimeStamp < c2352521GwB.LIZLLL().LJII()) {
            LuckyDogLogger.i("LuckyDogTabViewManager", "ready to show rain lottie and tips");
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 1;
            messageObtain2.obj = c2352521GwB;
            this.h.sendMessageDelayed(messageObtain2, 0L);
            return;
        }
        LuckyDogLogger.i("LuckyDogTabViewManager", "rain is over");
        this.h.sendEmptyMessage(2);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        if (message == null) {
            return;
        }
        int i = message.what;
        C2352621GwL c2352621GwL = null;
        C2352611GwK c2352611GwK = null;
        if (i == 1) {
            LuckyDogLogger.i("LuckyDogTabViewManager", "handleMsg MSG_TAB_RAIN");
            C2352521GwB c2352521GwB = (C2352521GwB) message.obj;
            LuckyDogLogger.i("LuckyDogTabViewManager", "showLottieView() called");
            if (c2352521GwB != null && c2352521GwB.LIZJ() != null && !TextUtils.isEmpty(c2352521GwB.LIZJ().LIZ())) {
                if (LJIJJLI(c2352521GwB.LIZLLL())) {
                    String strLJIJJ = LJIJJ(c2352521GwB.LIZJ().LIZ());
                    String strLJIJJ2 = LJIJJ(c2352521GwB.LIZLLL().LJFF());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("rainLottieLocalPath : ");
                    sb.append(strLJIJJ);
                    sb.append(", preheatLottieLocalPath : ");
                    sb.append(strLJIJJ2);
                    LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb));
                    LuckyDogTabViewLayout luckyDogTabViewLayout = this.b;
                    if (luckyDogTabViewLayout != null) {
                        if (c2352521GwB.LIZLLL() != null) {
                            c2352611GwK = new C2352611GwK();
                            c2352611GwK.LJ = c2352521GwB.LIZLLL().LJIIIZ();
                            c2352611GwK.LJFF = c2352521GwB.LIZLLL().LJII();
                            c2352611GwK.LJI = strLJIJJ2;
                            c2352611GwK.LIZ = c2352521GwB.LJI();
                            c2352611GwK.LIZIZ = strLJIJJ;
                            c2352611GwK.LIZJ = true;
                            c2352611GwK.LIZLLL = false;
                        }
                        luckyDogTabViewLayout.showRainLottie(c2352611GwK);
                    }
                } else if (LuckyDogLocalStorage.hasShownLottie(c2352521GwB.LJI())) {
                    LuckyDogLogger.i("LuckyDogTabViewManager", "lottie tabId has shown");
                } else {
                    String strLJIJJ3 = LJIJJ(c2352521GwB.LIZJ().LIZ());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lottieLocalPath : ");
                    sb2.append(strLJIJJ3);
                    LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb2));
                    LuckyDogTabViewLayout luckyDogTabViewLayout2 = this.b;
                    if (luckyDogTabViewLayout2 != null) {
                        if (c2352521GwB.LIZJ() != null) {
                            c2352621GwL = new C2352621GwL();
                            c2352621GwL.LIZ = c2352521GwB.LJI();
                            c2352621GwL.LIZIZ = strLJIJJ3;
                            c2352621GwL.LIZJ = c2352521GwB.LIZJ().LIZJ();
                            c2352621GwL.LIZLLL = c2352521GwB.LIZJ().LIZIZ();
                        }
                        luckyDogTabViewLayout2.playLottie(c2352621GwL);
                    }
                }
            } else {
                LuckyDogLogger.i("LuckyDogTabViewManager", "tabInfo lottie is null");
                LuckyDogTabViewLayout luckyDogTabViewLayout3 = this.b;
                if (luckyDogTabViewLayout3 != null) {
                    luckyDogTabViewLayout3.dismissLottieView(false);
                }
            }
            final C2352521GwB c2352521GwB2 = (C2352521GwB) message.obj;
            LuckyDogLogger.i("LuckyDogTabViewManager", "showTips() called");
            if (c2352521GwB2 == null || c2352521GwB2.LJII() == null || TextUtils.isEmpty(c2352521GwB2.LJII().LIZ()) || (!LJIJJLI(c2352521GwB2.LIZLLL()) && TextUtils.isEmpty(c2352521GwB2.LJII().LIZIZ()))) {
                LuckyDogLogger.i("LuckyDogTabViewManager", "tips background or content is null");
                LuckyDogTabViewLayout luckyDogTabViewLayout4 = this.b;
                if (luckyDogTabViewLayout4 != null) {
                    luckyDogTabViewLayout4.dismissTips();
                    return;
                }
                return;
            }
            ImagePreloadManager.getInstance().fetchImage(c2352521GwB2.LJII().LIZ(), true, new ImagePreloadManager.Callback() { // from class: X.1Gw5
                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onError() throws JSONException {
                    LuckyDogLogger.i("LuckyDogTabViewManager", "download tip background error");
                    LuckyDogEventHelper.sendTipsShowEvent(c2352521GwB2.LJI(), "fail");
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onSuccess(String str) throws JSONException, NumberFormatException {
                    LuckyDogLogger.i("LuckyDogTabViewManager", "download tip background success");
                    if (this.LIZIZ.b != null) {
                        C2352551GwE c2352551GwE = null;
                        c2352451Gw4 = null;
                        C2352451Gw4 c2352451Gw4 = null;
                        c2352551GwE = null;
                        if (C2352481Gw7.LJIJJLI(c2352521GwB2.LIZLLL())) {
                            LuckyDogTabViewLayout luckyDogTabViewLayout5 = this.LIZIZ.b;
                            C2352521GwB c2352521GwB3 = c2352521GwB2;
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                            if (c2352521GwB3 != null && c2352521GwB3.LJII() != null) {
                                c2352451Gw4 = new C2352451Gw4();
                                c2352451Gw4.LIZ = c2352521GwB3.LJI();
                                c2352451Gw4.LIZIZ = c2352521GwB3.LJII().LIZIZ();
                                c2352451Gw4.LIZJ = c2352521GwB3.LJII().LIZJ();
                                c2352451Gw4.LIZLLL = c2352521GwB3.LJII().LIZLLL();
                                c2352451Gw4.LJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                                c2352451Gw4.LJFF = 0L;
                                c2352451Gw4.LJI = false;
                                c2352451Gw4.LJII = c2352521GwB3.LJII().LJ();
                                c2352451Gw4.LJIIIZ = c2352521GwB3.LIZLLL().LJIIIZ();
                                c2352451Gw4.LJIIL = c2352521GwB3.LIZLLL().LJII();
                                if (c2352521GwB3.LIZLLL().LJIIJ() > 0) {
                                    c2352451Gw4.LJIIIIZZ = c2352451Gw4.LJIIIZ - (c2352521GwB3.LIZLLL().LJIIJ() * 1000);
                                }
                                if (c2352521GwB3.LIZLLL().LIZ() > 0) {
                                    c2352451Gw4.LJIIJ = c2352451Gw4.LJIIL - ((c2352521GwB3.LIZLLL().LIZ() * 60) * 1000);
                                }
                                if (c2352521GwB3.LIZLLL().LIZJ() > 0) {
                                    c2352451Gw4.LJIIJJI = c2352451Gw4.LJIIL - (c2352521GwB3.LIZLLL().LIZJ() * 1000);
                                }
                                c2352451Gw4.LJIILIIL = c2352521GwB3.LIZLLL().LJI();
                                c2352451Gw4.LJIILJJIL = c2352521GwB3.LIZLLL().LJIIJJI();
                                c2352451Gw4.LJIILL = c2352521GwB3.LIZLLL().LIZIZ();
                                c2352451Gw4.LJIILLIIL = c2352521GwB3.LIZLLL().LIZLLL();
                            }
                            luckyDogTabViewLayout5.showRainTips(c2352451Gw4);
                            return;
                        }
                        LuckyDogTabViewLayout luckyDogTabViewLayout6 = this.LIZIZ.b;
                        C2352521GwB c2352521GwB4 = c2352521GwB2;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                        if (c2352521GwB4 != null && c2352521GwB4.LJII() != null) {
                            c2352551GwE = new C2352551GwE();
                            c2352551GwE.LIZ = c2352521GwB4.LJI();
                            c2352551GwE.LIZIZ = c2352521GwB4.LJII().LIZIZ();
                            c2352551GwE.LIZJ = c2352521GwB4.LJII().LIZJ();
                            c2352551GwE.LIZLLL = c2352521GwB4.LJII().LIZLLL();
                            c2352551GwE.LJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile2;
                            c2352551GwE.LJFF = c2352521GwB4.LJII().LJFF();
                            c2352551GwE.LJI = c2352521GwB4.LJII().LJI();
                            c2352551GwE.LJII = c2352521GwB4.LJII().LJ();
                        }
                        luckyDogTabViewLayout6.showTips(c2352551GwE);
                    }
                }
            });
            return;
        }
        if (i == 2) {
            LuckyDogLogger.i("LuckyDogTabViewManager", "handleMsg MSG_DISMISS_LOTTIE_TIPS");
            LuckyDogTabViewLayout luckyDogTabViewLayout5 = this.b;
            if (luckyDogTabViewLayout5 == null) {
                return;
            }
            luckyDogTabViewLayout5.dismissLottieAndTips();
            return;
        }
        if (i != 3) {
            return;
        }
        long jLongValue = ((Long) message.obj).longValue();
        if (this.b != null || LuckyDogTabViewUtil.getInstance().isShowCacheTab()) {
            this.b = null;
            LuckyDogLogger.i("LuckyDogTabViewManager", "doUpdateTabView() 移出底tab");
            C1153810g1Q.LIZ.updateTabView(null);
            LuckyDogEventHelper.sendTabDismissEvent(jLongValue);
        }
        LuckyDogTabViewUtil.getInstance().cacheTabData("", "", 0L, "");
    }

    public final void LJIL(C2352601GwJ c2352601GwJ, boolean z, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postDelayUpdateTab()，isFromUpdateSettings = ");
        sb.append(z);
        LuckyDogLogger.i("LuckyDogTabViewManager", StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(this.j, 0);
        Message messageObtain = Message.obtain();
        messageObtain.what = 0;
        messageObtain.obj = c2352601GwJ;
        messageObtain.arg1 = z ? 1 : 0;
        sendMessageDelayed(messageObtain, j);
    }
}
