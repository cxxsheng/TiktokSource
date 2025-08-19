package X;

import O.O;
import Y.AObjectS504S0100000_25;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.model.BridgeMonitorInfo;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostLogDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckCatReportJSBInfoAPI;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.bytedance.ug.sdk.luckycat.impl.lynx.LuckyFloatBarViewManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.bytedance.ug.sdk.luckycat.impl.project.ProjectActivity;
import com.bytedance.ug.sdk.luckycat.impl.route.TigerBlockRequestInterceptor;
import com.bytedance.ug.sdk.luckycat.service.ILynxPopupCallback;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.callback.IDogTokenListener;
import com.bytedance.ug.sdk.luckydog.api.callback.IServiceTimeListener;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IDoActionRequestCallback;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IHasActionCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALog;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.model.DeepLinkType;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.view.ILuckyLynxView;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService;
import com.bytedance.ug.sdk.route.LuckyRoute;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g79, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157360g79 {
    public static ILuckyBaseService LIZ() {
        C1158780g9R c1158780g9R = C1147940frx.LIZ;
        c1158780g9R.getClass();
        if (!C1158780g9R.LJ() && c1158780g9R.LIZJ()) {
            ILuckyBaseService iLuckyBaseService = (ILuckyBaseService) C1160330gBw.LIZ(C1155480g47.class, new ILuckyBaseService() { // from class: X.0g47
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onAccountBindUpdate() {
                    LuckyDogSDK.onAccountBindUpdate();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onPrivacyOk() {
                    LuckyDogSDK.onPrivacyOk();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean getABTestShouldShowCrossoverGuide() {
                    return LuckyDogSDK.getABTestShouldShowCrossoverGuide();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final Map<String, String> getSDKCommonParams() {
                    return LuckyDogSDK.getSDKCommonParams();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final long getServerTime() {
                    return LuckyDogSDK.getServerTime();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final ILuckyDogCommonSettingsService getSettingsService() {
                    return LuckyDogSDK.getSettingsService();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isSDKInited() {
                    return LuckyDogSDK.isSDKInited();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onBasicModeRefresh(boolean z) {
                    LuckyDogSDK.onBasicModeRefresh(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onTeenModeRefresh(boolean z) {
                    LuckyDogSDK.onTeenModeRefresh(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void putCommonParams(Map<String, String> map) {
                    LuckyDogSDK.putCommonParams(map);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void registerNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
                    LuckyDogSDK.registerNotifyCheckCrossCallback(interfaceC20475114xO);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void registerServerTimeListener(IServiceTimeListener iServiceTimeListener) {
                    LuckyDogSDK.registerServerTimeListener(iServiceTimeListener);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void setCrossOverGuideListener(AnonymousClass1508 anonymousClass1508) {
                    LuckyDogSDK.setCrossOverGuideListener(anonymousClass1508);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stopTaskById(String str) {
                    LuckyDogSDK.stopTaskById(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void unRegisterNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
                    LuckyDogSDK.unRegisterNotifyCheckCrossCallback(interfaceC20475114xO);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void unRegisterTaskClazz(String str) {
                    LuckyDogSDK.unRegisterTaskClazz(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void unregisterServerTimeListener(IServiceTimeListener iServiceTimeListener) {
                    LuckyDogSDK.unregisterServerTimeListener(iServiceTimeListener);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final String addCommonParams(String str) {
                    return LuckyDogSDK.addCommonParams(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isLuckyProxySchema(String str) {
                    return C633902So.LIZIZ(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean registerRouteInterceptor(LuckyRouteInterceptor luckyRouteInterceptor) {
                    return LuckyRoute.registerInterceptor(luckyRouteInterceptor);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onHostRouteFail(String str) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        luckyDogSDKImpl.onHostRouteFail(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onHostRouteStart(String str) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        luckyDogSDKImpl.onHostRouteStart(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onHostRouteSuccess(String str) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        luckyDogSDKImpl.onHostRouteSuccess(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void setAppId(String str) throws NumberFormatException {
                    LuckyDogSDK.setAppId(str);
                    LuckyCatConfigManager.getInstance().setAppId(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final String getRedirectSchema(String str) {
                    if (!TextUtils.isEmpty(str) && C633902So.LIZIZ(str)) {
                        return C1155740g4X.LIZ(null, str, null);
                    }
                    return str;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isLuckySchema(String str) {
                    if (!LuckyDogSDK.isLuckyDogSchema(str) && !C1154750g2w.LIZLLL(str)) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onDeviceIdUpdate(String str) {
                    LuckyDogSDK.onDeviceIdUpdate(str);
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (!LuckyCatConfigManager.getInstance().isDisable() && c1154750g2w.LIZIZ) {
                        c1154750g2w.LJ(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onAccountRefresh(boolean z) {
                    LuckyDogSDK.onAccountRefresh(z);
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        if (z) {
                            if (!LuckyCatConfigManager.getInstance().isEnableTTLiteInviteCodeRecognitionDialog()) {
                                C1146860fqD.LIZ.LIZIZ(null, true);
                            } else {
                                return;
                            }
                        }
                        if (LuckyCatConfigManager.getInstance().isEnableRedDot()) {
                            C1147680frX.LIZ.LIZ("onAccountRefresh");
                        }
                        if (LuckyCatConfigManager.getInstance().isUpdateSettingWhenAccountRefresh()) {
                            if (z) {
                                if (LuckyCatConfigManager.getInstance().isEnableKvsInitSettings()) {
                                    C1150120fvT c1150120fvT = C1140120ffL.LIZ;
                                    c1150120fvT.getClass();
                                    RunnableC436420GxB.LIZ(new RunnableC1150380fvt(new C1150340fvp(c1150120fvT)));
                                }
                            } else {
                                return;
                            }
                        } else if (!z) {
                            return;
                        }
                        C1150080fvP c1150080fvP = C1150080fvP.f;
                        c1150080fvP.getClass();
                        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                        if (luckyCatConfigManager != null && luckyCatConfigManager.isLogin() && !c1150080fvP.LIZIZ()) {
                            c1150080fvP.LIZJ();
                        }
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void updateSettings(JSONObject jSONObject) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    LuckyDogSDK.updateSettings(jSONObject);
                    LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                    C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
                    C1155500g49 c1155500g49 = c1155510g4A.b;
                    c1155500g49.getClass();
                    JSONObject jSONObjectOptJSONObject3 = null;
                    if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyCat")) != null) {
                        C1150310fvm c1150310fvmLIZ = c1155500g49.LIZ;
                        if (c1150310fvmLIZ == null) {
                            c1150310fvmLIZ = C1150310fvm.LIZ();
                            Intrinsics.checkExpressionValueIsNotNull(c1150310fvmLIZ, "SharePrefHelper.getInstance()");
                        }
                        c1150310fvmLIZ.LJI("cat_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                        synchronized (c1155510g4A) {
                            c1155510g4A.c = jSONObjectOptJSONObject2;
                            c1155510g4A.LJ(jSONObjectOptJSONObject2);
                        }
                    }
                    C1160410gC4.LIZJ("LuckyCatSettingsManger", "luckycat onAppSettingsUpdate");
                    C1152080fyd.LIZ().LIZIZ();
                    C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite");
                    if (jSONObject.has("sdk_key_LuckyDog")) {
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
                    }
                    try {
                        C1155490g48.LIZ = true;
                        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("common_dimension_white")) != null) {
                            C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite common_dimension_white: " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                            C1150310fvm.LIZ().LJFF("session_id_length", jSONObjectOptJSONObject.optInt("session_id_length", 5));
                            C1150310fvm.LIZ().LJII("switch_session_id", jSONObjectOptJSONObject.optBoolean("switch_session_id", false));
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("lucky_common_dimension_white_list");
                            if (jSONArrayOptJSONArray != null) {
                                C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite common_dimension_white_list: " + jSONObjectOptJSONObject);
                                C1150310fvm.LIZ().LJI("common_dimension_white", jSONArrayOptJSONArray.toString());
                            }
                            C1150310fvm.LIZ().LJII("android_enable_read_common_dimension_white", jSONObjectOptJSONObject.optBoolean("android_enable_read_common_dimension_white", false));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.CommonDimensionWhiteManager", "initWhite", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C1160410gC4.LIZIZ("CommonDimensionWhiteManager", "excetion: " + e.getMessage());
                    }
                    C1156280g5P.b.initDefaultGeckoClient();
                    C1155430g42 c1155430g42 = C1155430g42.LIZIZ;
                    C1155510g4A c1155510g4A2 = luckyCatSettingsManger.LIZ;
                    c1155510g4A2.LIZ();
                    c1155430g42.onAppSettingsUpdate(c1155510g4A2.c);
                    C1156450g5g.LIZIZ(new InterfaceC1156500g5l() { // from class: X.0g5e
                        @Override // X.InterfaceC1156500g5l
                        public final void LIZ(C1156440g5f c1156440g5f) {
                            C1156450g5g.LIZJ(new AObjectS504S0100000_25(c1156440g5f, 1));
                        }
                    });
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void executeTask(ActionTaskModel actionTaskModel, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.executeTask(actionTaskModel, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onDeviceStatusChanged(int i, Bundle bundle) throws JSONException {
                    LuckyDogSDK.onDeviceStatusChanged(i, bundle);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void registerTaskClazz(String str, Class<? extends BaseActionTaskExecutor> cls) {
                    LuckyDogSDK.registerTaskClazz(str, cls);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashPopTaskById(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.stashPopTaskById(str, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashPopTaskByType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.stashPopTaskByType(str, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashPopTaskByUniqueType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.stashPopTaskByUniqueType(str, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashTask(String str, ActionTaskModel actionTaskModel) {
                    LuckyDogSDK.stashTask(str, actionTaskModel);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isLuckySchema(String str, String... strArr) {
                    if (!LuckyDogSDK.isLuckyDogSchema(str) && !C1155940g4r.LJFF(str, strArr)) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean openSchema(Context context, C816500Vtl c816500Vtl) {
                    if (c816500Vtl != null) {
                        return C1155580g4H.LIZJ(context, c816500Vtl.LIZ(), null, null, null);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean closeSchema(Context context, String str) {
                    TigerBlockRequestInterceptor tigerBlockRequestInterceptor = C1155580g4H.LIZ;
                    if (C1155470g46.LJIIIIZZ(str)) {
                        if (context instanceof Activity) {
                            LuckyFloatBarViewManager.LJIL((Activity) context, str);
                            return false;
                        }
                        LuckyFloatBarViewManager.LJIL(null, str);
                        return false;
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean openSchema(Context context, String str) {
                    if (C1154750g2w.LIZLLL(str)) {
                        return C1155940g4r.LJII(context, str);
                    }
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        return LuckyDogSDK.openSchema(context, str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void openLynxDialog(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback) {
                    C1155410g40.b.showPopup(fragmentActivity, str, iLynxPopupCallback, true);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        LuckyDogSDK.openSchema(context, str, iOpenSchemaCallback);
                    } else {
                        if (!C1154750g2w.LIZLLL(str)) {
                            return;
                        }
                        C1155580g4H.LIZJ(context, str, iOpenSchemaCallback, new C1155520g4B(), null);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean openSchema(Context context, String str, InterfaceC1155530g4C interfaceC1155530g4C) {
                    if (C1154750g2w.LIZLLL(str)) {
                        return C1155580g4H.LIZJ(context, str, null, interfaceC1155530g4C, null);
                    }
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        return LuckyDogSDK.openSchema(context, str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void checkIsCrossZoneUser(long j, CrossZoneUserType crossZoneUserType, boolean z, IHasActionCallback iHasActionCallback) {
                    LuckyDogSDK.checkIsCrossZoneUser(j, crossZoneUserType, z, iHasActionCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback, InterfaceC1155530g4C interfaceC1155530g4C) {
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        LuckyDogSDK.openSchema(context, str, iOpenSchemaCallback);
                    } else {
                        if (!C1154750g2w.LIZLLL(str)) {
                            return;
                        }
                        C1155580g4H.LIZJ(context, str, iOpenSchemaCallback, interfaceC1155530g4C, null);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
                    LuckyDogSDK.doActionWithToken(str, str2, str3, jSONObject, iDoActionRequestCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void doActionWithToken(String str, String str2, String str3, String str4, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
                    LuckyDogSDK.doActionWithToken(str, str2, str3, str4, jSONObject, iDoActionRequestCallback);
                }
            });
            if (iLuckyBaseService != null) {
                return iLuckyBaseService;
            }
            return new ILuckyBaseService() { // from class: X.0g47
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onAccountBindUpdate() {
                    LuckyDogSDK.onAccountBindUpdate();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onPrivacyOk() {
                    LuckyDogSDK.onPrivacyOk();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean getABTestShouldShowCrossoverGuide() {
                    return LuckyDogSDK.getABTestShouldShowCrossoverGuide();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final Map<String, String> getSDKCommonParams() {
                    return LuckyDogSDK.getSDKCommonParams();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final long getServerTime() {
                    return LuckyDogSDK.getServerTime();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final ILuckyDogCommonSettingsService getSettingsService() {
                    return LuckyDogSDK.getSettingsService();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isSDKInited() {
                    return LuckyDogSDK.isSDKInited();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onBasicModeRefresh(boolean z) {
                    LuckyDogSDK.onBasicModeRefresh(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onTeenModeRefresh(boolean z) {
                    LuckyDogSDK.onTeenModeRefresh(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void putCommonParams(Map<String, String> map) {
                    LuckyDogSDK.putCommonParams(map);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void registerNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
                    LuckyDogSDK.registerNotifyCheckCrossCallback(interfaceC20475114xO);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void registerServerTimeListener(IServiceTimeListener iServiceTimeListener) {
                    LuckyDogSDK.registerServerTimeListener(iServiceTimeListener);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void setCrossOverGuideListener(AnonymousClass1508 anonymousClass1508) {
                    LuckyDogSDK.setCrossOverGuideListener(anonymousClass1508);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stopTaskById(String str) {
                    LuckyDogSDK.stopTaskById(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void unRegisterNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
                    LuckyDogSDK.unRegisterNotifyCheckCrossCallback(interfaceC20475114xO);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void unRegisterTaskClazz(String str) {
                    LuckyDogSDK.unRegisterTaskClazz(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void unregisterServerTimeListener(IServiceTimeListener iServiceTimeListener) {
                    LuckyDogSDK.unregisterServerTimeListener(iServiceTimeListener);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final String addCommonParams(String str) {
                    return LuckyDogSDK.addCommonParams(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isLuckyProxySchema(String str) {
                    return C633902So.LIZIZ(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean registerRouteInterceptor(LuckyRouteInterceptor luckyRouteInterceptor) {
                    return LuckyRoute.registerInterceptor(luckyRouteInterceptor);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onHostRouteFail(String str) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        luckyDogSDKImpl.onHostRouteFail(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onHostRouteStart(String str) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        luckyDogSDKImpl.onHostRouteStart(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onHostRouteSuccess(String str) {
                    ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                    if (luckyDogSDKImpl != null) {
                        luckyDogSDKImpl.onHostRouteSuccess(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void setAppId(String str) throws NumberFormatException {
                    LuckyDogSDK.setAppId(str);
                    LuckyCatConfigManager.getInstance().setAppId(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final String getRedirectSchema(String str) {
                    if (!TextUtils.isEmpty(str) && C633902So.LIZIZ(str)) {
                        return C1155740g4X.LIZ(null, str, null);
                    }
                    return str;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isLuckySchema(String str) {
                    if (!LuckyDogSDK.isLuckyDogSchema(str) && !C1154750g2w.LIZLLL(str)) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onDeviceIdUpdate(String str) {
                    LuckyDogSDK.onDeviceIdUpdate(str);
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (!LuckyCatConfigManager.getInstance().isDisable() && c1154750g2w.LIZIZ) {
                        c1154750g2w.LJ(str);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onAccountRefresh(boolean z) {
                    LuckyDogSDK.onAccountRefresh(z);
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        if (z) {
                            if (!LuckyCatConfigManager.getInstance().isEnableTTLiteInviteCodeRecognitionDialog()) {
                                C1146860fqD.LIZ.LIZIZ(null, true);
                            } else {
                                return;
                            }
                        }
                        if (LuckyCatConfigManager.getInstance().isEnableRedDot()) {
                            C1147680frX.LIZ.LIZ("onAccountRefresh");
                        }
                        if (LuckyCatConfigManager.getInstance().isUpdateSettingWhenAccountRefresh()) {
                            if (z) {
                                if (LuckyCatConfigManager.getInstance().isEnableKvsInitSettings()) {
                                    C1150120fvT c1150120fvT = C1140120ffL.LIZ;
                                    c1150120fvT.getClass();
                                    RunnableC436420GxB.LIZ(new RunnableC1150380fvt(new C1150340fvp(c1150120fvT)));
                                }
                            } else {
                                return;
                            }
                        } else if (!z) {
                            return;
                        }
                        C1150080fvP c1150080fvP = C1150080fvP.f;
                        c1150080fvP.getClass();
                        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                        if (luckyCatConfigManager != null && luckyCatConfigManager.isLogin() && !c1150080fvP.LIZIZ()) {
                            c1150080fvP.LIZJ();
                        }
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void updateSettings(JSONObject jSONObject) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    LuckyDogSDK.updateSettings(jSONObject);
                    LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                    C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
                    C1155500g49 c1155500g49 = c1155510g4A.b;
                    c1155500g49.getClass();
                    JSONObject jSONObjectOptJSONObject3 = null;
                    if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyCat")) != null) {
                        C1150310fvm c1150310fvmLIZ = c1155500g49.LIZ;
                        if (c1150310fvmLIZ == null) {
                            c1150310fvmLIZ = C1150310fvm.LIZ();
                            Intrinsics.checkExpressionValueIsNotNull(c1150310fvmLIZ, "SharePrefHelper.getInstance()");
                        }
                        c1150310fvmLIZ.LJI("cat_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                        synchronized (c1155510g4A) {
                            c1155510g4A.c = jSONObjectOptJSONObject2;
                            c1155510g4A.LJ(jSONObjectOptJSONObject2);
                        }
                    }
                    C1160410gC4.LIZJ("LuckyCatSettingsManger", "luckycat onAppSettingsUpdate");
                    C1152080fyd.LIZ().LIZIZ();
                    C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite");
                    if (jSONObject.has("sdk_key_LuckyDog")) {
                        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
                    }
                    try {
                        C1155490g48.LIZ = true;
                        if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("common_dimension_white")) != null) {
                            C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite common_dimension_white: " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                            C1150310fvm.LIZ().LJFF("session_id_length", jSONObjectOptJSONObject.optInt("session_id_length", 5));
                            C1150310fvm.LIZ().LJII("switch_session_id", jSONObjectOptJSONObject.optBoolean("switch_session_id", false));
                            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("lucky_common_dimension_white_list");
                            if (jSONArrayOptJSONArray != null) {
                                C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite common_dimension_white_list: " + jSONObjectOptJSONObject);
                                C1150310fvm.LIZ().LJI("common_dimension_white", jSONArrayOptJSONArray.toString());
                            }
                            C1150310fvm.LIZ().LJII("android_enable_read_common_dimension_white", jSONObjectOptJSONObject.optBoolean("android_enable_read_common_dimension_white", false));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.CommonDimensionWhiteManager", "initWhite", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C1160410gC4.LIZIZ("CommonDimensionWhiteManager", "excetion: " + e.getMessage());
                    }
                    C1156280g5P.b.initDefaultGeckoClient();
                    C1155430g42 c1155430g42 = C1155430g42.LIZIZ;
                    C1155510g4A c1155510g4A2 = luckyCatSettingsManger.LIZ;
                    c1155510g4A2.LIZ();
                    c1155430g42.onAppSettingsUpdate(c1155510g4A2.c);
                    C1156450g5g.LIZIZ(new InterfaceC1156500g5l() { // from class: X.0g5e
                        @Override // X.InterfaceC1156500g5l
                        public final void LIZ(C1156440g5f c1156440g5f) {
                            C1156450g5g.LIZJ(new AObjectS504S0100000_25(c1156440g5f, 1));
                        }
                    });
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void executeTask(ActionTaskModel actionTaskModel, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.executeTask(actionTaskModel, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void onDeviceStatusChanged(int i, Bundle bundle) throws JSONException {
                    LuckyDogSDK.onDeviceStatusChanged(i, bundle);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void registerTaskClazz(String str, Class<? extends BaseActionTaskExecutor> cls) {
                    LuckyDogSDK.registerTaskClazz(str, cls);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashPopTaskById(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.stashPopTaskById(str, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashPopTaskByType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.stashPopTaskByType(str, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashPopTaskByUniqueType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                    LuckyDogSDK.stashPopTaskByUniqueType(str, iTaskDispatchCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void stashTask(String str, ActionTaskModel actionTaskModel) {
                    LuckyDogSDK.stashTask(str, actionTaskModel);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean isLuckySchema(String str, String... strArr) {
                    if (!LuckyDogSDK.isLuckyDogSchema(str) && !C1155940g4r.LJFF(str, strArr)) {
                        return false;
                    }
                    return true;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean openSchema(Context context, C816500Vtl c816500Vtl) {
                    if (c816500Vtl != null) {
                        return C1155580g4H.LIZJ(context, c816500Vtl.LIZ(), null, null, null);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean closeSchema(Context context, String str) {
                    TigerBlockRequestInterceptor tigerBlockRequestInterceptor = C1155580g4H.LIZ;
                    if (C1155470g46.LJIIIIZZ(str)) {
                        if (context instanceof Activity) {
                            LuckyFloatBarViewManager.LJIL((Activity) context, str);
                            return false;
                        }
                        LuckyFloatBarViewManager.LJIL(null, str);
                        return false;
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean openSchema(Context context, String str) {
                    if (C1154750g2w.LIZLLL(str)) {
                        return C1155940g4r.LJII(context, str);
                    }
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        return LuckyDogSDK.openSchema(context, str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void openLynxDialog(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback) {
                    C1155410g40.b.showPopup(fragmentActivity, str, iLynxPopupCallback, true);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        LuckyDogSDK.openSchema(context, str, iOpenSchemaCallback);
                    } else {
                        if (!C1154750g2w.LIZLLL(str)) {
                            return;
                        }
                        C1155580g4H.LIZJ(context, str, iOpenSchemaCallback, new C1155520g4B(), null);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final boolean openSchema(Context context, String str, InterfaceC1155530g4C interfaceC1155530g4C) {
                    if (C1154750g2w.LIZLLL(str)) {
                        return C1155580g4H.LIZJ(context, str, null, interfaceC1155530g4C, null);
                    }
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        return LuckyDogSDK.openSchema(context, str);
                    }
                    return false;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void checkIsCrossZoneUser(long j, CrossZoneUserType crossZoneUserType, boolean z, IHasActionCallback iHasActionCallback) {
                    LuckyDogSDK.checkIsCrossZoneUser(j, crossZoneUserType, z, iHasActionCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback, InterfaceC1155530g4C interfaceC1155530g4C) {
                    if (LuckyDogSDK.isLuckyDogSchema(str)) {
                        LuckyDogSDK.openSchema(context, str, iOpenSchemaCallback);
                    } else {
                        if (!C1154750g2w.LIZLLL(str)) {
                            return;
                        }
                        C1155580g4H.LIZJ(context, str, iOpenSchemaCallback, interfaceC1155530g4C, null);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
                    LuckyDogSDK.doActionWithToken(str, str2, str3, jSONObject, iDoActionRequestCallback);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
                public final void doActionWithToken(String str, String str2, String str3, String str4, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
                    LuckyDogSDK.doActionWithToken(str, str2, str3, str4, jSONObject, iDoActionRequestCallback);
                }
            };
        }
        return new ILuckyBaseService() { // from class: X.0g47
            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onAccountBindUpdate() {
                LuckyDogSDK.onAccountBindUpdate();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onPrivacyOk() {
                LuckyDogSDK.onPrivacyOk();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean getABTestShouldShowCrossoverGuide() {
                return LuckyDogSDK.getABTestShouldShowCrossoverGuide();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final Map<String, String> getSDKCommonParams() {
                return LuckyDogSDK.getSDKCommonParams();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final long getServerTime() {
                return LuckyDogSDK.getServerTime();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final ILuckyDogCommonSettingsService getSettingsService() {
                return LuckyDogSDK.getSettingsService();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean isSDKInited() {
                return LuckyDogSDK.isSDKInited();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onBasicModeRefresh(boolean z) {
                LuckyDogSDK.onBasicModeRefresh(z);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onTeenModeRefresh(boolean z) {
                LuckyDogSDK.onTeenModeRefresh(z);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void putCommonParams(Map<String, String> map) {
                LuckyDogSDK.putCommonParams(map);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void registerNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
                LuckyDogSDK.registerNotifyCheckCrossCallback(interfaceC20475114xO);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void registerServerTimeListener(IServiceTimeListener iServiceTimeListener) {
                LuckyDogSDK.registerServerTimeListener(iServiceTimeListener);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void setCrossOverGuideListener(AnonymousClass1508 anonymousClass1508) {
                LuckyDogSDK.setCrossOverGuideListener(anonymousClass1508);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void stopTaskById(String str) {
                LuckyDogSDK.stopTaskById(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void unRegisterNotifyCheckCrossCallback(InterfaceC20475114xO interfaceC20475114xO) {
                LuckyDogSDK.unRegisterNotifyCheckCrossCallback(interfaceC20475114xO);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void unRegisterTaskClazz(String str) {
                LuckyDogSDK.unRegisterTaskClazz(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void unregisterServerTimeListener(IServiceTimeListener iServiceTimeListener) {
                LuckyDogSDK.unregisterServerTimeListener(iServiceTimeListener);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final String addCommonParams(String str) {
                return LuckyDogSDK.addCommonParams(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean isLuckyProxySchema(String str) {
                return C633902So.LIZIZ(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean registerRouteInterceptor(LuckyRouteInterceptor luckyRouteInterceptor) {
                return LuckyRoute.registerInterceptor(luckyRouteInterceptor);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onHostRouteFail(String str) {
                ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                if (luckyDogSDKImpl != null) {
                    luckyDogSDKImpl.onHostRouteFail(str);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onHostRouteStart(String str) {
                ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                if (luckyDogSDKImpl != null) {
                    luckyDogSDKImpl.onHostRouteStart(str);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onHostRouteSuccess(String str) {
                ILuckyDogSDKApi luckyDogSDKImpl = DependManager.getLuckyDogSDKImpl();
                if (luckyDogSDKImpl != null) {
                    luckyDogSDKImpl.onHostRouteSuccess(str);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void setAppId(String str) throws NumberFormatException {
                LuckyDogSDK.setAppId(str);
                LuckyCatConfigManager.getInstance().setAppId(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final String getRedirectSchema(String str) {
                if (!TextUtils.isEmpty(str) && C633902So.LIZIZ(str)) {
                    return C1155740g4X.LIZ(null, str, null);
                }
                return str;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean isLuckySchema(String str) {
                if (!LuckyDogSDK.isLuckyDogSchema(str) && !C1154750g2w.LIZLLL(str)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onDeviceIdUpdate(String str) {
                LuckyDogSDK.onDeviceIdUpdate(str);
                C1154750g2w c1154750g2w = C0WDG.LIZ;
                if (!LuckyCatConfigManager.getInstance().isDisable() && c1154750g2w.LIZIZ) {
                    c1154750g2w.LJ(str);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onAccountRefresh(boolean z) {
                LuckyDogSDK.onAccountRefresh(z);
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    if (z) {
                        if (!LuckyCatConfigManager.getInstance().isEnableTTLiteInviteCodeRecognitionDialog()) {
                            C1146860fqD.LIZ.LIZIZ(null, true);
                        } else {
                            return;
                        }
                    }
                    if (LuckyCatConfigManager.getInstance().isEnableRedDot()) {
                        C1147680frX.LIZ.LIZ("onAccountRefresh");
                    }
                    if (LuckyCatConfigManager.getInstance().isUpdateSettingWhenAccountRefresh()) {
                        if (z) {
                            if (LuckyCatConfigManager.getInstance().isEnableKvsInitSettings()) {
                                C1150120fvT c1150120fvT = C1140120ffL.LIZ;
                                c1150120fvT.getClass();
                                RunnableC436420GxB.LIZ(new RunnableC1150380fvt(new C1150340fvp(c1150120fvT)));
                            }
                        } else {
                            return;
                        }
                    } else if (!z) {
                        return;
                    }
                    C1150080fvP c1150080fvP = C1150080fvP.f;
                    c1150080fvP.getClass();
                    LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
                    if (luckyCatConfigManager != null && luckyCatConfigManager.isLogin() && !c1150080fvP.LIZIZ()) {
                        c1150080fvP.LIZJ();
                    }
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void updateSettings(JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                JSONObject jSONObjectOptJSONObject2;
                LuckyDogSDK.updateSettings(jSONObject);
                LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                C1155510g4A c1155510g4A = luckyCatSettingsManger.LIZ;
                C1155500g49 c1155500g49 = c1155510g4A.b;
                c1155500g49.getClass();
                JSONObject jSONObjectOptJSONObject3 = null;
                if (jSONObject != null && (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("sdk_key_LuckyCat")) != null) {
                    C1150310fvm c1150310fvmLIZ = c1155500g49.LIZ;
                    if (c1150310fvmLIZ == null) {
                        c1150310fvmLIZ = C1150310fvm.LIZ();
                        Intrinsics.checkExpressionValueIsNotNull(c1150310fvmLIZ, "SharePrefHelper.getInstance()");
                    }
                    c1150310fvmLIZ.LJI("cat_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                    synchronized (c1155510g4A) {
                        c1155510g4A.c = jSONObjectOptJSONObject2;
                        c1155510g4A.LJ(jSONObjectOptJSONObject2);
                    }
                }
                C1160410gC4.LIZJ("LuckyCatSettingsManger", "luckycat onAppSettingsUpdate");
                C1152080fyd.LIZ().LIZIZ();
                C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite");
                if (jSONObject.has("sdk_key_LuckyDog")) {
                    jSONObjectOptJSONObject3 = jSONObject.optJSONObject("sdk_key_LuckyDog");
                }
                try {
                    C1155490g48.LIZ = true;
                    if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("common_dimension_white")) != null) {
                        C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite common_dimension_white: " + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
                        C1150310fvm.LIZ().LJFF("session_id_length", jSONObjectOptJSONObject.optInt("session_id_length", 5));
                        C1150310fvm.LIZ().LJII("switch_session_id", jSONObjectOptJSONObject.optBoolean("switch_session_id", false));
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("lucky_common_dimension_white_list");
                        if (jSONArrayOptJSONArray != null) {
                            C1160410gC4.LIZJ("CommonDimensionWhiteManager", "initWhite common_dimension_white_list: " + jSONObjectOptJSONObject);
                            C1150310fvm.LIZ().LJI("common_dimension_white", jSONArrayOptJSONArray.toString());
                        }
                        C1150310fvm.LIZ().LJII("android_enable_read_common_dimension_white", jSONObjectOptJSONObject.optBoolean("android_enable_read_common_dimension_white", false));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.CommonDimensionWhiteManager", "initWhite", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C1160410gC4.LIZIZ("CommonDimensionWhiteManager", "excetion: " + e.getMessage());
                }
                C1156280g5P.b.initDefaultGeckoClient();
                C1155430g42 c1155430g42 = C1155430g42.LIZIZ;
                C1155510g4A c1155510g4A2 = luckyCatSettingsManger.LIZ;
                c1155510g4A2.LIZ();
                c1155430g42.onAppSettingsUpdate(c1155510g4A2.c);
                C1156450g5g.LIZIZ(new InterfaceC1156500g5l() { // from class: X.0g5e
                    @Override // X.InterfaceC1156500g5l
                    public final void LIZ(C1156440g5f c1156440g5f) {
                        C1156450g5g.LIZJ(new AObjectS504S0100000_25(c1156440g5f, 1));
                    }
                });
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void executeTask(ActionTaskModel actionTaskModel, ITaskDispatchCallback iTaskDispatchCallback) {
                LuckyDogSDK.executeTask(actionTaskModel, iTaskDispatchCallback);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void onDeviceStatusChanged(int i, Bundle bundle) throws JSONException {
                LuckyDogSDK.onDeviceStatusChanged(i, bundle);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void registerTaskClazz(String str, Class<? extends BaseActionTaskExecutor> cls) {
                LuckyDogSDK.registerTaskClazz(str, cls);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void stashPopTaskById(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                LuckyDogSDK.stashPopTaskById(str, iTaskDispatchCallback);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void stashPopTaskByType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                LuckyDogSDK.stashPopTaskByType(str, iTaskDispatchCallback);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void stashPopTaskByUniqueType(String str, ITaskDispatchCallback iTaskDispatchCallback) {
                LuckyDogSDK.stashPopTaskByUniqueType(str, iTaskDispatchCallback);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void stashTask(String str, ActionTaskModel actionTaskModel) {
                LuckyDogSDK.stashTask(str, actionTaskModel);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean isLuckySchema(String str, String... strArr) {
                if (!LuckyDogSDK.isLuckyDogSchema(str) && !C1155940g4r.LJFF(str, strArr)) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean openSchema(Context context, C816500Vtl c816500Vtl) {
                if (c816500Vtl != null) {
                    return C1155580g4H.LIZJ(context, c816500Vtl.LIZ(), null, null, null);
                }
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean closeSchema(Context context, String str) {
                TigerBlockRequestInterceptor tigerBlockRequestInterceptor = C1155580g4H.LIZ;
                if (C1155470g46.LJIIIIZZ(str)) {
                    if (context instanceof Activity) {
                        LuckyFloatBarViewManager.LJIL((Activity) context, str);
                        return false;
                    }
                    LuckyFloatBarViewManager.LJIL(null, str);
                    return false;
                }
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean openSchema(Context context, String str) {
                if (C1154750g2w.LIZLLL(str)) {
                    return C1155940g4r.LJII(context, str);
                }
                if (LuckyDogSDK.isLuckyDogSchema(str)) {
                    return LuckyDogSDK.openSchema(context, str);
                }
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void openLynxDialog(FragmentActivity fragmentActivity, String str, ILynxPopupCallback iLynxPopupCallback) {
                C1155410g40.b.showPopup(fragmentActivity, str, iLynxPopupCallback, true);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback) {
                if (LuckyDogSDK.isLuckyDogSchema(str)) {
                    LuckyDogSDK.openSchema(context, str, iOpenSchemaCallback);
                } else {
                    if (!C1154750g2w.LIZLLL(str)) {
                        return;
                    }
                    C1155580g4H.LIZJ(context, str, iOpenSchemaCallback, new C1155520g4B(), null);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final boolean openSchema(Context context, String str, InterfaceC1155530g4C interfaceC1155530g4C) {
                if (C1154750g2w.LIZLLL(str)) {
                    return C1155580g4H.LIZJ(context, str, null, interfaceC1155530g4C, null);
                }
                if (LuckyDogSDK.isLuckyDogSchema(str)) {
                    return LuckyDogSDK.openSchema(context, str);
                }
                return false;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void checkIsCrossZoneUser(long j, CrossZoneUserType crossZoneUserType, boolean z, IHasActionCallback iHasActionCallback) {
                LuckyDogSDK.checkIsCrossZoneUser(j, crossZoneUserType, z, iHasActionCallback);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void openSchema(Context context, String str, IOpenSchemaCallback iOpenSchemaCallback, InterfaceC1155530g4C interfaceC1155530g4C) {
                if (LuckyDogSDK.isLuckyDogSchema(str)) {
                    LuckyDogSDK.openSchema(context, str, iOpenSchemaCallback);
                } else {
                    if (!C1154750g2w.LIZLLL(str)) {
                        return;
                    }
                    C1155580g4H.LIZJ(context, str, iOpenSchemaCallback, interfaceC1155530g4C, null);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void doActionWithToken(String str, String str2, String str3, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
                LuckyDogSDK.doActionWithToken(str, str2, str3, jSONObject, iDoActionRequestCallback);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService
            public final void doActionWithToken(String str, String str2, String str3, String str4, JSONObject jSONObject, IDoActionRequestCallback iDoActionRequestCallback) {
                LuckyDogSDK.doActionWithToken(str, str2, str3, str4, jSONObject, iDoActionRequestCallback);
            }
        };
    }

    public static ILuckyCatService LIZIZ() {
        C1158780g9R c1158780g9R = C1147940frx.LIZ;
        c1158780g9R.getClass();
        if (!C1158780g9R.LJ() && c1158780g9R.LIZJ()) {
            ILuckyCatService iLuckyCatService = (ILuckyCatService) C1160330gBw.LIZ(C1154700g2r.class, new ILuckyCatService() { // from class: X.0g2r
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final Object getLuckyCatBulletPackageBundle() {
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void initLuckyCatLynxServices() {
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean hadShowBigRedPacket() {
                    return C816470Vti.LIZ.d;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean isTigerBlockRequest() {
                    return C1155580g4H.LIZ.isTigerBlockRequest();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void removeRedPacketRequestCallback() {
                    C0WDG.LIZ.LJFF = null;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void onLynxPluginReady() {
                    C1160410gC4.LIZJ("LuckyCatSDK", "onLynxPluginReady");
                    C0WDG.LIZ.LJFF();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void tryUpdatePageUrlConfig() {
                    RunnableC436420GxB.LIZ(new RunnableC1161650gE4());
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void checkForeground() {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        C1150290fvk.LIZ.onEnterForeground(LifecycleSDK.getTopActivity());
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void checkInviteCode() {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        C1150290fvk.LIZ.getClass();
                        C1150270fvi.LJIJI();
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getH5TaskTabFragment() {
                    C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                    c1158780g9R2.getClass();
                    if (!C1158780g9R.LJ()) {
                        c1158780g9R2.LIZLLL();
                    }
                    if (!C0WDG.LIZ.LIZIZ) {
                        C1155940g4r.LIZ();
                    }
                    C1154290g2C c1154290g2C = new C1154290g2C();
                    c1154290g2C.uV();
                    return c1154290g2C;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getLynxTaskTabFragment() {
                    C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                    c1158780g9R2.getClass();
                    if (!C1158780g9R.LJ()) {
                        c1158780g9R2.LIZLLL();
                    }
                    if (!C0WDG.LIZ.LIZIZ) {
                        C1155940g4r.LIZ();
                    }
                    C1155150g3a c1155150g3a = new C1155150g3a();
                    c1155150g3a.uV();
                    return c1155150g3a;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getTaskTabFragment() {
                    C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                    c1158780g9R2.getClass();
                    if (!C1158780g9R.LJ()) {
                        c1158780g9R2.LIZLLL();
                    }
                    return C1155940g4r.LIZLLL();
                }

                /* JADX WARN: Type inference failed for: r0v5, types: [X.0pUF] */
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final BridgeMonitorInterceptor getBridgeMonitorInterceptor() {
                    final boolean zBooleanValue;
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (c1154750g2w.LJII == null) {
                        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                        luckyCatSettingsManger.getClass();
                        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_report_jsb_error");
                        if (objLJIIJ instanceof Boolean) {
                            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        c1154750g2w.LJII = new BridgeMonitorInterceptor() { // from class: X.0pUF
                            @Override // com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor
                            public final void onBridgeCall(IBridgeContext iBridgeContext, String str, String str2) {
                            }

                            @Override // com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor
                            public final void bridgeMonitorInfo(BridgeMonitorInfo bridgeMonitorInfo) {
                                IBridgeContext iBridgeContext;
                                if (zBooleanValue && bridgeMonitorInfo != null && bridgeMonitorInfo.errorCode != 0 && (iBridgeContext = bridgeMonitorInfo.iBridgeContext) != null && iBridgeContext.getIWebView() != null && (bridgeMonitorInfo.iBridgeContext instanceof JsBridgeContext)) {
                                    IBridgeContext iBridgeContext2 = bridgeMonitorInfo.iBridgeContext;
                                    IHostLogDepend hostLogDepend = XBaseRuntime.INSTANCE.getHostLogDepend();
                                    if (iBridgeContext2.getWebView() != null && (iBridgeContext2.getWebView() instanceof InterfaceC1157100g6j)) {
                                        JSBError jSBError = new JSBError();
                                        jSBError.bridgeName = bridgeMonitorInfo.bridgeName;
                                        jSBError.errorCode = bridgeMonitorInfo.errorCode;
                                        jSBError.errorMessage = bridgeMonitorInfo.errorMessage;
                                        jSBError.errorActivity = bridgeMonitorInfo.errorActivity;
                                        jSBError.errorUrl = bridgeMonitorInfo.errorUrl;
                                        jSBError.eventType = bridgeMonitorInfo.eventType;
                                        jSBError.isSync = bridgeMonitorInfo.isSync;
                                        WebViewMonitorHelper.getInstance().handleJSBError(iBridgeContext2.getWebView(), jSBError);
                                        if (hostLogDepend != null) {
                                            hostLogDepend.reportJSBError(null, C1517630pUE.LIZ(bridgeMonitorInfo, "webview"));
                                            return;
                                        }
                                        return;
                                    }
                                    if (!C1159030g9q.LIZJ) {
                                        return;
                                    }
                                    ILuckCatReportJSBInfoAPI iLuckCatReportJSBInfoAPI = C1159030g9q.LIZLLL;
                                    if (iLuckCatReportJSBInfoAPI == null) {
                                        try {
                                            C1159030g9q.LIZLLL = (ILuckCatReportJSBInfoAPI) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.keep.impl.LuckCatLynxReportJsbInfoImpl").newInstance();
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.DependManager", "getLuckCatLynxReportJsbInfoImpl", "java/lang/Throwable", ProfileManager.VERSION);
                                            C1159030g9q.LIZJ = false;
                                        }
                                        iLuckCatReportJSBInfoAPI = C1159030g9q.LIZLLL;
                                        if (iLuckCatReportJSBInfoAPI == null) {
                                            return;
                                        }
                                    }
                                    iLuckCatReportJSBInfoAPI.reportJSBError(bridgeMonitorInfo);
                                    if (hostLogDepend == null) {
                                        return;
                                    }
                                    hostLogDepend.reportJSBError(null, C1517630pUE.LIZ(bridgeMonitorInfo, "lynx"));
                                }
                            }
                        };
                    }
                    return c1154750g2w.LJII;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void setFissionEnable(boolean z) {
                    C1155940g4r.LJIIIZ(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final String getGeckoOfflinePath(String str) {
                    return C1155940g4r.LIZIZ(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final List<Class<? extends XBridgeMethod>> getLuckyCatXBridges(boolean z) {
                    return C1155940g4r.LIZJ(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getTaskTabFragment(String str) {
                    return C1155940g4r.LIZLLL();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154720g2t getTimerTask(InterfaceC1154740g2v interfaceC1154740g2v) {
                    return new InterfaceC1154720g2t() { // from class: X.0g2s
                        {
                            LuckyCatConfigManager.getInstance().getTimerTaskOnceTaskTime();
                            LuckyCatConfigManager.getInstance().getTimerTaskSchedulePeriod();
                        }
                    };
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void registerXBridges(List<Class<? extends XBridgeMethod>> list) {
                    C0WDG.LIZ.LJII(list);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean checkInviteCode(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return false;
                    }
                    return C1154750g2w.LIZ(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final ILuckyLynxView getLuckyLynxView(Context context) {
                    if (context == null) {
                        return null;
                    }
                    return C1155410g40.b.getLuckyLynxView(context);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33) {
                    C0WDG.LIZ.LIZJ(interfaceC1154820g33, null);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void getUserInfo(InterfaceC1154730g2u interfaceC1154730g2u) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0g3L
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler, "GetUserInfoRequest_run_handler");
                                try {
                                    String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, new StringBuilder(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getUserInfoUrl(), true)).toString());
                                    if (TextUtils.isEmpty(strExecuteGet)) {
                                        transmitHandler.post(new Runnable() { // from class: X.0g3P
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                getClass();
                                            }
                                        });
                                        return;
                                    }
                                    final JSONObject jSONObject = new JSONObject(strExecuteGet);
                                    if (!C1142800fjf.LIZ(jSONObject)) {
                                        transmitHandler.post(new Runnable() { // from class: X.0g3M
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                jSONObject.optInt("err_no");
                                                jSONObject.optString("err_tips");
                                                getClass();
                                            }
                                        });
                                        return;
                                    }
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    if (jSONObjectOptJSONObject != null) {
                                        final C1147830frm c1147830frmLIZ = C1147830frm.LIZ(jSONObjectOptJSONObject);
                                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                        QmiHandler.setName2(transmitHandler2, "GetUserInfoRequest_run");
                                        transmitHandler2.post(new Runnable(c1147830frmLIZ) { // from class: X.0g3N
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                getClass();
                                            }
                                        });
                                        return;
                                    }
                                    TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler3, "GetUserInfoRequest_run");
                                    transmitHandler3.post(new Runnable() { // from class: X.0g3Q
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            getClass();
                                        }
                                    });
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.GetUserInfoRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    transmitHandler.post(new Runnable(th) { // from class: X.0g3O
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            getClass();
                                        }
                                    });
                                }
                            }
                        });
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void openLuckCatProjectMode(Activity activity) {
                    if (!LuckyCatConfigManager.getInstance().isDisable() && activity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) ProjectActivity.class));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void onListenStatusChange(String str) {
                    C1160410gC4.LIZJ("LuckyCatManager", O.C("onListenStatusChange, action : ", str));
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("action", str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager", "onListenStatusChange", "java/lang/Throwable", ProfileManager.VERSION);
                            th.getMessage();
                        }
                        C1155410g40.b.sendEventToBulletEventCenter("onLuckycatListening", jSONObject);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void setRedPacketRequestCallback(InterfaceC1150950fwo interfaceC1150950fwo) {
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        if (c1154750g2w.LJIIL) {
                            RedPacketModel redPacketModel = c1154750g2w.LJI;
                            if (redPacketModel != null) {
                                interfaceC1150950fwo.LIZ(redPacketModel);
                                return;
                            } else {
                                interfaceC1150950fwo.onFailed(-1, "");
                                return;
                            }
                        }
                        c1154750g2w.LJFF = interfaceC1150950fwo;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void sendEventToLynxView(String str, JSONObject jSONObject) {
                    C1155940g4r.LJIIIIZZ(str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33, HashMap<String, String> map) {
                    C0WDG.LIZ.LIZJ(interfaceC1154820g33, map);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) throws JSONException {
                    C0WDG.LIZ.LJIIIIZZ(str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void executeGet(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1155160g3b(str, interfaceC1155220g3h));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void getTaskList(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1161320gDX(str, interfaceC1155220g3h));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean tryShowBigRedPacket(Activity activity, InterfaceC1150930fwm interfaceC1150930fwm) throws JSONException {
                    int i;
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (LuckyCatConfigManager.getInstance().isDisable()) {
                        return false;
                    }
                    if (!c1154750g2w.LIZIZ) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type", "tryShowRedPacket");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendInitErrorCallEvent", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_init_error_call_event", jSONObject);
                        return false;
                    }
                    if (LuckyCatConfigManager.getInstance().isLogin()) {
                        C1156380g5Z.LJIILIIL("host_show_big_red_packet", "out_is_login");
                        return false;
                    }
                    C1150900fwj c1150900fwj = C816470Vti.LIZ;
                    boolean z = c1150900fwj.a;
                    JSONObject jSONObject2 = new JSONObject();
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    try {
                        jSONObject2.put("had_show", i);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendCallBigRedPacketEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_host_show_big_red_packet", jSONObject2);
                    if (c1150900fwj.a) {
                        return false;
                    }
                    c1150900fwj.LIZ(activity, interfaceC1150930fwm, "host_show_big_red_packet");
                    c1150900fwj.a = true;
                    C1150310fvm.LIZ().LJII("key_had_try_show_big_red_packet", true);
                    return true;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean openLuckyCatLynxPageWithInitData(Context context, String str, JSONObject jSONObject) {
                    return C1155940g4r.LJI(context, str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void executePost(String str, JSONObject jSONObject, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1155230g3i(str, jSONObject, interfaceC1155220g3h));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void getReward(String str, JSONObject jSONObject, InterfaceC1152990g06 interfaceC1152990g06) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1152930g00(str, jSONObject, interfaceC1152990g06));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void executeGet(String str, Map<String, String> map, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1155160g3b(str, map, interfaceC1155220g3h));
                    }
                }
            });
            if (iLuckyCatService != null) {
                return iLuckyCatService;
            }
            return new ILuckyCatService() { // from class: X.0g2r
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final Object getLuckyCatBulletPackageBundle() {
                    return null;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void initLuckyCatLynxServices() {
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean hadShowBigRedPacket() {
                    return C816470Vti.LIZ.d;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean isTigerBlockRequest() {
                    return C1155580g4H.LIZ.isTigerBlockRequest();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void removeRedPacketRequestCallback() {
                    C0WDG.LIZ.LJFF = null;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void onLynxPluginReady() {
                    C1160410gC4.LIZJ("LuckyCatSDK", "onLynxPluginReady");
                    C0WDG.LIZ.LJFF();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void tryUpdatePageUrlConfig() {
                    RunnableC436420GxB.LIZ(new RunnableC1161650gE4());
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void checkForeground() {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        C1150290fvk.LIZ.onEnterForeground(LifecycleSDK.getTopActivity());
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void checkInviteCode() {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        C1150290fvk.LIZ.getClass();
                        C1150270fvi.LJIJI();
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getH5TaskTabFragment() {
                    C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                    c1158780g9R2.getClass();
                    if (!C1158780g9R.LJ()) {
                        c1158780g9R2.LIZLLL();
                    }
                    if (!C0WDG.LIZ.LIZIZ) {
                        C1155940g4r.LIZ();
                    }
                    C1154290g2C c1154290g2C = new C1154290g2C();
                    c1154290g2C.uV();
                    return c1154290g2C;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getLynxTaskTabFragment() {
                    C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                    c1158780g9R2.getClass();
                    if (!C1158780g9R.LJ()) {
                        c1158780g9R2.LIZLLL();
                    }
                    if (!C0WDG.LIZ.LIZIZ) {
                        C1155940g4r.LIZ();
                    }
                    C1155150g3a c1155150g3a = new C1155150g3a();
                    c1155150g3a.uV();
                    return c1155150g3a;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getTaskTabFragment() {
                    C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                    c1158780g9R2.getClass();
                    if (!C1158780g9R.LJ()) {
                        c1158780g9R2.LIZLLL();
                    }
                    return C1155940g4r.LIZLLL();
                }

                /* JADX WARN: Type inference failed for: r0v5, types: [X.0pUF] */
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final BridgeMonitorInterceptor getBridgeMonitorInterceptor() {
                    final boolean zBooleanValue;
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (c1154750g2w.LJII == null) {
                        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                        luckyCatSettingsManger.getClass();
                        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_report_jsb_error");
                        if (objLJIIJ instanceof Boolean) {
                            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        c1154750g2w.LJII = new BridgeMonitorInterceptor() { // from class: X.0pUF
                            @Override // com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor
                            public final void onBridgeCall(IBridgeContext iBridgeContext, String str, String str2) {
                            }

                            @Override // com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor
                            public final void bridgeMonitorInfo(BridgeMonitorInfo bridgeMonitorInfo) {
                                IBridgeContext iBridgeContext;
                                if (zBooleanValue && bridgeMonitorInfo != null && bridgeMonitorInfo.errorCode != 0 && (iBridgeContext = bridgeMonitorInfo.iBridgeContext) != null && iBridgeContext.getIWebView() != null && (bridgeMonitorInfo.iBridgeContext instanceof JsBridgeContext)) {
                                    IBridgeContext iBridgeContext2 = bridgeMonitorInfo.iBridgeContext;
                                    IHostLogDepend hostLogDepend = XBaseRuntime.INSTANCE.getHostLogDepend();
                                    if (iBridgeContext2.getWebView() != null && (iBridgeContext2.getWebView() instanceof InterfaceC1157100g6j)) {
                                        JSBError jSBError = new JSBError();
                                        jSBError.bridgeName = bridgeMonitorInfo.bridgeName;
                                        jSBError.errorCode = bridgeMonitorInfo.errorCode;
                                        jSBError.errorMessage = bridgeMonitorInfo.errorMessage;
                                        jSBError.errorActivity = bridgeMonitorInfo.errorActivity;
                                        jSBError.errorUrl = bridgeMonitorInfo.errorUrl;
                                        jSBError.eventType = bridgeMonitorInfo.eventType;
                                        jSBError.isSync = bridgeMonitorInfo.isSync;
                                        WebViewMonitorHelper.getInstance().handleJSBError(iBridgeContext2.getWebView(), jSBError);
                                        if (hostLogDepend != null) {
                                            hostLogDepend.reportJSBError(null, C1517630pUE.LIZ(bridgeMonitorInfo, "webview"));
                                            return;
                                        }
                                        return;
                                    }
                                    if (!C1159030g9q.LIZJ) {
                                        return;
                                    }
                                    ILuckCatReportJSBInfoAPI iLuckCatReportJSBInfoAPI = C1159030g9q.LIZLLL;
                                    if (iLuckCatReportJSBInfoAPI == null) {
                                        try {
                                            C1159030g9q.LIZLLL = (ILuckCatReportJSBInfoAPI) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.keep.impl.LuckCatLynxReportJsbInfoImpl").newInstance();
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.DependManager", "getLuckCatLynxReportJsbInfoImpl", "java/lang/Throwable", ProfileManager.VERSION);
                                            C1159030g9q.LIZJ = false;
                                        }
                                        iLuckCatReportJSBInfoAPI = C1159030g9q.LIZLLL;
                                        if (iLuckCatReportJSBInfoAPI == null) {
                                            return;
                                        }
                                    }
                                    iLuckCatReportJSBInfoAPI.reportJSBError(bridgeMonitorInfo);
                                    if (hostLogDepend == null) {
                                        return;
                                    }
                                    hostLogDepend.reportJSBError(null, C1517630pUE.LIZ(bridgeMonitorInfo, "lynx"));
                                }
                            }
                        };
                    }
                    return c1154750g2w.LJII;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void setFissionEnable(boolean z) {
                    C1155940g4r.LJIIIZ(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final String getGeckoOfflinePath(String str) {
                    return C1155940g4r.LIZIZ(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final List<Class<? extends XBridgeMethod>> getLuckyCatXBridges(boolean z) {
                    return C1155940g4r.LIZJ(z);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154250g28 getTaskTabFragment(String str) {
                    return C1155940g4r.LIZLLL();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final InterfaceC1154720g2t getTimerTask(InterfaceC1154740g2v interfaceC1154740g2v) {
                    return new InterfaceC1154720g2t() { // from class: X.0g2s
                        {
                            LuckyCatConfigManager.getInstance().getTimerTaskOnceTaskTime();
                            LuckyCatConfigManager.getInstance().getTimerTaskSchedulePeriod();
                        }
                    };
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void registerXBridges(List<Class<? extends XBridgeMethod>> list) {
                    C0WDG.LIZ.LJII(list);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean checkInviteCode(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return false;
                    }
                    return C1154750g2w.LIZ(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final ILuckyLynxView getLuckyLynxView(Context context) {
                    if (context == null) {
                        return null;
                    }
                    return C1155410g40.b.getLuckyLynxView(context);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33) {
                    C0WDG.LIZ.LIZJ(interfaceC1154820g33, null);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void getUserInfo(InterfaceC1154730g2u interfaceC1154730g2u) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0g3L
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler, "GetUserInfoRequest_run_handler");
                                try {
                                    String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, new StringBuilder(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getUserInfoUrl(), true)).toString());
                                    if (TextUtils.isEmpty(strExecuteGet)) {
                                        transmitHandler.post(new Runnable() { // from class: X.0g3P
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                getClass();
                                            }
                                        });
                                        return;
                                    }
                                    final JSONObject jSONObject = new JSONObject(strExecuteGet);
                                    if (!C1142800fjf.LIZ(jSONObject)) {
                                        transmitHandler.post(new Runnable() { // from class: X.0g3M
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                jSONObject.optInt("err_no");
                                                jSONObject.optString("err_tips");
                                                getClass();
                                            }
                                        });
                                        return;
                                    }
                                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                    if (jSONObjectOptJSONObject != null) {
                                        final C1147830frm c1147830frmLIZ = C1147830frm.LIZ(jSONObjectOptJSONObject);
                                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                        QmiHandler.setName2(transmitHandler2, "GetUserInfoRequest_run");
                                        transmitHandler2.post(new Runnable(c1147830frmLIZ) { // from class: X.0g3N
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                getClass();
                                            }
                                        });
                                        return;
                                    }
                                    TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler3, "GetUserInfoRequest_run");
                                    transmitHandler3.post(new Runnable() { // from class: X.0g3Q
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            getClass();
                                        }
                                    });
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.GetUserInfoRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    transmitHandler.post(new Runnable(th) { // from class: X.0g3O
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            getClass();
                                        }
                                    });
                                }
                            }
                        });
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void openLuckCatProjectMode(Activity activity) {
                    if (!LuckyCatConfigManager.getInstance().isDisable() && activity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) ProjectActivity.class));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void onListenStatusChange(String str) {
                    C1160410gC4.LIZJ("LuckyCatManager", O.C("onListenStatusChange, action : ", str));
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("action", str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager", "onListenStatusChange", "java/lang/Throwable", ProfileManager.VERSION);
                            th.getMessage();
                        }
                        C1155410g40.b.sendEventToBulletEventCenter("onLuckycatListening", jSONObject);
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void setRedPacketRequestCallback(InterfaceC1150950fwo interfaceC1150950fwo) {
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        if (c1154750g2w.LJIIL) {
                            RedPacketModel redPacketModel = c1154750g2w.LJI;
                            if (redPacketModel != null) {
                                interfaceC1150950fwo.LIZ(redPacketModel);
                                return;
                            } else {
                                interfaceC1150950fwo.onFailed(-1, "");
                                return;
                            }
                        }
                        c1154750g2w.LJFF = interfaceC1150950fwo;
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void sendEventToLynxView(String str, JSONObject jSONObject) {
                    C1155940g4r.LJIIIIZZ(str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33, HashMap<String, String> map) {
                    C0WDG.LIZ.LIZJ(interfaceC1154820g33, map);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) throws JSONException {
                    C0WDG.LIZ.LJIIIIZZ(str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void executeGet(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1155160g3b(str, interfaceC1155220g3h));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void getTaskList(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1161320gDX(str, interfaceC1155220g3h));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean tryShowBigRedPacket(Activity activity, InterfaceC1150930fwm interfaceC1150930fwm) throws JSONException {
                    int i;
                    C1154750g2w c1154750g2w = C0WDG.LIZ;
                    if (LuckyCatConfigManager.getInstance().isDisable()) {
                        return false;
                    }
                    if (!c1154750g2w.LIZIZ) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("type", "tryShowRedPacket");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendInitErrorCallEvent", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_init_error_call_event", jSONObject);
                        return false;
                    }
                    if (LuckyCatConfigManager.getInstance().isLogin()) {
                        C1156380g5Z.LJIILIIL("host_show_big_red_packet", "out_is_login");
                        return false;
                    }
                    C1150900fwj c1150900fwj = C816470Vti.LIZ;
                    boolean z = c1150900fwj.a;
                    JSONObject jSONObject2 = new JSONObject();
                    if (z) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    try {
                        jSONObject2.put("had_show", i);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendCallBigRedPacketEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                    C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_host_show_big_red_packet", jSONObject2);
                    if (c1150900fwj.a) {
                        return false;
                    }
                    c1150900fwj.LIZ(activity, interfaceC1150930fwm, "host_show_big_red_packet");
                    c1150900fwj.a = true;
                    C1150310fvm.LIZ().LJII("key_had_try_show_big_red_packet", true);
                    return true;
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final boolean openLuckyCatLynxPageWithInitData(Context context, String str, JSONObject jSONObject) {
                    return C1155940g4r.LJI(context, str, jSONObject);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void executePost(String str, JSONObject jSONObject, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1155230g3i(str, jSONObject, interfaceC1155220g3h));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void getReward(String str, JSONObject jSONObject, InterfaceC1152990g06 interfaceC1152990g06) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1152930g00(str, jSONObject, interfaceC1152990g06));
                    }
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
                public final void executeGet(String str, Map<String, String> map, InterfaceC1155220g3h interfaceC1155220g3h) {
                    if (!LuckyCatConfigManager.getInstance().isDisable()) {
                        RunnableC436420GxB.LIZ(new RunnableC1155160g3b(str, map, interfaceC1155220g3h));
                    }
                }
            };
        }
        return new ILuckyCatService() { // from class: X.0g2r
            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final Object getLuckyCatBulletPackageBundle() {
                return null;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void initLuckyCatLynxServices() {
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final boolean hadShowBigRedPacket() {
                return C816470Vti.LIZ.d;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final boolean isTigerBlockRequest() {
                return C1155580g4H.LIZ.isTigerBlockRequest();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void removeRedPacketRequestCallback() {
                C0WDG.LIZ.LJFF = null;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void onLynxPluginReady() {
                C1160410gC4.LIZJ("LuckyCatSDK", "onLynxPluginReady");
                C0WDG.LIZ.LJFF();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void tryUpdatePageUrlConfig() {
                RunnableC436420GxB.LIZ(new RunnableC1161650gE4());
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void checkForeground() {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    C1150290fvk.LIZ.onEnterForeground(LifecycleSDK.getTopActivity());
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void checkInviteCode() {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    C1150290fvk.LIZ.getClass();
                    C1150270fvi.LJIJI();
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final InterfaceC1154250g28 getH5TaskTabFragment() {
                C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                c1158780g9R2.getClass();
                if (!C1158780g9R.LJ()) {
                    c1158780g9R2.LIZLLL();
                }
                if (!C0WDG.LIZ.LIZIZ) {
                    C1155940g4r.LIZ();
                }
                C1154290g2C c1154290g2C = new C1154290g2C();
                c1154290g2C.uV();
                return c1154290g2C;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final InterfaceC1154250g28 getLynxTaskTabFragment() {
                C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                c1158780g9R2.getClass();
                if (!C1158780g9R.LJ()) {
                    c1158780g9R2.LIZLLL();
                }
                if (!C0WDG.LIZ.LIZIZ) {
                    C1155940g4r.LIZ();
                }
                C1155150g3a c1155150g3a = new C1155150g3a();
                c1155150g3a.uV();
                return c1155150g3a;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final InterfaceC1154250g28 getTaskTabFragment() {
                C1158780g9R c1158780g9R2 = C1147940frx.LIZ;
                c1158780g9R2.getClass();
                if (!C1158780g9R.LJ()) {
                    c1158780g9R2.LIZLLL();
                }
                return C1155940g4r.LIZLLL();
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [X.0pUF] */
            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final BridgeMonitorInterceptor getBridgeMonitorInterceptor() {
                final boolean zBooleanValue;
                C1154750g2w c1154750g2w = C0WDG.LIZ;
                if (c1154750g2w.LJII == null) {
                    LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
                    luckyCatSettingsManger.getClass();
                    Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "enable_report_jsb_error");
                    if (objLJIIJ instanceof Boolean) {
                        zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    c1154750g2w.LJII = new BridgeMonitorInterceptor() { // from class: X.0pUF
                        @Override // com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor
                        public final void onBridgeCall(IBridgeContext iBridgeContext, String str, String str2) {
                        }

                        @Override // com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor
                        public final void bridgeMonitorInfo(BridgeMonitorInfo bridgeMonitorInfo) {
                            IBridgeContext iBridgeContext;
                            if (zBooleanValue && bridgeMonitorInfo != null && bridgeMonitorInfo.errorCode != 0 && (iBridgeContext = bridgeMonitorInfo.iBridgeContext) != null && iBridgeContext.getIWebView() != null && (bridgeMonitorInfo.iBridgeContext instanceof JsBridgeContext)) {
                                IBridgeContext iBridgeContext2 = bridgeMonitorInfo.iBridgeContext;
                                IHostLogDepend hostLogDepend = XBaseRuntime.INSTANCE.getHostLogDepend();
                                if (iBridgeContext2.getWebView() != null && (iBridgeContext2.getWebView() instanceof InterfaceC1157100g6j)) {
                                    JSBError jSBError = new JSBError();
                                    jSBError.bridgeName = bridgeMonitorInfo.bridgeName;
                                    jSBError.errorCode = bridgeMonitorInfo.errorCode;
                                    jSBError.errorMessage = bridgeMonitorInfo.errorMessage;
                                    jSBError.errorActivity = bridgeMonitorInfo.errorActivity;
                                    jSBError.errorUrl = bridgeMonitorInfo.errorUrl;
                                    jSBError.eventType = bridgeMonitorInfo.eventType;
                                    jSBError.isSync = bridgeMonitorInfo.isSync;
                                    WebViewMonitorHelper.getInstance().handleJSBError(iBridgeContext2.getWebView(), jSBError);
                                    if (hostLogDepend != null) {
                                        hostLogDepend.reportJSBError(null, C1517630pUE.LIZ(bridgeMonitorInfo, "webview"));
                                        return;
                                    }
                                    return;
                                }
                                if (!C1159030g9q.LIZJ) {
                                    return;
                                }
                                ILuckCatReportJSBInfoAPI iLuckCatReportJSBInfoAPI = C1159030g9q.LIZLLL;
                                if (iLuckCatReportJSBInfoAPI == null) {
                                    try {
                                        C1159030g9q.LIZLLL = (ILuckCatReportJSBInfoAPI) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ug.sdk.luckycat.keep.impl.LuckCatLynxReportJsbInfoImpl").newInstance();
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.DependManager", "getLuckCatLynxReportJsbInfoImpl", "java/lang/Throwable", ProfileManager.VERSION);
                                        C1159030g9q.LIZJ = false;
                                    }
                                    iLuckCatReportJSBInfoAPI = C1159030g9q.LIZLLL;
                                    if (iLuckCatReportJSBInfoAPI == null) {
                                        return;
                                    }
                                }
                                iLuckCatReportJSBInfoAPI.reportJSBError(bridgeMonitorInfo);
                                if (hostLogDepend == null) {
                                    return;
                                }
                                hostLogDepend.reportJSBError(null, C1517630pUE.LIZ(bridgeMonitorInfo, "lynx"));
                            }
                        }
                    };
                }
                return c1154750g2w.LJII;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void setFissionEnable(boolean z) {
                C1155940g4r.LJIIIZ(z);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final String getGeckoOfflinePath(String str) {
                return C1155940g4r.LIZIZ(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final List<Class<? extends XBridgeMethod>> getLuckyCatXBridges(boolean z) {
                return C1155940g4r.LIZJ(z);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final InterfaceC1154250g28 getTaskTabFragment(String str) {
                return C1155940g4r.LIZLLL();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final InterfaceC1154720g2t getTimerTask(InterfaceC1154740g2v interfaceC1154740g2v) {
                return new InterfaceC1154720g2t() { // from class: X.0g2s
                    {
                        LuckyCatConfigManager.getInstance().getTimerTaskOnceTaskTime();
                        LuckyCatConfigManager.getInstance().getTimerTaskSchedulePeriod();
                    }
                };
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void registerXBridges(List<Class<? extends XBridgeMethod>> list) {
                C0WDG.LIZ.LJII(list);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final boolean checkInviteCode(String str) {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return C1154750g2w.LIZ(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final ILuckyLynxView getLuckyLynxView(Context context) {
                if (context == null) {
                    return null;
                }
                return C1155410g40.b.getLuckyLynxView(context);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33) {
                C0WDG.LIZ.LIZJ(interfaceC1154820g33, null);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void getUserInfo(InterfaceC1154730g2u interfaceC1154730g2u) {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0g3L
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "GetUserInfoRequest_run_handler");
                            try {
                                String strExecuteGet = LuckyCatConfigManager.getInstance().executeGet(20480, new StringBuilder(LuckyCatConfigManager.getInstance().addCommonParams(LuckyCatConfigManager.getInstance().getUserInfoUrl(), true)).toString());
                                if (TextUtils.isEmpty(strExecuteGet)) {
                                    transmitHandler.post(new Runnable() { // from class: X.0g3P
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            getClass();
                                        }
                                    });
                                    return;
                                }
                                final JSONObject jSONObject = new JSONObject(strExecuteGet);
                                if (!C1142800fjf.LIZ(jSONObject)) {
                                    transmitHandler.post(new Runnable() { // from class: X.0g3M
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            jSONObject.optInt("err_no");
                                            jSONObject.optString("err_tips");
                                            getClass();
                                        }
                                    });
                                    return;
                                }
                                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                                if (jSONObjectOptJSONObject != null) {
                                    final C1147830frm c1147830frmLIZ = C1147830frm.LIZ(jSONObjectOptJSONObject);
                                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler2, "GetUserInfoRequest_run");
                                    transmitHandler2.post(new Runnable(c1147830frmLIZ) { // from class: X.0g3N
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            getClass();
                                        }
                                    });
                                    return;
                                }
                                TransmitHandler transmitHandler3 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                QmiHandler.setName2(transmitHandler3, "GetUserInfoRequest_run");
                                transmitHandler3.post(new Runnable() { // from class: X.0g3Q
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        getClass();
                                    }
                                });
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.n.req1.GetUserInfoRequest", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                transmitHandler.post(new Runnable(th) { // from class: X.0g3O
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        getClass();
                                    }
                                });
                            }
                        }
                    });
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void openLuckCatProjectMode(Activity activity) {
                if (!LuckyCatConfigManager.getInstance().isDisable() && activity != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) ProjectActivity.class));
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void onListenStatusChange(String str) {
                C1160410gC4.LIZJ("LuckyCatManager", O.C("onListenStatusChange, action : ", str));
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("action", str);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.man.LuckyCatManager", "onListenStatusChange", "java/lang/Throwable", ProfileManager.VERSION);
                        th.getMessage();
                    }
                    C1155410g40.b.sendEventToBulletEventCenter("onLuckycatListening", jSONObject);
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void setRedPacketRequestCallback(InterfaceC1150950fwo interfaceC1150950fwo) {
                C1154750g2w c1154750g2w = C0WDG.LIZ;
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    if (c1154750g2w.LJIIL) {
                        RedPacketModel redPacketModel = c1154750g2w.LJI;
                        if (redPacketModel != null) {
                            interfaceC1150950fwo.LIZ(redPacketModel);
                            return;
                        } else {
                            interfaceC1150950fwo.onFailed(-1, "");
                            return;
                        }
                    }
                    c1154750g2w.LJFF = interfaceC1150950fwo;
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void sendEventToLynxView(String str, JSONObject jSONObject) {
                C1155940g4r.LJIIIIZZ(str, jSONObject);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void requestRedPacketActivityData(InterfaceC1154820g33 interfaceC1154820g33, HashMap<String, String> map) {
                C0WDG.LIZ.LIZJ(interfaceC1154820g33, map);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void sendEventToLuckyCatWebView(String str, JSONObject jSONObject) throws JSONException {
                C0WDG.LIZ.LJIIIIZZ(str, jSONObject);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void executeGet(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    RunnableC436420GxB.LIZ(new RunnableC1155160g3b(str, interfaceC1155220g3h));
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void getTaskList(String str, InterfaceC1155220g3h interfaceC1155220g3h) {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    RunnableC436420GxB.LIZ(new RunnableC1161320gDX(str, interfaceC1155220g3h));
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final boolean tryShowBigRedPacket(Activity activity, InterfaceC1150930fwm interfaceC1150930fwm) throws JSONException {
                int i;
                C1154750g2w c1154750g2w = C0WDG.LIZ;
                if (LuckyCatConfigManager.getInstance().isDisable()) {
                    return false;
                }
                if (!c1154750g2w.LIZIZ) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("type", "tryShowRedPacket");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendInitErrorCallEvent", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_init_error_call_event", jSONObject);
                    return false;
                }
                if (LuckyCatConfigManager.getInstance().isLogin()) {
                    C1156380g5Z.LJIILIIL("host_show_big_red_packet", "out_is_login");
                    return false;
                }
                C1150900fwj c1150900fwj = C816470Vti.LIZ;
                boolean z = c1150900fwj.a;
                JSONObject jSONObject2 = new JSONObject();
                if (z) {
                    i = 1;
                } else {
                    i = 0;
                }
                try {
                    jSONObject2.put("had_show", i);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.mo.LuckyCatEvent", "sendCallBigRedPacketEvent", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
                C1156380g5Z.onAppLogEvent("ug_sdk_luckycat_host_show_big_red_packet", jSONObject2);
                if (c1150900fwj.a) {
                    return false;
                }
                c1150900fwj.LIZ(activity, interfaceC1150930fwm, "host_show_big_red_packet");
                c1150900fwj.a = true;
                C1150310fvm.LIZ().LJII("key_had_try_show_big_red_packet", true);
                return true;
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final boolean openLuckyCatLynxPageWithInitData(Context context, String str, JSONObject jSONObject) {
                return C1155940g4r.LJI(context, str, jSONObject);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void executePost(String str, JSONObject jSONObject, InterfaceC1155220g3h interfaceC1155220g3h) {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    RunnableC436420GxB.LIZ(new RunnableC1155230g3i(str, jSONObject, interfaceC1155220g3h));
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void getReward(String str, JSONObject jSONObject, InterfaceC1152990g06 interfaceC1152990g06) {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    RunnableC436420GxB.LIZ(new RunnableC1152930g00(str, jSONObject, interfaceC1152990g06));
                }
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyCatService
            public final void executeGet(String str, Map<String, String> map, InterfaceC1155220g3h interfaceC1155220g3h) {
                if (!LuckyCatConfigManager.getInstance().isDisable()) {
                    RunnableC436420GxB.LIZ(new RunnableC1155160g3b(str, map, interfaceC1155220g3h));
                }
            }
        };
    }

    public static ILuckyTokenUnionService LIZJ() {
        C1158780g9R c1158780g9R = C1147940frx.LIZ;
        c1158780g9R.getClass();
        if (!C1158780g9R.LJ() && c1158780g9R.LIZJ()) {
            ILuckyTokenUnionService iLuckyTokenUnionService = (ILuckyTokenUnionService) C1160330gBw.LIZ(C1157370g7A.class, new ILuckyTokenUnionService() { // from class: X.0g7A
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final void syncTokenToClipboard() {
                    LuckyDogSDK.syncTokenToClipboard();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final Map<String, String> getAccountAllData() {
                    return LuckyDogSDK.getAccountAllData();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final void addTokenInitListener(IDogTokenListener iDogTokenListener) {
                    LuckyDogSDK.addTokenInitListener(iDogTokenListener);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final boolean checkNeedInterceptUrl(String str) {
                    return LuckyDogSDK.checkNeedInterceptUrl(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final String getActHash(String str) {
                    return LuckyDogSDK.getActHash(str);
                }
            });
            if (iLuckyTokenUnionService != null) {
                return iLuckyTokenUnionService;
            }
            return new ILuckyTokenUnionService() { // from class: X.0g7A
                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final void syncTokenToClipboard() {
                    LuckyDogSDK.syncTokenToClipboard();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final Map<String, String> getAccountAllData() {
                    return LuckyDogSDK.getAccountAllData();
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final void addTokenInitListener(IDogTokenListener iDogTokenListener) {
                    LuckyDogSDK.addTokenInitListener(iDogTokenListener);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final boolean checkNeedInterceptUrl(String str) {
                    return LuckyDogSDK.checkNeedInterceptUrl(str);
                }

                @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
                public final String getActHash(String str) {
                    return LuckyDogSDK.getActHash(str);
                }
            };
        }
        return new ILuckyTokenUnionService() { // from class: X.0g7A
            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
            public final void syncTokenToClipboard() {
                LuckyDogSDK.syncTokenToClipboard();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
            public final Map<String, String> getAccountAllData() {
                return LuckyDogSDK.getAccountAllData();
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
            public final void addTokenInitListener(IDogTokenListener iDogTokenListener) {
                LuckyDogSDK.addTokenInitListener(iDogTokenListener);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
            public final boolean checkNeedInterceptUrl(String str) {
                return LuckyDogSDK.checkNeedInterceptUrl(str);
            }

            @Override // com.bytedance.ug.sdk.luckyhost.api.api.ILuckyTokenUnionService
            public final String getActHash(String str) {
                return LuckyDogSDK.getActHash(str);
            }
        };
    }

    public static void onLuckyDeepLinkEvent(String str, DeepLinkType deepLinkType) {
        C1162180gEv.LIZ(str, deepLinkType);
    }

    public static void LIZLLL(Application application, C1159010g9o c1159010g9o) {
        C1158780g9R c1158780g9R = C1147940frx.LIZ;
        if (c1158780g9R.LIZJ()) {
            synchronized (C1158780g9R.LJ) {
                if (C1158780g9R.LJ()) {
                    LuckyDogALog.i("LuckyHostApiManager", "sdk has init, return");
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C204946151h.LJ("luckydog_init");
                LuckyDogSDK.initWithCallback(application, C1158780g9R.LIZIZ(c1159010g9o), null);
                C204946151h.LIZLLL("luckydog_init");
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C204946151h.LJ("luckycat_init");
                C1155940g4r.LJ(application, C1158780g9R.LIZ(c1159010g9o));
                C204946151h.LIZLLL("luckycat_init");
                C1158780g9R.LJI(System.currentTimeMillis() - jCurrentTimeMillis2, jCurrentTimeMillis2 - jCurrentTimeMillis);
                c1158780g9R.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init sdk with lock ");
                sb.append(ThreadMethodProxy.currentThread());
                sb.append(" start : ");
                sb.append(jCurrentTimeMillis);
                sb.append(" end : ");
                sb.append(System.currentTimeMillis());
                LuckyDogALog.i("LuckyHostApiManager", StringBuilderCache.release(sb));
                return;
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        C204946151h.LJ("luckycat_init");
        C1155940g4r.LJ(application, C1158780g9R.LIZ(c1159010g9o));
        C204946151h.LIZLLL("luckycat_init");
        long jCurrentTimeMillis4 = System.currentTimeMillis();
        C204946151h.LJ("luckydog_init");
        LuckyDogSDK.initWithCallback(application, C1158780g9R.LIZIZ(c1159010g9o), null);
        C204946151h.LIZLLL("luckydog_init");
        C1158780g9R.LJI(jCurrentTimeMillis4 - jCurrentTimeMillis3, System.currentTimeMillis() - jCurrentTimeMillis4);
        LuckyDogALog.i("LuckyHostApiManager", "init sdk without lock");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r16, java.util.List<X.C1156520g5n> r17) throws java.lang.Throwable {
        /*
            boolean r0 = X.C1156450g5g.LIZ
            r11 = 0
            r9 = r16
            if (r9 == 0) goto L49
            com.bytedance.forest.model.ResourceConfig r8 = new com.bytedance.forest.model.ResourceConfig
            r12 = 0
            com.bytedance.forest.pollyfill.NetWorker r13 = com.bytedance.forest.pollyfill.NetWorker.TTNet
            r10 = 1
            r8.<init>(r9, r10, r11, r12, r13)
        L10:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r17)
            if (r0 == 0) goto L4b
            java.util.Iterator r4 = r0.iterator()
        L1f:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r3 = r4.next()
            X.0g5n r3 = (X.C1156520g5n) r3
            java.lang.String r0 = r3.LIZIZ()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1f
            java.lang.String r1 = r3.LIZIZ()
            if (r1 != 0) goto L3d
            java.lang.String r1 = "other"
        L3d:
            java.util.List r0 = r3.LIZ()
            java.util.List r0 = kotlin.collections.CollectionsKt.filterNotNull(r0)
            r2.put(r1, r0)
            goto L1f
        L49:
            r8 = r11
            goto L10
        L4b:
            com.bytedance.ies.bullet.forest.ForestLoader r5 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            com.bytedance.forest.Forest r6 = r5.getDefault()
            com.bytedance.forest.model.PreloadConfig r7 = new com.bytedance.forest.model.PreloadConfig
            if (r8 == 0) goto Lc5
            java.lang.String r12 = r8.LIZJ
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r12)
            if (r0 != 0) goto Lc2
            if (r12 != 0) goto L62
            kotlin.jvm.internal.Intrinsics.throwNpe()
        L62:
            java.lang.String r0 = "."
            r14 = 0
            r4 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r12, r0, r14, r4, r11)
            java.lang.String r3 = "(this as java.lang.String).substring(startIndex)"
            if (r0 == 0) goto L9b
            java.lang.String r13 = "."
            r16 = 6
            r15 = r14
            r17 = r11
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r12, r13, r14, r15, r16, r17)
            java.lang.String r1 = r12.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3)
            java.lang.String r0 = ".html"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9b
            com.bytedance.forest.model.PreloadType r0 = com.bytedance.forest.model.PreloadType.WEB
        L8a:
            if (r0 == 0) goto Lc2
        L8c:
            r7.<init>(r8, r0, r2)
            java.lang.String r8 = "from host"
            r9 = 0
            r11 = 0
            r12 = 56
            r10 = r9
            r13 = r9
            com.bytedance.ies.bullet.forest.ForestLoader.preload$default(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        L9b:
            java.lang.String r0 = "/"
            boolean r0 = kotlin.text.StringsKt.contains$default(r12, r0, r14, r4, r11)
            if (r0 == 0) goto Lc2
            java.lang.String r13 = "/"
            r16 = 6
            r15 = r14
            r17 = r11
            int r0 = kotlin.text.StringsKt.lastIndexOf$default(r12, r13, r14, r15, r16, r17)
            int r0 = r0 + 1
            java.lang.String r1 = r12.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3)
            java.lang.String r0 = "template.js"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc2
            com.bytedance.forest.model.PreloadType r0 = com.bytedance.forest.model.PreloadType.LYNX
            goto L8a
        Lc2:
            com.bytedance.forest.model.PreloadType r0 = com.bytedance.forest.model.PreloadType.LYNX
            goto L8c
        Lc5:
            r12 = r11
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157360g79.LJ(java.lang.String, java.util.List):void");
    }

    public static void onAppLogEvent(String str, String str2, String str3, Long l, Long l2, Boolean bool, String str4) {
        C150M.LJI.onAppLogEvent(str, str2, str3, l, l2, bool, str4);
    }
}
