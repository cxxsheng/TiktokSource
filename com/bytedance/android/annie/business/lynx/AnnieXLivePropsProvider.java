package com.bytedance.android.annie.business.lynx;

import X.C1429970nCq;
import X.C2399221IpJ;
import X.C2399231IpK;
import X.InterfaceC1483760obb;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.live.IAnnieXLiveExtService;
import com.bytedance.android.annie.service.userinfo.IUserInfoService;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxEnv;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLivePropsProvider extends IAnnieXBizPropsProvider {
    @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
    public final Map<String, Object> LIZJ(String str, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C2399231IpK c2399231IpK = new C2399231IpK("", "", "", "", -1, "", GeckoXAdapter.INVALID_BUCKET_ID, GeckoXAdapter.INVALID_BUCKET_ID, "", "", 0, null, "0", "0", "0", "0", "0", new JsonObject(), new JsonObject(), new JsonObject(), new HashMap(), null, new HashMap(), "0", "android", "mobile", 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, "Android", "", "{}", "", "", "", "", 1.0f, "", "0", "", "", "", "", "", "", "", "", "", "", "0", "", "", "", "", 0, 0, "annie", "0", null, 0, null, null, 0L, null, "", "", 0, Annie.getAnnieVersionName(), "webcast", false, "", -1);
        ((InterfaceC1483760obb) Annie.LJIIIZ(InterfaceC1483760obb.class, "host")).LJLIL(c2399231IpK, BulletEnv.Companion.getInstance().getApplication(), str, false, url);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ? extends Object> map = c2399231IpK.LJJLIIJ;
        if (map != null) {
            linkedHashMap.put("storage_data", map);
        }
        Map<String, ? extends Object> map2 = c2399231IpK.LJJLIIIJLLLLLLLZ;
        if (map2 != null) {
            linkedHashMap.put("prefetch_data", map2);
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
    public final Map<String, Object> LIZLLL(String bid, KitType kitType, Context context) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        if (Intrinsics.areEqual(bid, "webcast")) {
            return ((IAnnieXLiveExtService) Annie.LJIIIZ(IAnnieXLiveExtService.class, "host")).getCommonExtByContext(context);
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
    public final Map<String, Object> LIZIZ(KitType kitType, String bid, Uri uri) {
        Map map;
        Object obj;
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!Intrinsics.areEqual(bid, "webcast")) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (kitType == KitType.LYNX) {
            String lynxVersion = LynxEnv.inst().getLynxVersion();
            Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
            linkedHashMap.put("lynxVersion", lynxVersion);
            String lynxVersion2 = LynxEnv.inst().getLynxVersion();
            Intrinsics.checkNotNullExpressionValue(lynxVersion2, "inst().lynxVersion");
            linkedHashMap.put("lynx_version", lynxVersion2);
        }
        Application application = BulletEnv.Companion.getInstance().getApplication();
        String string = uri.toString();
        boolean z = !C1429970nCq.LIZ();
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = uri.toString();
        }
        C2399221IpJ.LIZ(linkedHashMap, bid, application, string, z, queryParameter, bid, Boolean.TRUE);
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "flow_page_cache_param");
        if (IConditionCallKt.enableWebcastLitePageGlobalPropsFix() && queryParameterSafely != null && queryParameterSafely.length() != 0) {
            Object obj2 = linkedHashMap.get("initialBusinessProps");
            if (obj2 instanceof Map) {
                map = (Map) obj2;
            } else {
                map = null;
            }
            if (map != null && (obj = map.get("bcm_chain")) != null) {
                linkedHashMap.put("bcm_chain", obj);
            }
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider
    public final void LIZ(Map<String, Object> originProps, KitType kitType, String bid, Uri uri) {
        Intrinsics.checkNotNullParameter(originProps, "originProps");
        Intrinsics.checkNotNullParameter(kitType, "kitType");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.areEqual(bid, "webcast")) {
            if (kitType == KitType.LYNX) {
                String lynxVersion = LynxEnv.inst().getLynxVersion();
                Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
                originProps.put("lynxVersion", lynxVersion);
                String lynxVersion2 = LynxEnv.inst().getLynxVersion();
                Intrinsics.checkNotNullExpressionValue(lynxVersion2, "inst().lynxVersion");
                originProps.put("lynx_version", lynxVersion2);
            }
            originProps.put("os", "Android");
            LinkedHashMap linkedHashMap = (LinkedHashMap) originProps;
            Object obj = linkedHashMap.get("appVersion");
            if (obj != null) {
                originProps.put("version_name", obj);
            }
            Object obj2 = linkedHashMap.get("deviceId");
            if (obj2 != null) {
                originProps.put("device_id", obj2);
                originProps.put("deviceID", obj2);
            }
            Object obj3 = linkedHashMap.get("deviceScore");
            if (obj3 != null) {
                originProps.put("device_score", obj3.toString());
            }
            ((IUserInfoService) Annie.LJIIIZ(IUserInfoService.class, "host")).getUserId();
            originProps.put("user_id", "");
            originProps.put("container_name", "annie");
            String networkAccessType = NetworkUtils.getNetworkAccessType(BulletEnv.Companion.getInstance().getApplication());
            Intrinsics.checkNotNullExpressionValue(networkAccessType, "getNetworkAccessType(Bul…Env.instance.application)");
            originProps.put("ac", networkAccessType);
            originProps.put("device_platform", "android");
            originProps.put("devicePlatform", "mobile");
            Map<String, Object> commonExtProps = ((IAnnieXLiveExtService) Annie.LJIIIZ(IAnnieXLiveExtService.class, "host")).getCommonExtProps();
            if (commonExtProps != null) {
                originProps.putAll(commonExtProps);
            }
        }
    }
}
