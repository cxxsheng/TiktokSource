package X;

import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabConfig;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabDTO;
import com.bytedance.android.shopping.store.home.entity.ECStoreDynamicTabData;
import com.bytedance.android.shopping.store.hybrid.StoreTabConfig;
import com.bytedance.android.shopping.store.hybrid.api.ECStoreHybridTabApi;
import com.bytedance.android.shopping.store.hybrid.entity.ComponentsWrapper;
import com.bytedance.android.shopping.store.hybrid.entity.ECStoreHybridTabInitialDataResponseDTO;
import com.bytedance.android.shopping.store.hybrid.entity.ECStoreHybridTabInitialDataResponseVO;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NS5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NS5 extends C613820Nvd {
    public ECStoreParam f;
    public final C0NSA g;
    public final QLiveData<LoadStatus> h;
    public final C602430NdG<ECStoreHybridTabInitialDataResponseVO> i;
    public final QLiveData<Boolean> j;
    public Map<String, String> k;

    public final ECStoreParam Zk1() {
        ECStoreParam eCStoreParam = this.f;
        if (eCStoreParam != null) {
            return eCStoreParam;
        }
        Intrinsics.throwUninitializedPropertyAccessException("storeParam");
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0NSA] */
    public C0NS5() {
        super(0);
        this.g = new Object() { // from class: X.0NSA
        };
        this.h = new QLiveData<>();
        this.i = new C602430NdG<>(7, false);
        QLiveData<Boolean> qLiveData = new QLiveData<>();
        qLiveData.setValue(Boolean.FALSE);
        this.j = qLiveData;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0NS6] */
    public final void al1(final StoreTabConfig tabConfig) {
        boolean z;
        ECStoreDynamicTabConfig config;
        String apiPath;
        Call<String> initialDataRaw;
        List<HashMap<String, Object>> components;
        JsonObject block;
        ECStoreDynamicTabData data;
        Intrinsics.checkNotNullParameter(tabConfig, "tabConfig");
        ECStoreDynamicTabDTO dynamicTabVO = tabConfig.getDynamicTabVO();
        if (dynamicTabVO != null && tabConfig.isDynamicTabConfig()) {
            this.h.setValue(LoadStatus.Initialize);
            ECStoreDynamicTabConfig config2 = dynamicTabVO.getConfig();
            String bundleUrl = dynamicTabVO.getBundleUrl();
            if (bundleUrl != null && !StringsKt__StringsKt.isBlank(bundleUrl)) {
                z = false;
            } else {
                z = true;
            }
            String raw = null;
            if (!z && (config2 == null || !config2.getNeedDynamicData() || ((data = dynamicTabVO.getData()) != null && data.containsHybridTabData()))) {
                tabConfig.setFetchDynamicTabInitialData(false);
                ECStoreHybridTabInitialDataResponseVO eCStoreHybridTabInitialDataResponseVO = new ECStoreHybridTabInitialDataResponseVO();
                eCStoreHybridTabInitialDataResponseVO.setBundleUrl(dynamicTabVO.getBundleUrl());
                ECStoreDynamicTabData data2 = dynamicTabVO.getData();
                if (data2 != null) {
                    components = data2.getComponents();
                } else {
                    components = null;
                }
                ECStoreDynamicTabData data3 = dynamicTabVO.getData();
                if (data3 != null) {
                    block = data3.getBlock();
                } else {
                    block = null;
                }
                eCStoreHybridTabInitialDataResponseVO.setComponentsWrapper(new ComponentsWrapper(components, block));
                ECStoreDynamicTabData data4 = dynamicTabVO.getData();
                if (data4 != null) {
                    raw = data4.getRaw();
                }
                eCStoreHybridTabInitialDataResponseVO.setRaw(raw);
                this.i.setValue(eCStoreHybridTabInitialDataResponseVO);
                return;
            }
            final ECStoreParam eCStoreParamZk1 = Zk1();
            final ?? r2 = new C0NS8() { // from class: X.0NS6
                @Override // X.C0NS8
                public final void LIZ(boolean z2, ECStoreHybridTabInitialDataResponseVO eCStoreHybridTabInitialDataResponseVO2) {
                    String bundleUrl2;
                    if (z2 && eCStoreHybridTabInitialDataResponseVO2 != null && (bundleUrl2 = eCStoreHybridTabInitialDataResponseVO2.getBundleUrl()) != null && !StringsKt__StringsKt.isBlank(bundleUrl2)) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String passThrough2FE = eCStoreHybridTabInitialDataResponseVO2.getPassThrough2FE();
                        if (passThrough2FE == null) {
                            passThrough2FE = "";
                        }
                        linkedHashMap.put("pass_through_fe", passThrough2FE);
                        tabConfig.setExternalMetaInfo(linkedHashMap);
                        this.i.setValue(eCStoreHybridTabInitialDataResponseVO2);
                        return;
                    }
                    this.h.setValue(LoadStatus.InitializeError);
                }
            };
            tabConfig.setFetchDynamicTabInitialData(true);
            C599500NWn c599500NWnLIZ = C0NVU.LIZ(Long.valueOf(eCStoreParamZk1.getLifecycleMonitorId()));
            if (c599500NWnLIZ != null) {
                c599500NWnLIZ.LJJIIZ(tabConfig);
            }
            getClass();
            ECStoreDynamicTabDTO dynamicTabVO2 = tabConfig.getDynamicTabVO();
            if (dynamicTabVO2 != null && (config = dynamicTabVO2.getConfig()) != null && (apiPath = config.getApiPath()) != null && !StringsKt__StringsKt.isBlank(apiPath)) {
                ECStoreHybridTabApi.LIZ.getClass();
                ECStoreHybridTabApi eCStoreHybridTabApi = C0NSB.LIZIZ;
                if (eCStoreHybridTabApi != null && (initialDataRaw = eCStoreHybridTabApi.getInitialDataRaw(apiPath, eCStoreParamZk1.getSecShopId(), tabConfig.getTabType(), (String) eCStoreParamZk1.getPassThroughParam("pass_through_api"), ECStoreSettings.LJII(), ECHybridGsonUtilKt.toJSONString(ECShopABSettings.LIZ.LIZJ()), tabConfig.getApiExtraParamsWith(eCStoreParamZk1.getSchemaQueryMap()))) != null) {
                    initialDataRaw.enqueue(new Callback<String>() { // from class: X.0NS7
                        @Override // com.bytedance.retrofit2.Callback
                        public final void onFailure(Call<String> call, Throwable t2) {
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(t2, "t");
                            r2.LIZ(false, null);
                        }

                        @Override // com.bytedance.retrofit2.Callback
                        public final void onResponse(Call<String> call, SsResponse<String> response) {
                            Object objCreateFailure;
                            Intrinsics.checkNotNullParameter(call, "call");
                            Intrinsics.checkNotNullParameter(response, "response");
                            try {
                                objCreateFailure = (ECStoreHybridTabInitialDataResponseDTO) GsonHelper.get().fromJson(response.body(), ECStoreHybridTabInitialDataResponseDTO.class);
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.hy.vie1.ECStoreHybridTabViewModel$requestInitialData$1", "ores1", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            String bundleUrl2 = null;
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            ECStoreHybridTabInitialDataResponseDTO eCStoreHybridTabInitialDataResponseDTO = (ECStoreHybridTabInitialDataResponseDTO) objCreateFailure;
                            if (eCStoreHybridTabInitialDataResponseDTO != null && eCStoreHybridTabInitialDataResponseDTO.getStatusCode() == 0) {
                                C599500NWn c599500NWnLIZ2 = C0NVU.LIZ(Long.valueOf(eCStoreParamZk1.getLifecycleMonitorId()));
                                if (c599500NWnLIZ2 != null) {
                                    c599500NWnLIZ2.LJIILJJIL(tabConfig);
                                }
                                ECStoreHybridTabInitialDataResponseVO.Companion.getClass();
                                ECStoreHybridTabInitialDataResponseVO eCStoreHybridTabInitialDataResponseVO2 = new ECStoreHybridTabInitialDataResponseVO();
                                eCStoreHybridTabInitialDataResponseVO2.setBundleUrl(eCStoreHybridTabInitialDataResponseDTO.getBundleUrl());
                                eCStoreHybridTabInitialDataResponseVO2.setPassThrough2FE(eCStoreHybridTabInitialDataResponseDTO.getPassThrough2FE());
                                eCStoreHybridTabInitialDataResponseVO2.setComponentsWrapper(new ComponentsWrapper(eCStoreHybridTabInitialDataResponseDTO.getComponents(), eCStoreHybridTabInitialDataResponseDTO.getBlock()));
                                String bundleUrl3 = eCStoreHybridTabInitialDataResponseVO2.getBundleUrl();
                                if (bundleUrl3 == null || StringsKt__StringsKt.isBlank(bundleUrl3)) {
                                    ECStoreDynamicTabDTO dynamicTabVO3 = tabConfig.getDynamicTabVO();
                                    if (dynamicTabVO3 != null) {
                                        bundleUrl2 = dynamicTabVO3.getBundleUrl();
                                    }
                                    eCStoreHybridTabInitialDataResponseVO2.setBundleUrl(bundleUrl2);
                                }
                                eCStoreHybridTabInitialDataResponseVO2.setRaw(response.body());
                                r2.LIZ(true, eCStoreHybridTabInitialDataResponseVO2);
                                return;
                            }
                            r2.LIZ(false, null);
                        }
                    });
                    return;
                }
            }
            r2.LIZ(false, null);
            return;
        }
        this.h.setValue(LoadStatus.InitializeError);
    }
}
