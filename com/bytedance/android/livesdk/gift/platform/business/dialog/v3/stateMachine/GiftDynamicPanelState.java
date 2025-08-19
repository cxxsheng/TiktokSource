package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftDynamicPanelState extends MVIState<GiftDynamicPanelState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty needHideOperation$delegate;
    public final ReadOnlyProperty showParams$delegate;

    public final InterfaceC21118517ds<GiftDynamicPanelState, Boolean> getNeedHideOperation() {
        return (InterfaceC21118517ds) this.needHideOperation$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftDynamicPanelState, Map<String, Object>> getShowParams() {
        return (InterfaceC21118517ds) this.showParams$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftDynamicPanelState.class, "showParams", "getShowParams()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftDynamicPanelState.class, "needHideOperation", "getNeedHideOperation()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public GiftDynamicPanelState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(MapsKt__MapsKt.emptyMap(), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.showParams$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.needHideOperation$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
    }
}
