package com.bytedance.android.ecom.bcm.track.api;

import X.C14S1;
import X.C14S2;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public final class EcomBcmTracker {
    public static final EcomBcmTracker LIZJ = new EcomBcmTracker();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(15));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(14));

    public static C14S2 LIZ() {
        return (C14S2) LIZ.getValue();
    }

    @JvmStatic
    public static final Interceptor createBstInterceptor() {
        LIZJ.getClass();
        return ((C14S1) LIZIZ.getValue()).getInterceptor();
    }

    @JvmStatic
    public static final String getBcmChainWhenBuyNow(PageFinder pageFinder) {
        LIZJ.getClass();
        return LIZ().getBcmChainWithStandardContent(pageFinder);
    }

    @JvmStatic
    public static final String getBcmChainWhenCartAdd(IBtmModel iBtmModel) {
        LIZJ.getClass();
        return LIZ().getBcmChainWithStandardContent(iBtmModel);
    }

    @JvmStatic
    public static final JSONObject appendEntranceInfoWhenBuyNow(IBtmModel iBtmModel, JSONObject jSONObject) {
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(iBtmModel, jSONObject, AppendScene.UnKnown);
    }

    @JvmStatic
    public static final JSONObject appendEntranceInfoWhenCartAdd(IBtmModel iBtmModel, JSONObject jSONObject) {
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(iBtmModel, jSONObject, AppendScene.UnKnown);
    }

    @JvmStatic
    public static final Map<String, Object> appendEventParams(PageFinder pageFinder, Map<String, ? extends Object> map) {
        LIZJ.getClass();
        LIZ().appendEventParams(pageFinder, map);
        return map;
    }

    @JvmStatic
    public static final void setUnitParams(PageFinder pageFinder, BcmParams bcmParams) {
        LIZJ.getClass();
        LIZ().setUnitParams(pageFinder, bcmParams);
    }

    @JvmStatic
    public static final String appendEntranceInfo(PageFinder pageFinder, String str) {
        BtmModel btmModel;
        if (pageFinder != null) {
            btmModel = new BtmModel();
            btmModel.setPageFinder(pageFinder);
        } else {
            btmModel = null;
        }
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(btmModel, str, AppendScene.UnKnown);
    }

    @JvmStatic
    public static final String appendEntranceInfoWhenCartAdd(IBtmModel iBtmModel, String str) {
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(iBtmModel, str, AppendScene.UnKnown);
    }

    @JvmStatic
    public static final JSONObject appendEntranceInfo(PageFinder pageFinder, JSONObject jSONObject) {
        BtmModel btmModel;
        if (pageFinder != null) {
            btmModel = new BtmModel();
            btmModel.setPageFinder(pageFinder);
        } else {
            btmModel = null;
        }
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(btmModel, jSONObject, AppendScene.UnKnown);
    }

    @JvmStatic
    public static final String appendEntranceInfoWhenBuyNow(IBtmModel iBtmModel, String str, AppendScene appendScene) {
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(iBtmModel, str, appendScene);
    }

    @JvmStatic
    public static final JSONObject appendEntranceInfoWhenBuyNow(IBtmModel iBtmModel, JSONObject jSONObject, AppendScene appendScene) {
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(iBtmModel, jSONObject, appendScene);
    }

    @JvmStatic
    public static final String appendEntranceInfo(PageFinder pageFinder, String str, AppendScene appendScene) {
        BtmModel btmModel;
        if (pageFinder != null) {
            btmModel = new BtmModel();
            btmModel.setPageFinder(pageFinder);
        } else {
            btmModel = null;
        }
        LIZJ.getClass();
        return LIZ().appendEntranceInfo(btmModel, str, appendScene);
    }
}
