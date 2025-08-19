package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class PagerListData extends MVIState<PagerListData> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty canSlideTopic$delegate;
    public final ReadOnlyProperty counterDataList$delegate;
    public final ReadOnlyProperty currentTopicPagerPosition$delegate;
    public final ReadOnlyProperty emptyListDescription$delegate;
    public final ReadOnlyProperty hasHeader$delegate;
    public final ReadOnlyProperty hasMoreData$delegate;
    public final ReadOnlyProperty isTopicPage$delegate;
    public final ReadOnlyProperty itemDataList$delegate;
    public final ReadOnlyProperty selectedTopicId$delegate;
    public final ReadOnlyProperty tabType$delegate;
    public final ReadOnlyProperty topicPagerListData$delegate;

    public final InterfaceC21118517ds<PagerListData, Boolean> getCanSlideTopic() {
        return (InterfaceC21118517ds) this.canSlideTopic$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final InterfaceC21118117do<PagerListData, CounterData> getCounterDataList() {
        return (InterfaceC21118117do) this.counterDataList$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<PagerListData, Integer> getCurrentTopicPagerPosition() {
        return (InterfaceC21118517ds) this.currentTopicPagerPosition$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final InterfaceC21118517ds<PagerListData, String> getEmptyListDescription() {
        return (InterfaceC21118517ds) this.emptyListDescription$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<PagerListData, Boolean> getHasHeader() {
        return (InterfaceC21118517ds) this.hasHeader$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final InterfaceC21118517ds<PagerListData, Boolean> getHasMoreData() {
        return (InterfaceC21118517ds) this.hasMoreData$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118117do<PagerListData, ItemListData> getItemDataList() {
        return (InterfaceC21118117do) this.itemDataList$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<PagerListData, Long> getSelectedTopicId() {
        return (InterfaceC21118517ds) this.selectedTopicId$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<PagerListData, Integer> getTabType() {
        return (InterfaceC21118517ds) this.tabType$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118117do<PagerListData, TopicPagerListData> getTopicPagerListData() {
        return (InterfaceC21118117do) this.topicPagerListData$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<PagerListData, Boolean> isTopicPage() {
        return (InterfaceC21118517ds) this.isTopicPage$delegate.getValue(this, $$delegatedProperties[9]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PagerListData.class, "itemDataList", "getItemDataList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PagerListData.class, "tabType", "getTabType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(PagerListData.class, "emptyListDescription", "getEmptyListDescription()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(PagerListData.class, "counterDataList", "getCounterDataList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(PagerListData.class, "hasMoreData", "getHasMoreData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(PagerListData.class, "selectedTopicId", "getSelectedTopicId()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(PagerListData.class, "topicPagerListData", "getTopicPagerListData()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(PagerListData.class, "currentTopicPagerPosition", "getCurrentTopicPagerPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(PagerListData.class, "canSlideTopic", "getCanSlideTopic()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(PagerListData.class, "isTopicPage", "isTopicPage()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(PagerListData.class, "hasHeader", "getHasHeader()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl11);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11};
    }

    public PagerListData() {
        C21116717da c21116717da = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.itemDataList$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.tabType$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.emptyListDescription$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.counterDataList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        Boolean bool = Boolean.FALSE;
        this.hasMoreData$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.selectedTopicId$delegate = new C21116717da(new C21117417dh(-1L, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.topicPagerListData$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsJVMKt.listOf(new TopicPagerListData()), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
        this.currentTopicPagerPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[7]);
        this.canSlideTopic$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[8]);
        this.isTopicPage$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[9]);
        this.hasHeader$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[10]);
    }
}
