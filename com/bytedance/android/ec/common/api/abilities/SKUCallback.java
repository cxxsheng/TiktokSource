package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes53.dex */
public final class SKUCallback {
    public Function2<? super SkuParams, ? super Long, Unit> LIZ;
    public Function1<? super SkuShowAndDismissState, Unit> LIZIZ;
    public Function1<? super SkuProductDetailInfo, Unit> LIZJ;
    public Function3<? super String, ? super String, ? super Long, Unit> LIZLLL;

    public final Function1<String, Unit> getFinishPlaybackPageListener() {
        return null;
    }

    public final Function0<String> getPromotionListEntranceInfo() {
        return null;
    }

    public final Function1<SkuCheckResult, Unit> getSkuCheckResultCallback() {
        return null;
    }

    public final ISkuLiveService getSkuLiveService() {
        return null;
    }

    public final Function2<SkuParams, Long, Unit> getAdLogCallBack() {
        return this.LIZ;
    }

    public final Function3<String, String, Long, Unit> getCartListener() {
        return this.LIZLLL;
    }

    public final Function1<SkuProductDetailInfo, Unit> getRefreshDetailInfoCallback() {
        return this.LIZJ;
    }

    public final Function1<SkuShowAndDismissState, Unit> getShowAndDismissListener() {
        return this.LIZIZ;
    }

    public final void setAdLogCallBack(Function2<? super SkuParams, ? super Long, Unit> function2) {
        this.LIZ = function2;
    }

    public final void setCartListener(Function3<? super String, ? super String, ? super Long, Unit> function3) {
        this.LIZLLL = function3;
    }

    public final void setRefreshDetailInfoCallback(Function1<? super SkuProductDetailInfo, Unit> function1) {
        this.LIZJ = function1;
    }

    public final void setShowAndDismissListener(Function1<? super SkuShowAndDismissState, Unit> function1) {
        this.LIZIZ = function1;
    }
}
