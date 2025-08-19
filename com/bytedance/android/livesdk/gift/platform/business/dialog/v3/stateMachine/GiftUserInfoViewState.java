package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftUserInfoViewState extends MVIState<GiftUserInfoViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty availableDiamonds$delegate;
    public final ReadOnlyProperty giftSelectData$delegate;
    public final ReadOnlyProperty payGrade$delegate;

    public final InterfaceC21118517ds<GiftUserInfoViewState, Long> getAvailableDiamonds() {
        return (InterfaceC21118517ds) this.availableDiamonds$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftUserInfoViewState, SelectGiftHonorData> getGiftSelectData() {
        return (InterfaceC21118517ds) this.giftSelectData$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftUserInfoViewState, PayGrade> getPayGrade() {
        return (InterfaceC21118517ds) this.payGrade$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftUserInfoViewState.class, "availableDiamonds", "getAvailableDiamonds()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftUserInfoViewState.class, "payGrade", "getPayGrade()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftUserInfoViewState.class, "giftSelectData", "getGiftSelectData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public GiftUserInfoViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(0L, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.availableDiamonds$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.payGrade$delegate = new C21116717da(new C21117417dh(new PayGrade(0L, 0L, 0L, 0L, null, null, null, null, false, 0, null), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.giftSelectData$delegate = new C21116717da(new C21117417dh(new SelectGiftHonorData("", 0L), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
    }
}
