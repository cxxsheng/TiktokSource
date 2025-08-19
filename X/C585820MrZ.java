package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.INetworkExtraApplier;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.api.mall.IECMallAddressService;
import com.bytedance.android.shopping.mall.homepage.tools.ECMallFavoriteSectionHelper;
import com.bytedance.android.shopping.mall.homepage.tools.StorageItemDataProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallAddressService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0MrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C585820MrZ implements INetworkExtraApplier {
    public static final /* synthetic */ int LIZIZ = 0;
    public final InterfaceC583240MnP LIZ;

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map LIZIZ(String str, String str2) {
        return INetworkExtraApplier.CC.$default$getDynamicParamsFromNative(this, str, str2);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final /* synthetic */ Map LIZJ(String str, String str2, Map map) {
        return INetworkExtraApplier.CC.$default$getExtraParams(this, str, str2, map);
    }

    public C585820MrZ(InterfaceC583240MnP paramsProvider) {
        Intrinsics.checkNotNullParameter(paramsProvider, "paramsProvider");
        this.LIZ = paramsProvider;
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final Map<String, String> getExtraHeader(String apiKey) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final Map<String, Object> LIZ(List<String> keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        return new StorageItemDataProvider(this.LIZ.LIZJ().LIZ).LIZ(keys);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final Map<String, Object> getExtraParams(String apiKey) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Map map$default$getExtraParams = INetworkExtraApplier.CC.$default$getExtraParams(this, apiKey);
        C585840Mrb c585840MrbLIZ = this.LIZ.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = true;
        linkedHashMap.put("page_num", String.valueOf(c585840MrbLIZ.LIZ + 1));
        linkedHashMap.put("cursor", String.valueOf(c585840MrbLIZ.LIZIZ));
        linkedHashMap.put("recommend_back_up_offset", String.valueOf(c585840MrbLIZ.LJFF));
        Map<String, Object> map = c585840MrbLIZ.LIZJ;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!linkedHashMap.containsKey(key)) {
                    linkedHashMap.put(key, value.toString());
                }
            }
        }
        Integer num = c585840MrbLIZ.LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        linkedHashMap.put("tab_id", Integer.valueOf(iIntValue));
        try {
            JSONObject jSONObject = new JSONObject();
            Integer num2 = c585840MrbLIZ.LIZLLL;
            if (num2 != null) {
                jSONObject.put("tab_id", String.valueOf(num2.intValue()));
            }
            Map<String, String> map2 = c585840MrbLIZ.LJ;
            if (map2 != null) {
                if (!(!map2.isEmpty())) {
                    map2 = null;
                }
                if (map2 != null) {
                    jSONObject.put("video_guide_mall", map2.get("video_guide_mall"));
                    jSONObject.put("xtab_toast_info", map2.get("xtab_toast_info"));
                }
            }
            linkedHashMap.put("log_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.ho.t.mal50", "tem6col1clipar22indeng", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        HashMap<String, String> map3 = c585840MrbLIZ.LJI;
        if (map3 != null) {
            for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue());
            }
        }
        C585860Mrd.LIZ.getClass();
        String str = C585860Mrd.LIZLLL;
        if (str.length() <= 0) {
            z = false;
        }
        if (z) {
            linkedHashMap.put("pitaya_info", str);
        }
        Lazy<List<String>> lazy = ECMallFavoriteSectionHelper.LJJII;
        if (Intrinsics.areEqual(C585850Mrc.LIZ().LIZ(), Boolean.TRUE)) {
            linkedHashMap.put("is_active_refresh", Boolean.FALSE);
        }
        Function2<? super Map<String, Object>, ? super String, Unit> function2 = this.LIZ.LIZ().LJII;
        if (function2 != null) {
            function2.invoke(linkedHashMap, apiKey);
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LJII(C588560Mvz.LIZIZ, linkedHashMap, "request extra params is : ");
        map$default$getExtraParams.putAll(linkedHashMap);
        Intrinsics.checkNotNull(map$default$getExtraParams);
        LJ(apiKey, map$default$getExtraParams);
        return map$default$getExtraParams;
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final Map<String, Object> LIZLLL(String apiKey, Map<String, Object> paramsContext) {
        Map<String, Object> map$default$getDynamicParams;
        C588210MvQ c588210MvQLIZ;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(paramsContext, "paramsContext");
        C588060MvB c588060MvB = this.LIZ.LIZLLL().LIZ;
        if (c588060MvB == null || (c588210MvQLIZ = c588060MvB.LIZ()) == null || (map$default$getDynamicParams = c588210MvQLIZ.LIZJ(apiKey, paramsContext)) == null) {
            map$default$getDynamicParams = INetworkExtraApplier.CC.$default$getDynamicParams(this, apiKey, paramsContext);
        }
        Intrinsics.checkNotNull(map$default$getDynamicParams);
        return MapsKt__MapsKt.toMutableMap(map$default$getDynamicParams);
    }

    @Override // com.bytedance.android.ec.hybrid.data.INetworkExtraApplier
    public final void LJ(String apiKey, Map extraParams) {
        IECMallAddressService iECMallAddressServiceLIZLLL;
        String strLIZ;
        Map<String, Object> map;
        Object obj;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        INetworkExtraApplier.CC.$default$dealParamsWithApiKey(this, apiKey, extraParams);
        C583080Mn9 c583080Mn9LIZIZ = this.LIZ.LIZIZ();
        if (Intrinsics.areEqual(apiKey, "homepage") && extraParams.containsKey("cursor")) {
            extraParams.put("cursor", "0");
        }
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIIIZZ() && Intrinsics.areEqual(apiKey, "homepage") && (map = c583080Mn9LIZIZ.LIZ) != null && (obj = map.get("ecom_scene_id")) != null) {
            extraParams.put("ecom_scene_id", obj);
        }
        if (!extraParams.containsKey("ec_address_data")) {
            if ((Intrinsics.areEqual(apiKey, "homepage") || Intrinsics.areEqual(apiKey, "favorite_feed") || Intrinsics.areEqual(apiKey, "popup_get") || Intrinsics.areEqual(apiKey, "homepage_refresh")) && (iECMallAddressServiceLIZLLL = ECMallAddressService.LIZLLL()) != null && (strLIZ = iECMallAddressServiceLIZLLL.LIZ(c583080Mn9LIZIZ.LIZIZ, c583080Mn9LIZIZ.LIZJ)) != null && strLIZ.length() > 0) {
                extraParams.put("ec_address_data", strLIZ);
            }
        }
    }
}
