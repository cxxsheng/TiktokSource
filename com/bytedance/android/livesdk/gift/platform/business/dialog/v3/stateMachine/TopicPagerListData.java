package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class TopicPagerListData extends MVIState<TopicPagerListData> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty emptyListDescription$delegate;
    public final ReadOnlyProperty hasMoreData$delegate;
    public final ReadOnlyProperty itemDataList$delegate;
    public final ReadOnlyProperty tabType$delegate;
    public final ReadOnlyProperty topicId$delegate;
    public final ReadOnlyProperty visibility$delegate;

    public final InterfaceC21118517ds<TopicPagerListData, String> getEmptyListDescription() {
        return (InterfaceC21118517ds) this.emptyListDescription$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<TopicPagerListData, Boolean> getHasMoreData() {
        return (InterfaceC21118517ds) this.hasMoreData$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118117do<TopicPagerListData, ItemListData> getItemDataList() {
        return (InterfaceC21118117do) this.itemDataList$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<TopicPagerListData, Integer> getTabType() {
        return (InterfaceC21118517ds) this.tabType$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<TopicPagerListData, Integer> getTopicId() {
        return (InterfaceC21118517ds) this.topicId$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<TopicPagerListData, Boolean> getVisibility() {
        return (InterfaceC21118517ds) this.visibility$delegate.getValue(this, $$delegatedProperties[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TopicPagerListData.class, "tabType", "getTabType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TopicPagerListData.class, "hasMoreData", "getHasMoreData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TopicPagerListData.class, "emptyListDescription", "getEmptyListDescription()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TopicPagerListData.class, "itemDataList", "getItemDataList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TopicPagerListData.class, "topicId", "getTopicId()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TopicPagerListData.class, "visibility", "getVisibility()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public TopicPagerListData() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.tabType$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.hasMoreData$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.emptyListDescription$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.itemDataList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.topicId$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.visibility$delegate = new C21116717da(new C21117417dh(Boolean.TRUE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }
}
