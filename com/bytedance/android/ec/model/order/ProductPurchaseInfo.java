package com.bytedance.android.ec.model.order;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public final class ProductPurchaseInfo implements Serializable {
    public final Function1<Boolean, Unit> appointCb;
    public final Function0<Unit> clickDepositPresaleAppointCb;
    public final Function0<Unit> depositPresaleAppointSuccessCb;
    public final boolean isUserJoinActivity;
    public final String newSourceType;
    public final String passThroughEventData;
    public final PromotionProductStruct promotion;
    public final Function1<SkuRestoreState, Unit> saveSkuRestoreState;
    public final SkuRestoreState skuRestoreState;

    public final Function1<Boolean, Unit> getAppointCb() {
        return this.appointCb;
    }

    public final Function0<Unit> getClickDepositPresaleAppointCb() {
        return this.clickDepositPresaleAppointCb;
    }

    public final Function0<Unit> getDepositPresaleAppointSuccessCb() {
        return this.depositPresaleAppointSuccessCb;
    }

    public final String getNewSourceType() {
        return this.newSourceType;
    }

    public final String getPassThroughEventData() {
        return this.passThroughEventData;
    }

    public final PromotionProductStruct getPromotion() {
        return this.promotion;
    }

    public final Function1<SkuRestoreState, Unit> getSaveSkuRestoreState() {
        return this.saveSkuRestoreState;
    }

    public final SkuRestoreState getSkuRestoreState() {
        return this.skuRestoreState;
    }

    public final boolean isUserJoinActivity() {
        return this.isUserJoinActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProductPurchaseInfo(boolean z, PromotionProductStruct promotionProductStruct, String str, Function1<? super Boolean, Unit> function1, Function0<Unit> function0, Function0<Unit> function02, SkuRestoreState skuRestoreState, Function1<? super SkuRestoreState, Unit> function12, String str2) {
        this.isUserJoinActivity = z;
        this.promotion = promotionProductStruct;
        this.newSourceType = str;
        this.appointCb = function1;
        this.clickDepositPresaleAppointCb = function0;
        this.depositPresaleAppointSuccessCb = function02;
        this.skuRestoreState = skuRestoreState;
        this.saveSkuRestoreState = function12;
        this.passThroughEventData = str2;
    }
}
