package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftTopExchangeViewState extends MVIState<GiftTopExchangeViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty giftPanelType$delegate;
    public final ReadOnlyProperty hideCashExchange$delegate;
    public final ReadOnlyProperty hideCombineExchange$delegate;

    public final InterfaceC21118517ds<GiftTopExchangeViewState, Integer> getGiftPanelType() {
        return (InterfaceC21118517ds) this.giftPanelType$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftTopExchangeViewState, Boolean> getHideCashExchange() {
        return (InterfaceC21118517ds) this.hideCashExchange$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftTopExchangeViewState, Boolean> getHideCombineExchange() {
        return (InterfaceC21118517ds) this.hideCombineExchange$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopExchangeViewState.class, "giftPanelType", "getGiftPanelType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTopExchangeViewState.class, "hideCashExchange", "getHideCashExchange()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTopExchangeViewState.class, "hideCombineExchange", "getHideCombineExchange()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public GiftTopExchangeViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.giftPanelType$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.hideCashExchange$delegate = new C21116717da(new C21117417dh(Boolean.TRUE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.hideCombineExchange$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
    }
}
