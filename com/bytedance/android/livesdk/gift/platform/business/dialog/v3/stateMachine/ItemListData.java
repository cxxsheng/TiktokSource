package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1651860syj;
import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class ItemListData extends MVIState<ItemListData> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty isGuideItem$delegate;
    public final ReadOnlyProperty isLoadingItem$delegate;
    public final ReadOnlyProperty itemData$delegate;
    public final ReadOnlyProperty itemDataType$delegate;
    public final ReadOnlyProperty itemStatus$delegate;
    public final ReadOnlyProperty pinTopStatus$delegate;
    public final ReadOnlyProperty selectedStatus$delegate;
    public final ReadOnlyProperty showSweepAnim$delegate;
    public final ReadOnlyProperty visualStatus$delegate;

    public final InterfaceC21118517ds<ItemListData, C1651860syj> getItemData() {
        return (InterfaceC21118517ds) this.itemData$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<ItemListData, ItemDataType> getItemDataType() {
        return (InterfaceC21118517ds) this.itemDataType$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final InterfaceC21118517ds<ItemListData, ItemStatus> getItemStatus() {
        return (InterfaceC21118517ds) this.itemStatus$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<ItemListData, PinTopState> getPinTopStatus() {
        return (InterfaceC21118517ds) this.pinTopStatus$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final InterfaceC21118517ds<ItemListData, SelectedStatus> getSelectedStatus() {
        return (InterfaceC21118517ds) this.selectedStatus$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<ItemListData, Boolean> getShowSweepAnim() {
        return (InterfaceC21118517ds) this.showSweepAnim$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<ItemListData, Integer> getVisualStatus() {
        return (InterfaceC21118517ds) this.visualStatus$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<ItemListData, Boolean> isGuideItem() {
        return (InterfaceC21118517ds) this.isGuideItem$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<ItemListData, Boolean> isLoadingItem() {
        return (InterfaceC21118517ds) this.isLoadingItem$delegate.getValue(this, $$delegatedProperties[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ItemListData.class, "itemStatus", "getItemStatus()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ItemListData.class, "visualStatus", "getVisualStatus()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ItemListData.class, "selectedStatus", "getSelectedStatus()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ItemListData.class, "itemData", "getItemData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ItemListData.class, "isLoadingItem", "isLoadingItem()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ItemListData.class, "showSweepAnim", "getShowSweepAnim()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ItemListData.class, "isGuideItem", "isGuideItem()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ItemListData.class, "itemDataType", "getItemDataType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ItemListData.class, "pinTopStatus", "getPinTopStatus()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9};
    }

    public ItemListData() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(ItemStatus.IDLE, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.itemStatus$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.visualStatus$delegate = new C21116717da(new C21117417dh(Integer.valueOf(VisualStatus.INSTANCE.getIDLE()), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.selectedStatus$delegate = new C21116717da(new C21117417dh(SelectedStatus.IDLE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.itemData$delegate = new C21116717da(new C21117417dh(new C1651860syj((IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), 0L, null, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 67108862), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        Boolean bool = Boolean.FALSE;
        this.isLoadingItem$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.showSweepAnim$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.isGuideItem$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
        this.itemDataType$delegate = new C21116717da(new C21117417dh(ItemDataType.NORMAL_ITEM, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[7]);
        this.pinTopStatus$delegate = new C21116717da(new C21117417dh(PinTopState.Companion.getDEFAULT_PIN_TOP_STATE(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[8]);
    }
}
