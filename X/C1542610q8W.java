package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.api.INativeStorage;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bullet.BulletHostProxy;
import com.ss.android.ugc.aweme.bullet.api.IBulletHostProxy;
import com.ss.android.ugc.aweme.bullet.experiments.GlobalPropsCacheOptimize;
import com.ss.android.ugc.aweme.bullet.experiments.RemoveDouyinScreenInfoParams;
import com.ss.android.ugc.aweme.bullet.initialize.CommonPropsService;
import com.ss.android.ugc.aweme.bullet.initialize.ICommonPropsService;
import com.ss.android.ugc.aweme.bullet.utils.AbiHelper;
import com.ss.android.ugc.aweme.bullet.utils.JsonExtKt;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0q8W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542610q8W {
    public static final C1542610q8W LIZ = new C1542610q8W();
    public static final int LIZIZ = 100;
    public static final boolean LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        LIZJ = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public static Map LIZIZ(Uri uri) {
        String queryParameterSafely;
        List<String> listSplit$default = null;
        if (uri != null && (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "storage_keys")) != null) {
            String strDecode = Uri.decode(queryParameterSafely);
            Intrinsics.checkNotNullExpressionValue(strDecode, "decode(...)");
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        }
        INativeStorage iNativeStorageProviderNativeStorage = NativeProviderFactory.providerNativeStorage(AppContextManager.INSTANCE.getApplicationContext());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listSplit$default != null) {
            for (String str : listSplit$default) {
                Object storageItem = iNativeStorageProviderNativeStorage.getStorageItem(str);
                if (storageItem != null) {
                    linkedHashMap.put(str, storageItem);
                }
            }
        }
        return linkedHashMap;
    }

    public static Map LIZ(ContextProviderFactory providerFactory) throws Resources.NotFoundException {
        Activity activity;
        Uri uri;
        Context applicationContext;
        boolean z;
        int iMin;
        int iMax;
        int iMax2;
        int iMax3;
        int iPx2dip;
        String sdkVersion;
        InterfaceC373400Edj interfaceC373400Edj;
        Map<String, Object> mapOD;
        String string;
        int i;
        int dimensionPixelSize;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Context context = (Context) providerFactory.provideInstance(Context.class);
        IBulletActivityWrapper iBulletActivityWrapper = (IBulletActivityWrapper) providerFactory.provideInstance(IBulletActivityWrapper.class);
        Uri processingUri = null;
        if (iBulletActivityWrapper == null || (activity = iBulletActivityWrapper.getActivity()) == null) {
            if (context != null && (context instanceof Activity)) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
        }
        IBulletContainer iBulletContainer = (IBulletContainer) providerFactory.provideInstance(IBulletContainer.class);
        if ((iBulletContainer == null || (processingUri = iBulletContainer.getProcessingUri()) == null) && (uri = (Uri) providerFactory.provideInstance(Uri.class)) != null) {
            processingUri = Uri.parse(uri.getQueryParameter("url"));
        }
        if (activity != null) {
            applicationContext = activity;
        } else if (context == null) {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        } else {
            applicationContext = context;
        }
        UIUtils uIUtils = UIUtils.INSTANCE;
        uIUtils.setCacheScale(applicationContext.getResources().getDisplayMetrics().density);
        int iPx2dip2 = uIUtils.px2dip(applicationContext, ScreenUtils.getStatusBarHeight());
        if (applicationContext.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        int iPx2dip3 = uIUtils.px2dip(applicationContext, ScreenUtils.getScreenWidth(applicationContext));
        int iPx2dip4 = uIUtils.px2dip(applicationContext, ScreenUtils.getScreenHeight(applicationContext));
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            iMin = Math.max(iPx2dip3, iPx2dip4);
            iMax = Math.min(iPx2dip3, iPx2dip4);
        } else {
            iMin = Math.min(iPx2dip3, iPx2dip4);
            iMax = Math.max(iPx2dip3, iPx2dip4);
        }
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Rect());
            int iPx2dip5 = uIUtils.px2dip(applicationContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getHeight());
            iPx2dip = uIUtils.px2dip(applicationContext, r6.height());
            int iPx2dip6 = uIUtils.px2dip(applicationContext, r6.top);
            int iPx2dip7 = uIUtils.px2dip(applicationContext, r6.bottom);
            if (iPx2dip6 < iPx2dip2) {
                iPx2dip -= iPx2dip2;
            }
            if (iPx2dip5 == 0 && iPx2dip6 == 0) {
                iPx2dip7 += iPx2dip2;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getBottom() - r6.bottom > LIZIZ * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getResources().getDisplayMetrics().density) {
                LIZ.getClass();
                if (context != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "navigation_bar_height", "dimen", "android")) > 0) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                } else {
                    dimensionPixelSize = 0;
                }
                iMax2 = uIUtils.px2dip(applicationContext, dimensionPixelSize);
                i = 0;
            } else {
                i = 0;
                iMax2 = Math.max(iMax - iPx2dip7, 0);
            }
            iMax3 = Math.max((iMax - iMax2) - iPx2dip2, i);
        } else {
            iMax2 = 0;
            iMax3 = 0;
            iPx2dip = 0;
        }
        ILynxKitService iLynxKitService = (ILynxKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
        String str = "";
        if (iLynxKitService == null) {
            sdkVersion = "";
        } else {
            sdkVersion = iLynxKitService.getSdkVersion();
        }
        uIUtils.setEnableCacheScale(false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!((Boolean) RemoveDouyinScreenInfoParams.LIZ.getValue()).booleanValue()) {
            linkedHashMap.put("screenWidth", Integer.valueOf(iMin));
            linkedHashMap.put("screenHeight", Integer.valueOf(iMax));
            linkedHashMap.put("statusBarHeight", Integer.valueOf(iPx2dip2));
        }
        linkedHashMap.put("topHeight", Integer.valueOf(iPx2dip2));
        linkedHashMap.put("contentHeight", Integer.valueOf(iMax3));
        linkedHashMap.put("bottomHeight", Integer.valueOf(iMax2));
        linkedHashMap.put("safeAreaHeight", Integer.valueOf(iPx2dip));
        if (!((Boolean) GlobalPropsCacheOptimize.LIZ.getValue()).booleanValue()) {
            linkedHashMap.put("os", "android");
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
            linkedHashMap.put("osVersion", RELEASE);
            String MODEL = Build.MODEL;
            Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
            linkedHashMap.put("deviceType", MODEL);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        linkedHashMap.put("channel", appContextManager.getChannel());
        linkedHashMap.put("aid", Integer.valueOf(appContextManager.getAppId()));
        linkedHashMap.put("appName", appContextManager.getAppName());
        linkedHashMap.put("appVersion", appContextManager.getBussinessVersionName());
        linkedHashMap.put("updateVersionCode", String.valueOf(appContextManager.getUpdateVersionCode()));
        String strCurrentSkinName = TiktokSkinHelper.currentSkinName();
        Intrinsics.checkNotNullExpressionValue(strCurrentSkinName, "currentSkinName(...)");
        linkedHashMap.put("appTheme", strCurrentSkinName);
        String currentRegionCode = RegionHelper.getCurrentRegionCode();
        Intrinsics.checkNotNullExpressionValue(currentRegionCode, "getCurrentRegionCode(...)");
        linkedHashMap.put("region", currentRegionCode);
        String language = LocaleBusinessUtils.getCurrentSystemLocale().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        linkedHashMap.put("lang", language);
        Locale currentLocale = LocaleBusinessUtils.getCurrentLocale();
        String language2 = currentLocale.getLanguage();
        Intrinsics.checkNotNullExpressionValue(language2, "getLanguage(...)");
        linkedHashMap.put("appLang", language2);
        String string2 = currentLocale.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        linkedHashMap.put("language", string2);
        linkedHashMap.put("appLanguage", "zh-Hans");
        String serverDeviceId = TeaAgent.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "";
        }
        linkedHashMap.put("deviceId", serverDeviceId);
        linkedHashMap.put("isPad", Integer.valueOf(PadCommonServiceImpl.LIZJ().isPad() ? 1 : 0));
        linkedHashMap.put("lynxSdkVersion", sdkVersion);
        ICommonPropsService iCommonPropsService = (ICommonPropsService) CommonPropsService.LIZ.getValue();
        if (iCommonPropsService != null) {
            iCommonPropsService.setJsbProxy(linkedHashMap);
        }
        if (boolValueOf != null) {
            linkedHashMap.put("isLandscape", Integer.valueOf(boolValueOf.booleanValue() ? 1 : 0));
        }
        if (processingUri != null) {
            LIZ.getClass();
            if (Intrinsics.areEqual(SchemaUtilsKt.getQueryParameterSafely(processingUri, "need_abi_32"), ProfileManager.VERSION)) {
                linkedHashMap.put("is32", Boolean.valueOf(AbiHelper.is32()));
            }
        }
        Float fLIZ = C555301zI.LIZ();
        if (fLIZ != null) {
            linkedHashMap.put("deviceScore", Float.valueOf(fLIZ.floatValue()));
        }
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            linkedHashMap.put("isLogin", Integer.valueOf(iAccountUserServiceUserService.isLogin() ? 1 : 0));
            linkedHashMap.put("account", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("passport_enterprise_user_type", Integer.valueOf(iAccountUserServiceUserService.getEnterpriseUserType(iAccountUserServiceUserService.getCurUserId())))));
        }
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null) {
            FontMode fontMode = iLargeFontModeServiceLIZ.getFontMode();
            linkedHashMap.put("font_scale", Float.valueOf(fontMode.getFontScale()));
            linkedHashMap.put("fontScale", Float.valueOf(fontMode.getFontScale()));
            linkedHashMap.put("viewZoom", Float.valueOf(fontMode.getViewZoom()));
        }
        IBulletHostProxy iBulletHostProxyLIZ = BulletHostProxy.LIZ();
        if (iBulletHostProxyLIZ != null) {
            if (processingUri != null && (string = processingUri.toString()) != null) {
                str = string;
            }
            JSONObject allABValues = iBulletHostProxyLIZ.getAllABValues(str);
            if (allABValues != null) {
                linkedHashMap.put("abParams", JsonExtKt.toMap(allABValues));
            }
        }
        IContextProvider provider = providerFactory.getProvider(InterfaceC373400Edj.class);
        if (provider != null && (interfaceC373400Edj = (InterfaceC373400Edj) provider.provideInstance()) != null && (mapOD = interfaceC373400Edj.OD()) != null) {
            for (Map.Entry<String, Object> entry : mapOD.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LIZ.getClass();
        linkedHashMap.put("storageValues", LIZIZ(processingUri));
        LIZLLL(processingUri, linkedHashMap);
        if (LIZJ) {
            linkedHashMap.put("lifesdk_app_id", "505741");
        }
        return linkedHashMap;
    }

    public static String LIZJ(String str, String str2) {
        if (str == null) {
            return null;
        }
        try {
            return new JSONObject(str).optString(str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def17", "gvasub", "java/lang/Throwable", ProfileManager.VERSION);
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getValueSub onException:");
            sb.append(th.getMessage());
            bulletLogger.onLog(StringBuilderCache.release(sb), LogLevel.I);
            return null;
        }
    }

    public static void LIZLLL(Uri uri, Map map) {
        String strSafeGetQueryParameter;
        Intrinsics.checkNotNullParameter(map, "map");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        String strLIZJ = null;
        if (uri == null) {
            strSafeGetQueryParameter = null;
        } else {
            try {
                strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "settings_key");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.ini1.def17", "seappset1", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setAppSettings onException = ");
                sb.append(th.getMessage());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setAppSettings queryKey = ");
        sb2.append(strSafeGetQueryParameter);
        bulletLogger.printLog(StringBuilderCache.release(sb2), LogLevel.I, "");
        if (strSafeGetQueryParameter != null && strSafeGetQueryParameter.length() > 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSafeGetQueryParameter, new String[]{"."}, false, 0, 6, (Object) null);
            Object valueByKey = ConfigCenter.getInstance().getValueByKey((String) listSplit$default.get(0));
            if (valueByKey != null) {
                strLIZJ = valueByKey.toString();
            }
            int size = listSplit$default.size();
            for (int i = 1; i < size && ((CharSequence) listSplit$default.get(i)).length() != 0; i++) {
                strLIZJ = LIZJ(strLIZJ, (String) listSplit$default.get(i));
            }
            if (strLIZJ != null) {
                map.put("appSettingsValue", strLIZJ);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setAppSettings result = ");
            sb3.append(((LinkedHashMap) map).get("appSettingsValue"));
            bulletLogger.printLog(StringBuilderCache.release(sb3), LogLevel.I, "");
        }
    }
}
