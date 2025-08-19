package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftLynxGrowthTouchState extends MVIState<GiftLynxGrowthTouchState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty giftSelectData$delegate;
    public final ReadOnlyProperty payGrade$delegate;
    public final ReadOnlyProperty touchPositionsStr$delegate;
    public final ReadOnlyProperty userHonorMap$delegate;

    public final InterfaceC21118517ds<GiftLynxGrowthTouchState, SelectGiftHonorData> getGiftSelectData() {
        return (InterfaceC21118517ds) this.giftSelectData$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftLynxGrowthTouchState, PayGrade> getPayGrade() {
        return (InterfaceC21118517ds) this.payGrade$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftLynxGrowthTouchState, String> getTouchPositionsStr() {
        return (InterfaceC21118517ds) this.touchPositionsStr$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftLynxGrowthTouchState, Map<String, Object>> getUserHonorMap() {
        return (InterfaceC21118517ds) this.userHonorMap$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftLynxGrowthTouchState.class, "touchPositionsStr", "getTouchPositionsStr()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftLynxGrowthTouchState.class, "userHonorMap", "getUserHonorMap()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftLynxGrowthTouchState.class, "giftSelectData", "getGiftSelectData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftLynxGrowthTouchState.class, "payGrade", "getPayGrade()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftLynxGrowthTouchState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.touchPositionsStr$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.userHonorMap$delegate = new C21116717da(new C21117417dh(new LinkedHashMap(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.giftSelectData$delegate = new C21116717da(new C21117417dh(new SelectGiftHonorData("", 0L), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.payGrade$delegate = new C21116717da(new C21117417dh(new PayGrade(0L, 0L, 0L, 0L, null, null, null, null, false, 0, null), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
