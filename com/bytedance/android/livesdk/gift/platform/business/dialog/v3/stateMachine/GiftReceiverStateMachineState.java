package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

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
public final class GiftReceiverStateMachineState extends MVIState<GiftReceiverStateMachineState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty avatarThumb$delegate;
    public final ReadOnlyProperty avatarVisibility$delegate;
    public final ReadOnlyProperty background$delegate;
    public final ReadOnlyProperty nickname$delegate;
    public final ReadOnlyProperty receiverItemList$delegate;
    public final ReadOnlyProperty receiverUIType$delegate;
    public final ReadOnlyProperty showNotice$delegate;

    public final InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> getAvatarThumb() {
        return (InterfaceC21118517ds) this.avatarThumb$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftReceiverStateMachineState, Integer> getAvatarVisibility() {
        return (InterfaceC21118517ds) this.avatarVisibility$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftReceiverStateMachineState, IImageModel> getBackground() {
        return (InterfaceC21118517ds) this.background$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftReceiverStateMachineState, String> getNickname() {
        return (InterfaceC21118517ds) this.nickname$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118117do<GiftReceiverStateMachineState, ReceiverItemState> getReceiverItemList() {
        return (InterfaceC21118117do) this.receiverItemList$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<GiftReceiverStateMachineState, ReceiverUIType> getReceiverUIType() {
        return (InterfaceC21118517ds) this.receiverUIType$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<GiftReceiverStateMachineState, Boolean> getShowNotice() {
        return (InterfaceC21118517ds) this.showNotice$delegate.getValue(this, $$delegatedProperties[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "nickname", "getNickname()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "avatarThumb", "getAvatarThumb()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "avatarVisibility", "getAvatarVisibility()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "background", "getBackground()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "showNotice", "getShowNotice()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "receiverItemList", "getReceiverItemList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftReceiverStateMachineState.class, "receiverUIType", "getReceiverUIType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public GiftReceiverStateMachineState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.nickname$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.avatarThumb$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.avatarVisibility$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.background$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.showNotice$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.receiverItemList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.receiverUIType$delegate = new C21116717da(new C21117417dh(ReceiverUIType.SingleReceiver, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
    }
}
