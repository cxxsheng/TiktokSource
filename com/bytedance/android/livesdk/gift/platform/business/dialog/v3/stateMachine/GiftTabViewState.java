package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.InterfaceC21102317bG;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabBusinessState;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTabViewState extends MVIState<GiftTabViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty giftSearchConfig$delegate;
    public final ReadOnlyProperty giftTabItemList$delegate;
    public final ReadOnlyProperty marginEdgeWidth$delegate;
    public final ReadOnlyProperty selectPosition$delegate;
    public final ReadOnlyProperty tabType$delegate;

    public final InterfaceC21118517ds<GiftTabViewState, GiftSearchConfigData> getGiftSearchConfig() {
        return (InterfaceC21118517ds) this.giftSearchConfig$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118117do<GiftTabViewState, GiftTabItem> getGiftTabItemList() {
        return (InterfaceC21118117do) this.giftTabItemList$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftTabViewState, Integer> getMarginEdgeWidth() {
        return (InterfaceC21118517ds) this.marginEdgeWidth$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftTabViewState, Integer> getSelectPosition() {
        return (InterfaceC21118517ds) this.selectPosition$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftTabViewState, Integer> getTabType() {
        return (InterfaceC21118517ds) this.tabType$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTabViewState.class, "tabType", "getTabType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTabViewState.class, "giftTabItemList", "getGiftTabItemList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTabViewState.class, "selectPosition", "getSelectPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftTabViewState.class, "marginEdgeWidth", "getMarginEdgeWidth()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftTabViewState.class, "giftSearchConfig", "getGiftSearchConfig()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public GiftTabViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.tabType$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.giftTabItemList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.selectPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.marginEdgeWidth$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.giftSearchConfig$delegate = new C21116717da(new C21117417dh(new GiftSearchConfigData(null, null, false, false), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
    }

    @Override // com.bytedance.android.anya.MVIState
    public InterfaceC21102317bG toBusinessState(AbstractC1652270szO<GiftTabViewState, ?> abstractC1652270szO) {
        Intrinsics.checkNotNullParameter(abstractC1652270szO, "<this>");
        InterfaceC21118117do<GiftTabViewState, GiftTabItem> giftTabItemList = getGiftTabItemList();
        abstractC1652270szO.getClass();
        int iLIZ = AbstractC1652570szs.LIZ(giftTabItemList);
        for (int i = 0; i < iLIZ; i++) {
            if (((Boolean) AbstractC1652570szs.LIZIZ(((GiftTabItem) AbstractC1652270szO.LIZLLL(getGiftTabItemList(), i)).getSelected())).booleanValue()) {
                return new GiftTabBusinessState.TabSelected(i);
            }
        }
        return GiftTabBusinessState.Idle.INSTANCE;
    }
}
