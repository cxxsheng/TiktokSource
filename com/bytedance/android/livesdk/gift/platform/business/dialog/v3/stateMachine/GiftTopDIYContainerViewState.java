package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTopDIYContainerViewState extends MVIState<GiftTopDIYContainerViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty showCard$delegate = new C21116717da(new C21117417dh(new ShowDIYCardData(false, null), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ($$delegatedProperties[0]);

    public final InterfaceC21118517ds<GiftTopDIYContainerViewState, ShowDIYCardData> getShowCard() {
        return (InterfaceC21118517ds) this.showCard$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopDIYContainerViewState.class, "showCard", "getShowCard()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }
}
