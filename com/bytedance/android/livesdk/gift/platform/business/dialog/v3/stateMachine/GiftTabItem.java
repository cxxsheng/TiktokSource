package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTabItem extends MVIState<GiftTabItem> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty orderIcon$delegate;
    public final ReadOnlyProperty orderRule$delegate;
    public final ReadOnlyProperty scrollGuideState$delegate;
    public final ReadOnlyProperty selected$delegate;
    public final ReadOnlyProperty showRedDot$delegate;
    public final ReadOnlyProperty title$delegate;
    public final ReadOnlyProperty topicLabelIconStatus$delegate;

    public final InterfaceC21118517ds<GiftTabItem, Integer> getOrderIcon() {
        return (InterfaceC21118517ds) this.orderIcon$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftTabItem, Integer> getOrderRule() {
        return (InterfaceC21118517ds) this.orderRule$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftTabItem, ScrollGuideState> getScrollGuideState() {
        return (InterfaceC21118517ds) this.scrollGuideState$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<GiftTabItem, Boolean> getSelected() {
        return (InterfaceC21118517ds) this.selected$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftTabItem, Boolean> getShowRedDot() {
        return (InterfaceC21118517ds) this.showRedDot$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<GiftTabItem, String> getTitle() {
        return (InterfaceC21118517ds) this.title$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftTabItem, TopicLabelStatus> getTopicLabelIconStatus() {
        return (InterfaceC21118517ds) this.topicLabelIconStatus$delegate.getValue(this, $$delegatedProperties[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTabItem.class, MiPushMessage.KEY_TITLE, "getTitle()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTabItem.class, "orderIcon", "getOrderIcon()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTabItem.class, "orderRule", "getOrderRule()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftTabItem.class, "selected", "getSelected()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftTabItem.class, "showRedDot", "getShowRedDot()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftTabItem.class, "topicLabelIconStatus", "getTopicLabelIconStatus()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftTabItem.class, "scrollGuideState", "getScrollGuideState()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public GiftTabItem() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.title$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.orderIcon$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.orderRule$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        Boolean bool = Boolean.FALSE;
        this.selected$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.showRedDot$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.topicLabelIconStatus$delegate = new C21116717da(new C21117417dh(TopicLabelStatus.ARROW_GONE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.scrollGuideState$delegate = new C21116717da(new C21117417dh(new ScrollGuideState(ScrollGuideStatus.IDLE, null, null), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
    }
}
