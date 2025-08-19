package Y;

import X.C0UGI;
import X.C1033090csi;
import X.C1490610ome;
import X.C1516520pSR;
import X.C1526980pjJ;
import X.C1526990pjK;
import X.C1548480qHz;
import X.C1549160qJ5;
import X.C1569400qpj;
import X.C1569430qpm;
import X.C18YD;
import X.C20123713ho;
import X.C444230HNi;
import X.C823300WBh;
import X.InterfaceC1545710qDW;
import X.InterfaceC1569450qpo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.ValueCallback;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.monitor.DefaultBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.ISplashPredictService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.RealtimeSplashRequestOptHelper;
import com.bytedance.keva.Keva;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.lynx.tasm.resourceprovider.LynxResourceCallback;
import com.lynx.tasm.resourceprovider.LynxResourceResponse;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.bullet.SearchBulletRegister;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoPreTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.business.PassBackApi;
import com.ss.android.ugc.aweme.bullet.business.PassBackWebInfoBusiness;
import com.ss.android.ugc.aweme.bullet.impl.MD5FileUtils;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.FeedAdPreloadData;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.AnchorChannelPreloadExp;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class ACallableS418S0100000_31 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS418S0100000_31 aCallableS418S0100000_31) throws JSONException {
        JSONObject jSONObjectLIZLLL = C1516520pSR.LIZLLL((ReadableMap) aCallableS418S0100000_31.l0);
        if (jSONObjectLIZLLL == null) {
            return new JSONObject();
        }
        return jSONObjectLIZLLL;
    }

    public static final Object call$19(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        ((BulletContainerActivity) aCallableS418S0100000_31.l0).Z3();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS418S0100000_31 aCallableS418S0100000_31) throws JSONException {
        JSONObject jSONObjectLIZLLL = C1516520pSR.LIZLLL((ReadableMap) aCallableS418S0100000_31.l0);
        if (jSONObjectLIZLLL == null) {
            return new JSONObject();
        }
        return jSONObjectLIZLLL;
    }

    public static final Object call$4(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS418S0100000_31.l0;
        if (callback != null) {
            callback.onFailed("file not found");
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$7(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        AbsTemplateProvider.Callback callback = (AbsTemplateProvider.Callback) aCallableS418S0100000_31.l0;
        if (callback != null) {
            callback.onFailed("file not found");
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$9(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        return ((Function0) aCallableS418S0100000_31.l0).invoke();
    }

    public static final Object call$22(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        ((Function0) aCallableS418S0100000_31.l0).invoke();
        BulletLogger.INSTANCE.onLog("LoadUri Async", LogLevel.D);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS418S0100000_31.l0;
        if (lynxResourceCallback != null) {
            lynxResourceCallback.onResponse(LynxResourceResponse.onFailed(new Error("file not found")));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$6(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        LynxResourceCallback lynxResourceCallback = (LynxResourceCallback) aCallableS418S0100000_31.l0;
        if (lynxResourceCallback != null) {
            lynxResourceCallback.onResponse(LynxResourceResponse.onFailed(new Error("file not found")));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$14(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        IKitViewService iKitViewService = (IKitViewService) aCallableS418S0100000_31.l0;
        if (iKitViewService != null) {
            IKitViewService.DefaultImpls.destroy$default(iKitViewService, false, 1, null);
        }
        VideoPreTranscodeHelper videoPreTranscodeHelper = VideoPreTranscodeHelper.LIZ;
        VideoPreTranscodeHelper.LIZLLL = false;
        C1490610ome c1490610omePoll = VideoPreTranscodeHelper.LJFF.poll();
        if (c1490610omePoll != null) {
            videoPreTranscodeHelper.LIZIZ(c1490610omePoll.LIZIZ, c1490610omePoll.LIZ, c1490610omePoll.LIZJ);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AdExtraParamsBundle adExtraParamsBundle = (AdExtraParamsBundle) aCallableS418S0100000_31.l0;
        if (adExtraParamsBundle != null) {
            string = Long.valueOf(adExtraParamsBundle.LIZ()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_open_ad_land_page_links_method_jsb", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor", "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor$mobAdOpenLinkMethod$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AdExtraParamsBundle adExtraParamsBundle = (AdExtraParamsBundle) aCallableS418S0100000_31.l0;
        if (adExtraParamsBundle != null) {
            string = Long.valueOf(adExtraParamsBundle.LIZ()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_download_app_ad_method_jsb", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor", "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor$mobDownloadMethod$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AdExtraParamsBundle adExtraParamsBundle = (AdExtraParamsBundle) aCallableS418S0100000_31.l0;
        if (adExtraParamsBundle != null) {
            string = Long.valueOf(adExtraParamsBundle.LIZ()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_open_ad_land_page_links_log_content", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor", "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor$mobLogContentError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1548480qHz c1548480qHz = (C1548480qHz) aCallableS418S0100000_31.l0;
        if (c1548480qHz != null) {
            string = Long.valueOf(c1548480qHz.LIZLLL()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_open_ad_land_page_links_method_jsb", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor", "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor$mobAdOpenLinkMethod$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C1548480qHz c1548480qHz = (C1548480qHz) aCallableS418S0100000_31.l0;
        if (c1548480qHz != null) {
            string = Long.valueOf(c1548480qHz.LIZLLL()).toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("ad_id", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_open_ad_land_page_links_log_content", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor", "com.ss.android.ugc.aweme.rifle.RifleAdExtraParamsMonitor$mobLogContentError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        NativeSiteConfig nativeSiteConfig;
        List<String> geckoChannel;
        String strLJIILJJIL;
        for (C1569400qpj c1569400qpj : (List) aCallableS418S0100000_31.l0) {
            if (c1569400qpj != null && c1569400qpj.LJ == 9 && (nativeSiteConfig = c1569400qpj.LJFF) != null && (geckoChannel = nativeSiteConfig.getGeckoChannel()) != null) {
                PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
                IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                if (iAdLandPagePreloadServiceLJIILL != null) {
                    strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL(c1569400qpj.LIZLLL);
                } else {
                    strLJIILJJIL = null;
                }
                String str = c1569400qpj.LIZLLL;
                InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
                if (interfaceC1545710qDWLIZIZ != null) {
                    interfaceC1545710qDWLIZIZ.LIZLLL(strLJIILJJIL, str, geckoChannel);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS418S0100000_31 aCallableS418S0100000_31) throws JSONException {
        String filePath = ((ResourceInfo) aCallableS418S0100000_31.l0).getFilePath();
        if (filePath != null) {
            File file = new File(filePath);
            if (file.exists()) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("in thread ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(" to setRustRulesPath file path ");
                sb.append(filePath);
                sb.append(", md5 ");
                sb.append(MD5FileUtils.getFileMD5(file));
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                TTWebSdk.setRustRulesPath(new String[]{filePath}, new String[]{MD5FileUtils.getFileMD5(file)}, new ValueCallback() { // from class: X.0pj1
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        Boolean bool = (Boolean) obj;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setRustRulesPath result = ");
                        sb2.append(bool);
                        sb2.append(", isAdBlockEnable = ");
                        sb2.append(TTWebSdk.isAdblockEnable());
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
                        Intrinsics.checkNotNull(bool);
                        SearchBulletRegister.LIZ = bool.booleanValue();
                    }
                });
            }
            return filePath;
        }
        return null;
    }

    public static final Object call$13(ACallableS418S0100000_31 aCallableS418S0100000_31) throws JSONException {
        String filePath = ((ResourceInfo) aCallableS418S0100000_31.l0).getFilePath();
        if (filePath != null) {
            File file = new File(filePath);
            if (file.exists()) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("in thread ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(" to setRustRulesPath file path ");
                sb.append(filePath);
                sb.append(", md5 ");
                sb.append(MD5FileUtils.getFileMD5(file));
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                TTWebSdk.setRustRulesPath(new String[]{filePath}, new String[]{MD5FileUtils.getFileMD5(file)}, new ValueCallback() { // from class: X.0pj2
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        Boolean bool = (Boolean) obj;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setRustRulesPath result = ");
                        sb2.append(bool);
                        sb2.append(", isAdBlockEnable = ");
                        sb2.append(TTWebSdk.isAdblockEnable());
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
                        Intrinsics.checkNotNull(bool);
                        SearchSynthesisBulletActivity.E = bool.booleanValue();
                    }
                });
            }
            return filePath;
        }
        return null;
    }

    public static final Object call$20(ACallableS418S0100000_31 aCallableS418S0100000_31) throws JSONException {
        String filePath = ((ResourceInfo) aCallableS418S0100000_31.l0).getFilePath();
        if (filePath != null) {
            File file = new File(filePath);
            if (file.exists()) {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("in thread ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append(" to setRustRulesPath file path ");
                sb.append(filePath);
                sb.append(", md5 ");
                sb.append(MD5FileUtils.getFileMD5(file));
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                TTWebSdk.setRustRulesPath(new String[]{filePath}, new String[]{MD5FileUtils.getFileMD5(file)}, new ValueCallback() { // from class: X.0pj3
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        Boolean bool = (Boolean) obj;
                        BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setRustRulesPath result = ");
                        sb2.append(bool);
                        sb2.append(", isAdBlockEnable = ");
                        sb2.append(TTWebSdk.isAdblockEnable());
                        bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
                        Intrinsics.checkNotNull(bool);
                        BulletContainerActivity.r = bool.booleanValue();
                    }
                });
            }
            return filePath;
        }
        return null;
    }

    public static final Object call$10(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        List<? extends InterfaceC1569450qpo> list = (List) aCallableS418S0100000_31.l0;
        Object value = SplashAdServices.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ISplashPredictService) value).LIZ(list);
        Map<String, C18YD> map = RealtimeSplashRequestOptHelper.LIZ;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (InterfaceC1569450qpo interfaceC1569450qpo : list) {
                if (interfaceC1569450qpo != null) {
                    arrayList.add(String.valueOf(interfaceC1569450qpo.getId()));
                }
            }
        }
        ((Keva) RealtimeSplashRequestOptHelper.LIZLLL.getValue()).storeStringArray("preload_splash_id_list", (String[]) arrayList.toArray(new String[0]));
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            for (InterfaceC1569450qpo interfaceC1569450qpo2 : list) {
                ArrayList arrayList2 = new ArrayList();
                try {
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(interfaceC1569450qpo2.LJIILIIL()), "gecko_channel");
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList2.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.com.SplashSDKManager$2", "lambda$onSplashRequestSuccess$1", "java/lang/Exception", ProfileManager.VERSION);
                }
                iAdLandPagePreloadServiceLJIILL.LIZLLL();
                PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
                interfaceC1569450qpo2.LJII();
                interfaceC1569450qpo2.LJIJJ();
                interfaceC1569450qpo2.getId();
                interfaceC1569450qpo2.getLogExtra();
                preloadAdWebHelper.LJIILIIL(arrayList2);
            }
            return null;
        }
        return null;
    }

    public static final Object call$21(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String strRelease;
        for (Aweme aweme : (List) aCallableS418S0100000_31.l0) {
            if (aweme != null && aweme.isAd()) {
                C0UGI.LIZ.getClass();
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feedApi");
                sb.append(" : aid=  ");
                sb.append(aweme.getAid());
                sb.append(", isad= ");
                sb.append(aweme.isAd());
                sb.append(", desc= ");
                sb.append(aweme.getDesc());
                sb.append(", awemeRawAd= ");
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("{ adid = ");
                    sb2.append(awemeRawAdLIZIZ.getAdId());
                    sb2.append(", cid = ");
                    sb2.append(awemeRawAdLIZIZ.getCreativeId());
                    sb2.append(", title = ");
                    sb2.append(awemeRawAdLIZIZ.getTitle());
                    sb2.append(", buttonText = ");
                    sb2.append(awemeRawAdLIZIZ.getButtonText());
                    sb2.append(" }");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "";
                }
                sb.append(strRelease);
                sb.append(", shareUrl = ");
                sb.append(aweme.getShareUrl());
                CrashlyticsWrapper.log(3, "MaskDebugLog", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        List<String> arrayList;
        Uri srcUri;
        InputStream inputStreamProvideInputStream;
        Uri srcUri2;
        BulletSettings bulletSettingsProvideBulletSettings;
        ISettingService iSettingService = (ISettingService) ((LynxKitView) aCallableS418S0100000_31.l0).b.getService(ISettingService.class);
        if (iSettingService == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || (arrayList = bulletSettingsProvideBulletSettings.getDeleteWhen100ErrorList()) == null) {
            arrayList = new ArrayList<>();
        }
        boolean zIsEmpty = arrayList.isEmpty();
        Iterator<String> it = arrayList.iterator();
        while (true) {
            srcUri = null;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            ResourceInfo resourceInfo = ((LynxKitView) aCallableS418S0100000_31.l0).o;
            if (resourceInfo != null) {
                srcUri2 = resourceInfo.getSrcUri();
            } else {
                srcUri2 = null;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(srcUri2), (CharSequence) next, false, 2, (Object) null)) {
                zIsEmpty = true;
                break;
            }
        }
        ResourceInfo resourceInfo2 = ((LynxKitView) aCallableS418S0100000_31.l0).o;
        if (resourceInfo2 != null && (inputStreamProvideInputStream = resourceInfo2.provideInputStream()) != null) {
            try {
                inputStreamProvideInputStream.reset();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.LynxKitView$deleteResourceWhen100Error$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx error, read file failed ");
                sb.append(th.getMessage());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "XLynxKit");
            }
        }
        if (zIsEmpty && ((LynxKitView) aCallableS418S0100000_31.l0).o != null) {
            BulletLogger bulletLogger2 = BulletLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lynx error, 100 error,delete local resource url=");
            ResourceInfo resourceInfo3 = ((LynxKitView) aCallableS418S0100000_31.l0).o;
            if (resourceInfo3 != null) {
                srcUri = resourceInfo3.getSrcUri();
            }
            sb2.append(srcUri);
            bulletLogger2.printLog(StringBuilderCache.release(sb2), LogLevel.I, "XLynxKit");
            ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(((LynxKitView) aCallableS418S0100000_31.l0).b.getBid(), "default_bid");
            ResourceInfo resourceInfo4 = ((LynxKitView) aCallableS418S0100000_31.l0).o;
            Intrinsics.checkNotNull(resourceInfo4);
            resourceLoaderServiceWith.deleteResource(resourceInfo4);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS418S0100000_31 aCallableS418S0100000_31) {
        String openUrl;
        AwemeRawAd awemeRawAdLIZIZ;
        AnchorInfo anchorInfo;
        AwemeRawAd awemeRawAdLIZIZ2;
        List<String> channelNames;
        List<String> awemeChannelNames;
        String feedPlayableUrl;
        String queryParameter;
        String str;
        List<String> geckoChannel;
        String strLJIILJJIL;
        String lynxScheme;
        String strLJIILJJIL2;
        String feedPlayableUrl2;
        String strLJIILJJIL3;
        String feedPlayableUrl3;
        List<Aweme> adCandidatesList;
        ArrayList arrayList = new ArrayList((List) aCallableS418S0100000_31.l0);
        List<Aweme> list = (List) aCallableS418S0100000_31.l0;
        ArrayList arrayList2 = new ArrayList();
        for (Aweme aweme : list) {
            if (aweme != null && (adCandidatesList = aweme.getAdCandidatesList()) != null) {
                arrayList2.add(adCandidatesList);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.addAll((List) it.next());
        }
        Iterator it2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Aweme aweme2 = (Aweme) it2.next();
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                if (awemeRawAdLIZIZ2.getPreloadWeb() == 9) {
                    FeedPlayableModel feedPlayable = awemeRawAdLIZIZ2.getFeedPlayable();
                    String str2 = "";
                    if (feedPlayable == null || (feedPlayableUrl = feedPlayable.getFeedPlayableUrl()) == null) {
                        feedPlayableUrl = "";
                    }
                    if (Intrinsics.areEqual("lynxview", Uri.parse(feedPlayableUrl).getHost()) && awemeRawAdLIZIZ2.isFeedPlayable()) {
                        PreloadAdWebHelper preloadAdWebHelper = PreloadAdWebHelper.LIZ;
                        String channelName = awemeRawAdLIZIZ2.getChannelName();
                        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                        if (iAdLandPagePreloadServiceLJIILL != null) {
                            strLJIILJJIL3 = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("playable");
                        } else {
                            strLJIILJJIL3 = null;
                        }
                        PreloadAdWebHelper.LIZIZ(channelName, strLJIILJJIL3, "playable");
                        String channelName2 = awemeRawAdLIZIZ2.getChannelName();
                        if (channelName2 != null && awemeRawAdLIZIZ2.isFeedPlayable()) {
                            ConcurrentHashMap<String, C1569430qpm> concurrentHashMap = PreloadAdWebHelper.LIZLLL;
                            FeedPlayableModel feedPlayable2 = awemeRawAdLIZIZ2.getFeedPlayable();
                            if (feedPlayable2 != null) {
                                feedPlayableUrl3 = feedPlayable2.getFeedPlayableUrl();
                            } else {
                                feedPlayableUrl3 = null;
                            }
                            concurrentHashMap.put(channelName2, new C1569430qpm(awemeRawAdLIZIZ2.getCreativeId(), false, feedPlayableUrl3, awemeRawAdLIZIZ2.getLogExtra()));
                        }
                    } else if (awemeRawAdLIZIZ2.isInteractiveVideo()) {
                        PreloadAdWebHelper preloadAdWebHelper2 = PreloadAdWebHelper.LIZ;
                        String channelName3 = awemeRawAdLIZIZ2.getChannelName();
                        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL2 = AdLandPagePreloadServiceImpl.LJIILL();
                        if (iAdLandPagePreloadServiceLJIILL2 != null) {
                            strLJIILJJIL2 = iAdLandPagePreloadServiceLJIILL2.LJIILJJIL("playable");
                        } else {
                            strLJIILJJIL2 = null;
                        }
                        PreloadAdWebHelper.LIZIZ(channelName3, strLJIILJJIL2, "playable");
                        String channelName4 = awemeRawAdLIZIZ2.getChannelName();
                        if (channelName4 != null) {
                            ConcurrentHashMap<String, C1569430qpm> concurrentHashMap2 = PreloadAdWebHelper.LIZLLL;
                            FeedPlayableModel feedPlayable3 = awemeRawAdLIZIZ2.getFeedPlayable();
                            if (feedPlayable3 != null) {
                                feedPlayableUrl2 = feedPlayable3.getFeedPlayableUrl();
                            } else {
                                feedPlayableUrl2 = null;
                            }
                            concurrentHashMap2.put(channelName4, new C1569430qpm(awemeRawAdLIZIZ2.getCreativeId(), true, feedPlayableUrl2, awemeRawAdLIZIZ2.getLogExtra()));
                        }
                    } else {
                        PreloadAdWebHelper preloadAdWebHelper3 = PreloadAdWebHelper.LIZ;
                        NativeSiteConfig nativeSiteConfig = awemeRawAdLIZIZ2.getNativeSiteConfig();
                        if (nativeSiteConfig != null && (lynxScheme = nativeSiteConfig.getLynxScheme()) != null) {
                            str2 = lynxScheme;
                        }
                        Uri uri = Uri.parse(str2);
                        if (uri.isHierarchical()) {
                            queryParameter = uri.getQueryParameter("is_playable");
                        } else {
                            queryParameter = null;
                        }
                        if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                            str = "playable";
                        } else {
                            str = "lynx_feed";
                        }
                        NativeSiteConfig nativeSiteConfig2 = awemeRawAdLIZIZ2.getNativeSiteConfig();
                        if (nativeSiteConfig2 != null && (geckoChannel = nativeSiteConfig2.getGeckoChannel()) != null) {
                            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL3 = AdLandPagePreloadServiceImpl.LJIILL();
                            if (iAdLandPagePreloadServiceLJIILL3 != null) {
                                strLJIILJJIL = iAdLandPagePreloadServiceLJIILL3.LJIILJJIL(str);
                            } else {
                                strLJIILJJIL = null;
                            }
                            InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
                            if (interfaceC1545710qDWLIZIZ != null) {
                                interfaceC1545710qDWLIZIZ.LIZLLL(strLJIILJJIL, str, geckoChannel);
                            }
                        }
                    }
                } else {
                    PreloadAdWebHelper preloadAdWebHelper4 = PreloadAdWebHelper.LIZ;
                    int preloadWeb = awemeRawAdLIZIZ2.getPreloadWeb();
                    if (preloadWeb != 13) {
                        if (preloadWeb == 14) {
                            PreloadAdWebHelper.LJIIJJI(awemeRawAdLIZIZ2, awemeRawAdLIZIZ2.getChannelName(), "clue");
                        }
                    } else {
                        PreloadAdWebHelper.LJIIJJI(awemeRawAdLIZIZ2, awemeRawAdLIZIZ2.getChannelName(), "lynx_splash");
                    }
                }
                PreloadAdWebHelper preloadAdWebHelper5 = PreloadAdWebHelper.LIZ;
                FeedAdPreloadData feedAdPreloadData = awemeRawAdLIZIZ2.getFeedAdPreloadData();
                if (feedAdPreloadData != null) {
                    channelNames = feedAdPreloadData.getChannelNames();
                } else {
                    channelNames = null;
                }
                PreloadAdWebHelper.LJIIIZ("playable", awemeRawAdLIZIZ2.getCreativeId(), awemeRawAdLIZIZ2.getLogExtra(), channelNames);
                if (awemeRawAdLIZIZ2.canUseTetrisThirdSiteAutofill()) {
                    PreloadAdWebHelper.LJIIJJI(awemeRawAdLIZIZ2, "tetris_third_site_autofill", "clue");
                }
                FeedAdPreloadData feedAdPreloadData2 = awemeRawAdLIZIZ2.getFeedAdPreloadData();
                if (feedAdPreloadData2 != null) {
                    awemeChannelNames = feedAdPreloadData2.getAwemeChannelNames();
                } else {
                    awemeChannelNames = null;
                }
                PreloadAdWebHelper.LJIIIZ("lynx_splash", awemeRawAdLIZIZ2.getCreativeId(), awemeRawAdLIZIZ2.getLogExtra(), awemeChannelNames);
                C20123713ho.LIZ.getClass();
                C20123713ho.LIZ(aweme2, true, null);
            }
            if (AnchorChannelPreloadExp.getEnable()) {
                PreloadAdWebHelper preloadAdWebHelper6 = PreloadAdWebHelper.LIZ;
                if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
                    openUrl = anchorInfo.getOpenUrl();
                } else {
                    openUrl = null;
                    if (aweme2 == null) {
                        awemeRawAdLIZIZ = null;
                    }
                    preloadAdWebHelper6.LJIIIIZZ(awemeRawAdLIZIZ, openUrl);
                }
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                preloadAdWebHelper6.LJIIIIZZ(awemeRawAdLIZIZ, openUrl);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS418S0100000_31 aCallableS418S0100000_31) throws Throwable {
        C1549160qJ5 c1549160qJ5;
        long jLongValue;
        String value;
        Long longOrNull;
        PassBackWebInfoBusiness passBackWebInfoBusiness = (PassBackWebInfoBusiness) aCallableS418S0100000_31.l0;
        ISchemaModel kitModel = passBackWebInfoBusiness.LIZ.getKitModel();
        String strEncodeToString = null;
        if ((kitModel instanceof C1549160qJ5) && (c1549160qJ5 = (C1549160qJ5) kitModel) != null && !passBackWebInfoBusiness.LJIIJ().isEmpty()) {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            for (Map.Entry<String, String> entry : passBackWebInfoBusiness.LJIIJ().entrySet()) {
                String key = entry.getKey();
                String value2 = entry.getValue();
                JsonObject jsonObject2 = new JsonObject();
                String strDecode = URLDecoder.decode(key, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
                jsonObject2.addProperty("url", strDecode);
                String strDecode2 = URLDecoder.decode(value2, "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strDecode2, "decode(...)");
                jsonObject2.addProperty("html", strDecode2);
                Map map = (Map) ((Map) passBackWebInfoBusiness.LIZLLL.getValue()).get(Md5Utils.hexDigest(strDecode));
                if (map != null && !map.isEmpty()) {
                    JsonObject jsonObject3 = new JsonObject();
                    for (Map.Entry entry2 : map.entrySet()) {
                        jsonObject3.addProperty((String) entry2.getKey(), (String) entry2.getValue());
                    }
                    jsonObject2.add("headers", jsonObject3);
                }
                jsonArray.add(jsonObject2);
            }
            jsonObject.add("pages", jsonArray);
            jsonObject.addProperty("ad_id", c1549160qJ5.LJJJJIZL.getValue());
            try {
                value = c1549160qJ5.LJJLIL.getValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.pas3", "upwei", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (value != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(value)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            jsonObject.addProperty("cid", Long.valueOf(jLongValue));
            jsonObject.addProperty("log_extra", c1549160qJ5.LJJLIIIJL.getValue());
            jsonObject.addProperty("timestamp", Long.valueOf(new Date().getTime()));
            jsonObject.addProperty("network_type", Integer.valueOf(NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext()).getValue()));
            jsonObject.add("location", null);
            try {
                byte[] bArrLIZ = C444230HNi.LIZ(jsonObject.toString());
                if (bArrLIZ != null) {
                    CharSequence charSequenceSubSequence = "PodsmmNttCSojTyx".subSequence(0, 4);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mmNttCSojTyx");
                    sb.append((Object) charSequenceSubSequence);
                    byte[] bytes = StringBuilderCache.release(sb).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
                    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS7Padding");
                    cipher.init(1, secretKeySpec);
                    byte[] bArrDoFinal = cipher.doFinal(bArrLIZ);
                    if (bArrDoFinal != null) {
                        strEncodeToString = Base64.encodeToString(bArrDoFinal, 0);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.bu.pas5", "pac2d", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (!TextUtils.isEmpty(strEncodeToString)) {
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty(MiPushMessage.KEY_CONTENT, strEncodeToString);
                Object value3 = passBackWebInfoBusiness.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((PassBackApi) value3).executePost(passBackWebInfoBusiness.LJII, jsonObject4).enqueue(new Callback<String>() { // from class: X.02SQ
                    @Override // com.bytedance.retrofit2.Callback
                    public final void onFailure(Call<String> call, Throwable th) {
                    }

                    @Override // com.bytedance.retrofit2.Callback
                    public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                    }
                });
                passBackWebInfoBusiness.LJIIJ().clear();
                ((Map) passBackWebInfoBusiness.LIZLLL.getValue()).clear();
                C444230HNi.LIZ.addAndGet(1);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df A[PHI: r4
      0x00df: PHI (r4v5 X.0p2F) = (r4v3 X.0p2F), (r4v8 X.0p2F) binds: [B:27:0x0096, B:18:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$25(Y.ACallableS418S0100000_31 r8) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS418S0100000_31.call$25(Y.ACallableS418S0100000_31):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x009b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00af A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$26(Y.ACallableS418S0100000_31 r26) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS418S0100000_31.call$26(Y.ACallableS418S0100000_31):java.lang.Object");
    }

    public static final Object call$8(ACallableS418S0100000_31 aCallableS418S0100000_31) throws JSONException {
        C1526980pjJ c1526980pjJ;
        AtomicBoolean atomicBoolean;
        long jLongValue;
        double dDoubleValue;
        DefaultBulletMonitorCallback defaultBulletMonitorCallback = (DefaultBulletMonitorCallback) aCallableS418S0100000_31.l0;
        C1526990pjK c1526990pjK = defaultBulletMonitorCallback.p;
        BulletContext context = defaultBulletMonitorCallback.LIZJ();
        c1526990pjK.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject jSONObject = context.getMonitorContext().LIZLLL;
        Object obj = context.getContainerContext().LJIIJ;
        if ((obj instanceof C1526980pjJ) && (c1526980pjJ = (C1526980pjJ) obj) != null && (atomicBoolean = c1526980pjJ.LIZJ) != null && atomicBoolean.get()) {
            JSONObject jSONObject2 = new JSONObject();
            c1526980pjJ.getClass();
            Long l = c1526980pjJ.LIZIZ.get("memory_warning");
            if (l != null && l.longValue() != -1) {
                jSONObject2.put("stack_on_memory_warning", c1526980pjJ.LJ);
            }
            JSONObject jSONObject3 = new JSONObject();
            for (String key : c1526980pjJ.LIZ.keySet()) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Double d = c1526980pjJ.LIZ.get(key);
                if (d == null) {
                    dDoubleValue = -1.0d;
                } else {
                    dDoubleValue = d.doubleValue();
                }
                jSONObject3.put(key, dDoubleValue);
            }
            JSONObject jSONObject4 = new JSONObject();
            for (String key2 : c1526980pjJ.LIZIZ.keySet()) {
                Intrinsics.checkNotNullExpressionValue(key2, "key");
                Long l2 = c1526980pjJ.LIZIZ.get(key2);
                if (l2 == null) {
                    jLongValue = -1;
                } else {
                    jLongValue = l2.longValue();
                }
                jSONObject4.put(key2, jLongValue);
            }
            context.getMonitorCallback().LJIIJJI("bdx_monitor_memory", jSONObject2, jSONObject4);
            context.getMonitorCallback().LJIIJJI("bdx_monitor_cpu", jSONObject2, jSONObject3);
            if (c1526990pjK.LIZIZ.getPageIdentifier() == null) {
                c1526990pjK.LIZIZ.setPageIdentifier(context.getUriIdentifier());
            }
            JSONObject category = c1526990pjK.LIZIZ.getCategory();
            if (category != null) {
                C823300WBh.LIZIZ(category, jSONObject);
            }
            ServiceCenter.Companion companion = ServiceCenter.Companion;
            IServiceCenter iServiceCenterInstance = companion.instance();
            String bid = context.getBid();
            String str = "default_bid";
            if (bid == null) {
                bid = "default_bid";
            }
            IMonitorReportService iMonitorReportService = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
            if (iMonitorReportService != null) {
                iMonitorReportService.report(c1526990pjK.LIZIZ);
            }
            if (c1526990pjK.LIZ.getPageIdentifier() == null) {
                c1526990pjK.LIZ.setPageIdentifier(context.getUriIdentifier());
            }
            JSONObject category2 = c1526990pjK.LIZ.getCategory();
            if (category2 != null) {
                C823300WBh.LIZIZ(category2, jSONObject);
            }
            IServiceCenter iServiceCenterInstance2 = companion.instance();
            String bid2 = context.getBid();
            if (bid2 != null) {
                str = bid2;
            }
            IMonitorReportService iMonitorReportService2 = (IMonitorReportService) iServiceCenterInstance2.get(str, IMonitorReportService.class);
            if (iMonitorReportService2 != null) {
                iMonitorReportService2.report(c1526990pjK.LIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS418S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS418S0100000_31(List list, List<C1569400qpj> list2) {
        this.$t = list2;
        switch (list2) {
            case null:
            case 11:
            case 21:
            case MotionEventCompat.AXIS_TILT /* 25 */:
                this.l0 = list;
                break;
            default:
                this.l0 = list;
                break;
        }
    }
}
