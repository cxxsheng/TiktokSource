package com.bytedance.android.live.recharge.order.aio;

import X.C07WH;
import X.C21173917mo;
import X.InterfaceC21165717lU;
import X.InterfaceC21171617mR;
import X.InterfaceC21173817mn;
import X.InterfaceC21177217nL;
import X.InterfaceC21178917nc;
import X.InterfaceC21181517o2;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BuyDiamondRequestSerialImpl extends SerializableObjectBase<InterfaceC21171617mR> implements InterfaceC21171617mR, C07WH {
    public InterfaceC21173817mn commonOrderOption;
    public NullableCachedModelProperty<InterfaceC21173817mn> commonOrderOptionDelegate;
    public InterfaceC21177217nL couponOption;
    public NullableCachedModelProperty<InterfaceC21177217nL> couponOptionDelegate;
    public long customPrice;
    public InterfaceC21165717lU deal;
    public NullableCachedModelProperty<InterfaceC21165717lU> dealDelegate;
    public long dealId;
    public InterfaceC21181517o2 noPasswordOrderOption;
    public NullableCachedModelProperty<InterfaceC21181517o2> noPasswordOrderOptionDelegate;
    public InterfaceC21178917nc oneStepPayOptions;
    public NullableCachedModelProperty<InterfaceC21178917nc> oneStepPayOptionsDelegate;

    @Override // X.InterfaceC21171617mR
    public InterfaceC21173817mn getCommonOrderOption() {
        return this.commonOrderOptionDelegate.getValue();
    }

    @Override // X.InterfaceC21171617mR
    public InterfaceC21177217nL getCouponOption() {
        return this.couponOptionDelegate.getValue();
    }

    @Override // X.InterfaceC21171617mR
    public InterfaceC21165717lU getDeal() {
        return this.dealDelegate.getValue();
    }

    @Override // X.InterfaceC21171617mR
    public InterfaceC21181517o2 getNoPasswordOrderOption() {
        return this.noPasswordOrderOptionDelegate.getValue();
    }

    @Override // X.InterfaceC21171617mR
    public InterfaceC21178917nc getOneStepPayOptions() {
        return this.oneStepPayOptionsDelegate.getValue();
    }

    public void setCommonOrderOption(InterfaceC21173817mn interfaceC21173817mn) {
        this.commonOrderOptionDelegate.setValue(interfaceC21173817mn);
    }

    public void setCouponOption(InterfaceC21177217nL interfaceC21177217nL) {
        this.couponOptionDelegate.setValue(interfaceC21177217nL);
    }

    public void setDeal(InterfaceC21165717lU interfaceC21165717lU) {
        this.dealDelegate.setValue(interfaceC21165717lU);
    }

    public void setNoPasswordOrderOption(InterfaceC21181517o2 interfaceC21181517o2) {
        this.noPasswordOrderOptionDelegate.setValue(interfaceC21181517o2);
    }

    public void setOneStepPayOptions(InterfaceC21178917nc interfaceC21178917nc) {
        this.oneStepPayOptionsDelegate.setValue(interfaceC21178917nc);
    }

    @Override // X.InterfaceC21171617mR
    public long getCustomPrice() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21171617mR.LJJLIIIIJ.getClass();
        return ((Long) dataNode.get(C21173917mo.LIZJ, 0L)).longValue();
    }

    @Override // X.InterfaceC21171617mR
    public long getDealId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21171617mR.LJJLIIIIJ.getClass();
        return ((Long) dataNode.get(C21173917mo.LIZIZ, 0L)).longValue();
    }

    public BuyDiamondRequestSerialImpl() {
        InterfaceC21171617mR.LJJLIIIIJ.getClass();
        this.dealDelegate = new NullableCachedModelProperty<>(getDataNode(), C21173917mo.LIZLLL, null);
        this.oneStepPayOptionsDelegate = new NullableCachedModelProperty<>(getDataNode(), C21173917mo.LJ, null);
        this.couponOptionDelegate = new NullableCachedModelProperty<>(getDataNode(), C21173917mo.LJFF, null);
        this.commonOrderOptionDelegate = new NullableCachedModelProperty<>(getDataNode(), C21173917mo.LJI, null);
        this.noPasswordOrderOptionDelegate = new NullableCachedModelProperty<>(getDataNode(), C21173917mo.LJII, null);
    }

    public void setCustomPrice(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21171617mR.LJJLIIIIJ.getClass();
        dataNode.set(C21173917mo.LIZJ, Long.valueOf(j));
    }

    public void setDealId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21171617mR.LJJLIIIIJ.getClass();
        dataNode.set(C21173917mo.LIZIZ, Long.valueOf(j));
    }
}
