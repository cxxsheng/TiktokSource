package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceResponse;
import bolts.Task;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.livesdkapi.browse.ILiveBrowserService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.ug.legacy.api.jsb.IUgLegacyJsBridgesService;
import com.bytedance.android.ug.legacy.jsb.UgLegacyJsBridgesServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.fund.redpacket.service.RedPacketUtilService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.jsb.IsGlobalMuteResultModel;
import com.ss.android.ugc.aweme.live.jsb.QueryMainVenueActivitiesTabExistResultModel;
import com.ss.android.ugc.aweme.live.jsb.SetGlobalMuteResultModel;
import com.ss.android.ugc.aweme.live.jsb.search.OpenSearchBackDialogResultModel;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanResult;
import com.ss.android.ugc.aweme.qrcode.presenter.PerceptionScanStartParam;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeScanService;
import com.ss.android.ugc.aweme.search.api.back.ISearchBackService;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18S6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18S6 implements InterfaceC1429040nBL {
    public final C1540580q5F a;

    @Override // X.InterfaceC1429040nBL
    public final void LIZ() {
        LiveHostOuterService.LJ().LIZ();
    }

    @Override // X.InterfaceC1429040nBL
    public final List<String> LJIIIZ() {
        return LiveHostOuterService.LJ().LJIIIZ();
    }

    @Override // X.InterfaceC1429040nBL
    public final String N2() {
        return C1532150pre.LJ.LJI().getAbsolutePath();
    }

    @Override // X.InterfaceC1429040nBL
    public final String o() {
        C1540580q5F c1540580q5F = this.a;
        if (c1540580q5F == null) {
            return null;
        }
        String str = c1540580q5F.LIZIZ;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C1532150pre.LJ.getClass();
        return GeckoUtils.getChannelPath("offlineX", str, "webcast_lynx_douyin");
    }

    public C18S6() {
        C1540580q5F c1540580q5F = new C1540580q5F(LiveHostOuterService.LJ().getOfflineRootDir());
        boolean zLJJIL = LiveHostOuterService.LJ().LJJIL();
        C1554810qSC c1554810qSC = c1540580q5F.LIZ;
        if (c1554810qSC != null) {
            c1554810qSC.LIZIZ = zLJJIL;
        }
        this.a = c1540580q5F;
    }

    static {
        IUgLegacyJsBridgesService iUgLegacyJsBridgesServiceLIZIZ;
        JSBridgeService.INSTANCE.registerExternalMethodFactory(new BaseJSBridgeMethodFactory() { // from class: X.0mtX
            public final String LIZ = "live";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatelessMethod<?, ?>> provideStatelessMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return new LinkedHashMap();
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("getActivitySettings", new BaseStatefulMethod.Provider() { // from class: X.0mp5
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1415230mp4();
                    }
                });
                linkedHashMap.put("isGlobalMute", new BaseStatefulMethod.Provider() { // from class: X.0mtZ
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1415150mow<JsonObject, IsGlobalMuteResultModel>() { // from class: X.0mtd
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                boolean zLIZIZ = MuteModeService.LIZIZ.LIZIZ();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("isMute=");
                                sb.append(zLIZIZ);
                                C1EWF.LIZIZ(4, "IsGlobalMuteMethod", StringBuilderCache.release(sb));
                                IsGlobalMuteResultModel isGlobalMuteResultModel = new IsGlobalMuteResultModel();
                                isGlobalMuteResultModel.LIZ(IsGlobalMuteResultModel.Code.SUCCESS);
                                isGlobalMuteResultModel.LIZIZ(Boolean.valueOf(zLIZIZ));
                                finishWithResult(isGlobalMuteResultModel);
                            }
                        };
                    }
                });
                linkedHashMap.put("setGlobalMute", new BaseStatefulMethod.Provider() { // from class: X.0mp2
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412790ml8<C1415190mp0, SetGlobalMuteResultModel>() { // from class: X.0mp1
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                C1415190mp0 params = (C1415190mp0) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Boolean boolLIZ = params.LIZ();
                                if (boolLIZ != null) {
                                    boolean zBooleanValue = boolLIZ.booleanValue();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("mute=");
                                    sb.append(zBooleanValue);
                                    C1EWF.LIZIZ(4, "SetGlobalMuteMethod", StringBuilderCache.release(sb));
                                    IMuteModeService.DefaultImpls.setGlobalMuteExternal$default(MuteModeService.LIZIZ, zBooleanValue, 3, null, null, 12, null);
                                    SetGlobalMuteResultModel setGlobalMuteResultModel = new SetGlobalMuteResultModel();
                                    setGlobalMuteResultModel.LIZ(SetGlobalMuteResultModel.Code.Success);
                                    finishWithResult(setGlobalMuteResultModel);
                                    return;
                                }
                                throw new IllegalArgumentException("enable must not be null");
                            }
                        };
                    }
                });
                linkedHashMap.put("scanCode", new BaseStatefulMethod.Provider() { // from class: X.0mtY
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1410840mhz<C1428280nA7, JSONObject>() { // from class: X.0nA6
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, final CallContext context) {
                                C1428280nA7 params = (C1428280nA7) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                IPerceptionScanCallback iPerceptionScanCallback = new IPerceptionScanCallback() { // from class: X.0nA5
                                    @Override // com.ss.android.ugc.aweme.qrcode.presenter.IPerceptionScanCallback
                                    public final void onScanFinish(PerceptionScanResult scanResult) throws JSONException {
                                        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
                                        final JSONObject jSONObject = new JSONObject();
                                        JSONObject jSONObject2 = new JSONObject();
                                        jSONObject2.put("result", scanResult.getText());
                                        jSONObject.put("data", jSONObject2);
                                        jSONObject.put("code", 1);
                                        View hybridView = context.getHybridView();
                                        if (hybridView != null) {
                                            final C1428270nA6 c1428270nA6 = this;
                                            TimonTransmit.android_view_View_post(hybridView, new Runnable() { // from class: X.0mpA
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    finishWithResult(jSONObject);
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("finishWithResult： ");
                                                    sb.append(jSONObject);
                                                    C1EWF.LIZIZ(4, "ScanCodeMethod", StringBuilderCache.release(sb));
                                                }
                                            });
                                        }
                                    }
                                };
                                boolean zBooleanValue = false;
                                PerceptionScanStartParam perceptionScanStartParam = new PerceptionScanStartParam(false, 7, params.LIZ());
                                perceptionScanStartParam.setScene("XScanCodeMethod_live");
                                Boolean boolLIZIZ = params.LIZIZ();
                                if (boolLIZIZ != null) {
                                    zBooleanValue = boolLIZIZ.booleanValue();
                                }
                                perceptionScanStartParam.setDisableAutoJump(zBooleanValue);
                                QrCodeScanService qrCodeScanServiceLJIIL = QrCodeScanImpl.LJIIL();
                                Context context2 = context.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                qrCodeScanServiceLJIIL.LJIIIIZZ(context2, perceptionScanStartParam, iPerceptionScanCallback);
                            }
                        };
                    }
                });
                linkedHashMap.put("queryMainVenueActivitiesTabExist", new BaseStatefulMethod.Provider() { // from class: X.0mta
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412780ml7<C1418090mtg, QueryMainVenueActivitiesTabExistResultModel>() { // from class: X.0mtf
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r1v2, types: [X.0mth] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                C1418090mtg params = (C1418090mtg) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                if (params.LIZ() != null && !TextUtils.isEmpty(params.LIZ())) {
                                    C1BTA c1bta = C1BTA.LIZIZ;
                                    String strLIZ = params.LIZ();
                                    if (strLIZ == null) {
                                        strLIZ = "";
                                    }
                                    boolean zLJIJJ = c1bta.LJIJJ(strLIZ);
                                    QueryMainVenueActivitiesTabExistResultModel queryMainVenueActivitiesTabExistResultModel = new QueryMainVenueActivitiesTabExistResultModel();
                                    queryMainVenueActivitiesTabExistResultModel.LIZ(QueryMainVenueActivitiesTabExistResultModel.Code.Success);
                                    ?? r1 = new Object() { // from class: X.0mth

                                        @SerializedName("isTabExistInHome")
                                        public Boolean LIZ;

                                        public final void LIZ(Boolean bool) {
                                            this.LIZ = bool;
                                        }
                                    };
                                    r1.LIZ(Boolean.valueOf(zLJIJJ));
                                    queryMainVenueActivitiesTabExistResultModel.LIZIZ(r1);
                                    finishWithResult(queryMainVenueActivitiesTabExistResultModel);
                                    return;
                                }
                                QueryMainVenueActivitiesTabExistResultModel queryMainVenueActivitiesTabExistResultModel2 = new QueryMainVenueActivitiesTabExistResultModel();
                                queryMainVenueActivitiesTabExistResultModel2.LIZ(QueryMainVenueActivitiesTabExistResultModel.Code.Failed);
                                queryMainVenueActivitiesTabExistResultModel2.LIZJ("params is null or tab id is empty");
                                finishWithResult(queryMainVenueActivitiesTabExistResultModel2);
                            }
                        };
                    }
                });
                linkedHashMap.put("openSearchBackDialog", new BaseStatefulMethod.Provider() { // from class: X.0PDt
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC667580Q0j<JsonObject, OpenSearchBackDialogResultModel>() { // from class: X.0PDs
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                ISearchBackService iSearchBackService = (ISearchBackService) ServiceManagerExt.getOrNull(ISearchBackService.class);
                                OpenSearchBackDialogResultModel openSearchBackDialogResultModel = new OpenSearchBackDialogResultModel();
                                if (iSearchBackService != null && iSearchBackService.isNeedShowBackDialog()) {
                                    Context context2 = context.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                    iSearchBackService.showBackDialog(context2, new ALambdaS488S0200000_15(openSearchBackDialogResultModel, this, 120));
                                } else {
                                    openSearchBackDialogResultModel.LIZ(OpenSearchBackDialogResultModel.Code.Failed);
                                    openSearchBackDialogResultModel.LIZIZ("openSearchBackDialog: no need show dialog");
                                    finishWithResult(openSearchBackDialogResultModel);
                                }
                            }
                        };
                    }
                });
                return linkedHashMap;
            }
        });
        MuteModeService.LIZIZ.addMuteStatusChangeListener(new IMuteModeChangeListener() { // from class: X.14Ni
            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
            }

            @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
            public final void onMuteModeStatusChanged(int i) throws JSONException {
                String str;
                ILiveBrowserService liveBrowserService;
                boolean z = true;
                if (i == 1) {
                    str = "mute on";
                } else {
                    str = "mute off";
                }
                C1EWF.LIZIZ(4, "MuteStatusChangeListener", str);
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
                if (liveService != null && (liveBrowserService = liveService.getLiveBrowserService()) != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (i != 1) {
                        z = false;
                    }
                    jSONObject.put("globalMuteEnabled", z);
                    liveBrowserService.sendEventToAllJsBridges("globalMuteStatusChange", jSONObject);
                    C1EWF.LIZIZ(4, "MuteStatusChangeListener", "event sent");
                    return;
                }
                C1EWF.LIZIZ(6, "MuteStatusChangeListener", "ILiveService is null");
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUgLegacyJsBridgesService.class, false);
        if (serviceFromMap != null) {
            iUgLegacyJsBridgesServiceLIZIZ = (IUgLegacyJsBridgesService) serviceFromMap;
        } else {
            iUgLegacyJsBridgesServiceLIZIZ = UgLegacyJsBridgesServiceImpl.LIZIZ();
        }
        iUgLegacyJsBridgesServiceLIZIZ.LIZ();
        if (ABManager.getInstance().getIntValue(true, "im_live_jsb_init", 31744, 0) == 0) {
            Task.callInBackground(new Callable() { // from class: X.16Dt
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    RedPacketUtilService.LIZ().registerLiveXBridge();
                    return null;
                }
            });
        } else {
            RedPacketUtilService.LIZ().registerLiveXBridge();
        }
    }

    @Override // X.InterfaceC1429040nBL
    public final WebResourceResponse LJLIIL(String str) {
        return this.a.LIZIZ(str);
    }

    @Override // X.InterfaceC1429040nBL
    public final Map<String, String> M2(String str) {
        return TTTokenManager.addRequestHeader(str);
    }

    @Override // X.InterfaceC1429040nBL
    public final void O2(List<Pattern> list) {
        list.addAll(C1482060oYr.LIZIZ);
        C1540580q5F c1540580q5F = this.a;
        if (c1540580q5F != null) {
            c1540580q5F.LIZ(list);
        }
    }

    @Override // X.InterfaceC1429040nBL
    public final Object LJJIJIIJI(Context context, Object obj) {
        return LiveHostOuterService.LJ().LJJIJIIJI(context, obj);
    }
}
