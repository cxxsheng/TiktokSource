package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C2488609iL;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftDSNoticeState extends MVIState<GiftDSNoticeState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty blockShow$delegate;
    public final ReadOnlyProperty dsHeight$delegate;
    public final ReadOnlyProperty giftDSNoticeInfo$delegate;
    public final ReadOnlyProperty hasReceiverWidget$delegate;
    public final ReadOnlyProperty shouldShow$delegate;

    public final InterfaceC21118517ds<GiftDSNoticeState, Boolean> getBlockShow() {
        return (InterfaceC21118517ds) this.blockShow$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftDSNoticeState, Integer> getDsHeight() {
        return (InterfaceC21118517ds) this.dsHeight$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<GiftDSNoticeState, C2488609iL> getGiftDSNoticeInfo() {
        return (InterfaceC21118517ds) this.giftDSNoticeInfo$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftDSNoticeState, Boolean> getHasReceiverWidget() {
        return (InterfaceC21118517ds) this.hasReceiverWidget$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftDSNoticeState, Boolean> getShouldShow() {
        return (InterfaceC21118517ds) this.shouldShow$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftDSNoticeState.class, "blockShow", "getBlockShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftDSNoticeState.class, "shouldShow", "getShouldShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftDSNoticeState.class, "hasReceiverWidget", "getHasReceiverWidget()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftDSNoticeState.class, "giftDSNoticeInfo", "getGiftDSNoticeInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftDSNoticeState.class, "dsHeight", "getDsHeight()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public GiftDSNoticeState() {
        Boolean bool = Boolean.FALSE;
        C21116717da c21116717da = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.blockShow$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.shouldShow$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.hasReceiverWidget$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.giftDSNoticeInfo$delegate = new C21116717da(new C21117417dh(new C2488609iL(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.dsHeight$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
    }
}
