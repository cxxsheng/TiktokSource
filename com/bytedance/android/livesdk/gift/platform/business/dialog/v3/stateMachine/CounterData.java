package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C1649720svH;
import X.C1652320szT;
import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.C21248617yr;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class CounterData extends MVIState<CounterData> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty bgColorModel$delegate;
    public final ReadOnlyProperty counterEntranceIconImg$delegate;
    public final ReadOnlyProperty counterHeaderImg$delegate;
    public final ReadOnlyProperty h5EntranceModel$delegate;
    public final ReadOnlyProperty itemDataList$delegate;
    public final ReadOnlyProperty sectionName$delegate;

    public final InterfaceC21118517ds<CounterData, C1649720svH> getBgColorModel() {
        return (InterfaceC21118517ds) this.bgColorModel$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<CounterData, IImageModel> getCounterEntranceIconImg() {
        return (InterfaceC21118517ds) this.counterEntranceIconImg$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<CounterData, IImageModel> getCounterHeaderImg() {
        return (InterfaceC21118517ds) this.counterHeaderImg$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<CounterData, C1652320szT> getH5EntranceModel() {
        return (InterfaceC21118517ds) this.h5EntranceModel$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118117do<CounterData, ItemListData> getItemDataList() {
        return (InterfaceC21118117do) this.itemDataList$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<CounterData, String> getSectionName() {
        return (InterfaceC21118517ds) this.sectionName$delegate.getValue(this, $$delegatedProperties[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CounterData.class, "bgColorModel", "getBgColorModel()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CounterData.class, "h5EntranceModel", "getH5EntranceModel()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CounterData.class, "itemDataList", "getItemDataList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CounterData.class, "counterHeaderImg", "getCounterHeaderImg()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(CounterData.class, "counterEntranceIconImg", "getCounterEntranceIconImg()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(CounterData.class, "sectionName", "getSectionName()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public CounterData() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(new C1649720svH(0), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.bgColorModel$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.h5EntranceModel$delegate = new C21116717da(new C21117417dh(new C1652320szT(0), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.itemDataList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.counterHeaderImg$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.counterEntranceIconImg$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.sectionName$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }
}
