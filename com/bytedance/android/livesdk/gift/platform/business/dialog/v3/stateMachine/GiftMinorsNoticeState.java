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
public final class GiftMinorsNoticeState extends MVIState<GiftMinorsNoticeState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty anchorEffectCloseNotice$delegate;
    public final ReadOnlyProperty blockShow$delegate;
    public final ReadOnlyProperty hasReceiverWidget$delegate;
    public final ReadOnlyProperty needChangeLayout$delegate;
    public final ReadOnlyProperty shouldShow$delegate;
    public final ReadOnlyProperty showAnchorEffectCloseNotice$delegate;

    public final InterfaceC21118517ds<GiftMinorsNoticeState, String> getAnchorEffectCloseNotice() {
        return (InterfaceC21118517ds) this.anchorEffectCloseNotice$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> getBlockShow() {
        return (InterfaceC21118517ds) this.blockShow$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> getHasReceiverWidget() {
        return (InterfaceC21118517ds) this.hasReceiverWidget$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> getNeedChangeLayout() {
        return (InterfaceC21118517ds) this.needChangeLayout$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> getShouldShow() {
        return (InterfaceC21118517ds) this.shouldShow$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftMinorsNoticeState, Boolean> getShowAnchorEffectCloseNotice() {
        return (InterfaceC21118517ds) this.showAnchorEffectCloseNotice$delegate.getValue(this, $$delegatedProperties[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftMinorsNoticeState.class, "shouldShow", "getShouldShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftMinorsNoticeState.class, "blockShow", "getBlockShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftMinorsNoticeState.class, "hasReceiverWidget", "getHasReceiverWidget()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftMinorsNoticeState.class, "needChangeLayout", "getNeedChangeLayout()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftMinorsNoticeState.class, "showAnchorEffectCloseNotice", "getShowAnchorEffectCloseNotice()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftMinorsNoticeState.class, "anchorEffectCloseNotice", "getAnchorEffectCloseNotice()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public GiftMinorsNoticeState() {
        Boolean bool = Boolean.FALSE;
        C21116717da c21116717da = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.shouldShow$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.blockShow$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.hasReceiverWidget$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.needChangeLayout$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.showAnchorEffectCloseNotice$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.anchorEffectCloseNotice$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }
}
