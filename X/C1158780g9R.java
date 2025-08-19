package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.Dependency;
import com.bytedance.ug.sdk.luckycat.api.depend.ILuckyCatUIConfig;
import com.bytedance.ug.sdk.luckycat.impl.browser.LuckyCatBrowserActivity;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyCatLynxActivity;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.IBindDouyinCallback;
import com.bytedance.ug.sdk.luckydog.api.callback.ILoginCallback;
import com.bytedance.ug.sdk.luckydog.api.config.LuckyDogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyADConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyAuthConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogPrecisionFuseConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyPermissionConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyUIConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IAuthCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IExcitingVideoAdCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IPermissionsResultCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.RewardMoney;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ShareInfo;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.model.MonitorEvent;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig;
import com.bytedance.ug.sdk.luckydog.service.ILuckyCatReportADLogResultCallback;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckydog.service.ISaveBitmapCallBack;
import com.bytedance.ug.sdk.luckydog.service.model.LuckyCatXReportADLogParams;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158780g9R {
    public static final Object LJ = new Object();
    public static final Object LJFF = new Object();
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public final Map<String, InterfaceC1159900gBF> LIZJ = new ConcurrentHashMap();
    public final TransmitHandler LIZLLL;

    public static boolean LJ() {
        if (C0WDG.LIZ.LIZIZ && LuckyDogSDK.isSDKApiInited()) {
            return true;
        }
        return false;
    }

    public C1158780g9R() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyHostApiManager_<init>_mainHandler");
        this.LIZLLL = transmitHandler;
    }

    public final boolean LIZJ() {
        if (this.LIZIZ) {
            return this.LIZ;
        }
        synchronized (LJFF) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyHostApiManager", "enableSDKInitOptimize", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (this.LIZIZ) {
                return this.LIZ;
            }
            this.LIZIZ = true;
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckyhost.LuckyInitOptimizer");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return this.LIZ;
            }
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            if (objNewInstance instanceof InterfaceC1160060gBV) {
                this.LIZ = ((InterfaceC1160060gBV) objNewInstance).enableOptimize();
                return this.LIZ;
            }
            return this.LIZ;
        }
    }

    public final void LIZLLL() {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        if (LJ()) {
            C1160410gC4.LIZJ("LuckyHostApiManager", "has init, return");
            return;
        }
        synchronized (this) {
            if (LJ()) {
                return;
            }
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckyhost.LuckyHostInitializer");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyHostApiManager", "enssdin", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return;
            }
            Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
            if (objNewInstance instanceof InterfaceC780410Uce) {
                ((InterfaceC780410Uce) objNewInstance).initSDK();
                LuckyDogALog.i("LuckyHostApiManager", "init success");
                return;
            }
            throw new RuntimeException("com.bytedance.ug.sdk.luckyhost.LuckyHostInitializer error");
        }
    }

    public final void LJFF() {
        final InterfaceC1159900gBF interfaceC1159900gBF;
        LuckyDogALog.i("LuckyHostApiManager", "notifySDKInit");
        Set<String> setKeySet = ((ConcurrentHashMap) this.LIZJ).keySet();
        if (setKeySet != null && !setKeySet.isEmpty()) {
            for (final String str : setKeySet) {
                if (!TextUtils.isEmpty(str) && (interfaceC1159900gBF = (InterfaceC1159900gBF) ((ConcurrentHashMap) this.LIZJ).get(str)) != null) {
                    if (interfaceC1159900gBF.LIZ()) {
                        this.LIZLLL.post(new Runnable() { // from class: X.0g9d
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LuckyDogALog.i("LuckyHostApiManager", O.C("execute ", str, " on main thread"));
                                try {
                                    interfaceC1159900gBF.onInit();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyHostApiManager$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    LuckyDogALog.LIZ("LuckyHostApiManager", th.getMessage(), th);
                                }
                            }
                        });
                    } else {
                        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0g9e
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                LuckyDogALog.i("LuckyHostApiManager", O.C("execute ", str, " on background thread"));
                                try {
                                    interfaceC1159900gBF.onInit();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyHostApiManager$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    LuckyDogALog.LIZ("LuckyHostApiManager", th.getMessage(), th);
                                }
                            }
                        });
                    }
                }
            }
            ((ConcurrentHashMap) this.LIZJ).clear();
        }
    }

    public static LuckyDogConfig LIZIZ(final C1159010g9o c1159010g9o) {
        LuckyDogConfig.Builder builder = new LuckyDogConfig.Builder();
        if (c1159010g9o != null && c1159010g9o.LIZ != null && c1159010g9o.LIZJ != null) {
            builder.setAppConfig(new ILuckyDogAppConfig(c1159010g9o) { // from class: X.0g9F
                public final C1159010g9o LIZ;
                public final InterfaceC1158650g9E LIZIZ;

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final Typeface LIZ() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.LIZ();
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean LIZIZ() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.LIZIZ();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean LIZJ() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        interfaceC1158650g9E.LIZJ();
                        return true;
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final int getAppId() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.getAppId();
                    }
                    return 0;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final String getDeviceId() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.getDeviceId();
                    }
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final String getInstallId() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.getInstallId();
                    }
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final Activity getTopActivity() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.getTopActivity();
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final int getUpdateVersionCode() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.getUpdateVersionCode();
                    }
                    return 0;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean isBasicMode() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.isBasicMode();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean isFeedTabSelected() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.isFeedTabSelected();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean isLynxLoaded() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.isLynxLoaded();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean isTaskTabSelected() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.isTaskTabSelected();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean isTeenMode() {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.isTeenMode();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final AppExtraConfig getExtraConfig() {
                    C1158850g9Y c1158850g9Y;
                    InterfaceC1159680gAt interfaceC1159680gAt;
                    C1159010g9o c1159010g9o2 = this.LIZ;
                    if (c1159010g9o2 != null && (c1158850g9Y = c1159010g9o2.LIZJ) != null && (interfaceC1159680gAt = c1158850g9Y.LIZ) != null) {
                        return interfaceC1159680gAt.getExtraConfig();
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final void execute(Runnable runnable) {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        interfaceC1158650g9E.execute(runnable);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final String getGeckoOfflinePath(String str) {
                    return C1155940g4r.LIZIZ(str);
                }

                {
                    C1158880g9b c1158880g9b;
                    this.LIZ = c1159010g9o;
                    if (c1159010g9o != null && (c1158880g9b = c1159010g9o.LIZ) != null) {
                        this.LIZIZ = c1158880g9b.LIZJ;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean isMainActivity(Activity activity) {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.isMainActivity(activity);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean openSchema(Context context, String str) {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        return interfaceC1158650g9E.openSchema(context, str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean openLynxPageWithInitData(Context context, String str, JSONObject jSONObject) {
                    return C1155940g4r.LJI(context, str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        interfaceC1158650g9E.openSchema(context, str, iOpenSchemaCallback);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final void goToTaskTab(Activity activity, String str, String str2, String str3) {
                    InterfaceC1158650g9E interfaceC1158650g9E = this.LIZIZ;
                    if (interfaceC1158650g9E != null) {
                        interfaceC1158650g9E.LIZLLL(activity, str2);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig
                public final boolean showToast(Context context, String str, int i, int i2) {
                    C1158850g9Y c1158850g9Y;
                    InterfaceC1159680gAt interfaceC1159680gAt;
                    C1159010g9o c1159010g9o2 = this.LIZ;
                    if (c1159010g9o2 != null && (c1158850g9Y = c1159010g9o2.LIZJ) != null && (interfaceC1159680gAt = c1158850g9Y.LIZ) != null) {
                        interfaceC1159680gAt.LIZ();
                    }
                    return false;
                }
            });
            builder.setAccountConfig(new ILuckyDogAccountConfig(c1159010g9o) { // from class: X.0g9J
                public final InterfaceC1158640g9D LIZ;

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig
                public final String getSecUid() {
                    InterfaceC1158640g9D interfaceC1158640g9D = this.LIZ;
                    if (interfaceC1158640g9D != null) {
                        return interfaceC1158640g9D.getSecUid();
                    }
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig
                public final String getUserId() {
                    InterfaceC1158640g9D interfaceC1158640g9D = this.LIZ;
                    if (interfaceC1158640g9D != null) {
                        return interfaceC1158640g9D.getUserId();
                    }
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig
                public final boolean isLogin() {
                    InterfaceC1158640g9D interfaceC1158640g9D = this.LIZ;
                    if (interfaceC1158640g9D != null) {
                        return interfaceC1158640g9D.isLogin();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig
                public final void bindDouyin(IBindDouyinCallback iBindDouyinCallback) {
                    InterfaceC1158640g9D interfaceC1158640g9D = this.LIZ;
                    if (interfaceC1158640g9D != null) {
                        interfaceC1158640g9D.LIZ();
                    }
                }

                {
                    C1158880g9b c1158880g9b;
                    if (c1159010g9o != null && (c1158880g9b = c1159010g9o.LIZ) != null) {
                        this.LIZ = c1158880g9b.LIZIZ;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig
                public final void login(Activity activity, String str, String str2, final ILoginCallback iLoginCallback) {
                    InterfaceC1158640g9D interfaceC1158640g9D = this.LIZ;
                    if (interfaceC1158640g9D != null) {
                        interfaceC1158640g9D.LIZIZ(activity, str, str2, null, new InterfaceC1144120fln() { // from class: X.0gAw
                            @Override // X.InterfaceC1144120fln
                            public final void loginSuccess() {
                                ILoginCallback iLoginCallback2 = iLoginCallback;
                                if (iLoginCallback2 != null) {
                                    iLoginCallback2.loginSuccess();
                                }
                            }

                            @Override // X.InterfaceC1144120fln
                            public final void loginFailed(int i, String str3) {
                                ILoginCallback iLoginCallback2 = iLoginCallback;
                                if (iLoginCallback2 != null) {
                                    iLoginCallback2.loginFailed(i, str3);
                                }
                            }
                        });
                    }
                }
            });
            builder.LIZ.LJIILJJIL = new C1159320gAJ(c1159010g9o);
            builder.setTagHeaderConfig(c1159010g9o.LIZ.LJFF);
            builder.setClipboardConfig(new ILuckyDogClipboardConfig(c1159010g9o) { // from class: X.0g9k
                public final InterfaceC1159400gAR LIZ;

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig
                public final List<String> LIZ() {
                    InterfaceC1159400gAR interfaceC1159400gAR = this.LIZ;
                    if (interfaceC1159400gAR != null) {
                        return interfaceC1159400gAR.LIZ();
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig
                public final List<String> getClipBoardText() {
                    InterfaceC1159400gAR interfaceC1159400gAR = this.LIZ;
                    if (interfaceC1159400gAR != null) {
                        return interfaceC1159400gAR.getClipBoardText();
                    }
                    return null;
                }

                {
                    C1158880g9b c1158880g9b;
                    if (c1159010g9o != null && (c1158880g9b = c1159010g9o.LIZ) != null) {
                        this.LIZ = c1158880g9b.LIZLLL;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig
                public final boolean LIZJ(Context context) {
                    InterfaceC1159400gAR interfaceC1159400gAR = this.LIZ;
                    if (interfaceC1159400gAR != null) {
                        return interfaceC1159400gAR.LIZIZ();
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig
                public final boolean LIZIZ(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
                    InterfaceC1159400gAR interfaceC1159400gAR = this.LIZ;
                    if (interfaceC1159400gAR != null) {
                        return interfaceC1159400gAR.LIZJ(charSequence2, z, z2);
                    }
                    return false;
                }
            });
            builder.setEventConfig(c1159010g9o.LIZ.LJI);
            builder.setNetworkConfig(new ILuckyDogNetworkConfig(c1159010g9o) { // from class: X.0g9G
                public final InterfaceC1158630g9C LIZ;

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig
                public final Map LIZ() {
                    InterfaceC1158630g9C interfaceC1158630g9C = this.LIZ;
                    if (interfaceC1158630g9C != null) {
                        return interfaceC1158630g9C.LIZ();
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig
                public final Set<String> addInterceptPathPrefix() {
                    InterfaceC1158630g9C interfaceC1158630g9C = this.LIZ;
                    if (interfaceC1158630g9C != null) {
                        return interfaceC1158630g9C.addInterceptPathPrefix();
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig
                public final String getHost() {
                    InterfaceC1158630g9C interfaceC1158630g9C = this.LIZ;
                    if (interfaceC1158630g9C != null) {
                        interfaceC1158630g9C.getHost();
                        return "https://aweme.snssdk.com";
                    }
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig
                public final String getUrlPrefix() {
                    InterfaceC1158630g9C interfaceC1158630g9C = this.LIZ;
                    if (interfaceC1158630g9C != null) {
                        interfaceC1158630g9C.getUrlPrefix();
                        return "luckycat/aweme";
                    }
                    return null;
                }

                {
                    C1158880g9b c1158880g9b;
                    if (c1159010g9o != null && (c1158880g9b = c1159010g9o.LIZ) != null) {
                        this.LIZ = c1158880g9b.LJ;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig
                public final void putCommonParams(Map<String, String> map, boolean z) {
                    InterfaceC1158630g9C interfaceC1158630g9C = this.LIZ;
                    if (interfaceC1158630g9C != null) {
                        interfaceC1158630g9C.putCommonParams(map, z);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig
                public final String addCommonParams(String str, boolean z) {
                    InterfaceC1158630g9C interfaceC1158630g9C = this.LIZ;
                    if (interfaceC1158630g9C != null) {
                        return interfaceC1158630g9C.addCommonParams(str, z);
                    }
                    return str;
                }
            });
            builder.setLuckyABTestKeyConfigure(c1159010g9o.LIZ.LJII);
            builder.setAdapterCatConfig(new ILuckyDogAdapterCatConfig() { // from class: X.0fzf
                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig
                public final String getCurrentLuckyCatUrl(Activity activity) {
                    String queryParameter = "";
                    if (activity == null) {
                        LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() topActivity 为空了 return;");
                        return "";
                    }
                    if (activity instanceof LuckyCatBrowserActivity) {
                        LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() LuckyCatBrowserActivity 页面;");
                        C1157030g6c c1157030g6c = ((LuckyCatBrowserActivity) activity).u;
                        queryParameter = c1157030g6c instanceof C1157030g6c ? c1157030g6c.g : null;
                    } else if (activity instanceof LuckyCatLynxActivity) {
                        LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() LuckyCatLynxActivity 页面;");
                        queryParameter = ((LuckyCatLynxActivity) activity).getCurUrl();
                    } else if (activity instanceof AbsBulletContainerActivity) {
                        LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl() 为ug容器 AbsBulletContainerActivity页面");
                        try {
                            String string = ((IBulletContainer) ((AbsBulletContainerActivity) activity).getContextProviderFactory().getProvider(IBulletContainer.class).provideInstance()).getBulletContext().getSchemaData().getOriginUrl().toString();
                            LuckyDogLogger.i("LuckyDogAdapterCatConfig", O.C("getCurrentLuckyCatUrl() 为ug容器，url = ", string));
                            if (!TextUtils.isEmpty(string)) {
                                queryParameter = Uri.parse(string).getQueryParameter("surl");
                                if (TextUtils.isEmpty(queryParameter)) {
                                    queryParameter = Uri.parse(string).getQueryParameter("url");
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.dep.dogimpl.luc14", "gculuc1cat3ur", "java/lang/Throwable", ProfileManager.VERSION);
                            LuckyDogLogger.i("LuckyDogAdapterCatConfig", th.getLocalizedMessage());
                        }
                    } else {
                        LuckyDogLogger.i("LuckyDogAdapterCatConfig", "getCurrentLuckyCatUrl activity 不是指定的，获取不到url, topActivity.name = ".concat(activity.getClass().getName()));
                    }
                    LuckyDogLogger.i("LuckyDogAdapterCatConfig", O.C("getCurrentLuckyCatUrl return url = ", queryParameter));
                    return queryParameter;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig
                public final void sendEventToLynxView(String str, JSONObject jSONObject) {
                    C1155940g4r.LJIIIIZZ(str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig
                public final void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) throws JSONException {
                    C0WDG.LIZ.LJIIIIZZ(str, jSONObject);
                }
            });
            builder.setDialogConfig(c1159010g9o.LIZJ.LIZIZ);
            builder.setShakeConfig(c1159010g9o.LIZJ.LIZJ);
            builder.setShakeSensorConfig(c1159010g9o.LIZJ.LIZLLL);
            builder.LIZ.LJJIIJZLJL = c1159010g9o.LJ;
            builder.setDebug(c1159010g9o.LIZLLL);
            c1159010g9o.LIZJ.getClass();
            builder.setContainerConfig(null);
            c1159010g9o.LIZJ.getClass();
            LuckyDogConfig luckyDogConfig = builder.LIZ;
            luckyDogConfig.LJIIJJI = null;
            C1158850g9Y c1158850g9Y = c1159010g9o.LIZJ;
            luckyDogConfig.LJIIL = c1158850g9Y.LJ;
            builder.setActionExecutorConfig(c1158850g9Y.LJFF);
            c1159010g9o.LIZJ.getClass();
            builder.LIZ.getClass();
            builder.setDebugConfig(new ILuckyDogDebugConfig(c1159010g9o) { // from class: X.0g9W
                public final ILuckyDogDebugConfig LIZ;
                public final InterfaceC1159390gAQ LIZIZ;

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final String getGeckoPpeEnv() {
                    String ppeEnv;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getGeckoPpeEnv luckyCatDebugConfig ");
                    sb.append(this.LIZIZ);
                    sb.append(" luckyDogDebugConfig ");
                    sb.append(this.LIZ);
                    C1160410gC4.LIZJ("LuckyDogDebugConfig", StringBuilderCache.release(sb));
                    InterfaceC1159390gAQ interfaceC1159390gAQ = this.LIZIZ;
                    if (interfaceC1159390gAQ != null) {
                        interfaceC1159390gAQ.getPpeEnv();
                    } else {
                        ILuckyDogDebugConfig iLuckyDogDebugConfig = this.LIZ;
                        if (iLuckyDogDebugConfig != null && (ppeEnv = iLuckyDogDebugConfig.getPpeEnv()) != null) {
                            return ppeEnv;
                        }
                    }
                    return "";
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final String getPpeEnv() {
                    String ppeEnv;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getPpeEnv luckyCatDebugConfig ");
                    sb.append(this.LIZIZ);
                    sb.append(" luckyDogDebugConfig ");
                    sb.append(this.LIZ);
                    C1160410gC4.LIZJ("LuckyDogDebugConfig", StringBuilderCache.release(sb));
                    InterfaceC1159390gAQ interfaceC1159390gAQ = this.LIZIZ;
                    if (interfaceC1159390gAQ != null) {
                        interfaceC1159390gAQ.getPpeEnv();
                    } else {
                        ILuckyDogDebugConfig iLuckyDogDebugConfig = this.LIZ;
                        if (iLuckyDogDebugConfig != null && (ppeEnv = iLuckyDogDebugConfig.getPpeEnv()) != null) {
                            return ppeEnv;
                        }
                    }
                    return "";
                }

                {
                    InterfaceC1159390gAQ interfaceC1159390gAQ;
                    C1158850g9Y c1158850g9Y2;
                    C1158790g9S c1158790g9S;
                    ILuckyDogDebugConfig iLuckyDogDebugConfig = null;
                    if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null) {
                        interfaceC1159390gAQ = c1158790g9S.LJIJJ;
                    } else {
                        interfaceC1159390gAQ = null;
                    }
                    this.LIZIZ = interfaceC1159390gAQ;
                    if (c1159010g9o != null && (c1158850g9Y2 = c1159010g9o.LIZJ) != null) {
                        iLuckyDogDebugConfig = c1158850g9Y2.LJI;
                    }
                    this.LIZ = iLuckyDogDebugConfig;
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final void setGeckoEnv(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setGeckoEnv ");
                    sb.append(i);
                    sb.append(" luckyCatDebugConfig ");
                    sb.append(this.LIZIZ);
                    sb.append(" luckyDogDebugConfig ");
                    sb.append(this.LIZ);
                    C1160410gC4.LIZJ("LuckyDogDebugConfig", StringBuilderCache.release(sb));
                    InterfaceC1159390gAQ interfaceC1159390gAQ = this.LIZIZ;
                    if (interfaceC1159390gAQ != null) {
                        interfaceC1159390gAQ.setGeckoEnv(i);
                        return;
                    }
                    ILuckyDogDebugConfig iLuckyDogDebugConfig = this.LIZ;
                    if (iLuckyDogDebugConfig == null) {
                        return;
                    }
                    iLuckyDogDebugConfig.setGeckoEnv(i);
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final void setGeckoPpeEnv(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setGeckoPpeEnv ");
                    sb.append(str);
                    sb.append(" luckyCatDebugConfig ");
                    sb.append(this.LIZIZ);
                    sb.append(" luckyDogDebugConfig ");
                    sb.append(this.LIZ);
                    C1160410gC4.LIZJ("LuckyDogDebugConfig", StringBuilderCache.release(sb));
                    InterfaceC1159390gAQ interfaceC1159390gAQ = this.LIZIZ;
                    if (interfaceC1159390gAQ != null) {
                        interfaceC1159390gAQ.setGeckoPpeEnv(str);
                        return;
                    }
                    ILuckyDogDebugConfig iLuckyDogDebugConfig = this.LIZ;
                    if (iLuckyDogDebugConfig == null) {
                        return;
                    }
                    iLuckyDogDebugConfig.setGeckoPpeEnv(str);
                }

                @Override // com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig
                public final void setPpeEnv(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set PpeEnv ");
                    sb.append(str);
                    sb.append(" luckyCatDebugConfig ");
                    sb.append(this.LIZIZ);
                    sb.append(" luckyDogDebugConfig ");
                    sb.append(this.LIZ);
                    C1160410gC4.LIZJ("LuckyDogDebugConfig", StringBuilderCache.release(sb));
                    InterfaceC1159390gAQ interfaceC1159390gAQ = this.LIZIZ;
                    if (interfaceC1159390gAQ != null) {
                        interfaceC1159390gAQ.setPpeEnv(str);
                        return;
                    }
                    ILuckyDogDebugConfig iLuckyDogDebugConfig = this.LIZ;
                    if (iLuckyDogDebugConfig == null) {
                        return;
                    }
                    iLuckyDogDebugConfig.setPpeEnv(str);
                }
            });
            C1158850g9Y c1158850g9Y2 = c1159010g9o.LIZJ;
            ILuckyDogPrecisionFuseConfig iLuckyDogPrecisionFuseConfig = c1158850g9Y2.LJII;
            LuckyDogConfig luckyDogConfig2 = builder.LIZ;
            luckyDogConfig2.LJIIZILJ = iLuckyDogPrecisionFuseConfig;
            luckyDogConfig2.LJIJ = c1158850g9Y2.LJIIIIZZ;
            luckyDogConfig2.LJIILL = c1158850g9Y2.LJIIIZ;
            luckyDogConfig2.getClass();
            builder.setADConfig(new ILuckyADConfig(c1159010g9o) { // from class: X.0g9r
                public final InterfaceC1159610gAm LIZ;

                {
                    C1158790g9S c1158790g9S;
                    if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null) {
                        this.LIZ = c1158790g9S.LJ;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyADConfig
                public final void startExcitingVideoAd(Context context, String str, String str2, String str3, int i, JSONObject jSONObject, final IExcitingVideoAdCallback iExcitingVideoAdCallback) {
                    InterfaceC1159610gAm interfaceC1159610gAm = this.LIZ;
                    if (interfaceC1159610gAm != null) {
                        interfaceC1159610gAm.LIZ(context, str, str2, str3, i, jSONObject, new InterfaceC1145480fnz() { // from class: X.0gAv
                            @Override // X.InterfaceC1145480fnz
                            public final void onSuccess() {
                                IExcitingVideoAdCallback iExcitingVideoAdCallback2 = iExcitingVideoAdCallback;
                                if (iExcitingVideoAdCallback2 != null) {
                                    iExcitingVideoAdCallback2.onSuccess();
                                }
                            }

                            @Override // X.InterfaceC1145480fnz
                            public final void LIZ(int i2, int i3, String str4) {
                                IExcitingVideoAdCallback iExcitingVideoAdCallback2 = iExcitingVideoAdCallback;
                                if (iExcitingVideoAdCallback2 != null) {
                                    iExcitingVideoAdCallback2.onFailed();
                                }
                            }
                        });
                    }
                }
            });
            builder.setAuthConfig(new ILuckyAuthConfig(c1159010g9o) { // from class: X.0g9s
                public final InterfaceC1159630gAo LIZ;

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyAuthConfig
                public final void authWechat(IAuthCallback iAuthCallback) {
                    InterfaceC1159630gAo interfaceC1159630gAo = this.LIZ;
                    if (interfaceC1159630gAo != null) {
                        interfaceC1159630gAo.LIZ();
                    }
                }

                {
                    C1158790g9S c1158790g9S;
                    if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null) {
                        this.LIZ = c1158790g9S.LJIIIZ;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyAuthConfig
                public final void authAlipay(String str, final IAuthCallback iAuthCallback) {
                    InterfaceC1159630gAo interfaceC1159630gAo = this.LIZ;
                    if (interfaceC1159630gAo != null) {
                        interfaceC1159630gAo.LIZIZ(str, new InterfaceC1159920gBH() { // from class: X.0gAf
                            @Override // X.InterfaceC1159920gBH
                            public final void onSuccess(JSONObject jSONObject) {
                                IAuthCallback iAuthCallback2 = iAuthCallback;
                                if (iAuthCallback2 != null) {
                                    iAuthCallback2.onSuccess(jSONObject);
                                }
                            }
                        });
                    }
                }
            });
            builder.setPermissionConfig(new ILuckyPermissionConfig(c1159010g9o) { // from class: X.0g9i
                public final InterfaceC1159280gAF LIZ;

                {
                    C1158790g9S c1158790g9S;
                    if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null) {
                        this.LIZ = c1158790g9S.LJIIJJI;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyPermissionConfig
                public final boolean hasPermission(Context context, String str) {
                    InterfaceC1159280gAF interfaceC1159280gAF = this.LIZ;
                    if (interfaceC1159280gAF != null) {
                        return interfaceC1159280gAF.hasPermission(context, str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyPermissionConfig
                public final void requestPermissions(Activity activity, String[] strArr, final IPermissionsResultCallback iPermissionsResultCallback) {
                    InterfaceC1159280gAF interfaceC1159280gAF = this.LIZ;
                    if (interfaceC1159280gAF != null) {
                        interfaceC1159280gAF.LIZ(activity, strArr, new InterfaceC1550930qLw() { // from class: X.0gAx
                            @Override // X.InterfaceC1550930qLw
                            public final void onGranted() {
                                IPermissionsResultCallback iPermissionsResultCallback2 = iPermissionsResultCallback;
                                if (iPermissionsResultCallback2 != null) {
                                    iPermissionsResultCallback2.onGranted();
                                }
                            }

                            @Override // X.InterfaceC1550930qLw
                            public final void onDenied(String str) {
                                IPermissionsResultCallback iPermissionsResultCallback2 = iPermissionsResultCallback;
                                if (iPermissionsResultCallback2 != null) {
                                    iPermissionsResultCallback2.onDenied(str);
                                }
                            }
                        });
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyPermissionConfig
                public final void onRequestPermissionsResult(Activity activity, String[] strArr, int[] iArr, boolean z) {
                    InterfaceC1159280gAF interfaceC1159280gAF = this.LIZ;
                    if (interfaceC1159280gAF != null) {
                        interfaceC1159280gAF.onRequestPermissionsResult(activity, strArr, iArr);
                    }
                }
            });
            builder.setShareConfig(new ILuckyShareConfig(c1159010g9o) { // from class: X.0g9Q
                public final InterfaceC1158760g9P LIZ;

                {
                    C1158790g9S c1158790g9S;
                    if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null) {
                        this.LIZ = c1158790g9S.LIZLLL;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig
                public final void saveImageToAlbum(String str, String str2) {
                    InterfaceC1158760g9P interfaceC1158760g9P = this.LIZ;
                    if (interfaceC1158760g9P != null) {
                        interfaceC1158760g9P.LIZLLL(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig
                public final boolean saveShareTokenContent(Context context, String str) {
                    InterfaceC1158760g9P interfaceC1158760g9P = this.LIZ;
                    if (interfaceC1158760g9P != null) {
                        return interfaceC1158760g9P.LIZJ(str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig
                public final boolean share(Activity activity, ShareInfo shareInfo) {
                    JSONObject jSONObject;
                    InterfaceC1158760g9P interfaceC1158760g9P = this.LIZ;
                    if (interfaceC1158760g9P != null) {
                        if (shareInfo == null) {
                            interfaceC1158760g9P.share();
                            return false;
                        }
                        String json = GsonProtectorUtils.toJson(new Gson(), shareInfo);
                        if (!TextUtils.isEmpty(json)) {
                            try {
                                jSONObject = new JSONObject(json);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc38.api.dep.dogimpl.LuckyShareConfig", "sh", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                jSONObject = null;
                            }
                            C1IF5.LIZ(jSONObject);
                            this.LIZ.share();
                        }
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig
                public final void saveBitmapToAlbum(Bitmap bitmap, String str, ISaveBitmapCallBack iSaveBitmapCallBack) {
                    InterfaceC1158760g9P interfaceC1158760g9P = this.LIZ;
                    if (interfaceC1158760g9P != null) {
                        interfaceC1158760g9P.LIZIZ(bitmap, str, iSaveBitmapCallBack);
                    }
                }
            });
            builder.setUIConfig(new ILuckyUIConfig(c1159010g9o) { // from class: X.0g9f
                public final ILuckyCatUIConfig LIZ;

                {
                    C1158790g9S c1158790g9S;
                    if (c1159010g9o != null && (c1158790g9S = c1159010g9o.LIZIZ) != null) {
                        this.LIZ = c1158790g9S.LJI;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyUIConfig
                public final void showRewardToast(Context context, RewardMoney rewardMoney) {
                    ILuckyCatUIConfig iLuckyCatUIConfig = this.LIZ;
                    if (iLuckyCatUIConfig != null) {
                        if (rewardMoney == null) {
                            iLuckyCatUIConfig.showRewardToast(context, null);
                            return;
                        }
                        C1144150flq c1144150flq = new C1144150flq();
                        c1144150flq.LIZ = rewardMoney.getAmount();
                        c1144150flq.LIZIZ = rewardMoney.getContent();
                        c1144150flq.LIZJ = rewardMoney.LIZLLL;
                        int i = C1158960g9j.LIZ[rewardMoney.LIZ.ordinal()];
                        if (i == 1 || i != 2) {
                        }
                        this.LIZ.showRewardToast(context, c1144150flq);
                    }
                }
            });
        }
        return builder.build();
    }

    public static C1158600g99 LIZ(final C1159010g9o c1159010g9o) {
        C1158880g9b c1158880g9b;
        C1159500gAb c1159500gAb = new C1159500gAb();
        if (c1159010g9o != null && (c1158880g9b = c1159010g9o.LIZ) != null && c1159010g9o.LIZIZ != null) {
            c1159500gAb.LIZ.LIZIZ = c1158880g9b.LIZIZ;
            C1158730g9M c1158730g9M = new C1158730g9M(c1159010g9o);
            C1158600g99 c1158600g99 = c1159500gAb.LIZ;
            c1158600g99.LIZJ = c1158730g9M;
            c1158600g99.LJIJJLI = new C1159240gAB(c1159010g9o);
            c1158600g99.LIZ = new C1159000g9n(c1159010g9o);
            c1158600g99.LJ = new InterfaceC1159290gAG(c1159010g9o) { // from class: X.0g9X
                public final ILuckyDogEventConfig LIZ;

                {
                    C1158880g9b c1158880g9b2;
                    if (c1159010g9o != null && (c1158880g9b2 = c1159010g9o.LIZ) != null) {
                        this.LIZ = c1158880g9b2.LJI;
                    }
                }

                @Override // X.InterfaceC1159290gAG
                public void onMonitorEvent(C1158570g96 c1158570g96) {
                    ILuckyDogEventConfig iLuckyDogEventConfig = this.LIZ;
                    if (iLuckyDogEventConfig != null) {
                        MonitorEvent monitorEvent = new MonitorEvent();
                        if (c1158570g96 != null) {
                            monitorEvent.setCategory(c1158570g96.LIZIZ);
                            monitorEvent.setDuration(c1158570g96.LJFF);
                            monitorEvent.setLogExtra(c1158570g96.LJ);
                            monitorEvent.setMetric(c1158570g96.LIZJ);
                            monitorEvent.setServiceName(c1158570g96.LIZ);
                            monitorEvent.setStatus(c1158570g96.LIZLLL);
                        }
                        iLuckyDogEventConfig.onMonitorEvent(monitorEvent);
                    }
                }

                @Override // X.InterfaceC1159290gAG
                public void onAppLogEvent(String str, JSONObject jSONObject) {
                    ILuckyDogEventConfig iLuckyDogEventConfig;
                    int i = C1160960gCx.LIZ;
                    if (!C1160960gCx.LIZLLL(str, jSONObject) && (iLuckyDogEventConfig = this.LIZ) != null) {
                        iLuckyDogEventConfig.onAppLogEvent(str, jSONObject);
                    }
                }

                @Override // X.InterfaceC1159290gAG
                public final void reportADLog(String str, LuckyCatXReportADLogParams luckyCatXReportADLogParams, ILuckyCatReportADLogResultCallback iLuckyCatReportADLogResultCallback) {
                    ILuckyDogEventConfig iLuckyDogEventConfig = this.LIZ;
                    if (iLuckyDogEventConfig != null) {
                        iLuckyDogEventConfig.reportADLog(str, luckyCatXReportADLogParams, iLuckyCatReportADLogResultCallback);
                    }
                }

                @Override // X.InterfaceC1159290gAG
                public void onALogEvent(int i, String str, String str2) {
                    ILuckyDogEventConfig iLuckyDogEventConfig = this.LIZ;
                    if (iLuckyDogEventConfig != null) {
                        iLuckyDogEventConfig.onALogEvent(i, str, str2, null);
                    }
                }
            };
            c1158600g99.LJIIL = new C1159250gAC(c1159010g9o);
            C1158790g9S c1158790g9S = c1159010g9o.LIZIZ;
            c1158600g99.LJIIZILJ = c1158790g9S.LJIIL;
            c1158600g99.LJIIJ = new C1159230gAA(c1159010g9o);
            c1158600g99.LJFF = c1158790g9S.LJ;
            c1158600g99.LJI = c1158790g9S.LJFF;
            c1158600g99.getClass();
            C1158790g9S c1158790g9S2 = c1159010g9o.LIZIZ;
            c1159500gAb.LIZ.LJIILIIL = c1158790g9S2.LJIIIZ;
            Map<Dependency, InterfaceC1159850gBA> map = c1158790g9S2.LJJIIJ;
            if (map != null) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) map;
                if (concurrentHashMap.size() > 0) {
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (entry != null) {
                            ((ConcurrentHashMap) c1159500gAb.LIZ.LJJIJIL).put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            }
            c1159010g9o.LIZIZ.getClass();
            c1159500gAb.LIZ.getClass();
            c1159010g9o.LIZIZ.getClass();
            c1159500gAb.LIZ.getClass();
            c1159010g9o.LIZIZ.getClass();
            c1159500gAb.LIZ.getClass();
            InterfaceC1158710g9K interfaceC1158710g9K = c1159010g9o.LIZIZ.LJII;
            C1158600g99 c1158600g992 = c1159500gAb.LIZ;
            c1158600g992.LJIIIIZZ = interfaceC1158710g9K;
            c1158600g992.getClass();
            InterfaceC21308518Ki interfaceC21308518Ki = c1159010g9o.LIZIZ.LIZJ;
            C1158600g99 c1158600g993 = c1159500gAb.LIZ;
            c1158600g993.LJIIIZ = interfaceC21308518Ki;
            c1158600g993.getClass();
            C1158790g9S c1158790g9S3 = c1159010g9o.LIZIZ;
            InterfaceC1159870gBC interfaceC1159870gBC = c1158790g9S3.LIZ;
            C1158600g99 c1158600g994 = c1159500gAb.LIZ;
            c1158600g994.LJJI = interfaceC1159870gBC;
            c1158600g994.LJJIIJZLJL = c1158790g9S3.LJIJJ;
            c1158600g994.LJJIIJ = c1158790g9S3.LJIJI;
            c1158600g994.LJJIFFI = c1158790g9S3.LJIILLIIL;
            c1158600g994.LJJII = c1158790g9S3.LJIIZILJ;
            c1158600g994.LJJIIZ = c1158790g9S3.LJIJ;
            c1158600g994.LJIILLIIL = c1158790g9S3.LJIIJJI;
            c1158600g994.LJIJJ = c1158790g9S3.LJIILL;
            c1158600g994.LJIIJJI = c1158790g9S3.LJIIIIZZ;
            c1158600g994.LJIILL = c1158790g9S3.LJIIJ;
            c1158600g994.getClass();
            C1158790g9S c1158790g9S4 = c1159010g9o.LIZIZ;
            InterfaceC968180bC1 interfaceC968180bC1 = c1158790g9S4.LJIILIIL;
            C1158600g99 c1158600g995 = c1159500gAb.LIZ;
            c1158600g995.LJIJ = interfaceC968180bC1;
            c1158600g995.LIZLLL = c1158790g9S4.LIZLLL;
            c1158600g995.LJII = c1158790g9S4.LJI;
            c1158600g995.LJIJI = c1158790g9S4.LJIILJJIL;
            c1158600g995.LJJIJIIJIL = c1158790g9S4.LJJIII;
            c1158600g995.LJIL = new C1159260gAD(c1159010g9o);
            c1159500gAb.LIZ.LJJIJLIJ = c1159010g9o.LJ;
            c1159500gAb.LIZ.LJJIL = c1159010g9o.LJFF;
            c1159500gAb.LIZ.LJJIJL = c1159010g9o.LIZLLL;
            c1159010g9o.LIZIZ.getClass();
            c1159500gAb.LIZ.getClass();
            C1158790g9S c1158790g9S5 = c1159010g9o.LIZIZ;
            InterfaceC1160050gBU interfaceC1160050gBU = c1158790g9S5.LJIL;
            C1158600g99 c1158600g996 = c1159500gAb.LIZ;
            c1158600g996.LJJ = interfaceC1160050gBU;
            c1158600g996.LJJIIZI = c1158790g9S5.LJIJJLI;
            c1158600g996.getClass();
            C1158790g9S c1158790g9S6 = c1159010g9o.LIZIZ;
            InterfaceC1160040gBT interfaceC1160040gBT = c1158790g9S6.LJJ;
            C1158600g99 c1158600g997 = c1159500gAb.LIZ;
            c1158600g997.LJIILJJIL = interfaceC1160040gBT;
            c1158600g997.LJJIII = c1158790g9S6.LJJI;
            c1158600g997.LJJIJ = c1158790g9S6.LJJIFFI;
            c1158600g997.LJJIJIIJI = c1158790g9S6.LJJII;
        }
        return c1159500gAb.LIZ;
    }

    public static void LJI(long j, long j2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j + j2);
            jSONObject.put("cat_init_duration", j);
            jSONObject.put("dog_init_duration", j2);
            LuckyDogAppLog.onAppLogEvent("luckydog_sdk_init_time", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc38.api.man.LuckyHostApiManager", "reportSDKInitDuration", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
    }
}
