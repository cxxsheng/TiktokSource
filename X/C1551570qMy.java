package X;

import O.O;
import Y.ACListenerS569S0100000_51;
import Y.ACallableS109S0200000_12;
import Y.ACallableS119S0200000_24;
import Y.AContinuationS663S0100000_12;
import Y.AContinuationS676S0100000_28;
import Y.AObjectS192S0200000_24;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ug.UGClipboardKevaUtil;
import com.bytedance.android.ug.UGClipboardUtils;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.learning.api.ILearningService;
import com.bytedance.ies.ugc.aweme.learning.service.LearningServiceDouyinImpl;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.PermissionGroup;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.depend.IHostEventDepend;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bridge.IMusicBridgeService;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commerce.OfflineInfo;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchors.api.AnchorServiceProvider;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.discover.ui.GetABTest;
import com.ss.android.ugc.aweme.dsp.bridge.MusicBridgeService;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.favorites.api.UserFavoritesApi;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.DownloadOfficeFileMethod;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.fe.method.LoadFeedsFlowMethod;
import com.ss.android.ugc.aweme.fe.method.LoadFeedsMethod;
import com.ss.android.ugc.aweme.fe.method.ShareMethod;
import com.ss.android.ugc.aweme.fe.method.commerce.OpenECommerceLegalModalMethod;
import com.ss.android.ugc.aweme.fe.method.commerce.OpenPublishMethod;
import com.ss.android.ugc.aweme.fe.method.commerce.VideoPublishMethod;
import com.ss.android.ugc.aweme.fe.method.douplus.DouplusShowResultMethod;
import com.ss.android.ugc.aweme.feelgood.serviceimpl.FeelGoodServiceImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.miniapp.entrance.BizType;
import com.ss.android.ugc.aweme.miniapp.entrance.MiniAppPluginSelector;
import com.ss.android.ugc.aweme.miniapp.entrance.PluginType;
import com.ss.android.ugc.aweme.miniapp_api.MiniAppManager;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.music.api.MusicDetailApi;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.event.MeiweiOrderEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdHostService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdHostService;
import com.ss.android.ugc.aweme.sdk.IWalletService;
import com.ss.android.ugc.aweme.sdk.WalletService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.specact.pendant.manager.GlobalAcViewModelImpl;
import com.ss.android.ugc.aweme.tc21.ShareTC21ServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.android.ugc.aweme.web.AmeJsMessageHandlerServiceImpl;
import com.ss.android.ugc.aweme.web.IAmeJsMessageHandlerService;
import com.ss.android.ugc.aweme.web.jsbridge.OpenPhoneAreaMethod;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XBridgeServiceInitializer;
import com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0qMy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551570qMy extends AbstractC1546500qEn implements InterfaceC1551920qNX {
    public final IAmeJsMessageHandlerService a;
    public C2195521ApX b;
    public C1348240l51 c;
    public C1349560l79 d;
    public final C1552040qNj e;
    public C1555040qSZ f;

    @Override // X.AbstractC1546500qEn
    public final void LIZ() {
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final void registerJavaMethod(final DMTJsBridge dMTJsBridge, C1546420qEf c1546420qEf) {
        ILearningService iLearningServiceLIZ;
        IMusicBridgeService musicBridgeService;
        Map<String, IJavaMethod> mapProvideIJavaMethods;
        Map<String, IJavaMethod> mapBuildJavaMethods;
        Map<String, Object> crossBridgeMethod;
        Map<String, Object> hostBridgeMethods;
        IAmeJsMessageHandlerService iAmeJsMessageHandlerService = this.a;
        if (iAmeJsMessageHandlerService != null) {
            iAmeJsMessageHandlerService.registerJavaMethod(dMTJsBridge, this.mContextRef);
        }
        final IESJsBridge iesJsBridge = dMTJsBridge.getIesJsBridge();
        Pair<String, IJavaMethod> pairCreateOpenAdRouterMethod = AdCardServiceImpl.LIZ().createOpenAdRouterMethod(dMTJsBridge, iesJsBridge, c1546420qEf);
        BaseCommonJavaMethod baseCommonJavaMethod = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0VpQ
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                int iHashCode;
                WebView webView;
                WebView webView2;
                if (this.mJsBridge != null) {
                    String strOptString = null;
                    int iHashCode2 = 0;
                    if (jSONObject != null) {
                        String strOptString2 = jSONObject.optString("reactId");
                        String strOptString3 = jSONObject.optString("close_container");
                        if (strOptString2 != null && strOptString2.length() != 0) {
                            if (TextUtils.equals(ProfileManager.VERSION, strOptString3)) {
                                EventBusWrapper.post(new Object(strOptString2) { // from class: X.02up
                                    public final String LIZ;

                                    public final int hashCode() {
                                        return Objects.hash(this.LIZ);
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("CloseWebContainerEvent:%s", this.LIZ);
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(strOptString2, "webViewHashCode");
                                        this.LIZ = strOptString2;
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (!(obj instanceof C782402up)) {
                                            return false;
                                        }
                                        return CheckNpe.checkEqual(new Object[]{((C782402up) obj).LIZ}, new Object[]{this.LIZ});
                                    }
                                });
                                return;
                            } else {
                                EventBusWrapper.post(new C470460IQf(strOptString2));
                                return;
                            }
                        }
                    }
                    if (this.mContextRef != null) {
                        Context actContext = getActContext();
                        if (actContext instanceof Activity) {
                            Activity activity = (Activity) actContext;
                            if (!activity.isFinishing()) {
                                if (jSONObject != null) {
                                    strOptString = jSONObject.optString("live_douplus_halfscreen_dialog");
                                }
                                if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
                                    EventBusWrapper.post(new C19862012gh("user_close"));
                                    return;
                                }
                                if (actContext instanceof AppMonitor.IHomeActivity) {
                                    IESJsBridge iESJsBridge = this.mJsBridge;
                                    if (iESJsBridge != null && (webView2 = iESJsBridge.getWebView()) != null) {
                                        iHashCode = webView2.hashCode();
                                    } else {
                                        iHashCode = 0;
                                    }
                                    EventBusWrapper.post(new C0US5(iHashCode));
                                    IESJsBridge iESJsBridge2 = this.mJsBridge;
                                    if (iESJsBridge2 != null && (webView = iESJsBridge2.getWebView()) != null) {
                                        iHashCode2 = webView.hashCode();
                                    }
                                    EventBusWrapper.post(new C813820VpR(iHashCode2));
                                    return;
                                }
                                activity.finish();
                                return;
                            }
                        }
                        EventBusWrapper.post(new C19862012gh("user_close"));
                    }
                }
            }
        };
        baseCommonJavaMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("close", baseCommonJavaMethod);
        BaseCommonJavaMethod baseCommonJavaMethod2 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0Kqp
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException, NumberFormatException {
                String uniqueId;
                String bindPhone;
                String secUid;
                long j;
                String strValueOf;
                EnterpriseUserInfo enterpriseUserInfo;
                JSONObject jSONObject2 = new JSONObject();
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                User curUser = AccountProxyService.userService().getCurUser();
                boolean z = false;
                String str = "";
                if (curUser == null || !AccountProxyService.userService().isLogin()) {
                    uniqueId = "";
                    bindPhone = "";
                    secUid = "";
                    j = -1;
                    strValueOf = "";
                } else {
                    j = Long.parseLong(AccountProxyService.userService().getCurUserId());
                    String nickname = curUser.getNickname();
                    if (nickname != null) {
                        str = nickname;
                    }
                    if (TextUtils.isEmpty(curUser.getUniqueId())) {
                        uniqueId = curUser.getShortId();
                    } else {
                        uniqueId = curUser.getUniqueId();
                    }
                    bindPhone = curUser.getBindPhone();
                    secUid = curUser.getSecUid();
                    UrlModel avatarMedium = curUser.getAvatarMedium();
                    if (avatarMedium != null && avatarMedium.getUrlList() != null) {
                        List<String> urlList = avatarMedium.getUrlList();
                        Intrinsics.checkNotNull(urlList);
                        if (!urlList.isEmpty()) {
                            List<String> urlList2 = avatarMedium.getUrlList();
                            Intrinsics.checkNotNull(urlList2);
                            jSONObject2.put("avatar_url", urlList2.get(0));
                        }
                    }
                    strValueOf = String.valueOf(AppContextManager.INSTANCE.getAppId());
                    ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(AFLambdaS365S0000000_12.get$arr$(264)).onSuccess(new ALambdaS888S0100000_4(booleanRef, 194));
                    z = true;
                }
                jSONObject2.put("is_login", z);
                jSONObject2.put("success", z);
                jSONObject2.put("user_id", String.valueOf(j));
                jSONObject2.put("nickname", str);
                jSONObject2.put("unique_id", uniqueId);
                jSONObject2.put("bind_phone", bindPhone);
                jSONObject2.put("code", 1);
                jSONObject2.put("sec_user_id", secUid);
                jSONObject2.put("isSupportMV", booleanRef.element);
                jSONObject2.put(Constants.APP_ID, strValueOf);
                if (curUser != null) {
                    enterpriseUserInfo = curUser.getEnterpriseUserInfo();
                } else {
                    enterpriseUserInfo = null;
                }
                jSONObject2.put("enterprise_user_info", GsonUtil.toJson(enterpriseUserInfo));
                if (iReturn != null) {
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod2.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("userInfo", baseCommonJavaMethod2);
        BaseCommonJavaMethod baseCommonJavaMethod3 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0KhW
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("enable");
                } else {
                    strOptString = null;
                }
                try {
                    Context context = this.mContextRef.get();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    Activity activity = (Activity) context;
                    C853490XTk.LIZIZ(activity, activity.getWindow(), TextUtils.equals(strOptString, "true"));
                    if (iReturn != null) {
                        iReturn.onSuccess(new JsonObject());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.dar", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(0, "");
                    }
                }
            }
        };
        baseCommonJavaMethod3.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("darkMode", baseCommonJavaMethod3);
        C1551950qNa c1551950qNa = new C1551950qNa(iesJsBridge);
        c1551950qNa.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("updateAppVersion", c1551950qNa);
        BaseCommonJavaMethod baseCommonJavaMethod4 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.16X5
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                int i;
                UrlModel urlModel;
                boolean z = false;
                if (jSONObject != null) {
                    int iOptInt = jSONObject.optInt("type");
                    String strOptString = jSONObject.optString("anchor_title");
                    String strOptString2 = jSONObject.optString("anchor_icon");
                    String strOptString3 = jSONObject.optString(MiPushMessage.KEY_CONTENT);
                    String strOptString4 = jSONObject.optString("anchor_id");
                    int iOptInt2 = jSONObject.optInt("source_type", 1);
                    Map<String, String> mapLIZIZ = C0WC5.LIZIZ(jSONObject);
                    Map<String, String> mapLIZJ = C0WC5.LIZJ(jSONObject);
                    Map<String, String> mapLIZ = C0WC5.LIZ("life_publish_finish_params", jSONObject);
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() > 0) {
                        urlModel = new UrlModel();
                        urlModel.setUrlList(new ArrayList());
                        List<String> urlList = urlModel.getUrlList();
                        if (urlList != null) {
                            urlList.add(strOptString2);
                        }
                    } else {
                        urlModel = null;
                    }
                    Intrinsics.checkNotNull(strOptString3);
                    AnchorTransData anchorTransData = new AnchorTransData("user_click", iOptInt, strOptString3, strOptString, "", Integer.valueOf(iOptInt2), strOptString4, urlModel, mapLIZIZ);
                    anchorTransData.setFinishEventParams(mapLIZ);
                    if (iOptInt == AnchorBusinessType.POI_TRADE_GOODS_ANCHOR.getTYPE()) {
                        anchorTransData.setEventParams(C0WC5.LIZ("life_add_anchor_mob_params", jSONObject));
                    }
                    if (iOptInt == AnchorBusinessType.KESONG_SHOOT_POSITION_ANCHOR.getTYPE()) {
                        anchorTransData.setEventParams(mapLIZJ);
                    }
                    EventBusWrapper.post(new C16YH(anchorTransData));
                    EventBusWrapper.post(new C16X7());
                    z = true;
                }
                if (iReturn != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (z) {
                        i = 1;
                    } else {
                        i = -1;
                    }
                    jSONObject2.put("code", i);
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod4.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("addAnchor", baseCommonJavaMethod4);
        BaseCommonJavaMethod baseCommonJavaMethod5 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0cqh
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                int i = 1;
                boolean z = false;
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("enter_from");
                    String strOptString2 = jSONObject.optString("control");
                    if (Intrinsics.areEqual(strOptString2, "pause")) {
                        AnchorsServiceImpl.LIZ().tryPauseVideo(strOptString);
                    } else if (Intrinsics.areEqual(strOptString2, "play")) {
                        AnchorsServiceImpl.LIZ().tryResumeVideo(strOptString, false);
                    }
                    z = true;
                }
                if (iReturn != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (!z) {
                        i = -1;
                    }
                    jSONObject2.put("code", i);
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod5.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("controlFeedVideo", baseCommonJavaMethod5);
        BaseCommonJavaMethod baseCommonJavaMethod6 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.1Gxw
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Type inference failed for: r5v0, types: [X.1Gxx] */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strLIZIZ;
                String strLIZ;
                if (this.mContextRef.get() == null && iReturn != null) {
                    iReturn.onFailed(0, "context is null");
                }
                if (jSONObject != null) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(this.mContextRef.get());
                    ?? r5 = new Object() { // from class: X.1Gxx
                        public static final /* synthetic */ int LJFF = 0;

                        @SerializedName(MiPushMessage.KEY_TITLE)
                        public String LIZ;

                        @SerializedName(MiPushMessage.KEY_CONTENT)
                        public String LIZIZ;

                        @SerializedName("confirmText")
                        public String LIZJ;

                        @SerializedName("showCancel")
                        public boolean LIZLLL;

                        @SerializedName("cancelText")
                        public String LJ;

                        public final String LIZ() {
                            return this.LJ;
                        }

                        public final String LIZIZ() {
                            return this.LIZJ;
                        }

                        public final String LIZJ() {
                            return this.LIZIZ;
                        }

                        public final boolean LIZLLL() {
                            return this.LIZLLL;
                        }

                        public final String LJ() {
                            return this.LIZ;
                        }

                        public final void LJFF(String str) {
                            this.LJ = str;
                        }

                        public final void LJI(String str) {
                            this.LIZJ = str;
                        }

                        public final void LJII(String str) {
                            this.LIZIZ = str;
                        }

                        public final void LJIIIIZZ(boolean z) {
                            this.LIZLLL = z;
                        }

                        public final void LJIIIZ(String str) {
                            this.LIZ = str;
                        }
                    };
                    r5.LJIIIZ(jSONObject.optString(MiPushMessage.KEY_TITLE));
                    r5.LJII(jSONObject.optString(MiPushMessage.KEY_CONTENT));
                    r5.LJI(jSONObject.optString("confirmText"));
                    r5.LJIIIIZZ(jSONObject.optBoolean("showCancel"));
                    r5.LJFF(jSONObject.optString("cancelText"));
                    if (!TextUtils.isEmpty(r5.LIZJ())) {
                        builder.setMessage(r5.LIZJ());
                    }
                    if (!TextUtils.isEmpty(r5.LJ())) {
                        View viewInflate = LayoutInflater.from(this.mContextRef.get()).inflate(R.layout.__res_0x7f0d0243, (ViewGroup) null);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ai4)).setText(r5.LJ());
                        builder.setCustomTitle(viewInflate);
                    }
                    if (TextUtils.isEmpty(r5.LIZIZ())) {
                        strLIZIZ = "确定";
                    } else {
                        strLIZIZ = r5.LIZIZ();
                    }
                    builder.setPositiveButton(strLIZIZ, new ACListenerS569S0100000_51(iReturn, 2));
                    if (r5.LIZLLL()) {
                        if (TextUtils.isEmpty(r5.LIZ())) {
                            strLIZ = "取消";
                        } else {
                            strLIZ = r5.LIZ();
                        }
                        builder.setNegativeButton(strLIZ, new ACListenerS569S0100000_51(iReturn, 3));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(builder.setCancelable(false).create());
                    return;
                }
                if (iReturn == null) {
                    return;
                }
                iReturn.onFailed(0, "params is null");
            }
        };
        baseCommonJavaMethod6.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("showModal", baseCommonJavaMethod6);
        BaseCommonJavaMethod baseCommonJavaMethod7 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0qMU
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r18, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r19) throws org.json.JSONException, java.lang.NumberFormatException {
                /*
                    r17 = this;
                    java.lang.String r6 = ""
                    r4 = 0
                    r1 = r19
                    r2 = r18
                    if (r2 != 0) goto Lf
                    if (r1 == 0) goto Le
                    r1.onFailed(r4, r6)
                Le:
                    return
                Lf:
                    java.lang.String r0 = "eventName"
                    java.lang.String r7 = r2.optString(r0)
                    java.lang.String r0 = "labelName"
                    java.lang.String r8 = r2.optString(r0)
                    java.lang.String r0 = "value"
                    java.lang.String r9 = r2.optString(r0)
                    java.lang.String r0 = "extValue"
                    java.lang.String r11 = r2.optString(r0)
                    java.lang.String r0 = "extJson"
                    org.json.JSONObject r0 = r2.optJSONObject(r0)
                    boolean r2 = android.text.TextUtils.isEmpty(r9)
                    r14 = 0
                    if (r2 != 0) goto L99
                    long r12 = java.lang.Long.parseLong(r9)
                L39:
                    boolean r2 = android.text.TextUtils.isEmpty(r11)
                    if (r2 != 0) goto L43
                    long r14 = java.lang.Long.parseLong(r11)
                L43:
                    if (r0 == 0) goto L97
                    java.lang.String r5 = "is_ad_event"
                    boolean r2 = r0.has(r5)
                    if (r2 == 0) goto L97
                    java.lang.String r3 = "1"
                    java.lang.String r2 = r0.optString(r5)
                    boolean r2 = android.text.TextUtils.equals(r3, r2)
                    r3 = 1
                    if (r2 != 0) goto L66
                    int r2 = r0.optInt(r5)
                    if (r2 == r3) goto L66
                    boolean r2 = r0.optBoolean(r5)
                    if (r2 == 0) goto L97
                L66:
                    r5 = r17
                    java.lang.ref.WeakReference<android.content.Context> r2 = r5.mContextRef
                    if (r2 == 0) goto Lde
                    java.lang.String r2 = "click"
                    boolean r2 = android.text.TextUtils.equals(r2, r8)
                    if (r2 == 0) goto L9c
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
                    r10 = 0
                    java.lang.Boolean r13 = java.lang.Boolean.FALSE
                    r12 = r10
                    r14 = r10
                    X.12Zc r2 = X.C19818012Zb.LIZJ(r7, r8, r9, r10, r11, r12, r13, r14)
                    r2.LJIIJ(r0)
                    r2.LJIIIZ()
                    if (r1 == 0) goto Le
                    com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
                    r0.<init>()
                    r1.onSuccess(r0)
                    return
                L97:
                    r3 = 0
                    goto L66
                L99:
                    r12 = 0
                    goto L39
                L9c:
                    if (r3 == 0) goto Lca
                    com.ss.android.ugc.aweme.commercialize.log.IAdLogService r6 = com.ss.android.ugc.aweme.commercialize.log.AdLogService.LJI()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
                    java.lang.String r9 = java.lang.String.valueOf(r12)
                    r10 = 0
                    r12 = r10
                    X.12Zc r2 = r6.LIZ(r7, r8, r9, r10, r11, r12)
                    if (r0 != 0) goto Lb9
                    org.json.JSONObject r0 = new org.json.JSONObject
                    r0.<init>()
                Lb9:
                    r2.LJIIJ(r0)
                    r2.LJIIIZ()
                Lbf:
                    if (r1 == 0) goto Le
                    com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
                    r0.<init>()
                    r1.onSuccess(r0)
                    return
                Lca:
                    java.lang.ref.WeakReference<android.content.Context> r2 = r5.mContextRef
                    if (r2 == 0) goto Ldc
                    java.lang.Object r9 = r2.get()
                    android.content.Context r9 = (android.content.Context) r9
                Ld4:
                    r10 = r7
                    r11 = r8
                    r16 = r0
                    X.C19818512Zg.onEvent(r9, r10, r11, r12, r14, r16)
                    goto Lbf
                Ldc:
                    r9 = 0
                    goto Ld4
                Lde:
                    if (r1 == 0) goto Le
                    r1.onFailed(r4, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1551270qMU.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
        baseCommonJavaMethod7.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("sendLog", baseCommonJavaMethod7);
        BaseCommonJavaMethod baseCommonJavaMethod8 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0Kek
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(0, "");
                        return;
                    }
                    return;
                }
                String strOptString = jSONObject.optString("eventName");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
                if (!TextUtils.isEmpty(strOptString) && jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    HashMap map = new HashMap();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString2 = jSONObjectOptJSONObject.optString(next);
                        itKeys.remove();
                        map.put(next, strOptString2);
                    }
                    TrackerAttributionWrapper.LIZJ(strOptString, "com.ss.android.ugc.aweme.fe.method.SendLogV3Method", "com.ss.android.ugc.aweme.fe.method.SendLogV3Method", "sendLogV3", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/fe/base/BaseCommonJavaMethod$IReturn;)V", "0", map);
                    if (iReturn == null) {
                        return;
                    }
                    iReturn.onSuccess(new JsonObject());
                    return;
                }
                if (iReturn == null) {
                    return;
                }
                iReturn.onFailed(0, "");
            }
        };
        baseCommonJavaMethod8.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("sendLogV3", baseCommonJavaMethod8);
        BaseCommonJavaMethod baseCommonJavaMethod9 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0qXo
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r18, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r19) {
                /*
                    Method dump skipped, instructions count: 254
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1558290qXo.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }

            public final boolean LJIIIIZZ(Context context, String str, JSONObject jSONObject) {
                Iterator<String> itKeys;
                if (str != null) {
                    Uri uri = Uri.parse(str);
                    if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detaillist/", false, 2, null)) {
                        if (Intrinsics.areEqual(uri.getQueryParameter("load_ecommerce_feed"), ProfileManager.VERSION)) {
                            C1027220cjF.LIZIZ().setECommerceListModel(str);
                        } else if (Intrinsics.areEqual(uri.getQueryParameter("load_live_video_hybrid"), ProfileManager.VERSION)) {
                            C1027220cjF.LIZIZ().setCommerceHybridListModel(str);
                        }
                    }
                }
                if (jSONObject != null && jSONObject.optBoolean("has_extra")) {
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
                    smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.0qXs
                        @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                        public final void onSuccess() {
                            booleanRef.element = true;
                        }

                        @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                        public final void onFail(String str2, String str3) {
                            booleanRef.element = false;
                        }
                    });
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                    if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            smartRouteBuildRoute.withParam(next, jSONObjectOptJSONObject.optString(next));
                        }
                    }
                    smartRouteBuildRoute.open();
                    return booleanRef.element;
                }
                if (context instanceof Activity) {
                    C2249061Cth.LIZLLL();
                    return C2249061Cth.LJFF.LJI((Activity) context, str);
                }
                C2249061Cth.LIZLLL();
                return C2249061Cth.LJFF.LJIIJJI(null, str);
            }
        };
        baseCommonJavaMethod9.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openSchema", baseCommonJavaMethod9);
        dMTJsBridge.registerJavaMethod(pairCreateOpenAdRouterMethod.getFirst(), pairCreateOpenAdRouterMethod.getSecond());
        ShareMethod shareMethod = new ShareMethod(iesJsBridge);
        shareMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("share", shareMethod);
        BaseCommonJavaMethod baseCommonJavaMethod10 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0Vsu
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                final String strOptString;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("message");
                } else {
                    strOptString = null;
                }
                Activity activityLIZ = C0VVO.LIZ(this.mContextRef.get());
                if (activityLIZ == null) {
                    return;
                }
                final Context context = this.mContextRef.get();
                TimonTransmit.android_app_Activity_runOnUiThread(activityLIZ, new Runnable() { // from class: X.0Vsv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context applicationContext;
                        Context context2 = context;
                        if (context2 != null) {
                            applicationContext = context2.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                        DmtToast.makePositiveToast(applicationContext, strOptString).show();
                    }
                });
            }
        };
        baseCommonJavaMethod10.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("showToast", baseCommonJavaMethod10);
        BaseCommonJavaMethod baseCommonJavaMethod11 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0jJY
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            public final void LJIIIIZZ(JSONObject jSONObject) throws JSONException {
                Context context = this.mContextRef.get();
                String string = JSONObjectProtectorUtils.getString(jSONObject, "url");
                if (context != null && jSONObject.optBoolean("use_external_browser", false)) {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(string));
                    intent.addFlags(268435456);
                    intent.addCategory("android.intent.category.BROWSABLE");
                    ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP);
                    if (resolveInfoResolveActivity != null) {
                        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                        intent.setClassName(activityInfo.packageName, activityInfo.name);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        return;
                    }
                }
                jSONObject.put("type", "webview");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", string);
                jSONObject.put("args", jSONObject2);
                C815780Vsb.LIZIZ(context, jSONObject);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0062, code lost:
            
                if (X.AbstractC1566370qkq.LJIILLIIL(r4, r3, false, r2) != false) goto L14;
             */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r9, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r10) {
                /*
                    r8 = this;
                    java.lang.String r6 = ""
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "iReturn"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    java.lang.ref.WeakReference<android.content.Context> r0 = r8.mContextRef
                    java.lang.Object r4 = r0.get()
                    android.content.Context r4 = (android.content.Context) r4
                    r5 = 0
                    java.lang.String r0 = "url"
                    java.lang.String r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r9, r0)     // Catch: java.lang.Exception -> L6c
                    boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Exception -> L6c
                    if (r0 != 0) goto L68
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Exception -> L6c
                    java.lang.String r7 = r3.toLowerCase()     // Catch: java.lang.Exception -> L6c
                    java.lang.String r0 = "toLowerCase(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L6c
                    java.lang.String r0 = "http://"
                    r2 = 0
                    r1 = 2
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r5, r1, r2)     // Catch: java.lang.Exception -> L6c
                    if (r0 != 0) goto L42
                    java.lang.String r0 = "https://"
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r7, r0, r5, r1, r2)     // Catch: java.lang.Exception -> L6c
                    if (r0 != 0) goto L42
                    if (r4 == 0) goto L68
                    goto L46
                L42:
                    r8.LJIIIIZZ(r9)     // Catch: java.lang.Exception -> L6c
                    goto L64
                L46:
                    X.0qKg r2 = new X.0qKg     // Catch: java.lang.Exception -> L6c
                    r2.<init>()     // Catch: java.lang.Exception -> L6c
                    r2.LIZJ = r3     // Catch: java.lang.Exception -> L6c
                    org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6c
                    java.lang.String r0 = "open_url"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r3)     // Catch: java.lang.Exception -> L6c
                    java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)     // Catch: java.lang.Exception -> L6c
                    r1.<init>(r0)     // Catch: java.lang.Exception -> L6c
                    r2.LJI = r1     // Catch: java.lang.Exception -> L6c
                    boolean r0 = X.AbstractC1566370qkq.LJIILLIIL(r4, r3, r5, r2)     // Catch: java.lang.Exception -> L6c
                    if (r0 == 0) goto L68
                L64:
                    r10.onSuccess(r6)     // Catch: java.lang.Exception -> L6c
                    return
                L68:
                    r10.onFailed(r5, r6)     // Catch: java.lang.Exception -> L6c
                    return
                L6c:
                    r4 = move-exception
                    java.lang.String r3 = "c.s.a.u.aw.fe.met.ope40"
                    java.lang.String r2 = "h"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    r10.onFailed(r5, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1280370jJY.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
        baseCommonJavaMethod11.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openBrowser", baseCommonJavaMethod11);
        BaseCommonJavaMethod baseCommonJavaMethod12 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0qNQ
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                String strOptString2;
                String strOptString3;
                String strOptString4 = null;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("merchant_id");
                    strOptString2 = jSONObject.optString("uid");
                    strOptString3 = jSONObject.optString(Constants.APP_ID);
                    strOptString4 = jSONObject.optString("exts");
                } else {
                    strOptString = null;
                    strOptString2 = null;
                    strOptString3 = null;
                }
                Context context = this.mContextRef.get();
                if (context != null) {
                    TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
                    companion.setContext(context);
                    companion.preLoadCheckoutCounterDataForH5(strOptString3, strOptString, strOptString2, null, strOptString4);
                }
            }
        };
        baseCommonJavaMethod12.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("CJPrefetch", baseCommonJavaMethod12);
        C1571130qsW c1571130qsW = new C1571130qsW(iesJsBridge);
        c1571130qsW.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("CJModalView", c1571130qsW);
        BaseCommonJavaMethod baseCommonJavaMethod13 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0jcV
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Removed duplicated region for block: B:114:0x01b7 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00b5 A[Catch: Exception -> 0x01c1, TRY_LEAVE, TryCatch #6 {Exception -> 0x01c1, blocks: (B:23:0x00af, B:25:0x00b5), top: B:106:0x00af }] */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x0119 A[Catch: Exception -> 0x01bf, TryCatch #0 {Exception -> 0x01bf, blocks: (B:27:0x00b9, B:30:0x00c7, B:32:0x00cd, B:34:0x00df, B:35:0x00e7, B:37:0x00ed, B:39:0x00f9, B:40:0x0103, B:44:0x0119, B:46:0x0121, B:48:0x0133, B:49:0x013b, B:51:0x0141, B:53:0x014d, B:54:0x0157, B:56:0x0164, B:57:0x0170, B:41:0x0110), top: B:94:0x00b9 }] */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0164 A[Catch: Exception -> 0x01bf, TryCatch #0 {Exception -> 0x01bf, blocks: (B:27:0x00b9, B:30:0x00c7, B:32:0x00cd, B:34:0x00df, B:35:0x00e7, B:37:0x00ed, B:39:0x00f9, B:40:0x0103, B:44:0x0119, B:46:0x0121, B:48:0x0133, B:49:0x013b, B:51:0x0141, B:53:0x014d, B:54:0x0157, B:56:0x0164, B:57:0x0170, B:41:0x0110), top: B:94:0x00b9 }] */
            /* JADX WARN: Removed duplicated region for block: B:91:0x01d0  */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r26, final com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r27) {
                /*
                    Method dump skipped, instructions count: 517
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1292120jcV.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
        baseCommonJavaMethod13.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("CJOpen", baseCommonJavaMethod13);
        BaseCommonJavaMethod baseCommonJavaMethod14 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0jcX
            public static final /* synthetic */ int a = 0;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("schema");
                } else {
                    strOptString = null;
                }
                Context context = this.mContextRef.get();
                if (context != null && strOptString != null) {
                    TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
                    companion.setContext(context);
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    companion.setAid(String.valueOf(appContextManager.getAppId()));
                    companion.setDid(TeaAgent.getServerDeviceId());
                    companion.setObserver(new TTCJPayObserver() { // from class: X.0jfH
                        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                        public void onEvent(String str, Map<String, String> map) {
                        }

                        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                        public final void onMonitor(String str, int i, JSONObject jSONObject2) {
                        }

                        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                        public final void onWebViewInit(WeakReference<WebView> weakReference) {
                        }

                        @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                        public final void onPayCallback(TTCJPayResult tTCJPayResult) throws JSONException {
                            boolean z;
                            String str;
                            C1292140jcX c1292140jcX = this.LIZ;
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            c1292140jcX.getClass();
                            if (tTCJPayResult != null && tTCJPayResult.getCode() == 108) {
                                z = true;
                            } else {
                                z = false;
                            }
                            Integer numValueOf = null;
                            if (z) {
                                if (!AccountProxyService.userService().isLogin()) {
                                    Context context2 = c1292140jcX.mContextRef.get();
                                    if ((context2 instanceof Activity) && context2 != null) {
                                        AccountProxyService.showLogin(context2, "cj_h5", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0jfK
                                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                            public final void onResultOK() {
                                                TTCJPayUtils.Companion.getInstance().updateLoginStatus(0);
                                            }

                                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                                            public final void onResultCancelled(Bundle bundle) {
                                                TTCJPayUtils.Companion.getInstance().updateLoginStatus(1);
                                            }
                                        });
                                        return;
                                    }
                                }
                                TTCJPayUtils.Companion.getInstance().updateLoginStatus(1);
                                return;
                            }
                            if (iReturn2 == null) {
                                return;
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            if (tTCJPayResult != null) {
                                numValueOf = Integer.valueOf(tTCJPayResult.getCode());
                            }
                            jSONObject2.put("code", numValueOf);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject2.put("data", jSONObject3);
                            if (tTCJPayResult != null) {
                                Map<String, String> callBackInfo = tTCJPayResult.getCallBackInfo();
                                if (callBackInfo != null) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    Iterator<T> it = callBackInfo.entrySet().iterator();
                                    while (it.hasNext()) {
                                        Map.Entry entry = (Map.Entry) it.next();
                                        jSONObject4.put((String) entry.getKey(), entry.getValue());
                                    }
                                    jSONObject2.put("response", jSONObject4);
                                    if (callBackInfo.containsKey("code")) {
                                        jSONObject3.put("code", callBackInfo.get("code"));
                                    }
                                    if (callBackInfo.containsKey("service")) {
                                        jSONObject3.put("service", callBackInfo.get("service"));
                                    }
                                }
                                Map<String, String> callBackInfo2 = tTCJPayResult.getCallBackInfo();
                                if (callBackInfo2 != null && (str = callBackInfo2.get("pay_info")) != null) {
                                    JSONObject jSONObject5 = new JSONObject(str);
                                    jSONObject2.put("amount", jSONObject5.optString("amount"));
                                    jSONObject2.put("paytype", jSONObject5.optString("paytype"));
                                }
                            }
                            iReturn2.onRawSuccess(jSONObject2);
                        }
                    });
                    companion.setLoginToken(C818670VxG.LIZ());
                    HashMap map = new HashMap();
                    map.put("did", DeviceRegisterManager.getDeviceId());
                    map.put("channel", appContextManager.getChannel());
                    map.put("iid", DeviceRegisterManager.getInstallId());
                    companion.setRiskInfoParams(map);
                    companion.openH5ByScheme(strOptString);
                }
            }
        };
        baseCommonJavaMethod14.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("CJOpenSchema", baseCommonJavaMethod14);
        BaseCommonJavaMethod baseCommonJavaMethod15 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0p4a
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                String strOptString;
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("permissionGroup");
                } else {
                    strOptString = null;
                }
                for (Map.Entry entry : ((HashMap) C1505450pAa.LIZ(strOptString)).entrySet()) {
                    jSONObject2.put((String) entry.getKey(), entry.getValue());
                }
                jSONObject2.put("code", 1);
                jSONObject2.put("update_version_code", AppContextManager.INSTANCE.getUpdateVersionCode());
                jSONObject2.put("app_skin", SkinHelper.getSkinType());
                jSONObject2.put("appTheme", TiktokSkinHelper.currentSkinName());
                jSONObject2.put("statusBarHeight", StatusBarUtil.LIZ(0));
                if (iReturn != null) {
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod15.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("appInfo", baseCommonJavaMethod15);
        BaseCommonJavaMethod baseCommonJavaMethod16 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0gQm
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (this.mJsBridge != null) {
                    EventBusWrapper.post(new Object() { // from class: X.0gQX
                    });
                }
            }
        };
        baseCommonJavaMethod16.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("componentDidMount", baseCommonJavaMethod16);
        BaseCommonJavaMethod baseCommonJavaMethod17 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0gQm
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (this.mJsBridge != null) {
                    EventBusWrapper.post(new Object() { // from class: X.0gQX
                    });
                }
            }
        };
        baseCommonJavaMethod17.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("componentDidMount", baseCommonJavaMethod17);
        BaseCommonJavaMethod baseCommonJavaMethod18 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0KqX
            public static final IntRange a = RangesKt___RangesKt.until(50000, 60000);

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            {
                new LinkedHashMap();
                a.getFirst();
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (iReturn != null) {
                    iReturn.onFailed(-1, "params not valid");
                }
            }
        };
        baseCommonJavaMethod18.attach(c1546420qEf);
        dMTJsBridge.registerJavaMethod("routePush", baseCommonJavaMethod18);
        BaseCommonJavaMethod baseCommonJavaMethod19 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0hdL
            public String a = "";

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventBusWrapper.unregister(this);
            }

            {
                EventBusWrapper.register(this);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef) {
                Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                Object obj = (Context) contextRef.get();
                if (obj instanceof LifecycleOwner) {
                    ((LifecycleOwner) obj).getLifecycle().addObserver(this);
                }
                super.attach(contextRef);
                return this;
            }

            @Subscribe
            public final void onEvent(C1215880hdX event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                if (TextUtils.equals(event.LIZ, this.a)) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("play_state", event.LIZIZ);
                    jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
                    jSONObject2.put("current_item_id", event.LIZLLL);
                    jSONObject2.put("react_id", this.a);
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("eventName", "video_state_change");
                    sendEvent("notification", jSONObject, 3);
                }
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject != null && jSONObject.has("current_item_id") && jSONObject.has("item_ids") && jSONObject.has("react_id") && 1 != 0 && jSONObject != null) {
                    this.a = jSONObject.optString("react_id");
                    String strOptString = jSONObject.optString("current_item_id");
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("item_ids");
                    String strOptString2 = jSONObject.optString("enter_from");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://aweme/detaillist/");
                    sb.append(strOptString);
                    C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
                    c1440650nU4.LIZLLL("react_session_id", this.a);
                    int length = jSONArrayOptJSONArray.length();
                    if (length > 0) {
                        IntRange intRangeUntil = RangesKt___RangesKt.until(0, length);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
                        Iterator<Integer> it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            arrayList.add(jSONArrayOptJSONArray.get(((IntIterator) it).nextInt()));
                        }
                        c1440650nU4.LIZLLL("ids", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                    }
                    if (jSONObject.has("current_time")) {
                        c1440650nU4.LIZIZ("video_current_position", (int) (jSONObject.optDouble("current_time") * 1000.0f));
                    }
                    if (strOptString2 != null) {
                        c1440650nU4.LIZLLL("enter_from", strOptString2);
                    }
                    if (jSONObject.has("tracker_data")) {
                        c1440650nU4.LIZLLL("tracker_data", jSONObject.optString("tracker_data"));
                    }
                    jSONObject.has(Scene.SCENE_SERVICE);
                    c1440650nU4.LIZLLL(Scene.SCENE_SERVICE, jSONObject.optString(Scene.SCENE_SERVICE));
                    c1440650nU4.LIZLLL("video_from", "commerce_general");
                    c1440650nU4.LIZLLL("from_group_id", jSONObject.optString("from_group_id"));
                    c1440650nU4.LIZLLL("carrier_type", jSONObject.optString("carrier_type"));
                    c1440650nU4.LIZLLL("refer_commodity_id", jSONObject.optString("refer_commodity_id"));
                    c1440650nU4.LIZLLL("data_type", jSONObject.optString("data_type"));
                    c1440650nU4.LIZLLL("previous_page", jSONObject.optString("previous_page"));
                    c1440650nU4.LIZLLL("enter_method", jSONObject.optString("enter_method"));
                    C2249061Cth.LIZLLL();
                    C2249061Cth.LJFF.LJIIIZ(c1440650nU4.LJ());
                }
                if (iReturn != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 1);
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod19.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("open_short_video", baseCommonJavaMethod19);
        BaseCommonJavaMethod baseCommonJavaMethod20 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0hdO
            public String a = "";

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventBusWrapper.unregister(this);
            }

            {
                EventBusWrapper.register(this);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef) {
                Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                Object obj = (Context) contextRef.get();
                if (obj instanceof LifecycleOwner) {
                    ((LifecycleOwner) obj).getLifecycle().addObserver(this);
                }
                super.attach(contextRef);
                return this;
            }

            @Subscribe
            public final void onEvent(C1215880hdX event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                if (TextUtils.equals(event.LIZ, this.a)) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("play_state", event.LIZIZ);
                    jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
                    jSONObject2.put("current_item_id", event.LIZLLL);
                    jSONObject2.put("react_id", this.a);
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("eventName", "video_state_change");
                    sendEvent("notification", jSONObject, 3);
                }
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                int i = 1;
                boolean z = false;
                if (jSONObject != null && jSONObject.has("react_id") && jSONObject.has("aweme_id") && jSONObject.has("enter_from") && 1 != 0) {
                    String strOptString = jSONObject.optString("react_id");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    this.a = strOptString;
                    String strOptString2 = jSONObject.optString("aweme_id");
                    String strOptString3 = jSONObject.optString("enter_from");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://aweme/detail/");
                    sb.append(strOptString2);
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    c1b0h.LIZIZ("react_session_id", this.a);
                    c1b0h.LIZIZ("page_type", strOptString3);
                    c1b0h.LIZIZ("refer", strOptString3);
                    c1b0h.LIZIZ("video_from", "from_feeds_operate");
                    c1b0h.LIZIZ("from_group_id", jSONObject.optString("from_group_id"));
                    c1b0h.LIZIZ("carrier_type", jSONObject.optString("carrier_type"));
                    c1b0h.LIZIZ("refer_commodity_id", jSONObject.optString("refer_commodity_id"));
                    c1b0h.LIZIZ("data_type", jSONObject.optString("data_type"));
                    c1b0h.LIZIZ("previous_page", jSONObject.optString("previous_page"));
                    c1b0h.LIZIZ("enter_method", jSONObject.optString("enter_method"));
                    if (jSONObject.has("current_time")) {
                        c1b0h.LIZ((int) (jSONObject.optDouble("current_time") * 1000.0f), "video_current_position");
                    }
                    Task.call(new ACallableS119S0200000_24(this, c1b0h, 5), Task.UI_THREAD_EXECUTOR);
                    z = true;
                }
                if (iReturn != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    if (!z) {
                        i = -1;
                    }
                    jSONObject2.put("code", i);
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod20.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openFeedsFlow", baseCommonJavaMethod20);
        BaseCommonJavaMethod baseCommonJavaMethod21 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0hdR
            public String a = "";

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                EventBusWrapper.unregister(this);
            }

            {
                EventBusWrapper.register(this);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef) {
                Intrinsics.checkNotNullParameter(contextRef, "contextRef");
                Object obj = (Context) contextRef.get();
                if (obj instanceof LifecycleOwner) {
                    ((LifecycleOwner) obj).getLifecycle().addObserver(this);
                }
                super.attach(contextRef);
                return this;
            }

            @Subscribe
            public final void onEvent(C1215880hdX event) throws JSONException {
                Intrinsics.checkNotNullParameter(event, "event");
                if (TextUtils.equals(event.LIZ, this.a)) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("play_state", event.LIZIZ);
                    jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
                    jSONObject2.put("current_item_id", event.LIZLLL);
                    jSONObject2.put("react_id", this.a);
                    jSONObject.put("data", jSONObject2);
                    jSONObject.put("eventName", "video_state_change");
                    sendEvent("notification", jSONObject, 3);
                }
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                int i = 1;
                boolean z = false;
                if (jSONObject != null && jSONObject.has("react_id") && jSONObject.has("aweme_id") && jSONObject.has("enter_from")) {
                    JSONObject jSONObject2 = null;
                    if (1 != 0) {
                        String strOptString = jSONObject.optString("react_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        this.a = strOptString;
                        String strOptString2 = jSONObject.optString("aweme_id");
                        String strOptString3 = jSONObject.optString("enter_from");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("aweme://aweme/detail/");
                        sb.append(strOptString2);
                        C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                        c1b0h.LIZIZ("react_session_id", this.a);
                        c1b0h.LIZIZ("page_type", strOptString3);
                        c1b0h.LIZIZ("refer", strOptString3);
                        c1b0h.LIZIZ("video_from", "from_feeds_operate_optimized");
                        c1b0h.LIZIZ("entrance_info", jSONObject.optString("entrance_info"));
                        if (jSONObject.has("log_extra")) {
                            jSONObject2 = jSONObject;
                        }
                        if (jSONObject2 != null) {
                            JSONObject jSONObject3 = new JSONObject(jSONObject2.optString("log_extra"));
                            c1b0h.LIZIZ("carrier_type", jSONObject3.optString("carrier_type"));
                            c1b0h.LIZIZ("from_group_id", jSONObject3.optString("from_group_id"));
                            c1b0h.LIZIZ("refer_commodity_id", jSONObject3.optString("refer_commodity_id"));
                            c1b0h.LIZIZ("data_type", jSONObject3.optString("data_type"));
                            c1b0h.LIZIZ("previous_page", jSONObject3.optString("previous_page"));
                            c1b0h.LIZIZ("enter_from", jSONObject3.optString("enter_from"));
                            c1b0h.LIZIZ("tab_name", jSONObject3.optString("tab_name"));
                            c1b0h.LIZIZ("enter_method", jSONObject3.optString("enter_method"));
                        }
                        String strOptString4 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
                        if (strOptString4 != null && strOptString4.length() != 0) {
                            c1b0h.LIZIZ("feed_param_extra", strOptString4);
                        }
                        if (jSONObject.has("current_time")) {
                            c1b0h.LIZ((int) (jSONObject.optDouble("current_time") * 1000.0f), "video_current_position");
                        }
                        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL();
                        if (strOptString3.equals("page_mission_list") && iCommerceNationalTaskServiceLJJIIJZLJL != null && iCommerceNationalTaskServiceLJJIIJZLJL.LJIL()) {
                            String strLJIILJJIL = iCommerceNationalTaskServiceLJJIIJZLJL.LJIILJJIL();
                            if (!TextUtils.isEmpty(strLJIILJJIL)) {
                                c1b0h.LIZIZ("challenge_id", strLJIILJJIL);
                                c1b0h.LIZIZ("previous_page", "light_mission_detail");
                            }
                        }
                        Task.call(new ACallableS119S0200000_24(this, c1b0h, 4), Task.UI_THREAD_EXECUTOR);
                        z = true;
                    }
                }
                if (iReturn != null) {
                    JSONObject jSONObject4 = new JSONObject();
                    if (!z) {
                        i = -1;
                    }
                    jSONObject4.put("code", i);
                    iReturn.onRawSuccess(jSONObject4);
                }
            }
        };
        baseCommonJavaMethod21.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openAwemeDetail", baseCommonJavaMethod21);
        LoadFeedsMethod loadFeedsMethod = new LoadFeedsMethod(iesJsBridge);
        loadFeedsMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("loadFeeds", loadFeedsMethod);
        LoadFeedsFlowMethod loadFeedsFlowMethod = new LoadFeedsFlowMethod(iesJsBridge);
        loadFeedsFlowMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("loadFeedsFlow", loadFeedsFlowMethod);
        C526780KeX c526780KeX = new C526780KeX(iesJsBridge);
        c526780KeX.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("downloadMedia", c526780KeX);
        VideoPublishMethod videoPublishMethod = new VideoPublishMethod(iesJsBridge);
        videoPublishMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("publishMedia", videoPublishMethod);
        OpenPublishMethod openPublishMethod = new OpenPublishMethod(iesJsBridge);
        openPublishMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openPublish", openPublishMethod);
        BaseCommonJavaMethod baseCommonJavaMethod22 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0KqZ
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (iReturn != null) {
                    iReturn.onFailed(-1, "params not valid");
                }
            }
        };
        baseCommonJavaMethod22.attach(c1546420qEf);
        dMTJsBridge.registerJavaMethod("routePop", baseCommonJavaMethod22);
        BaseCommonJavaMethod baseCommonJavaMethod23 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0hF1
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                String strLJIJJLI;
                if (iReturn != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    C1555040qSZ monitorSession = getMonitorSession();
                    if (monitorSession == null || (strLJIJJLI = monitorSession.LJIJJLI()) == null) {
                        strLJIJJLI = "";
                    }
                    jSONObject2.put("container_id", strLJIJJLI);
                    iReturn.onSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod23.attach(c1546420qEf);
        dMTJsBridge.registerJavaMethod("getContainerId", baseCommonJavaMethod23);
        DownloadOfficeFileMethod downloadOfficeFileMethod = new DownloadOfficeFileMethod(iesJsBridge);
        downloadOfficeFileMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("downloadOfficeFile", downloadOfficeFileMethod);
        BaseCommonJavaMethod baseCommonJavaMethod24 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0pTv
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String str;
                InterfaceC1546450qEi interfaceC1546450qEiLJIL;
                C1555040qSZ monitorSession = getMonitorSession();
                if (monitorSession != null && (interfaceC1546450qEiLJIL = monitorSession.LJIL(InterfaceC1546450qEi.class)) != null) {
                    if (jSONObject != null) {
                        String strOptString = jSONObject.optString("service");
                        if (strOptString != null && strOptString.length() != 0) {
                            String strOptString2 = jSONObject.optString("trigger");
                            if (strOptString2 != null && strOptString2.length() != 0) {
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("category");
                                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("metrics");
                                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
                                Intrinsics.checkNotNull(strOptString);
                                Intrinsics.checkNotNull(strOptString2);
                                interfaceC1546450qEiLJIL.LJIILJJIL(strOptString, strOptString2, jSONObjectOptJSONObject, jSONObjectOptJSONObject2, jSONObjectOptJSONObject3);
                                if (iReturn != null) {
                                    iReturn.onSuccess(new JSONObject(), 1, "report success");
                                    return;
                                }
                                return;
                            }
                            str = "trigger empty";
                        } else {
                            str = "service empty";
                        }
                    } else {
                        str = "params empty";
                    }
                } else {
                    str = "state invalid";
                }
                if (iReturn != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("report error, reason: ");
                    sb.append(str);
                    iReturn.onFailed(0, StringBuilderCache.release(sb));
                }
            }
        };
        baseCommonJavaMethod24.attach(c1546420qEf);
        dMTJsBridge.registerJavaMethod("reportCustomEvent", baseCommonJavaMethod24);
        BaseCommonJavaMethod baseCommonJavaMethod25 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0gOD
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                Context context;
                if (jSONObject == null || (context = this.mContextRef.get()) == null) {
                    return;
                }
                try {
                    Object objFromJson = GsonUtil.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), (Class<Object>) new HashMap().getClass());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    HashMap map = (HashMap) objFromJson;
                    if (map.get("shareType") instanceof Double) {
                        Object obj = map.get("shareType");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Double");
                        map.put("shareType", Integer.valueOf((int) ((Double) obj).doubleValue()));
                    }
                    ShareTC21ServiceImpl.LJFF().LIZJ(context, map, new InterfaceC20693515rW() { // from class: X.0gOC
                        @Override // X.InterfaceC20693515rW
                        public final void onCancel() {
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                iReturn2.onFailed(-7, "cancel");
                            }
                        }

                        @Override // X.InterfaceC20693515rW
                        public final void onSuccess() {
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                iReturn2.onSuccess(null);
                            }
                        }

                        @Override // X.InterfaceC20693515rW
                        public final void onFail(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                iReturn2.onFailed(0, msg);
                            }
                        }

                        @Override // X.InterfaceC20693515rW
                        public final void LIZ(Map<String, ? extends Object> map2) {
                            Intrinsics.checkNotNullParameter(map2, "map");
                            BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                            if (iReturn2 != null) {
                                iReturn2.onSuccess(new JSONObject(map2));
                            }
                        }
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.js.fe.ShareActivityMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-3, "");
                    }
                }
            }
        };
        baseCommonJavaMethod25.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("shareActivity", baseCommonJavaMethod25);
        BaseCommonJavaMethod baseCommonJavaMethod26 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.0KtA
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    Context context = this.mContextRef.get();
                    String strOptString = params.optString("schema");
                    if (context != null) {
                        String MANUFACTURER = Build.MANUFACTURER;
                        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
                        Locale US = Locale.US;
                        Intrinsics.checkNotNullExpressionValue(US, "US");
                        String lowerCase = MANUFACTURER.toLowerCase(US);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "xiaomi", false, 2, (Object) null)) {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName("com.ss.android.article.video", "com.ixigua.schema.specific.activity.Activity32"));
                            intent.putExtra("schema", strOptString);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        }
                        iReturn.onSuccess(null);
                        return;
                    }
                    iReturn.onFailed(-1, "context is null");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.j.xig5", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        baseCommonJavaMethod26.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("preloadXiguaBySchema", baseCommonJavaMethod26);
        BaseCommonJavaMethod baseCommonJavaMethod27 = new BaseCommonJavaMethod(iesJsBridge) { // from class: X.15tm
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "params is null");
                        return;
                    }
                    return;
                }
                int iOptInt = jSONObject.optInt("operation");
                if (iOptInt != 1) {
                    if (iOptInt != 2) {
                        if (iOptInt == 3) {
                            ShareProxyService.extService().LIZ(-1, "unlogin_settings", new ALambdaS896S0100000_12(iReturn, BuildConfig.VERSION_CODE));
                            return;
                        }
                        return;
                    } else {
                        boolean zCanReadClipboard = UGClipboardUtils.INSTANCE.canReadClipboard();
                        if (iReturn == null) {
                            return;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("isOpen", zCanReadClipboard);
                        iReturn.onSuccess(jSONObject2);
                        return;
                    }
                }
                UGClipboardKevaUtil.LIZIZ(jSONObject.optBoolean("isOpen"));
                if (iReturn == null) {
                    return;
                }
                iReturn.onSuccess("");
            }
        };
        baseCommonJavaMethod27.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("readClipboardSwitch", baseCommonJavaMethod27);
        WeakReference<Context> weakReference = this.mContextRef;
        BaseCommonJavaMethod baseCommonJavaMethod28 = (BaseCommonJavaMethod) ShareProxyService.shareService().getShareAwemeMethod(iesJsBridge);
        baseCommonJavaMethod28.attach(weakReference);
        dMTJsBridge.registerJavaMethod("shareAweme", baseCommonJavaMethod28);
        final IESJsBridge iesJsBridge2 = dMTJsBridge.getIesJsBridge();
        C1552120qNr c1552120qNr = new C1552120qNr(iesJsBridge2, c1546420qEf);
        c1552120qNr.attach(this.mContextRef);
        ISearchService.Companion companion = ISearchService.LIZ;
        companion.getClass();
        IJavaMethod iJavaMethodY = ISearchService.Companion.LIZ(companion).Y(iesJsBridge2);
        if (iJavaMethodY instanceof BaseCommonJavaMethod) {
            BaseCommonJavaMethod baseCommonJavaMethod29 = (BaseCommonJavaMethod) iJavaMethodY;
            baseCommonJavaMethod29.attach(this.mContextRef);
            baseCommonJavaMethod29.attach(c1546420qEf);
        }
        C805920Vch c805920Vch = new C805920Vch(iesJsBridge2);
        c805920Vch.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("login", c805920Vch);
        C805920Vch c805920Vch2 = new C805920Vch(iesJsBridge2);
        c805920Vch2.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("loginWithPlatform", c805920Vch2);
        dMTJsBridge.registerJavaMethod("apiParam", new IJavaMethod() { // from class: X.0Ubt
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                HashMap map = new HashMap();
                NetUtil.putCommonParams(map, false);
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!StringUtils.isEmpty(str) && !StringUtils.isEmpty(str2)) {
                        try {
                            jSONObject.put(str, str2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.ApiParamMethod", "gpar", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                try {
                    if (!TextUtils.isEmpty("")) {
                        jSONObject.put("gaid", "");
                    }
                    jSONObject.put("code", 1);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.ApiParamMethod", "gpar", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("openAweme", new C815800Vsd(this.mContextRef, iesJsBridge2));
        WeakReference<Context> contextRef = this.mContextRef;
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        dMTJsBridge.registerJavaMethod("openRecord", new C1347370l3c(contextRef));
        final WeakReference<Context> weakReference2 = this.mContextRef;
        dMTJsBridge.registerJavaMethod("publishVideo", new C815770Vsa(weakReference2) { // from class: X.0l3a
            @Override // X.C815770Vsa, com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                jsMsg.func = "open";
                jsMsg.params.put("type", "publishVideo");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("video_id", jsMsg.params.optString("review_video_id"));
                jSONObject2.put("video_url", jsMsg.params.optString("video_url"));
                jSONObject2.put("music_id", jsMsg.params.optString("music_id"));
                jSONObject2.put("challenge_id", jsMsg.params.optString("challenge_id"));
                jsMsg.params.put("args", jSONObject2);
                open(jsMsg.params);
            }
        });
        final WeakReference<Context> weakReference3 = this.mContextRef;
        dMTJsBridge.registerJavaMethod("bindPhone", new C815770Vsa(weakReference3, iesJsBridge2) { // from class: X.0Ve5
            public final IESJsBridge a;

            @Subscribe
            public void onBindMobileFinishEvent(C803820VYj c803820VYj) throws JSONException {
                int i;
                try {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("type", "bindPhone");
                        if (TextUtils.isEmpty(c803820VYj.LIZ)) {
                            i = 0;
                        } else {
                            i = 1;
                        }
                        jSONObject2.put("code", i);
                        if (!TextUtils.isEmpty(c803820VYj.LIZIZ)) {
                            jSONObject2.put("_raw", c803820VYj.LIZIZ);
                        }
                        jSONObject.put("args", jSONObject2);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.bin6", "obimobfin1e", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    IESJsBridge iESJsBridge = this.a;
                    if (iESJsBridge != null) {
                        iESJsBridge.sendJsEvent("H5_nativeEvent", jSONObject);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.bin6", "obimobfin1e", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                EventBusWrapper.unregister(this);
            }

            {
                this.a = iesJsBridge2;
            }

            @Override // X.C815770Vsa, com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
                String string = JSONObjectProtectorUtils.getString(jsMsg.params, "type");
                jsMsg.func = "open";
                jsMsg.params.put("type", string);
                jsMsg.needCallback = false;
                EventBusWrapper.register(this);
                open(jsMsg.params);
            }
        });
        BaseCommonJavaMethod baseCommonJavaMethod30 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0e5R
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                Activity activity;
                String str;
                WeakReference<Context> weakReference4 = this.mContextRef;
                Context context = null;
                if (weakReference4 != null) {
                    context = weakReference4.get();
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                        return;
                    }
                    String strOptString = jSONObject.optString("user_id");
                    int iOptInt = jSONObject.optInt("task");
                    String strOptString2 = jSONObject.optString("from");
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    C1B0H c1b0h = new C1B0H("aweme://aweme/detail/0");
                    if (TextUtils.equals(AccountProxyService.userService().getCurUserId(), strOptString)) {
                        str = "from_profile_self";
                    } else {
                        str = "from_profile_other";
                    }
                    c1b0h.LIZIZ("video_from", str);
                    c1b0h.LIZ(0, "video_type");
                    c1b0h.LIZIZ("userid", strOptString);
                    c1b0h.LIZ(iOptInt, "task_type");
                    c1b0h.LIZIZ("enter_from", strOptString2);
                    c2249061Cth.LJI(activity, c1b0h.LIZJ());
                }
            }
        };
        baseCommonJavaMethod30.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("enterUserFeed", baseCommonJavaMethod30);
        BaseCommonJavaMethod baseCommonJavaMethod31 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0W6Q
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                Activity activity;
                WeakReference<Context> weakReference4 = this.mContextRef;
                Context context = null;
                if (weakReference4 != null) {
                    context = weakReference4.get();
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    if ((activity instanceof AbsActivity) && !((AbsActivity) activity).isActive()) {
                        return;
                    }
                    Boolean boolValueOf = Boolean.valueOf(jSONObject.optBoolean("toOpen"));
                    boolean zLIZJ = C0HDD.LIZJ(context);
                    if (!zLIZJ && boolValueOf.booleanValue()) {
                        try {
                            C0HDD.LIZLLL(context);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.not67", "h", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.SETTINGS"));
                        }
                    }
                    if (zLIZJ) {
                        iReturn.onSuccess("");
                    } else {
                        iReturn.onFailed(0, "");
                    }
                }
            }
        };
        baseCommonJavaMethod31.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("noticePermission", baseCommonJavaMethod31);
        final C1552040qNj c1552040qNj = this.e;
        dMTJsBridge.registerJavaMethod("fetch", new IJavaMethod(iesJsBridge2, c1552040qNj) { // from class: X.0pED
            public final IESJsBridge a;
            public final InterfaceC1507720pEF b;

            {
                this.a = iesJsBridge2;
                this.b = c1552040qNj;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                InterfaceC1506370pC4 c21415118kc;
                try {
                    jsMsg.needCallback = false;
                    C0L5Y.LIZ(jsMsg, "WEB-FetchJSB");
                    IESJsBridge iESJsBridge = this.a;
                    InterfaceC1507720pEF interfaceC1507720pEF = this.b;
                    C0L5Y.LIZ(jsMsg, "JsRequestFactory01");
                    String strLIZ = C1507710pEE.LIZ(jsMsg);
                    strLIZ.getClass();
                    if (!strLIZ.equals("v2")) {
                        c21415118kc = new C21414918ka(jsMsg, jSONObject, iESJsBridge, null, interfaceC1507720pEF);
                    } else {
                        c21415118kc = new C21415118kc(jsMsg, jSONObject, iESJsBridge, null, interfaceC1507720pEF);
                    }
                    c21415118kc.execute();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.fet25", "cal", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("selectLocation", new C1571180qsb(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("openSysDialog", new C1552250qO4(this.mContextRef, iesJsBridge2));
        dMTJsBridge.registerJavaMethod("uploadFile", new H5UploadFileMethod(this.mContextRef, iesJsBridge2));
        dMTJsBridge.registerJavaMethod("downloadApp", new C19589411dp(this.mContextRef, c1546420qEf));
        dMTJsBridge.registerJavaMethod("stickGame", new IJavaMethod() { // from class: X.157F
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                ((InterfaceC20343114c6) C157H.LIZ(InterfaceC20343114c6.class)).LIZ();
            }
        });
        dMTJsBridge.registerJavaMethod("formDialogClose", new IJavaMethod() { // from class: X.0pBm
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                if (jsMsg.params.optInt("submit_result") == 1) {
                    EventBusWrapper.post(new C1494550ot0());
                }
            }
        });
        dMTJsBridge.registerJavaMethod("dpDisableGestureClose", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0qNM
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                int iOptInt;
                JSONObject jSONObjectOptJSONObject;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("args")) != null) {
                    iOptInt = jSONObjectOptJSONObject.optInt("disable_gesture");
                } else {
                    iOptInt = 0;
                }
                EventBusWrapper.post(new C1551870qNS(iOptInt));
            }
        });
        dMTJsBridge.registerJavaMethod("subscribe_app_ad", c1552120qNr);
        dMTJsBridge.registerJavaMethod("unsubscribe_app_ad", c1552120qNr);
        dMTJsBridge.registerJavaMethod("download_app_ad", c1552120qNr);
        dMTJsBridge.registerJavaMethod("cancel_download_app_ad", c1552120qNr);
        dMTJsBridge.registerJavaMethod("download_order", c1552120qNr);
        dMTJsBridge.registerJavaMethod("ad_download_list", c1552120qNr);
        dMTJsBridge.registerJavaMethod("get_download_pause_task", c1552120qNr);
        dMTJsBridge.registerJavaMethod("get_downloading_task", c1552120qNr);
        dMTJsBridge.registerJavaMethod("get_install_status", c1552120qNr);
        dMTJsBridge.registerJavaMethod("download_management_list_app_ad", c1552120qNr);
        dMTJsBridge.registerJavaMethod("accountLogout", new IJavaMethod() { // from class: X.0VQg
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                JSONObject jSONObject2;
                String strOptString = "h5";
                if (jsMsg != null && (jSONObject2 = jsMsg.params) != null) {
                    strOptString = jSONObject2.optString("logout_from", "h5");
                }
                AccountProxyService.loginService().logout(strOptString, "user_logout");
            }
        });
        dMTJsBridge.registerJavaMethod("getCurrentLocation", new C1570670qrm(this.mContextRef, iesJsBridge2));
        C19869712hw c19869712hw = new C19869712hw(iesJsBridge2);
        c19869712hw.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("chooseContact", c19869712hw);
        BaseCommonJavaMethod baseCommonJavaMethod32 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Kem
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge2);
                Intrinsics.checkNotNullParameter(iesJsBridge2, "jsBridge");
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                FactoryPermissionUtils.openSettingActivity(this.mContextRef.get());
                iReturn.onSuccess(null);
            }
        };
        baseCommonJavaMethod32.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openSystemSettings", baseCommonJavaMethod32);
        BaseCommonJavaMethod baseCommonJavaMethod33 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0hEu
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject == null || iReturn == null) {
                    return;
                }
                FeelGoodServiceImpl.LIZIZ().LIZ();
                C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
                c1214360hb5.LIZIZ = new C1214390hb8(jSONObject.optString("app_key"), jSONObject.optString("device_id"), jSONObject.optString("user_id"), jSONObject.optString("user_name"), String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
                C1196760h8h c1196760h8h = new C1196760h8h(this.mContextRef.get(), jSONObject.optBoolean("need_loading"));
                if (!Intrinsics.areEqual(jSONObject.optString("bg_color"), "")) {
                    c1196760h8h.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(jSONObject.optString("bg_color"));
                }
                c1214360hb5.LJ(jSONObject.optString("event_id"), c1196760h8h, new InterfaceC1214530hbM() { // from class: X.0hF0
                    @Override // X.InterfaceC1214530hbM
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LJ(int i, String str) {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZLLL(boolean z) throws JSONException {
                        String strLJIJJLI;
                        C1200610hEu c1200610hEu = this.LIZ;
                        JSONObject jSONObject2 = new JSONObject();
                        C1200610hEu c1200610hEu2 = this.LIZ;
                        jSONObject2.put("eventName", "feel_good_on_close");
                        C1555040qSZ monitorSession = c1200610hEu2.getMonitorSession();
                        if (monitorSession == null || (strLJIJJLI = monitorSession.LJIJJLI()) == null) {
                            strLJIJJLI = "";
                        }
                        jSONObject2.put("react_id", strLJIJJLI);
                        jSONObject2.put("survey_success", z);
                        c1200610hEu.sendEvent("notification", jSONObject2, 3);
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i, String str) {
                        if (z) {
                            iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), c1214500hbJ));
                        } else {
                            iReturn.onFailed(i, str);
                        }
                    }
                });
            }
        };
        baseCommonJavaMethod33.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("showFeelGood", baseCommonJavaMethod33);
        C116E c116e = new C116E();
        c116e.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("launchChat", c116e);
        BaseCommonJavaMethod baseCommonJavaMethod34 = new BaseCommonJavaMethod() { // from class: X.0hZx
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(0, "no params found");
                        return;
                    }
                    return;
                }
                String strOptString = jSONObject.optString("tag_id");
                if (strOptString == null) {
                    strOptString = "";
                }
                jSONObject.optBoolean("is_commerce");
                Object objOpt = jSONObject.opt("log");
                Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject2 = (JSONObject) objOpt;
                Intent intent = new Intent(getActContext(), (Class<?>) DetailActivity.class);
                intent.putExtra("refer", "entertainment");
                intent.putExtra("video_from", "from_challenge");
                intent.putExtra("previous_page", "entertainment");
                intent.putExtra("page_type", "entertainment");
                intent.putExtra("challenge_id", strOptString);
                DetailActivity.U4(getActContext(), intent, null);
                C1339250kqW.LJFF(jSONObject2.optString("enter_from"), jSONObject2.optString("entertainment_id"), jSONObject2.optString("type"), jSONObject2.optString("order"));
            }
        };
        baseCommonJavaMethod34.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("enterHashtagFeed", baseCommonJavaMethod34);
        BaseCommonJavaMethod baseCommonJavaMethod35 = new BaseCommonJavaMethod() { // from class: X.0Vpx
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(0, "no params found");
                    }
                } else {
                    String strOptString = jSONObject.optString("msg");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Context actContext = getActContext();
                    if (actContext != null) {
                        DmtToast.makePositiveToast(actContext, strOptString).show();
                    }
                }
            }
        };
        baseCommonJavaMethod35.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("showDmtToast", baseCommonJavaMethod35);
        dMTJsBridge.registerJavaMethod("receiveCoupon", new IJavaMethod() { // from class: X.0qN6
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                IMusicService iMusicService = (IMusicService) com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt.getOrNull(IMusicService.class);
                if (iMusicService != null) {
                    iMusicService.LJFF();
                }
            }
        });
        BaseCommonJavaMethod baseCommonJavaMethod36 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0VdQ
            public final IESJsBridge a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            {
                super(iesJsBridge2);
                this.a = iesJsBridge2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                final String string;
                if (this.mContextRef != null && this.a != null) {
                    if (jSONObject != null) {
                        string = JSONObjectProtectorUtils.getString(jSONObject, "platform");
                    } else {
                        string = null;
                    }
                    Context context = this.mContextRef.get();
                    if (context instanceof IActivityResult) {
                        ((IActivityResult) context).setActivityResultListener(new ActivityResultListener() { // from class: X.0VdP
                            @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                            public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
                                if (i2 == -1 && i == 10000) {
                                    String stringExtra = intent.getStringExtra("access_token");
                                    if (stringExtra == null) {
                                        stringExtra = "";
                                    }
                                    String stringExtra2 = intent.getStringExtra("access_token_secret");
                                    if (stringExtra2 == null) {
                                        stringExtra2 = "";
                                    }
                                    String stringExtra3 = intent.getStringExtra("code");
                                    if (stringExtra3 == null) {
                                        stringExtra3 = "";
                                    }
                                    String stringExtra4 = intent.getStringExtra("platform_id");
                                    if (stringExtra4 == null) {
                                        stringExtra4 = "";
                                    }
                                    if (Intrinsics.areEqual(stringExtra, "") && Intrinsics.areEqual(stringExtra2, "") && Intrinsics.areEqual(stringExtra3, "")) {
                                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                                        if (iReturn2 != null) {
                                            iReturn2.onFailed(0, "");
                                        }
                                        return true;
                                    }
                                    JSONObject jSONObject2 = new JSONObject();
                                    try {
                                        if (Intrinsics.areEqual("line", string)) {
                                            jSONObject2.put("access_token", Uri.encode(stringExtra));
                                            jSONObject2.put("access_token_secret", Uri.encode(stringExtra2));
                                            jSONObject2.put("code", Uri.encode(stringExtra3));
                                        } else {
                                            jSONObject2.put("access_token", stringExtra);
                                            jSONObject2.put("access_token_secret", stringExtra2);
                                            jSONObject2.put("code", stringExtra3);
                                        }
                                        jSONObject2.put("platform", string);
                                        jSONObject2.put("platform_app_id", stringExtra4);
                                        BaseCommonJavaMethod.IReturn iReturn3 = iReturn;
                                        if (iReturn3 != null) {
                                            iReturn3.onSuccess(jSONObject2);
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.OpenThirdLoginVerifyMethod$handle$1", "oacres", "org/json/JSONException", ProfileManager.VERSION);
                                        BaseCommonJavaMethod.IReturn iReturn4 = iReturn;
                                        if (iReturn4 != null) {
                                            iReturn4.onFailed(0, "failed");
                                        }
                                        return true;
                                    }
                                } else {
                                    BaseCommonJavaMethod.IReturn iReturn5 = iReturn;
                                    if (iReturn5 != null) {
                                        iReturn5.onFailed(0, "");
                                        return true;
                                    }
                                }
                                return true;
                            }
                        });
                        if (context instanceof Activity) {
                            Intent intentLJI = ((C0VMG) AccountProxyService.bindService()).LJI(context);
                            intentLJI.putExtra("platform", string);
                            intentLJI.putExtra("is_login", false);
                            intentLJI.putExtra("is_only_fetch_token", true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) context, intentLJI, 10000);
                            return;
                        }
                        return;
                    }
                    if (iReturn != null) {
                        iReturn.onFailed(0, "");
                    }
                }
            }
        };
        baseCommonJavaMethod36.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("getThirdLoginToken", baseCommonJavaMethod36);
        final WeakReference<Context> weakReference4 = this.mContextRef;
        dMTJsBridge.registerJavaMethod("scan", new IJavaMethod(weakReference4) { // from class: X.0L2m
            public final WeakReference<Context> a;

            {
                this.a = weakReference4;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                JSONObject jSONObject2;
                int i;
                if (C537890KwS.LIZJ(this.a) == null) {
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "h5");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_scan_enter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.web.jsbridge.OpenScanMethod", "com.ss.android.ugc.aweme.web.jsbridge.OpenScanMethod", "call", "(Lcom/bytedance/ies/web/jsbridge/JsMsg;Lorg/json/JSONObject;)V", "0");
                if (jsMsg.params.has("args")) {
                    jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jsMsg.params, "args");
                    if (jSONObject2 != null && jSONObject2.has("feature") && TextUtils.equals("company_coupon", jSONObject2.optString("feature"))) {
                        i = 3;
                    }
                    QrCodeImpl.LJIIJJI().openQRCodeScanActivity(C537890KwS.LIZIZ(this.a.get()), false, i);
                    if (jSONObject2 == null && jSONObject2.has("should_close_self") && JSONObjectProtectorUtils.getBoolean(jSONObject2, "should_close_self")) {
                        Context contextLIZIZ = C537890KwS.LIZIZ(this.a.get());
                        if (contextLIZIZ instanceof Activity) {
                            ((Activity) contextLIZIZ).finish();
                            return;
                        }
                        return;
                    }
                    return;
                }
                jSONObject2 = null;
                i = -1;
                QrCodeImpl.LJIIJJI().openQRCodeScanActivity(C537890KwS.LIZIZ(this.a.get()), false, i);
                if (jSONObject2 == null) {
                }
            }
        });
        dMTJsBridge.registerJavaMethod("copy", new C809060Vhl(this.mContextRef, this.mIesJsBridge.getIesJsBridge()));
        final WeakReference<Context> weakReference5 = this.mContextRef;
        dMTJsBridge.registerJavaMethod("openSchoolEdit", new IJavaMethod(weakReference5) { // from class: X.0hmt
            public final WeakReference<Context> a;

            {
                Intrinsics.checkNotNullParameter(weakReference5, "mContextRef");
                this.a = weakReference5;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg msg, JSONObject res) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(res, "res");
                if (this.a.get() == null) {
                    return;
                }
                C2249061Cth.LIZLLL();
                C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                Context context = this.a.get();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                C1B0H c1b0h = new C1B0H("aweme://profile_edit");
                c1b0h.LIZ(1, "jump_school_edit");
                c2249061Cth.LJI((Activity) context, c1b0h.LIZJ());
            }
        });
        dMTJsBridge.registerJavaMethod("broadcast", new C20786416Fn());
        final WeakReference<Context> weakReference6 = this.mContextRef;
        dMTJsBridge.registerJavaMethod("openLiveRoom", new BaseCommonJavaMethod(weakReference6, iesJsBridge2) { // from class: X.0Vi5
            public final WeakReference<Context> a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge2);
                Intrinsics.checkNotNullParameter(weakReference6, "contextRef");
                this.a = weakReference6;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws Exception {
                if (jSONObject == null) {
                    return;
                }
                try {
                    Context context = this.a.get();
                    if (context != null) {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "room_id_list");
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            arrayList.add(Long.valueOf(Long.parseLong(jSONArray.get(i).toString())));
                        }
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "current_room_id");
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        long j = Long.parseLong(string);
                        String string2 = JSONObjectProtectorUtils.getString(jSONObject, "enter_from");
                        LiveOuterService.LLLLLLIL().LJJLIL();
                        C937470aOU c937470aOU = C620150ODy.LIZ;
                        C923160a1P c923160a1P = new C923160a1P(context, j);
                        c923160a1P.LIZIZ.LJ = string2;
                        c923160a1P.LIZIZ.LJIIJJI = CollectionsKt___CollectionsKt.toLongArray(arrayList);
                        c937470aOU.LIZJ(c923160a1P);
                        if (iReturn != null) {
                            iReturn.onSuccess(null);
                            return;
                        }
                        return;
                    }
                    throw new Exception("context is null");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.js.LiveMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-1, e.getMessage());
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("setNativeItem", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0VdS
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                try {
                    if (C807920Vfv.LIZ.LIZIZ(JSONObjectProtectorUtils.getString(jSONObject, "key"), JSONObjectProtectorUtils.getString(jSONObject, "value"))) {
                        iReturn.onSuccess(null);
                    } else {
                        iReturn.onFailed(-1, "");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.set27", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, "");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("getNativeItem", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0VdR
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                try {
                    String strLIZ = C807920Vfv.LIZ.LIZ(JSONObjectProtectorUtils.getString(jSONObject, "key"), "");
                    if (!TextUtils.isEmpty(strLIZ)) {
                        iReturn.onSuccess(strLIZ);
                    } else {
                        iReturn.onFailed(-1, "value is null");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.get90", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("setAdItem", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Vpn
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "empty params");
                        return;
                    }
                    return;
                }
                try {
                    String key = JSONObjectProtectorUtils.getString(jSONObject, "key");
                    Object obj = jSONObject.get("value");
                    Intrinsics.checkNotNull(key);
                    Intrinsics.checkNotNullParameter(key, "key");
                    HashMap<String, Object> map = C814010Vpk.LIZ;
                    Object obj2 = map.get(key);
                    map.put(key, obj);
                    EventBusWrapper.post(new C814090Vps(key, obj2, obj));
                    if (iReturn != null) {
                        iReturn.onSuccess(null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.set56", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("getAdItem", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Vpl
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "empty params");
                        return;
                    }
                    return;
                }
                try {
                    String key = JSONObjectProtectorUtils.getString(jSONObject, "key");
                    Intrinsics.checkNotNull(key);
                    Intrinsics.checkNotNullParameter(key, "key");
                    Object obj = C814010Vpk.LIZ.get(key);
                    if (obj != null) {
                        if (iReturn != null) {
                            iReturn.onSuccess(obj);
                        }
                    } else if (iReturn != null) {
                        iReturn.onFailed(-1, "value is null");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.get102", "h", "java/lang/Exception", ProfileManager.VERSION);
                    Intrinsics.checkNotNull(iReturn);
                    iReturn.onFailed(-1, e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("deleteSearchHistory", ISearchService.Companion.LIZ(companion).LLLFZ(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("getSearchHistory", ISearchService.Companion.LIZ(companion).LLLLJ(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("enterSearchVideoList", iJavaMethodY);
        dMTJsBridge.registerJavaMethod("getABTestParams", new GetABTest(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("getSettings", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0l9g
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                try {
                    iReturn.onSuccess(new JSONObject(CrossPlatformLegacyServiceImpl.createICrossPlatformLegacyServicebyMonsterPlugin(false).getSettingsString()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.get30", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, "");
                }
            }
        });
        dMTJsBridge.registerJavaMethod("captureWebView", new C1571230qsg(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("orderResult", new IJavaMethod() { // from class: X.0Br4
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                JSONObject jSONObject2;
                if (jsMsg != null && (jSONObject2 = jsMsg.params) != null) {
                    try {
                        EventBusWrapper.post(new MeiweiOrderEvent(jSONObject2.optString("type"), jsMsg.params.optInt("result")));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.poi178", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        });
        dMTJsBridge.registerJavaMethod("isAppInstall", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Vfw
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "packageName");
                if (ThirdApkUtils.isAppInstall(AppContextManager.INSTANCE.getApplicationContext(), string)) {
                    iReturn.onSuccess(new JSONObject());
                } else {
                    iReturn.onFailed(-1, string);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("appSetting", new C1350250l8G(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("closeKrCopyright", new IJavaMethod() { // from class: X.0VxO
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                EventBusWrapper.post(new C818730VxM());
            }
        });
        final WeakReference<Context> weakReference7 = this.mContextRef;
        dMTJsBridge.registerJavaMethod("miniGamePayResult", new IJavaMethod(weakReference7) { // from class: X.1G2x
            public final WeakReference<Context> a;

            {
                this.a = weakReference7;
            }

            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg jsMsg, JSONObject jSONObject) {
                JSONObject jSONObject2;
                if ((C537890KwS.LIZIZ(this.a.get()) instanceof AbsBulletContainerActivity) && (jSONObject2 = jsMsg.params) != null) {
                    int iOptInt = jSONObject2.optInt("status");
                    String strOptString = jSONObject.optString("msg");
                    MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
                    builder.code(iOptInt);
                    builder.type("game_pay");
                    builder.message(strOptString);
                    MiniAppManager.inst().setPayResult(builder.build());
                }
            }
        });
        dMTJsBridge.registerJavaMethod("uploadALog", new C1279080jHT(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("monitorLog", new BaseCommonJavaMethod() { // from class: X.0jJa
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject != null && jSONObject.length() != 0) {
                    String strOptString = jSONObject.optString("log_type");
                    if (TextUtils.isEmpty(strOptString)) {
                        if (iReturn != null) {
                            iReturn.onFailed(0, "log_type is empty");
                            return;
                        }
                        return;
                    }
                    String strOptString2 = jSONObject.optString("service");
                    if (TextUtils.equals(strOptString, "service_monitor") && TextUtils.isEmpty(strOptString2)) {
                        if (iReturn != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("service is required while log_type=");
                            sb.append(strOptString);
                            iReturn.onFailed(0, StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    Object objOpt = jSONObject.opt("status");
                    if (objOpt != null) {
                        jSONObject2.put("status", objOpt);
                    }
                    Object objOpt2 = jSONObject.opt("value");
                    if (objOpt2 != null) {
                        jSONObject2.put("value", objOpt2);
                    }
                    C1271630j5S.monitorCommonLog(strOptString, strOptString2, jSONObject2);
                    if (iReturn != null) {
                        iReturn.onSuccess(null);
                        return;
                    }
                    return;
                }
                if (iReturn != null) {
                    iReturn.onFailed(0, "params is empty");
                }
            }
        });
        dMTJsBridge.registerJavaMethod("mpinfo", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0e7A
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(iesJsBridge2);
                Intrinsics.checkNotNullParameter(iesJsBridge2, "bridge");
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                String jsSdkVersion;
                try {
                    IMiniAppService service = MiniAppServiceProxy.inst().getService();
                    JSONObject jSONObject2 = new JSONObject();
                    if (service != null) {
                        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                        jsSdkVersion = service.getJsSdkVersion((Application) applicationContext);
                    } else {
                        jsSdkVersion = null;
                    }
                    jSONObject2.put("js_sdk_version", jsSdkVersion);
                    if (iReturn != null) {
                        iReturn.onRawSuccess(jSONObject2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.get91", "h", "java/lang/Exception", ProfileManager.VERSION);
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "");
                    }
                }
            }
        });
        BaseCommonJavaMethod baseCommonJavaMethod37 = new BaseCommonJavaMethod(this) { // from class: X.0qN5
            public final InterfaceC1551920qNX a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            {
                Intrinsics.checkNotNullParameter(this, "eventObserver");
                this.a = this;
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject != null && jSONObject.optString(MiPushMessage.KEY_TITLE) != null) {
                    this.a.getClass();
                }
            }
        };
        baseCommonJavaMethod37.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("setTitle", baseCommonJavaMethod37);
        dMTJsBridge.registerJavaMethod("jumpToLive", new BaseCommonJavaMethod() { // from class: X.0Vq4
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                LiveOuterService.LLLLLLIL().getLive().openLiveRecordByJSB(jSONObject);
            }
        });
        LiveOuterService.LLLLLLIL().LLL().getClass();
        dMTJsBridge.registerJavaMethod("isLivePluginInstall", new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Ked
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (C2329561G0p.LIZ.hasPluginInstalled()) {
                    if (iReturn != null) {
                        iReturn.onSuccess(new JSONObject());
                    }
                } else {
                    if (iReturn == null) {
                        return;
                    }
                    iReturn.onFailed(-1, "live plugin unInstalled");
                }
            }
        });
        BaseCommonJavaMethod baseCommonJavaMethod38 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0crT
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    iReturn.onFailed(0, "no params found");
                    return;
                }
                String strOptString = jSONObject.optString("data");
                if (TextUtils.isEmpty(strOptString)) {
                    iReturn.onFailed(0, "no data in params");
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(strOptString);
                String strOptString2 = jSONObject2.optString("article_title");
                if (TextUtils.isEmpty(strOptString2)) {
                    iReturn.onFailed(0, "no article_title in data");
                } else {
                    if (TextUtils.isEmpty(jSONObject2.optString("micro_app_id"))) {
                        iReturn.onFailed(0, "no micro_app_id in data");
                        return;
                    }
                    if (this.mContextRef != null) {
                        EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", AnchorBusinessType.ARTICLE.getTYPE(), strOptString, strOptString2, "", 1)));
                    }
                    iReturn.onSuccess(1);
                }
            }
        };
        baseCommonJavaMethod38.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("chooseArticleWithInfo", baseCommonJavaMethod38);
        dMTJsBridge.registerJavaMethod("updateNavBar", new BaseCommonJavaMethod() { // from class: X.0pNl
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("topbar_type", "");
                } else {
                    strOptString = null;
                }
                EventBusWrapper.post(new C1513630pNm(strOptString));
                if (iReturn != null) {
                    iReturn.onSuccess(null);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("fileSelection", new C537430Kvi(this.mContextRef, iesJsBridge2));
        dMTJsBridge.registerJavaMethod("internationalRegionalSelection", new C2330121G2t(this.mContextRef, iesJsBridge2));
        BaseCommonJavaMethod baseCommonJavaMethod39 = new BaseCommonJavaMethod() { // from class: X.15pe
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                Context actContext;
                if (jSONObject == null || (actContext = getActContext()) == null) {
                    return;
                }
                C20681715pc c20681715pc = new C20681715pc();
                c20681715pc.LIZ = jSONObject.optString("platform");
                c20681715pc.LIZIZ = jSONObject.optString("web_url");
                c20681715pc.LIZJ = jSONObject.optString("web_url_v2");
                c20681715pc.LIZLLL = jSONObject.optString("pic_url");
                c20681715pc.LJ = jSONObject.optString(MiPushMessage.KEY_TITLE);
                c20681715pc.LJFF = jSONObject.optString("desc");
                c20681715pc.LJI = jSONObject.optString("share_template");
                String str = c20681715pc.LIZIZ;
                if (str != null && str.length() != 0) {
                    String str2 = c20681715pc.LIZ;
                    if (str2 != null) {
                        int iHashCode = str2.hashCode();
                        if (iHashCode != -791575966) {
                            if (iHashCode != 3364) {
                                if (iHashCode != 3616 || !str2.equals("qq")) {
                                    return;
                                }
                            } else {
                                if (!str2.equals("im")) {
                                    return;
                                }
                                WebShareInfo webShareInfo = new WebShareInfo(c20681715pc.LJ, c20681715pc.LJFF, c20681715pc.LIZLLL, c20681715pc.LIZIZ, c20681715pc.LIZJ, null, null, null);
                                WebSharePackage.Companion companion2 = WebSharePackage.Companion;
                                String str3 = c20681715pc.LIZIZ;
                                Intrinsics.checkNotNull(str3);
                                WebSharePackage webInfo = companion2.parseWebInfo(actContext, webShareInfo, str3);
                                EnterRelationParams.V2.getClass();
                                EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(1, null);
                                builderLIZ.LIZ.b = webInfo;
                                builderLIZ.setCallback(new Callback() { // from class: X.15pm
                                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                                    public final void run(Object obj) {
                                        RelationPanelData relationPanelData = (RelationPanelData) obj;
                                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                                        if (iReturn2 != null) {
                                            if (relationPanelData.getShareStatus() == 1) {
                                                iReturn2.onSuccess("", relationPanelData.getShareStatus(), "share succeed");
                                            } else {
                                                iReturn2.onFailed(relationPanelData.getShareStatus(), "share failed");
                                            }
                                        }
                                    }
                                });
                                IMProxy.get().getContactSelectPanelService().enterChooseContact(actContext, builderLIZ.LIZ);
                                return;
                            }
                        } else if (!str2.equals("weixin")) {
                            return;
                        }
                        CommandServiceImpl.LIZJ().LJII(actContext, c20681715pc);
                        return;
                    }
                    return;
                }
                if (iReturn != null) {
                    iReturn.onFailed(0, "webUrl is null");
                }
            }
        };
        baseCommonJavaMethod39.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("tokenShare", baseCommonJavaMethod39);
        BaseCommonJavaMethod baseCommonJavaMethod40 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0cqN
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }
        };
        baseCommonJavaMethod40.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("donationShare", baseCommonJavaMethod40);
        BaseCommonJavaMethod baseCommonJavaMethod41 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Kea
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final BaseCommonJavaMethod attach(WeakReference<Context> contextRef2) {
                Intrinsics.checkNotNullParameter(contextRef2, "contextRef");
                Object obj = (Context) contextRef2.get();
                if (obj instanceof LifecycleOwner) {
                    ((LifecycleOwner) obj).getLifecycle().addObserver(this);
                }
                super.attach(contextRef2);
                return this;
            }
        };
        baseCommonJavaMethod41.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("onBackPressed", baseCommonJavaMethod41);
        C821860W5t c821860W5t = new C821860W5t(iesJsBridge2);
        c821860W5t.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("monitorScreenshot", c821860W5t);
        C1558650qYO c1558650qYO = new C1558650qYO(iesJsBridge2);
        c1558650qYO.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("requestPermission", c1558650qYO);
        C19859712gK c19859712gK = new C19859712gK(iesJsBridge2);
        c19859712gK.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("preparePay", c19859712gK);
        BaseCommonJavaMethod baseCommonJavaMethod42 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0pLN
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                Activity activity;
                if (jSONObject == null || iReturn == null) {
                    return;
                }
                String strOptString = jSONObject.optString("infoStr");
                if (strOptString != null && strOptString.length() != 0) {
                    Context actContext = getActContext();
                    if ((actContext instanceof Activity) && (activity = (Activity) actContext) != null) {
                        TTCJPayUtils.Companion.getInstance().authAlipay(activity, strOptString, true, new TTCJPayAlipayAuthCallback() { // from class: X.0KaD
                            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback
                            public final void onAuthResult(Map<String, String> map) {
                                Task.call(new ACallableS109S0200000_12(map, iReturn, 11), Task.UI_THREAD_EXECUTOR);
                            }
                        });
                        return;
                    }
                    return;
                }
                iReturn.onFailed(0, "infoStr is null");
            }
        };
        baseCommonJavaMethod42.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("authAlipay", baseCommonJavaMethod42);
        BaseCommonJavaMethod baseCommonJavaMethod43 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0jHY
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                GlobalAcViewModelImpl.LJIIJJI().LIZIZ(jSONObject);
            }
        };
        baseCommonJavaMethod43.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("updateCampaginKStatus", baseCommonJavaMethod43);
        BaseCommonJavaMethod baseCommonJavaMethod44 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Ve6
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (C19343610fH.LIZIZ.LIZIZ().LIZ()) {
                    if (iReturn != null) {
                        iReturn.onSuccess("", 1, "");
                    }
                } else {
                    if (iReturn == null) {
                        return;
                    }
                    iReturn.onFailed(0, "");
                }
            }
        };
        baseCommonJavaMethod44.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("requestAddressBookPermission", baseCommonJavaMethod44);
        OpenPhoneAreaMethod openPhoneAreaMethod = new OpenPhoneAreaMethod(iesJsBridge2);
        openPhoneAreaMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("choosePhoneArea", openPhoneAreaMethod);
        BaseCommonJavaMethod baseCommonJavaMethod45 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0cqP
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (this.mContextRef.get() == null) {
                    return;
                }
                Keva.getRepo("feedback_repo").storeBoolean("has_feedback", true);
            }
        };
        baseCommonJavaMethod45.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("hasFeedback", baseCommonJavaMethod45);
        C1346570l2K c1346570l2K = new C1346570l2K(iesJsBridge2);
        c1346570l2K.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("startMission", c1346570l2K);
        C1346770l2e c1346770l2e = new C1346770l2e(iesJsBridge2);
        c1346770l2e.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("startCommercePublish", c1346770l2e);
        BaseCommonJavaMethod baseCommonJavaMethod46 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0qN3
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                EventBusWrapper.post(new C1552100qNp("starAtlasMissionPage", jSONObject, null, null, iReturn));
            }
        };
        baseCommonJavaMethod46.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("starAtlasMissionPage", baseCommonJavaMethod46);
        BaseCommonJavaMethod baseCommonJavaMethod47 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Kex
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }
        };
        baseCommonJavaMethod47.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("switchToProAccount", baseCommonJavaMethod47);
        C1522760pcV c1522760pcV = new C1522760pcV(iesJsBridge2);
        c1522760pcV.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("startVideoCountdownTask", c1522760pcV);
        C1522750pcU c1522750pcU = new C1522750pcU(iesJsBridge2);
        c1522750pcU.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("getVideoCountdownInfo", c1522750pcU);
        BaseCommonJavaMethod baseCommonJavaMethod48 = new BaseCommonJavaMethod(iesJsBridge2) { // from class: X.0Kei
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                try {
                    Context context = this.mContextRef.get();
                    String strOptString = params.optString("item_id");
                    params.optString("video_uid");
                    if (TextUtils.isEmpty(strOptString)) {
                        iReturn.onFailed(-3, "invalid item_id");
                    } else {
                        if (context != null) {
                            Intrinsics.checkNotNull(strOptString);
                            C2271851DpM.LIZ(context, strOptString);
                            iReturn.onSuccess(null);
                            return;
                        }
                        iReturn.onFailed(-1, "context is null");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.j.rel27", "h", "java/lang/Exception", ProfileManager.VERSION);
                    iReturn.onFailed(-1, e.getMessage());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        baseCommonJavaMethod48.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("enterRelatedGameLiveFeed", baseCommonJavaMethod48);
        dMTJsBridge.registerJavaMethod("getGuestMode", ComplianceServiceProvider.businessService().provideGetGuestModeMethod(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("setGuestMode", ComplianceServiceProvider.businessService().provideSetGuestModeMethod(iesJsBridge2));
        dMTJsBridge.registerJavaMethod("hasLocalAdAccount", new C1551340qMb());
        C1349560l79 c1349560l79 = new C1349560l79(dMTJsBridge);
        this.d = c1349560l79;
        dMTJsBridge.registerJavaMethod("userFollowStatusChange", c1349560l79);
        JsBridge2 jsBridge2 = dMTJsBridge.getJsBridge2();
        if (jsBridge2 != null) {
            jsBridge2.LJFF("testSecure", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0n1c
                @Override // com.bytedance.ies.web.jsbridge2.BaseMethod
                public final PermissionGroup getPermissionGroup() {
                    return PermissionGroup.SECURE;
                }

                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                public final JSONObject invoke(JSONObject params, CallContext context) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Context context2 = context.getContext();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("jsb test secure method success:\n");
                    sb.append(context.getUrl());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb), 0));
                    return null;
                }
            });
        }
        ComplianceServiceProvider.businessService().registerJSBridge(dMTJsBridge);
        final IESJsBridge iesJsBridge3 = dMTJsBridge.getIesJsBridge();
        BaseCommonJavaMethod baseCommonJavaMethod49 = new BaseCommonJavaMethod(iesJsBridge3) { // from class: X.0y6e
            public final HashMap<String, BaseCommonJavaMethod.IReturn> a = new HashMap<>();

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Subscribe
            public final void onSelectedChatMsg(C1720750ulq event) throws JSONException {
                BaseCommonJavaMethod.IReturn iReturn;
                Intrinsics.checkNotNullParameter(event, "event");
                String str = event.LIZJ;
                if (!TextUtils.isEmpty(str) && this.a.containsKey(str) && (iReturn = (BaseCommonJavaMethod.IReturn) TypeIntrinsics.asMutableMap(this.a).remove(str)) != null && !TextUtils.isEmpty(event.LIZIZ)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("msgList", event.LIZIZ);
                    if (IMExtensionsKt.isNonNullOrEmpty(event.LIZ)) {
                        try {
                            jSONObject.putOpt("rootMsg", event.LIZ);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.ope123", "osel1cha3ms", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    iReturn.onSuccess(jSONObject, 1, "");
                }
                HashMap<String, BaseCommonJavaMethod.IReturn> map = this.a;
                if (map == null || map.isEmpty()) {
                    EventBusWrapper.unregister(this);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00a8 A[PHI: r6
              0x00a8: PHI (r6v2 java.lang.String) = (r6v0 java.lang.String), (r6v3 java.lang.String) binds: [B:36:0x00a6, B:34:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:45:0x00bb A[PHI: r4
              0x00bb: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v7 java.lang.String) binds: [B:43:0x00b7, B:14:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00c0 A[PHI: r2 r4
              0x00c0: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:46:0x00bc, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
              0x00c0: PHI (r4v2 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:46:0x00bc, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r10, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r11) {
                /*
                    r9 = this;
                    r5 = 0
                    if (r10 == 0) goto Lc2
                    java.lang.String r0 = "extra"
                    java.lang.String r1 = r10.optString(r0)
                    r3 = 1
                    if (r1 == 0) goto Lc2
                    int r0 = r1.length()
                    if (r0 == 0) goto Lc2
                    java.lang.String r0 = "utf-8"
                    java.lang.String r1 = java.net.URLDecoder.decode(r1, r0)
                    java.lang.Class<com.google.gson.JsonObject> r0 = com.google.gson.JsonObject.class
                    java.lang.Object r1 = com.ss.android.ugc.aweme.utils.GsonUtil.fromJson(r1, r0)
                    com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1
                    if (r1 == 0) goto Lb6
                    java.lang.String r0 = "conversation_id"
                    com.google.gson.JsonElement r0 = r1.get(r0)
                    if (r0 == 0) goto Lb6
                    java.lang.String r4 = r0.getAsString()
                L2e:
                    java.lang.String r0 = "uid"
                    com.google.gson.JsonElement r0 = r1.get(r0)
                    if (r0 == 0) goto Lbb
                    java.lang.String r2 = r0.getAsString()
                L3a:
                    java.lang.String r0 = "nickname"
                    com.google.gson.JsonElement r0 = r1.get(r0)
                    if (r0 == 0) goto Lc0
                    java.lang.String r1 = r0.getAsString()
                L46:
                    if (r4 == 0) goto L4e
                    int r0 = r4.length()
                    if (r0 != 0) goto L74
                L4e:
                    boolean r0 = android.text.TextUtils.isEmpty(r2)
                    if (r0 != 0) goto L74
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    if (r0 != 0) goto L74
                    com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                    com.ss.android.ugc.aweme.im.service.service.IExternalConversationService r0 = r0.getConversationService()
                    java.lang.String r4 = r0.LJIJJ(r2)
                    com.ss.android.ugc.aweme.im.service.model.IMUser r5 = new com.ss.android.ugc.aweme.im.service.model.IMUser
                    r5.<init>()
                    r5.setUid(r2)
                    r5.setNickName(r1)
                    r5.setFake(r3)
                L74:
                    if (r4 == 0) goto L81
                    int r0 = r4.length()
                    if (r0 == 0) goto L81
                    java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn> r0 = r9.a
                    r0.put(r4, r11)
                L81:
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.register(r9)
                    com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
                    com.ss.android.ugc.aweme.im.service.service.IExternalConversationService r2 = r0.getConversationService()
                    java.lang.ref.WeakReference<android.content.Context> r0 = r9.mContextRef
                    java.lang.Object r3 = r0.get()
                    java.lang.String r0 = "null cannot be cast to non-null type android.app.Activity"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                    android.content.Context r3 = (android.content.Context) r3
                    java.lang.String r7 = ""
                    if (r10 == 0) goto La5
                    java.lang.String r0 = "msgList"
                    java.lang.String r6 = r10.optString(r0)
                    if (r6 != 0) goto La8
                La5:
                    r6 = r7
                    if (r10 == 0) goto Lb1
                La8:
                    java.lang.String r0 = "rootMsg"
                    java.lang.String r0 = r10.optString(r0)
                    if (r0 == 0) goto Lb1
                    r7 = r0
                Lb1:
                    r8 = 0
                    r2.LJIIIIZZ(r3, r4, r5, r6, r7, r8)
                    return
                Lb6:
                    r4 = r5
                    if (r1 == 0) goto Lbb
                    goto L2e
                Lbb:
                    r2 = r5
                    if (r1 == 0) goto Lc0
                    goto L3a
                Lc0:
                    r1 = r5
                    goto L46
                Lc2:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1848970y6e.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
        baseCommonJavaMethod49.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openConversation", baseCommonJavaMethod49);
        for (Pair<String, IJavaMethod> pair : XrtcProxyServiceImpl.LJJIJ().LJIJI(this.mContextRef, iesJsBridge3)) {
            dMTJsBridge.registerJavaMethod(pair.getFirst(), pair.getSecond());
        }
        final IESJsBridge iesJsBridge4 = dMTJsBridge.getIesJsBridge();
        BaseCommonJavaMethod baseCommonJavaMethod50 = new BaseCommonJavaMethod() { // from class: X.1194
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                WeakReference<Context> weakReference8 = this.mContextRef;
                if (weakReference8 != null && weakReference8.get() != null && jSONObject != null) {
                    String strOptString = jSONObject.optString("phone_number");
                    String strOptString2 = jSONObject.optString("phone_id");
                    String strOptString3 = jSONObject.optString("encrypt_key");
                    String strOptString4 = jSONObject.optString("log_tag");
                    String strOptString5 = jSONObject.optString("bussiness_from");
                    int iOptInt = jSONObject.optInt("sub_business_scenario");
                    int iOptInt2 = jSONObject.optInt("technology_support");
                    String strOptString6 = jSONObject.optString("custom_fields");
                    if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                        return;
                    }
                    if (StringUtils.equal("enterprise", strOptString5)) {
                        Context context = this.mContextRef.get();
                        OfflineInfo.Phone phone = new OfflineInfo.Phone();
                        phone.setPhone(strOptString);
                        phone.setEncryptKey(strOptString3);
                        phone.setPhoneId(strOptString2);
                        phone.setSmart(!TextUtils.isEmpty(strOptString3) ? 1 : 0);
                        AnonymousClass1196.LIZJ(phone, jSONObject);
                        C10WG c10wg = new C10WG();
                        c10wg.LIZ = iOptInt;
                        c10wg.LIZIZ = iOptInt2;
                        JSONObject jSONObjectLIZ = c10wg.LIZ();
                        HashMap map = new HashMap();
                        map.put("gscenario", jSONObjectLIZ);
                        EnterpriseServiceImpl.LJJJJLL().LJJJJI((Activity) context, Collections.singletonList(phone), strOptString4, map);
                        return;
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    String str = SmartPhoneSDKHelper.LIZ;
                    SmartPhoneSDKHelper smartPhoneSDKHelper = AnonymousClass1199.LIZ;
                    Activity activity = (Activity) this.mContextRef.get();
                    smartPhoneSDKHelper.getClass();
                    SmartPhoneSDKHelper.LIZIZ(activity, strOptString, strOptString2, strOptString3, strOptString4, strOptString6, null);
                }
            }
        };
        baseCommonJavaMethod50.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("makeCall", baseCommonJavaMethod50);
        C12V7 c12v7 = new C12V7(iesJsBridge4);
        c12v7.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("launchWXMiniPro", c12v7);
        BaseCommonJavaMethod baseCommonJavaMethod51 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.12gF
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                InterfaceC19859512gI interfaceC19859512gILIZIZ = C19859312gG.LIZ().LIZIZ(this.mContextRef, new C19858712gA(iReturn));
                Intrinsics.checkNotNull(jSONObject);
                interfaceC19859512gILIZIZ.LIZIZ(jSONObject);
            }
        };
        baseCommonJavaMethod51.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("pay", baseCommonJavaMethod51);
        BaseCommonJavaMethod baseCommonJavaMethod52 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0jds
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                if (jSONObject == null) {
                    return;
                }
                Context context = this.mContextRef.get();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_info");
                int iOptInt = jSONObject.optInt("service", -1);
                String strOptString = jSONObject.optString("sub_way", "");
                String strOptString2 = jSONObject.optString("ext", "{}");
                String strOptString3 = jSONObject.optString("referer", "");
                TTCJPayUtils companion2 = TTCJPayUtils.Companion.getInstance();
                companion2.setContext(context);
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                companion2.setAid(String.valueOf(appContextManager.getAppId()));
                companion2.setDid(DeviceRegisterManager.getDeviceId());
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("channel", appContextManager.getChannel());
                linkedHashMap.put("iid", DeviceRegisterManager.getInstallId());
                companion2.setRiskInfoParams(linkedHashMap);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("sessionid", C1280830jKI.LIZLLL());
                companion2.setLoginToken(linkedHashMap2);
                companion2.setObserver(new TTCJPayObserver() { // from class: X.0WAC
                    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                    public final void onMonitor(String str, int i, JSONObject jSONObject2) {
                    }

                    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                    public final void onPayCallback(TTCJPayResult tTCJPayResult) {
                    }

                    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                    public final void onWebViewInit(WeakReference<WebView> weakReference8) {
                    }

                    @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
                    public void onEvent(String str, Map<String, String> map) {
                        Map<String, String> linkedHashMap3 = map;
                        if (str != null) {
                            if (linkedHashMap3 == null) {
                                linkedHashMap3 = new LinkedHashMap<>();
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, linkedHashMap3, "com.ss.android.ugc.aweme.fe.method.TTPayMethod", "com.ss.android.ugc.aweme.fe.method.TTPayMethod$handle$1", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
                        }
                    }
                });
                if (jSONObjectOptJSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                companion2.pay(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, iOptInt, strOptString, strOptString3, strOptString2, new IH5PayCallback() { // from class: X.0jdt
                    @Override // com.android.ttcjpaysdk.ttcjpayapi.IH5PayCallback
                    public final void onResult(int i, String str) throws JSONException {
                        BaseCommonJavaMethod.IReturn iReturn2 = iReturn;
                        if (iReturn2 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("code", i);
                            jSONObject2.put("msg", str);
                            iReturn2.onSuccess(jSONObject2, i, str);
                        }
                        TTCJPayUtils.Companion.getInstance().releaseAll();
                    }
                });
            }
        };
        baseCommonJavaMethod52.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("ttpay", baseCommonJavaMethod52);
        BaseCommonJavaMethod baseCommonJavaMethod53 = new BaseCommonJavaMethod() { // from class: X.0cnb
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                AwemePaasTargetUtilsKt.call(new AObjectS192S0200000_24(this, jSONObject, 1));
            }
        };
        baseCommonJavaMethod53.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("asyncGoodsEditInfo", baseCommonJavaMethod53);
        BaseCommonJavaMethod baseCommonJavaMethod54 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0Key
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 0);
                if (iReturn != null) {
                    iReturn.onRawSuccess(jSONObject2);
                }
            }
        };
        baseCommonJavaMethod54.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("getGoodsInfo", baseCommonJavaMethod54);
        BaseCommonJavaMethod baseCommonJavaMethod55 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0Vn4
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                int i = 1;
                boolean z = false;
                if (jSONObject != null && jSONObject.has("taobaoUrl")) {
                    try {
                        ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                        String strOptString = jSONObject.optString("taobaoUrl");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        iCommerceServiceLIZIZ.goBindTaobao(strOptString, AppMonitor.INSTANCE.getCurrentActivity());
                        z = true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.com2.jum7", "h", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (iReturn != null) {
                    if (!z) {
                        i = -1;
                    }
                    iReturn.onSuccess(null, i, "");
                }
            }
        };
        baseCommonJavaMethod55.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("jumpTaobaoForBind", baseCommonJavaMethod55);
        BaseCommonJavaMethod baseCommonJavaMethod56 = new BaseCommonJavaMethod() { // from class: X.0qN2
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                boolean z;
                Context context = this.mContextRef.get();
                if (context == null) {
                    return;
                }
                if (jSONObject != null && jSONObject.has("openUrl")) {
                    z = true;
                } else {
                    z = false;
                }
                if (z || (jSONObject != null && jSONObject.has("webUrl"))) {
                    C1554510qRi.LIZJ(context, jSONObject.optString("webUrl"), jSONObject.optString("openUrl"), jSONObject.optString(MiPushMessage.KEY_TITLE));
                }
            }
        };
        baseCommonJavaMethod56.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("jumpTaobaoForCoupon", baseCommonJavaMethod56);
        BaseCommonJavaMethod baseCommonJavaMethod57 = new BaseCommonJavaMethod() { // from class: X.0cnd
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0017 A[PHI: r2
              0x0017: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:7:0x000d, B:9:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:8:0x000f A[PHI: r2
              0x000f: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:7:0x000d, B:5:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r12, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r13) {
                /*
                    r11 = this;
                    java.lang.String r3 = "STRING_NOT_SET"
                    if (r12 == 0) goto Lc
                    java.lang.String r0 = "goodPromotionID"
                    java.lang.String r2 = r12.optString(r0, r3)
                    if (r2 != 0) goto Lf
                Lc:
                    r2 = r3
                    if (r12 == 0) goto L17
                Lf:
                    java.lang.String r0 = "goodUrl"
                    java.lang.String r4 = r12.optString(r0, r3)
                    if (r4 != 0) goto L18
                L17:
                    r4 = r3
                L18:
                    r10 = 0
                    if (r12 == 0) goto L34
                    java.lang.String r0 = "ec_show_aweme_return"
                    org.json.JSONObject r1 = r12.optJSONObject(r0)
                L21:
                    boolean r0 = android.text.TextUtils.equals(r2, r3)
                    if (r0 != 0) goto L83
                    boolean r0 = android.text.TextUtils.equals(r4, r3)
                    if (r0 != 0) goto L83
                    android.content.Context r3 = r11.getActContext()
                    if (r3 != 0) goto L36
                    return
                L34:
                    r1 = r10
                    goto L21
                L36:
                    java.lang.String r0 = "com.taobao.taobao"
                    boolean r0 = com.ss.android.common.util.ToolUtils.isInstalledApp(r3, r0)
                    if (r0 == 0) goto L74
                    com.ss.android.ugc.aweme.commerce.service.ICommerceService r2 = X.C1027220cjF.LIZIZ()
                    if (r1 == 0) goto L6e
                    java.lang.String r0 = "commodity_id"
                    java.lang.String r5 = r1.optString(r0)
                    java.lang.String r0 = "commodity_type"
                    int r0 = r1.optInt(r0)
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    java.lang.String r6 = r0.toString()
                    java.lang.String r0 = "group_id"
                    java.lang.String r7 = r1.optString(r0)
                    java.lang.String r0 = "author_id"
                    java.lang.String r8 = r1.optString(r0)
                    java.lang.String r0 = "previous_page"
                    java.lang.String r9 = r1.optString(r0)
                L6a:
                    r2.openTaobao(r3, r4, r5, r6, r7, r8, r9, r10)
                    return
                L6e:
                    r5 = r10
                    r6 = r10
                    r7 = r10
                    r8 = r10
                    r9 = r10
                    goto L6a
                L74:
                    android.content.Intent r1 = new android.content.Intent
                    r1.<init>()
                    android.net.Uri r0 = android.net.Uri.parse(r4)
                    r1.setData(r0)
                    com.ss.android.newmedia.data.AppBaseUtils.LIZJ(r3, r1)
                L83:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1029940cnd.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
        baseCommonJavaMethod57.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openTaobaoGood", baseCommonJavaMethod57);
        C1279110jHW c1279110jHW = new C1279110jHW(iesJsBridge4);
        c1279110jHW.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("fetchTaoCommand", c1279110jHW);
        BaseCommonJavaMethod baseCommonJavaMethod58 = new BaseCommonJavaMethod() { // from class: X.0cna
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                JSONObject jSONObjectOptJSONObject;
                String strOptString2;
                String strOptString3;
                String strOptString4;
                String string;
                String strOptString5;
                String strOptString6;
                String strOptString7;
                Activity activity = ViewUtils.getActivity(getActContext());
                if (activity == null || jSONObject == null) {
                    return;
                }
                long jOptLong = jSONObject.optLong("promotion_source", -1L);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("ec_show_aweme_return");
                String strOptString8 = null;
                if (jSONObjectOptJSONObject2 != null) {
                    strOptString = jSONObjectOptJSONObject2.optString("commodity_id");
                } else {
                    strOptString = null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("buy_button");
                if (jSONObjectOptJSONObject3 != null) {
                    jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("links");
                } else {
                    jSONObjectOptJSONObject = null;
                }
                String str = "";
                if (jSONObjectOptJSONObject3 == null || (strOptString2 = jSONObjectOptJSONObject3.optString("h5_url", "")) == null) {
                    strOptString2 = "";
                }
                if (TextUtils.isEmpty(strOptString2) && (jSONObjectOptJSONObject == null || (strOptString2 = jSONObjectOptJSONObject.optString("h5_url", "")) == null)) {
                    strOptString2 = "";
                }
                if (jSONObjectOptJSONObject3 == null || (strOptString3 = jSONObjectOptJSONObject3.optString("small_app_url", "")) == null) {
                    strOptString3 = "";
                }
                if (TextUtils.isEmpty(strOptString3) && (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("small_app_url", "")) == null)) {
                    strOptString3 = "";
                }
                if (jSONObjectOptJSONObject3 == null || (strOptString4 = jSONObjectOptJSONObject3.optString("open_app_url", "")) == null) {
                    strOptString4 = "";
                }
                if (TextUtils.isEmpty(strOptString4)) {
                    if (jSONObjectOptJSONObject != null && (strOptString7 = jSONObjectOptJSONObject.optString("open_app_url", "")) != null) {
                        str = strOptString7;
                    }
                    strOptString4 = str;
                }
                if (jSONObjectOptJSONObject2 != null) {
                    string = Integer.valueOf(jSONObjectOptJSONObject2.optInt("commodity_type")).toString();
                    strOptString5 = jSONObjectOptJSONObject2.optString("group_id");
                    strOptString6 = jSONObjectOptJSONObject2.optString("author_id");
                    strOptString8 = jSONObjectOptJSONObject2.optString("previous_page");
                } else {
                    string = null;
                    strOptString5 = null;
                    strOptString6 = null;
                }
                C1042560d7z c1042560d7z = new C1042560d7z(string, strOptString5, strOptString6, strOptString8);
                C1028670cla c1028670cla = new C1028670cla();
                c1028670cla.LIZJ = strOptString;
                c1028670cla.LIZLLL = String.valueOf(jOptLong);
                c1028670cla.LJ = "full_screen_card";
                C1027220cjF.LIZIZ().openThirdPlatform(activity, new C1042500d7t(jOptLong, strOptString, strOptString2, strOptString3, strOptString4, c1042560d7z, c1028670cla));
            }
        };
        baseCommonJavaMethod58.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("purchasePlatformGoods", baseCommonJavaMethod58);
        OpenECommerceLegalModalMethod openECommerceLegalModalMethod = new OpenECommerceLegalModalMethod();
        openECommerceLegalModalMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("openECommerceLegalModal", openECommerceLegalModalMethod);
        BaseCommonJavaMethod baseCommonJavaMethod59 = new BaseCommonJavaMethod() { // from class: X.0Vn2
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                String strOptString;
                if (jSONObject == null) {
                    strOptString = null;
                } else {
                    try {
                        strOptString = jSONObject.optString("item_id");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.com2.fet21", "h", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                if (!TextUtils.isEmpty(strOptString) && iReturn != null) {
                    iReturn.onSuccess(new JSONObject().put("aweme", GsonUtil.toJson(C1027220cjF.LIZIZ().getAwemeById(strOptString))));
                }
            }
        };
        baseCommonJavaMethod59.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("fetchFeedsAwemeData", baseCommonJavaMethod59);
        BaseCommonJavaMethod baseCommonJavaMethod60 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0cq7
            public JSONObject a;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                int i;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                String strOptString = params.optString("id");
                JSONObject jSONObject = new JSONObject();
                if (strOptString != null) {
                    this.a = C337610D5g.LIZ.get(strOptString);
                }
                if (this.a == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                jSONObject.put("code", i);
                jSONObject.put("data", this.a);
                iReturn.onRawSuccess(jSONObject);
                Intrinsics.checkNotNull(strOptString);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", strOptString);
                jSONObject2.put("is_rifle", false);
                ApmAgent.monitorStatusAndEvent("ec_get_rifle_mega_object", i, jSONObject2, null, null);
            }
        };
        baseCommonJavaMethod60.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("getMegaObject", baseCommonJavaMethod60);
        BaseCommonJavaMethod baseCommonJavaMethod61 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0cq9
            public String a;
            public JSONObject b;

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void handle(org.json.JSONObject r6, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod.IReturn r7) throws org.json.JSONException {
                /*
                    r5 = this;
                    java.lang.String r0 = "params"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "iReturn"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    java.lang.String r0 = "id"
                    java.lang.String r0 = r6.optString(r0)
                    r5.a = r0
                    java.lang.String r0 = "object"
                    org.json.JSONObject r0 = r6.optJSONObject(r0)
                    r5.b = r0
                    org.json.JSONObject r4 = new org.json.JSONObject
                    r4.<init>()
                    java.lang.String r3 = r5.a
                    java.lang.String r2 = "code"
                    if (r3 == 0) goto L35
                    org.json.JSONObject r1 = r5.b
                    if (r1 == 0) goto L3d
                    java.util.HashMap<java.lang.String, org.json.JSONObject> r0 = X.C337610D5g.LIZ
                    r0.put(r3, r1)
                L2e:
                    r0 = 0
                    org.json.JSONObject r0 = r4.put(r2, r0)
                    if (r0 != 0) goto L39
                L35:
                    r0 = 1
                    r4.put(r2, r0)
                L39:
                    r7.onRawSuccess(r4)
                    return
                L3d:
                    java.util.HashMap<java.lang.String, org.json.JSONObject> r0 = X.C337610D5g.LIZ
                    r0.remove(r3)
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1031500cq9.handle(org.json.JSONObject, com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod$IReturn):void");
            }
        };
        baseCommonJavaMethod61.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("setMegaObject", baseCommonJavaMethod61);
        BaseCommonJavaMethod baseCommonJavaMethod62 = new BaseCommonJavaMethod(iesJsBridge4) { // from class: X.0qNi
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject params, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("biometric_params", ProfileManager.VERSION);
                jSONObject2.put("is_jailbreak", "2");
                TTCJPayUtils.Companion companion2 = TTCJPayUtils.Companion;
                jSONObject2.put("cj_sdk", companion2.getInstance().getSDKVersion());
                jSONObject2.put("finance_risk", companion2.getInstance().getFinanceRisk());
                jSONObject2.put("bio_type", ProfileManager.VERSION);
                jSONObject.put("code", 1);
                jSONObject.put("data", jSONObject2);
                iReturn.onRawSuccess(jSONObject);
            }
        };
        baseCommonJavaMethod62.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("getCjInfo", baseCommonJavaMethod62);
        Context context = this.mContextRef.get();
        if (context != null && (hostBridgeMethods = CommerceService.createICommerceServicebyMonsterPlugin(false).getHostBridgeMethods(context, iesJsBridge4)) != null) {
            for (Map.Entry<String, Object> entry : hostBridgeMethods.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof IJavaMethod) {
                    dMTJsBridge.registerJavaMethod(key, (IJavaMethod) value);
                }
            }
        }
        IAdLandPageService iAdLandPageServiceLIZ = AdLandPageServiceImpl.LIZ();
        if (iAdLandPageServiceLIZ != null && (crossBridgeMethod = iAdLandPageServiceLIZ.getCrossBridgeMethod()) != null) {
            for (Map.Entry<String, Object> entry2 : crossBridgeMethod.entrySet()) {
                if (entry2.getValue() instanceof IJavaMethod) {
                    dMTJsBridge.registerJavaMethod(entry2.getKey(), (IJavaMethod) entry2.getValue());
                }
            }
        }
        AdCardServiceImpl.LIZ().createAdCardMethod(this.mContextRef).LJI(dMTJsBridge);
        dMTJsBridge.registerJavaMethod("closeLoading", new C1552160qNv(dMTJsBridge.getIesJsBridge()));
        dMTJsBridge.registerJavaMethod("didFinishLoad", new C805940Vcj(dMTJsBridge.getIesJsBridge()));
        final IESJsBridge iesJsBridge5 = dMTJsBridge.getIesJsBridge();
        dMTJsBridge.registerJavaMethod("sendThirdTrack", new BaseCommonJavaMethod(iesJsBridge5) { // from class: X.0crU
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (jSONObject == null) {
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("track_url_list");
                String strOptString = jSONObject.optString("track_label");
                String strOptString2 = jSONObject.optString("creative_id");
                String strOptString3 = jSONObject.optString("log_extra");
                jSONObject.optString("ad_id");
                jSONObject.optString("group_id");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        ArrayList arrayList = new ArrayList();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString4 = jSONArrayOptJSONArray.optString(i);
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                            arrayList.add(strOptString4);
                        }
                        ISendTrackService.LIZ.getClass();
                        ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
                        Intrinsics.checkNotNull(strOptString2);
                        iSendTrackServiceLIZ.track(strOptString, arrayList, StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString2), strOptString3);
                        if (iReturn != null) {
                            iReturn.onSuccess(null);
                            return;
                        }
                        return;
                    }
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "empty trackLabel or creativeId");
                        return;
                    }
                    return;
                }
                if (iReturn != null) {
                    iReturn.onFailed(-1, "empty track_url_list");
                }
            }
        });
        final IESJsBridge iesJsBridge6 = dMTJsBridge.getIesJsBridge();
        dMTJsBridge.registerJavaMethod("getLiveGameParams", new BaseCommonJavaMethod(iesJsBridge6) { // from class: X.0crR
            public static final JSONObject a = new JSONObject();

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (iReturn != null) {
                    iReturn.onSuccess(a);
                }
            }
        });
        final IESJsBridge iesJsBridge7 = dMTJsBridge.getIesJsBridge();
        dMTJsBridge.registerJavaMethod("getWebViewInfo", new BaseCommonJavaMethod(iesJsBridge7) { // from class: X.0p9G
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                final int iHashCode;
                WebView webView;
                IESJsBridge iESJsBridge = this.mJsBridge;
                if (iESJsBridge != null && (webView = iESJsBridge.getWebView()) != null) {
                    iHashCode = webView.hashCode();
                } else {
                    iHashCode = 0;
                }
                EventBusWrapper.post(new Object(iHashCode, iReturn) { // from class: X.0p9H
                    public final int LIZ;
                    public final BaseCommonJavaMethod.IReturn LIZIZ;

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C1504640p9H)) {
                            return false;
                        }
                        C1504640p9H c1504640p9H = (C1504640p9H) obj;
                        return this.LIZ == c1504640p9H.LIZ && Intrinsics.areEqual(this.LIZIZ, c1504640p9H.LIZIZ);
                    }

                    public final int hashCode() {
                        int i = this.LIZ * 31;
                        BaseCommonJavaMethod.IReturn iReturn2 = this.LIZIZ;
                        return i + (iReturn2 == null ? 0 : iReturn2.hashCode());
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("GetStatusEvent(webViewHash=");
                        sb.append(this.LIZ);
                        sb.append(", iReturn=");
                        sb.append(this.LIZIZ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = iHashCode;
                        this.LIZIZ = iReturn;
                    }
                });
            }
        });
        IAdCardService iAdCardServiceLIZ = AdCardServiceImpl.LIZ();
        iAdCardServiceLIZ.registerCommercePageMethod(this.mContextRef, dMTJsBridge);
        IAdLandPageService.CC.get().registerAdLightWebPageMethod(dMTJsBridge, null);
        iAdCardServiceLIZ.registerLiveAdBusinessMethod(this.mContextRef, dMTJsBridge);
        WeakReference<Context> weakReference8 = this.mContextRef;
        if (weakReference8 != null) {
            iAdCardServiceLIZ.registerAdCommonJsMethod(weakReference8, dMTJsBridge);
        }
        iAdCardServiceLIZ.registerIsRewardedMethod(dMTJsBridge);
        IRewardedAdHostService iRewardedAdHostServiceLJII = RewardedAdHostService.LJII();
        this.mContextRef.get();
        iRewardedAdHostServiceLJII.LJ(dMTJsBridge);
        InterfaceC1557730qWu interfaceC1557730qWuLIZ = AnchorServiceProvider.LIZ();
        if (interfaceC1557730qWuLIZ != null) {
            for (Map.Entry<String, Object> entry3 : interfaceC1557730qWuLIZ.getAnchorBridges(dMTJsBridge.getIesJsBridge()).entrySet()) {
                Object value2 = entry3.getValue();
                if (value2 instanceof BaseCommonJavaMethod) {
                    dMTJsBridge.registerJavaMethod(entry3.getKey(), (BaseCommonJavaMethod) value2);
                }
            }
        }
        iAdCardServiceLIZ.registerGetShakeSettingsStatusMethod(dMTJsBridge);
        iAdCardServiceLIZ.registerSetShakeComplianceParametersMethod(dMTJsBridge);
        IWalletService iWalletServiceCreateIWalletServicebyMonsterPlugin = WalletService.createIWalletServicebyMonsterPlugin(false);
        if (iWalletServiceCreateIWalletServicebyMonsterPlugin != null && (mapBuildJavaMethods = iWalletServiceCreateIWalletServicebyMonsterPlugin.buildJavaMethods(this.mContextRef, dMTJsBridge.getIesJsBridge())) != null) {
            for (Map.Entry<String, IJavaMethod> entry4 : mapBuildJavaMethods.entrySet()) {
                dMTJsBridge.registerJavaMethod(entry4.getKey(), entry4.getValue());
            }
        }
        DouplusShowResultMethod douplusShowResultMethod = new DouplusShowResultMethod();
        douplusShowResultMethod.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("dpShowResult", douplusShowResultMethod);
        BaseCommonJavaMethod baseCommonJavaMethod63 = new BaseCommonJavaMethod() { // from class: X.0VpS
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                Boolean boolValueOf;
                String strOptString = null;
                if (jSONObject != null) {
                    boolValueOf = Boolean.valueOf(jSONObject.optBoolean("isSuccess", false));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    String strOptString2 = jSONObject.optString("alert_title");
                    String strOptString3 = jSONObject.optString("alert_message");
                    Context context2 = this.mContextRef.get();
                    if (context2 != null) {
                        Activity activity = ViewUtils.getActivity(context2);
                        if (activity != null) {
                            context2 = activity;
                        }
                        DmtDialog.Builder builder = new DmtDialog.Builder(context2);
                        builder.setTitle(strOptString2);
                        builder.setMessage(strOptString3);
                        builder.setPositiveButton(R.string.__res_0x7f1125b2, (DialogInterface.OnClickListener) null);
                        builder.create().showDmtDialog();
                    }
                } else {
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("toast_content");
                    }
                    Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    DmtToast.makeNeutralToast(applicationContext, strOptString).show();
                }
                EventBusWrapper.post(new C19862012gh("order_check"));
            }
        };
        baseCommonJavaMethod63.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("handleOrderResult", baseCommonJavaMethod63);
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null && (mapProvideIJavaMethods = iLiveOuterServiceLLLLLLIL.provideIJavaMethods(this.mContextRef, dMTJsBridge.getIesJsBridge())) != null && !mapProvideIJavaMethods.isEmpty()) {
            for (Map.Entry<String, IJavaMethod> entry5 : mapProvideIJavaMethods.entrySet()) {
                if (!TextUtils.isEmpty(entry5.getKey()) && entry5.getValue() != null) {
                    dMTJsBridge.registerJavaMethod(entry5.getKey(), entry5.getValue());
                }
            }
        }
        Map<String, IJavaMethod> mapLIZ = ((C806010Vcq) AccountProxyService.hybridService()).LIZ(this.mContextRef, dMTJsBridge.getIesJsBridge());
        if (mapLIZ != null) {
            for (Map.Entry<String, IJavaMethod> entry6 : mapLIZ.entrySet()) {
                dMTJsBridge.registerJavaMethod(entry6.getKey(), entry6.getValue());
            }
        }
        Map<String, IJavaMethod> mapLJIJJLI = AntiAddictionServiceImpl.LIZIZ().LJIJJLI();
        if (mapLJIJJLI != null) {
            for (Map.Entry<String, IJavaMethod> entry7 : mapLJIJJLI.entrySet()) {
                dMTJsBridge.registerJavaMethod(entry7.getKey(), entry7.getValue());
            }
        }
        Map<String, BaseCommonJavaMethod> mapLJIJJ = OpenPlatformServiceImpl.LJJIII().LJIJJ(dMTJsBridge.getIesJsBridge());
        if (mapLJIJJ != null) {
            for (Map.Entry<String, BaseCommonJavaMethod> entry8 : mapLJIJJ.entrySet()) {
                String key2 = entry8.getKey();
                BaseCommonJavaMethod value3 = entry8.getValue();
                value3.attach(c1546420qEf);
                value3.attach(this.mContextRef);
                dMTJsBridge.registerJavaMethod(key2, value3);
            }
        }
        JsBridge2 jsBridge22 = dMTJsBridge.getJsBridge2();
        if (jsBridge22 != null) {
            jsBridge22.LJFF("openConfig", OpenPlatformServiceImpl.LJJIII().LJIILLIIL());
        }
        Map<String, Object> mapLLILL = PoiServiceImpl.LLJJJJLIIL().LLILL(dMTJsBridge.getIesJsBridge());
        if (mapLLILL != null) {
            for (Map.Entry<String, Object> entry9 : mapLLILL.entrySet()) {
                if (entry9.getValue() instanceof BaseCommonJavaMethod) {
                    String key3 = entry9.getKey();
                    BaseCommonJavaMethod baseCommonJavaMethod64 = (BaseCommonJavaMethod) entry9.getValue();
                    baseCommonJavaMethod64.attach(this.mContextRef);
                    dMTJsBridge.registerJavaMethod(key3, baseCommonJavaMethod64);
                }
            }
        }
        IESJsBridge iesJsBridge8 = dMTJsBridge.getIesJsBridge();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILearningService.class, false);
        if (serviceFromMap != null) {
            iLearningServiceLIZ = (ILearningService) serviceFromMap;
        } else {
            iLearningServiceLIZ = LearningServiceDouyinImpl.LIZ();
        }
        for (Map.Entry<String, Object> entry10 : iLearningServiceLIZ.getLearningCrossPlatformMethod(iesJsBridge8).entrySet()) {
            if (entry10.getValue() instanceof BaseCommonJavaMethod) {
                String key4 = entry10.getKey();
                BaseCommonJavaMethod baseCommonJavaMethod65 = (BaseCommonJavaMethod) entry10.getValue();
                baseCommonJavaMethod65.attach(this.mContextRef);
                dMTJsBridge.registerJavaMethod(key4, baseCommonJavaMethod65);
            }
        }
        final IESJsBridge iesJsBridge9 = dMTJsBridge.getIesJsBridge();
        dMTJsBridge.registerJavaMethod("componentDidMount", new BaseCommonJavaMethod(iesJsBridge9) { // from class: X.0gQm
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
                if (this.mJsBridge != null) {
                    EventBusWrapper.post(new Object() { // from class: X.0gQX
                    });
                }
            }
        });
        C2195521ApX c2195521ApX = new C2195521ApX(dMTJsBridge);
        this.b = c2195521ApX;
        c2195521ApX.attach(this.mContextRef);
        dMTJsBridge.registerJavaMethod("music", c2195521ApX);
        C1348240l51 c1348240l51 = new C1348240l51(dMTJsBridge);
        this.c = c1348240l51;
        dMTJsBridge.registerJavaMethod("musicCollectStatusChange", c1348240l51);
        dMTJsBridge.registerJavaMethod("musicCollect", new BaseCommonJavaMethod(dMTJsBridge) { // from class: X.0l2W
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                IESJsBridge iesJsBridge10;
                if (dMTJsBridge != null) {
                    iesJsBridge10 = dMTJsBridge.getIesJsBridge();
                } else {
                    iesJsBridge10 = null;
                }
                super(iesJsBridge10);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException, NumberFormatException {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "param is null");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                if (!AccountProxyService.userService().isLogin()) {
                    jSONObject2.put("status", -2);
                    jSONObject2.put("msg", "not login");
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                        return;
                    }
                    return;
                }
                String strOptString = jSONObject.optString("music_id", "");
                String strOptString2 = jSONObject.optString("collect_type", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() != 0) {
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() != 0) {
                        try {
                            Task<BaseResponse> taskCollectMusic = UserFavoritesApi.LIZ.collectMusic(strOptString, Integer.parseInt(strOptString2), "");
                            if (taskCollectMusic != null) {
                                taskCollectMusic.continueWith(new AContinuationS663S0100000_12(iReturn, 30), Task.UI_THREAD_EXECUTOR);
                                return;
                            }
                            return;
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.mus17.mus81", "h", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            jSONObject2.put("status", -1);
                            jSONObject2.put("msg", O.C("collectType is illegal: ", strOptString2));
                            if (iReturn != null) {
                                iReturn.onSuccess(jSONObject2);
                                return;
                            }
                            return;
                        }
                    }
                }
                jSONObject2.put("status", -1);
                jSONObject2.put("msg", "musicID or collectType is illegal");
                if (iReturn != null) {
                    iReturn.onSuccess(jSONObject2);
                }
            }
        });
        dMTJsBridge.registerJavaMethod("musicCollectStatus", new BaseCommonJavaMethod(dMTJsBridge) { // from class: X.0l2U
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                IESJsBridge iesJsBridge10;
                if (dMTJsBridge != null) {
                    iesJsBridge10 = dMTJsBridge.getIesJsBridge();
                } else {
                    iesJsBridge10 = null;
                }
                super(iesJsBridge10);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "param is null");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                if (!AccountProxyService.userService().isLogin()) {
                    jSONObject2.put("status", -2);
                    jSONObject2.put("msg", "not login");
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                        return;
                    }
                    return;
                }
                String strOptString = jSONObject.optString("music_id", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    jSONObject2.put("status", -1);
                    jSONObject2.put("msg", "musicID or collectType is illegal");
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                        return;
                    }
                    return;
                }
                Task<MusicDetail> taskQueryMusicById = MusicDetailApi.LIZ().queryMusicById(strOptString);
                if (taskQueryMusicById == null) {
                    return;
                }
                taskQueryMusicById.continueWith(new AContinuationS676S0100000_28(iReturn, 10), Task.UI_THREAD_EXECUTOR);
            }
        });
        dMTJsBridge.registerJavaMethod("musicCollectStatus", new BaseCommonJavaMethod(dMTJsBridge) { // from class: X.0l2U
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            /* JADX WARN: Illegal instructions before constructor call */
            {
                IESJsBridge iesJsBridge10;
                if (dMTJsBridge != null) {
                    iesJsBridge10 = dMTJsBridge.getIesJsBridge();
                } else {
                    iesJsBridge10 = null;
                }
                super(iesJsBridge10);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
                if (jSONObject == null) {
                    if (iReturn != null) {
                        iReturn.onFailed(-1, "param is null");
                        return;
                    }
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                if (!AccountProxyService.userService().isLogin()) {
                    jSONObject2.put("status", -2);
                    jSONObject2.put("msg", "not login");
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                        return;
                    }
                    return;
                }
                String strOptString = jSONObject.optString("music_id", "");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() == 0) {
                    jSONObject2.put("status", -1);
                    jSONObject2.put("msg", "musicID or collectType is illegal");
                    if (iReturn != null) {
                        iReturn.onSuccess(jSONObject2);
                        return;
                    }
                    return;
                }
                Task<MusicDetail> taskQueryMusicById = MusicDetailApi.LIZ().queryMusicById(strOptString);
                if (taskQueryMusicById == null) {
                    return;
                }
                taskQueryMusicById.continueWith(new AContinuationS676S0100000_28(iReturn, 10), Task.UI_THREAD_EXECUTOR);
            }
        });
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IMusicBridgeService.class, false);
        if (serviceFromMap2 != null) {
            musicBridgeService = (IMusicBridgeService) serviceFromMap2;
        } else {
            musicBridgeService = new MusicBridgeService();
        }
        for (Pair pair2 : musicBridgeService.LIZ(dMTJsBridge, this.mContextRef)) {
            dMTJsBridge.registerJavaMethod((String) pair2.getFirst(), (IJavaMethod) pair2.getSecond());
        }
        ALog.d("AmeJsMessageHandler", "ignore old novel bridge");
        ISearchService.Companion companion2 = ISearchService.LIZ;
        companion2.getClass();
        ISearchService.Companion.LIZ(companion2).LIZJ(dMTJsBridge, this.mContextRef);
        EnterpriseServiceImpl.LJJJJLL().LJJJJL(dMTJsBridge, this.mContextRef);
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(IESJsBridge.class, dMTJsBridge.getIesJsBridge());
        xContextProviderFactory.registerWeakHolder(Context.class, this.mContextRef.get());
        xContextProviderFactory.registerHolder(WebView.class, dMTJsBridge.getWebView());
        xContextProviderFactory.registerHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0pGe
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
            public final void sendJSEvent(String str, Map<String, ?> map) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                if (map != null) {
                    jSONObject = new JSONObject(map);
                }
                dMTJsBridge.sendJsEvent(str, jSONObject);
            }
        });
        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0pGf
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String str, XReadableMap xReadableMap) throws JSONException {
                DMTJsBridge dMTJsBridge2 = dMTJsBridge;
                JSONObject jSONObject = new JSONObject();
                if (xReadableMap != null) {
                    jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap);
                }
                dMTJsBridge2.sendJsEvent(str, jSONObject);
            }
        });
        try {
            AuthRecoveryManager.LIZ.getClass();
            AuthRecoveryManager.LIZ();
            XBridgeServiceInitializer.initialize();
            XBridgeServiceInitializer xBridgeServiceInitializer = XBridgeServiceInitializer.LIZ;
            IHostEventDepend iHostEventDepend = new IHostEventDepend() { // from class: X.0jGd
                @Override // com.bytedance.ies.xbridge.event.depend.IHostEventDepend
                public final void broadcastEvent(String str, Map<String, ?> map) throws JSONException {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("eventName", str);
                        jSONObject.put("data", new JSONObject(map));
                        C20786416Fn.LJIIIIZZ(jSONObject, new C1278570jGe(null));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.AmeJsMessageHandler$2", "broadcastEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            };
            xBridgeServiceInitializer.getClass();
            if (C1551350qMc.LIZIZ == null) {
                C1551350qMc c1551350qMc = new C1551350qMc();
                c1551350qMc.LIZ = iHostEventDepend;
                synchronized (c1551350qMc) {
                    if (C1551350qMc.LIZIZ == null) {
                        C1551350qMc.LIZIZ = c1551350qMc;
                    }
                }
            }
            C1505250pAG.LIZ();
            C1505310pAM.LIZ();
            C1506210pBo.LIZ(xContextProviderFactory, new C1506250pBs(dMTJsBridge));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.ame1", "regxbrmet", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final String getJSAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final boolean disableAllPermissionCheck() {
        return LocalTest.get().enableBoeJsAPIPermissionCheckBypass();
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final List<String> addPublicFunc() {
        super.addPublicFunc();
        this.mPublicFunc.add("openSchoolEdit");
        this.mPublicFunc.add("formDialogClose");
        this.mPublicFunc.add("openSchoolEdit");
        this.mPublicFunc.add("orderResult");
        return this.mPublicFunc;
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final List<String> addSecureFunc() {
        super.addSecureFunc();
        this.mSecureFunc.add("getCurrentLocation");
        this.mSecureFunc.add("getCurrentGCJLocation");
        return this.mSecureFunc;
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final void onDestroy() {
        C2195521ApX c2195521ApX = this.b;
        if (c2195521ApX != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ = C2195521ApX.LJIIIIZZ();
            if (interfaceC2194661Ao9LJIIIIZZ != null) {
                interfaceC2194661Ao9LJIIIIZZ.stop(new C18RH("STOP_FROM_PAGE_EXIT"));
            }
            InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ = c2195521ApX.LJIIIZ();
            if (interfaceC2194801AoNLJIIIZ != null) {
                interfaceC2194801AoNLJIIIZ.LJJJJZI(null);
            }
            ServiceCenter.LIZ.getClass();
            ServiceCenter.LJ("music_action_bridge");
            this.b = null;
        }
        C1348240l51 c1348240l51 = this.c;
        if (c1348240l51 != null) {
            EventBusWrapper.unregister(c1348240l51);
            this.c = null;
        }
        C1349560l79 c1349560l79 = this.d;
        if (c1349560l79 != null) {
            EventBusWrapper.unregister(c1349560l79);
            this.d = null;
        }
        super.onDestroy();
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final List<String> addSupportProtectedFunc() {
        super.addSupportProtectedFunc();
        this.mSupportProtectedFunc.add("userInfo");
        this.mSupportProtectedFunc.add("apiParam");
        this.mSupportProtectedFunc.add("openAweme");
        this.mSupportProtectedFunc.add("openSchema");
        this.mSupportProtectedFunc.add("openRecord");
        this.mSupportProtectedFunc.add("publishVideo");
        this.mSupportProtectedFunc.add("openBrowser");
        this.mSupportProtectedFunc.add("bindPhone");
        this.mSupportProtectedFunc.add("fetch");
        this.mSupportProtectedFunc.add("nativeStorage");
        this.mSupportProtectedFunc.add("fetchTaoCommand");
        this.mSupportProtectedFunc.add("sendLog");
        return this.mSupportProtectedFunc;
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler, X.InterfaceC1544870qCA
    public final void putAdInfo(JSONObject jSONObject) throws JSONException {
        super.putAdInfo(jSONObject);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0qNj] */
    public C1551570qMy(Context context) {
        super(context);
        this.e = new InterfaceC1507720pEF() { // from class: X.0qNj
            /* JADX WARN: Removed duplicated region for block: B:40:0x009e  */
            @Override // X.InterfaceC1507720pEF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1552090qNo r6, X.C1552080qNn r7) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest r2 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest
                    java.lang.String r4 = r6.LIZIZ
                    java.lang.String r3 = ""
                    if (r4 != 0) goto L9
                    r4 = r3
                L9:
                    java.lang.String r1 = r6.LIZ
                    if (r1 != 0) goto Le
                    r1 = r3
                Le:
                    org.json.JSONObject r0 = r6.LIZJ
                    if (r0 == 0) goto L16
                    java.lang.String r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                L16:
                    r2.<init>(r4, r1, r3)
                    java.lang.Exception r0 = r7.LIZIZ
                    if (r0 == 0) goto L3c
                    com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException r3 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException
                    java.lang.String r1 = "network_error"
                    java.lang.Exception r0 = r7.LIZIZ
                    r3.<init>(r1, r0)
                L26:
                    X.0qMy r0 = r5.LIZ
                    X.0qSZ r1 = r0.f
                    if (r1 == 0) goto L3b
                    boolean r0 = r1.LIZJ
                    if (r0 == 0) goto L3b
                    java.lang.Class<X.0qEd> r0 = X.InterfaceC1546400qEd.class
                    X.0qEi r0 = r1.LJIL(r0)
                    if (r0 == 0) goto L3b
                    r0.LJIIL(r2, r3)
                L3b:
                    return
                L3c:
                    org.json.JSONObject r0 = r7.LIZ
                    if (r0 == 0) goto L9e
                    java.lang.String r1 = "message"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L69
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = r0.optString(r1)
                    java.lang.String r0 = "success"
                    boolean r0 = r0.equals(r1)
                    if (r0 != 0) goto L69
                L56:
                    com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException r3 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException
                    java.lang.Exception r1 = new java.lang.Exception
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                    r1.<init>(r0)
                    java.lang.String r0 = "api_error"
                    r3.<init>(r0, r1)
                    goto L26
                L69:
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = "code"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L7c
                    org.json.JSONObject r0 = r7.LIZ
                    int r0 = r0.optInt(r1)
                L79:
                    if (r0 == 0) goto L9e
                    goto L56
                L7c:
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = "status_code"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L8d
                    org.json.JSONObject r0 = r7.LIZ
                    int r0 = r0.optInt(r1)
                    goto L79
                L8d:
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = "statusCode"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L9e
                    org.json.JSONObject r0 = r7.LIZ
                    int r0 = r0.optInt(r1)
                    goto L79
                L9e:
                    r3 = 0
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1552040qNj.LIZ(X.0qNo, X.0qNn):void");
            }
        };
        this.a = AmeJsMessageHandlerServiceImpl.createIAmeJsMessageHandlerServicebyMonsterPlugin(false);
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final boolean checkMiniAppEnable(Context context) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        MiniAppPluginSelector miniAppPluginSelector = MiniAppPluginSelector.LIZ;
        BizType bizType = BizType.MINI_APP;
        PluginType pluginType = PluginType.START_UP;
        miniAppPluginSelector.getClass();
        return iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(MiniAppPluginSelector.LIZIZ(bizType, pluginType).LIZJ());
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final boolean isSafeDomain(String str) {
        String host;
        int iIndexOf;
        if (!NetworkUtils.LIZJ(str)) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 27 || (iIndexOf = str.indexOf(92)) == -1) {
                host = Uri.parse(str).getHost();
            } else {
                host = Uri.parse(str.substring(0, iIndexOf)).getHost();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.ame1", "issafdom", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (host == null) {
            return false;
        }
        IAmeJsMessageHandlerService iAmeJsMessageHandlerService = this.a;
        if (iAmeJsMessageHandlerService != null) {
            if (iAmeJsMessageHandlerService.isSafeDomain(host, Collections.singletonList("host"))) {
                return true;
            }
        }
        return super.isSafeDomain(str);
    }

    @Override // com.ss.android.sdk.webview.BaseJsMessageHandler
    public final List<String> getSafeHost(List<String> list, boolean z) throws JSONException {
        List<String> listLIZ = C1520340pYb.LIZ(list, z);
        this.mSafeHost = listLIZ;
        return listLIZ;
    }
}
