package X;

import O.O;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.interaction.game.api.config.InteractiveConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper;
import com.bytedance.ug.sdk.luckycat.api.lynx.bullet.ILuckyCatBulletApi;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatContainerIDManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.service.IContainerService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogService;
import com.bytedance.ug.sdk.service.IUgService;
import com.bytedance.ug.sdk.service.UgServiceListener;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154750g2w {
    public Application LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public CopyOnWriteArrayList<InterfaceC1156090g56> LIZLLL;
    public WeakReference<WebView> LJ;
    public InterfaceC1150950fwo LJFF;
    public RedPacketModel LJI;
    public C1517640pUF LJII;
    public volatile boolean LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public boolean LJIIJ;
    public volatile InterfaceC1150940fwn LJIIJJI;
    public volatile boolean LJIIL;

    public final void LJIIIZ() {
        if (LuckyCatConfigManager.getInstance().isDisable()) {
            return;
        }
        C1150900fwj c1150900fwj = C816470Vti.LIZ;
        if (c1150900fwj.c) {
            return;
        }
        if (LuckyCatConfigManager.getInstance().isLogin()) {
            c1150900fwj.a = true;
            c1150900fwj.d = true;
            C1150310fvm.LIZ().LJII("key_had_try_show_big_red_packet", true);
            return;
        }
        RunnableC436420GxB.LIZ(new RunnableC1150960fwp(false, null, new InterfaceC1150950fwo() { // from class: X.0fwl
            @Override // X.InterfaceC1150950fwo
            public final void LIZ(RedPacketModel redPacketModel) throws JSONException {
                this.LIZ.LJIIL = true;
                C1154750g2w c1154750g2w = this.LIZ;
                c1154750g2w.LJI = redPacketModel;
                InterfaceC1150950fwo interfaceC1150950fwo = c1154750g2w.LJFF;
                if (interfaceC1150950fwo != null) {
                    interfaceC1150950fwo.LIZ(redPacketModel);
                }
                if (redPacketModel == null) {
                    C1156380g5Z.LJI(90002, "data empty", "init");
                    return;
                }
                C816470Vti.LIZ.b = redPacketModel;
                C1156380g5Z.LJII("init", redPacketModel.isPop());
                if (this.LIZ.LJIIJJI != null) {
                    C1150910fwk c1150910fwk = (C1150910fwk) this.LIZ.LJIIJJI;
                    c1150910fwk.LIZLLL.b = redPacketModel;
                    c1150910fwk.LIZLLL.LIZIZ((Activity) c1150910fwk.LIZ.get(), c1150910fwk.LIZJ, c1150910fwk.LIZIZ);
                    c1150910fwk.LIZLLL.getClass();
                    this.LIZ.LJIIJJI = null;
                }
            }

            @Override // X.InterfaceC1150950fwo
            public final void onFailed(int i, String str) throws JSONException {
                this.LIZ.LJIIL = true;
                InterfaceC1150950fwo interfaceC1150950fwo = this.LIZ.LJFF;
                if (interfaceC1150950fwo != null) {
                    interfaceC1150950fwo.onFailed(i, str);
                }
                C1156380g5Z.LJI(i, str, "init");
                if (this.LIZ.LJIIJJI != null) {
                    C1150910fwk c1150910fwk = (C1150910fwk) this.LIZ.LJIIJJI;
                    c1150910fwk.LIZLLL.b = RedPacketModel.getDefaultModel();
                    c1150910fwk.LIZLLL.LIZIZ((Activity) c1150910fwk.LIZ.get(), c1150910fwk.LIZJ, c1150910fwk.LIZIZ);
                    c1150910fwk.LIZLLL.getClass();
                    this.LIZ.LJIIJJI = null;
                }
            }
        }));
    }

    public static InteractiveConfig LIZIZ() {
        String str;
        String str2;
        String deviceId = LuckyCatConfigManager.getInstance().getDeviceId();
        int appId = LuckyCatConfigManager.getInstance().getAppId();
        C1156550g5q appInfo = LuckyCatConfigManager.getInstance().getAppInfo();
        if (appInfo != null) {
            str = appInfo.LIZJ;
            str2 = appInfo.LIZIZ;
        } else {
            str = "";
            str2 = "";
        }
        C1155060g3R c1155060g3R = new C1155060g3R(String.valueOf(appId), str, deviceId, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInteractiveConfig: ");
        sb.append(c1155060g3R.toString());
        C1160410gC4.LIZJ("LuckyCatManager", StringBuilderCache.release(sb));
        InteractiveConfig interactiveConfig = new InteractiveConfig();
        interactiveConfig.LIZLLL = "BDUG_BID";
        interactiveConfig.LIZJ = LuckyCatConfigManager.getInstance().isDebug();
        interactiveConfig.LIZ = c1155060g3R;
        interactiveConfig.LIZIZ = new InterfaceC455900HnV() { // from class: X.0gDt
            public static FormUrlEncodedTypedOutput LIZ(JSONObject jSONObject) {
                FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
                try {
                    Iterator<String> itKeys = jSONObject.keys();
                    if (itKeys != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (!TextUtils.isEmpty(next)) {
                                Object objOpt = jSONObject.opt(next);
                                if (objOpt == null) {
                                    new StringBuilder();
                                    C1160410gC4.LIZ("SettingsNetworkConfig", O.C("key ", next, " value is null"));
                                } else {
                                    if ((objOpt instanceof Double) && Double.compare(((Number) objOpt).doubleValue(), (int) ((Number) objOpt).doubleValue()) == 0) {
                                        objOpt = Integer.valueOf((int) ((Number) objOpt).doubleValue());
                                    }
                                    formUrlEncodedTypedOutput.addField(next, objOpt.toString());
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.SettingsNetworkConfig", "getFormEncodedTypedOutput", "java/lang/Throwable", ProfileManager.VERSION);
                    C1160410gC4.LIZIZ("SettingsNetworkConfig", th.getMessage());
                }
                return formUrlEncodedTypedOutput;
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0087, code lost:
            
                if (kotlin.text.StringsKt__StringsJVMKt.startsWith(r1, "application/x-www-form-urlencoded", true) != true) goto L19;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0089, code lost:
            
                r0 = LIZ(r7);
             */
            /* JADX WARN: Removed duplicated region for block: B:18:0x00aa A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:6:0x0059, B:7:0x0062, B:9:0x0069, B:11:0x007b, B:13:0x0081, B:15:0x0089, B:16:0x008d, B:18:0x00aa, B:22:0x00ea, B:19:0x00be), top: B:27:0x0059 }] */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00ea A[Catch: Exception -> 0x00f0, TryCatch #0 {Exception -> 0x00f0, blocks: (B:6:0x0059, B:7:0x0062, B:9:0x0069, B:11:0x007b, B:13:0x0081, B:15:0x0089, B:16:0x008d, B:18:0x00aa, B:22:0x00ea, B:19:0x00be), top: B:27:0x0059 }] */
            @Override // X.InterfaceC455900HnV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C455910HnW post(java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, java.util.Map<java.lang.String, java.lang.String> r11) {
                /*
                    Method dump skipped, instructions count: 281
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1161540gDt.post(java.lang.String, java.util.Map, java.util.Map):X.0HnW");
            }
        };
        return interactiveConfig;
    }

    public final void LJFF() {
        if (!this.LIZIZ) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1156280g5P.b.initDefaultGeckoClient();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.flower.FlowerSDKImpl").newInstance();
            C1160410gC4.LIZJ("LuckyCatManager", "FlowerSDKInit");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager", "onLynxPluginReady", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        C1155430g42.LIZIZ.initLuckyCatLynxServices();
        ILuckyCatBulletApi iLuckyCatBulletApiLIZ = C1155410g40.b.LIZ();
        if (iLuckyCatBulletApiLIZ != null) {
            iLuckyCatBulletApiLIZ.initBulletServices();
        }
        final long jCurrentTimeMillis2 = System.currentTimeMillis();
        ILuckyDogService iLuckyDogService = (ILuckyDogService) UgServiceMgr.get(ILuckyDogService.class);
        if (iLuckyDogService != null) {
            iLuckyDogService.LJIJI(jCurrentTimeMillis, jCurrentTimeMillis2, "onLynxPluginReady");
        } else {
            UgServiceMgr.addListener(ILuckyDogService.class, new UgServiceListener<ILuckyDogService>() { // from class: X.0g32
                @Override // com.bytedance.ug.sdk.service.UgServiceListener
                public final void serviceChange(Class cls, IUgService iUgService) {
                    ILuckyDogService iLuckyDogService2 = (ILuckyDogService) iUgService;
                    if (iLuckyDogService2 != null) {
                        iLuckyDogService2.LJIJI(jCurrentTimeMillis, jCurrentTimeMillis2, "onLynxPluginReady");
                    }
                }
            });
        }
    }

    public static boolean LIZLLL(String str) {
        if (!C1155470g46.LJIILIIL(str) && !C1155470g46.LJIIL(str) && !C1155470g46.LJIIJJI(str)) {
            return false;
        }
        return true;
    }

    public final IContainerService.Result LJII(List<Class<? extends XBridgeMethod>> list) {
        IContainerService.Result result = new IContainerService.Result();
        if (!this.LIZIZ) {
            result.success = false;
            result.reason = "luckycat not init";
            return result;
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_lynx_dynamic_register_xbridge");
        if ((objLJIIJ instanceof Boolean) && ((Boolean) objLJIIJ).booleanValue()) {
            result.success = true;
            LuckyCatContainerIDManager.LIZIZ(list);
            return result;
        }
        result.success = false;
        result.reason = "feature switch is closed";
        return result;
    }

    public static boolean LIZ(String str) {
        boolean z = false;
        if (LuckyCatConfigManager.getInstance().isDisable() || TextUtils.isEmpty(str)) {
            return false;
        }
        C1150290fvk.LIZ.getClass();
        C1160410gC4.LIZJ("FissionManager", "check invite with clipdata");
        if (!TextUtils.isEmpty(str)) {
            boolean zIsEnableFission = LuckyCatConfigManager.getInstance().isEnableFission();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is enable fission : ");
            sb.append(zIsEnableFission);
            StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("is enable fission : ");
            sb2.append(zIsEnableFission);
            C1160410gC4.LIZJ("FissionManager", StringBuilderCache.release(sb2));
            if (zIsEnableFission) {
                C1150140fvV c1150140fvV = C1146860fqD.LIZ;
                c1150140fvV.getClass();
                C1160410gC4.LIZJ("FissionManager", "check fission with data");
                if (!TextUtils.isEmpty(str) && c1150140fvV.LJFF && !c1150140fvV.LIZ && TextUtils.isEmpty(c1150140fvV.LIZIZ) && !TextUtils.isEmpty(str)) {
                    C1160410gC4.LIZJ("FissionManager", "start check invite code");
                    String strLIZ = C1150140fvV.LIZ(str);
                    if (!TextUtils.isEmpty(strLIZ)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("get invite code : ");
                        sb3.append(strLIZ);
                        StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("get invite code : ");
                        sb4.append(strLIZ);
                        C1160410gC4.LIZJ("FissionManager", StringBuilderCache.release(sb4));
                        if (!c1150140fvV.LIZJ.equals(strLIZ)) {
                            C1156380g5Z.LJIIL();
                            c1150140fvV.LIZIZ = strLIZ;
                            C1150310fvm.LIZ().LJI("key_invite_code_cache", strLIZ);
                            z = true;
                            if (LuckyCatConfigManager.getInstance().isLogin()) {
                                c1150140fvV.LIZIZ(new InterfaceC1150150fvW() { // from class: X.0g3D
                                    @Override // X.InterfaceC1150150fvW
                                    public final void onFailed() {
                                    }

                                    @Override // X.InterfaceC1150150fvW
                                    public final void onSuccess() {
                                    }
                                }, true);
                            }
                        }
                    }
                }
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0g2x, java.util.TimerTask] */
    public final synchronized void LJ(String str) {
        if (this.LIZJ) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1159330gAK.LIZIZ("update_did");
        this.LIZJ = true;
        C1158530g92.LIZ(LuckyCatConfigManager.getInstance().getAppContext());
        if (LuckyCatConfigManager.getInstance().isEnableKvsInitSettings()) {
            C1150120fvT c1150120fvT = C1140120ffL.LIZ;
            c1150120fvT.getClass();
            RunnableC436420GxB.LIZ(new RunnableC1150380fvt(new C1150340fvp(c1150120fvT)));
        }
        LJI(this.LIZ, true);
        if (LuckyCatConfigManager.getInstance().isShowRedPacket() && LuckyCatConfigManager.getInstance().isBigRedPacketDependDid()) {
            if (LuckyCatConfigManager.getInstance().isBigRedPacketDependIid() && TextUtils.isEmpty(LuckyCatConfigManager.getInstance().getInstallId())) {
                C1154800g31 c1154800g31 = C1154910g3C.LIZ;
                C1154900g3B c1154900g3B = new C1154900g3B(this);
                c1154800g31.LIZ = new PthreadTimer("InstallIdCheckManager");
                c1154800g31.LIZJ = c1154900g3B;
                ?? r1 = new TransmitTimerTask() { // from class: X.0g2x
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ C1154800g31 b = C1154910g3C.LIZ;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            LIZ();
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }

                    public final void LIZ() {
                        if (TextUtils.isEmpty(LuckyCatConfigManager.getInstance().getInstallId())) {
                            return;
                        }
                        InterfaceC1154930g3E interfaceC1154930g3E = this.b.LIZJ;
                        if (interfaceC1154930g3E != null) {
                            ((C1154900g3B) interfaceC1154930g3E).LIZ.LJIIIZ();
                        }
                        C1154800g31 c1154800g312 = this.b;
                        PthreadTimer pthreadTimer = c1154800g312.LIZ;
                        if (pthreadTimer != null) {
                            pthreadTimer.cancel();
                            c1154800g312.LIZ = null;
                        }
                        C1154760g2x c1154760g2x = c1154800g312.LIZIZ;
                        if (c1154760g2x != null) {
                            c1154760g2x.cancel();
                            c1154800g312.LIZIZ = null;
                        }
                    }
                };
                c1154800g31.LIZIZ = r1;
                c1154800g31.LIZ.schedule((TimerTask) r1, 0L, 100L);
            } else {
                LJIIIZ();
            }
        }
        LuckyCatConfigManager.getInstance().initPedometer();
        if (LuckyCatConfigManager.getInstance().isEnableRedDot()) {
            C1155300g3p c1155300g3p = C1147680frX.LIZ;
            if (!c1155300g3p.LIZIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - c1155300g3p.LIZ >= 60000) {
                    c1155300g3p.LIZ = jCurrentTimeMillis;
                    c1155300g3p.LIZ("init");
                }
            }
        }
        C1150890fwi.LIZLLL(0);
        C1152080fyd.LIZ().LIZIZ();
        C1150310fvm.LIZIZ(this.LIZ, "luckycat_product_configs.prefs").LJI("cache_did", str);
        C1156280g5P.b.initDefaultGeckoClient();
        C1158560g95.LIZ();
    }

    public static void LJI(Application application, boolean z) {
        LifecycleSDK.register(application, z);
        C1150270fvi c1150270fvi = C1150290fvk.LIZ;
        if (!c1150270fvi.a) {
            LifecycleSDK.registerAppLifecycleCallback(c1150270fvi);
            c1150270fvi.a = true;
        }
        if (!C1154970g3I.LIZ) {
            application.registerActivityLifecycleCallbacks(new C1154370g2K() { // from class: X.0g3H
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    if (!(!((ArrayList) C1154970g3I.LIZIZ).isEmpty())) {
                        return;
                    }
                    if (activity instanceof AbsBulletContainerActivity) {
                        String strLJI = C1155470g46.LJI(String.valueOf(((AbsBulletContainerActivity) activity).getSchema()));
                        if (!TextUtils.isEmpty(strLJI)) {
                            Uri uri = Uri.parse(strLJI);
                            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(url)");
                            String path = uri.getPath();
                            if (!TextUtils.isEmpty(path)) {
                                if (path == null) {
                                    path = "unknow";
                                }
                                C1154970g3I.LJ(path);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String name = activity.getClass().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
                    C1154970g3I.LJ(name);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    if ((!((ArrayList) C1154970g3I.LIZIZ).isEmpty()) && !(activity instanceof AbsBulletContainerActivity)) {
                        String name = activity.getClass().getName();
                        Intrinsics.checkExpressionValueIsNotNull(name, "activity.javaClass.name");
                        C1154970g3I.LIZ(new C1154980g3J(name, System.currentTimeMillis()));
                    }
                }
            });
            C1154970g3I.LIZ = true;
        }
    }

    public final void LIZJ(final InterfaceC1154820g33 interfaceC1154820g33, final HashMap<String, String> map) {
        if (LuckyCatConfigManager.getInstance().isDisable()) {
            return;
        }
        if (LuckyCatConfigManager.getInstance().isEnableTTLiteInviteCodeRecognitionDialog()) {
            RunnableC436420GxB.LIZ(new RunnableC1150960fwp(false, map, new C1154780g2z(interfaceC1154820g33)));
            return;
        }
        C1150140fvV c1150140fvV = C1146860fqD.LIZ;
        InterfaceC1150150fvW interfaceC1150150fvW = new InterfaceC1150150fvW() { // from class: X.0g30
            @Override // X.InterfaceC1150150fvW
            public final void onFailed() {
                C1154750g2w c1154750g2w = this.LIZJ;
                HashMap map2 = map;
                InterfaceC1154820g33 interfaceC1154820g332 = interfaceC1154820g33;
                c1154750g2w.getClass();
                RunnableC436420GxB.LIZ(new RunnableC1150960fwp(false, map2, new C1154780g2z(interfaceC1154820g332)));
            }

            @Override // X.InterfaceC1150150fvW
            public final void onSuccess() {
                C1154750g2w c1154750g2w = this.LIZJ;
                HashMap map2 = map;
                InterfaceC1154820g33 interfaceC1154820g332 = interfaceC1154820g33;
                c1154750g2w.getClass();
                RunnableC436420GxB.LIZ(new RunnableC1150960fwp(true, map2, new C1154780g2z(interfaceC1154820g332)));
            }
        };
        c1150140fvV.LJ = true;
        c1150140fvV.LIZIZ(interfaceC1150150fvW, false);
    }

    public final void LJIIIIZZ(String str, JSONObject jSONObject) throws JSONException {
        WeakReference<WebView> weakReference;
        WebView webView;
        if (!LuckyCatConfigManager.getInstance().isDisable() && !TextUtils.isEmpty(str) && (weakReference = this.LJ) != null && (webView = weakReference.get()) != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                jSONObject.put("bridge_version", UPnP.VERSION);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyCatManager", "sendEventToLuckyCatWebView", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            JsbridgeEventHelper.INSTANCE.sendEvent(str, jSONObject, webView);
        }
    }
}
