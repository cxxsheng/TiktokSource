package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.InterfaceC21118617dt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftPanelState extends MVIState<GiftPanelState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty dsNoticeState$delegate;
    public final ReadOnlyProperty giftDetailViewState$delegate;
    public final ReadOnlyProperty giftDynamicPanelState$delegate;
    public final ReadOnlyProperty giftTopPanelState$delegate;
    public final ReadOnlyProperty groupViewState$delegate;
    public final ReadOnlyProperty listState$delegate;
    public final ReadOnlyProperty noticeState$delegate;
    public final ReadOnlyProperty receiverState$delegate;
    public final ReadOnlyProperty rechargeState$delegate;
    public final ReadOnlyProperty searchViewState$delegate;
    public final ReadOnlyProperty tabState$delegate;
    public final ReadOnlyProperty topExchangeState$delegate;
    public final ReadOnlyProperty topState$delegate;
    public final ReadOnlyProperty topicState$delegate;
    public final ReadOnlyProperty userInfoState$delegate;

    public final InterfaceC21118617dt<GiftPanelState, GiftDSNoticeState> getDsNoticeState() {
        return (InterfaceC21118617dt) this.dsNoticeState$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftDetailViewState> getGiftDetailViewState() {
        return (InterfaceC21118617dt) this.giftDetailViewState$delegate.getValue(this, $$delegatedProperties[12]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftDynamicPanelState> getGiftDynamicPanelState() {
        return (InterfaceC21118617dt) this.giftDynamicPanelState$delegate.getValue(this, $$delegatedProperties[11]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftTopPanelViewState> getGiftTopPanelState() {
        return (InterfaceC21118617dt) this.giftTopPanelState$delegate.getValue(this, $$delegatedProperties[8]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GroupViewState> getGroupViewState() {
        return (InterfaceC21118617dt) this.groupViewState$delegate.getValue(this, $$delegatedProperties[13]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftListViewState> getListState() {
        return (InterfaceC21118617dt) this.listState$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftMinorsNoticeState> getNoticeState() {
        return (InterfaceC21118617dt) this.noticeState$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftReceiverViewState> getReceiverState() {
        return (InterfaceC21118617dt) this.receiverState$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftRechargeViewState> getRechargeState() {
        return (InterfaceC21118617dt) this.rechargeState$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftSearchViewState> getSearchViewState() {
        return (InterfaceC21118617dt) this.searchViewState$delegate.getValue(this, $$delegatedProperties[14]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftTabViewState> getTabState() {
        return (InterfaceC21118617dt) this.tabState$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftTopExchangeViewState> getTopExchangeState() {
        return (InterfaceC21118617dt) this.topExchangeState$delegate.getValue(this, $$delegatedProperties[7]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftTopViewState> getTopState() {
        return (InterfaceC21118617dt) this.topState$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftTopicState> getTopicState() {
        return (InterfaceC21118617dt) this.topicState$delegate.getValue(this, $$delegatedProperties[10]);
    }

    public final InterfaceC21118617dt<GiftPanelState, GiftUserInfoViewState> getUserInfoState() {
        return (InterfaceC21118617dt) this.userInfoState$delegate.getValue(this, $$delegatedProperties[9]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftPanelState.class, "receiverState", "getReceiverState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftPanelState.class, "tabState", "getTabState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftPanelState.class, "rechargeState", "getRechargeState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftPanelState.class, "listState", "getListState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftPanelState.class, "topState", "getTopState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftPanelState.class, "noticeState", "getNoticeState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftPanelState.class, "dsNoticeState", "getDsNoticeState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(GiftPanelState.class, "topExchangeState", "getTopExchangeState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(GiftPanelState.class, "giftTopPanelState", "getGiftTopPanelState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(GiftPanelState.class, "userInfoState", "getUserInfoState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(GiftPanelState.class, "topicState", "getTopicState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(GiftPanelState.class, "giftDynamicPanelState", "getGiftDynamicPanelState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(GiftPanelState.class, "giftDetailViewState", "getGiftDetailViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(GiftPanelState.class, "groupViewState", "getGroupViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(GiftPanelState.class, "searchViewState", "getSearchViewState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl15);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
    }

    public GiftPanelState() {
        C21116717da c21116717da = new C21116717da(new SubStatePropertyImpl(GiftReceiverViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.receiverState$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.tabState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTabViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.rechargeState$delegate = new C21116717da(new SubStatePropertyImpl(GiftRechargeViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.listState$delegate = new C21116717da(new SubStatePropertyImpl(GiftListViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.topState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.noticeState$delegate = new C21116717da(new SubStatePropertyImpl(GiftMinorsNoticeState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.dsNoticeState$delegate = new C21116717da(new SubStatePropertyImpl(GiftDSNoticeState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
        this.topExchangeState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopExchangeViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[7]);
        this.giftTopPanelState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopPanelViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[8]);
        this.userInfoState$delegate = new C21116717da(new SubStatePropertyImpl(GiftUserInfoViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[9]);
        this.topicState$delegate = new C21116717da(new SubStatePropertyImpl(GiftTopicState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[10]);
        this.giftDynamicPanelState$delegate = new C21116717da(new SubStatePropertyImpl(GiftDynamicPanelState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[11]);
        this.giftDetailViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftDetailViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[12]);
        this.groupViewState$delegate = new C21116717da(new SubStatePropertyImpl(GroupViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[13]);
        this.searchViewState$delegate = new C21116717da(new SubStatePropertyImpl(GiftSearchViewState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[14]);
    }
}
