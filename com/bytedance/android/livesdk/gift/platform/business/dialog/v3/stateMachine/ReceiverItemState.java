package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class ReceiverItemState extends MVIState<ReceiverItemState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty avatarImg$delegate;
    public final ReadOnlyProperty isSelected$delegate;
    public final ReadOnlyProperty receiver$delegate;
    public final ReadOnlyProperty receiverName$delegate;
    public final ReadOnlyProperty receiverUIType$delegate;
    public final ReadOnlyProperty statusImg$delegate;
    public final ReadOnlyProperty statusLabel$delegate;

    public final InterfaceC21118517ds<ReceiverItemState, IImageModel> getAvatarImg() {
        return (InterfaceC21118517ds) this.avatarImg$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<ReceiverItemState, IBaseUser> getReceiver() {
        return (InterfaceC21118517ds) this.receiver$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<ReceiverItemState, String> getReceiverName() {
        return (InterfaceC21118517ds) this.receiverName$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<ReceiverItemState, ReceiverUIType> getReceiverUIType() {
        return (InterfaceC21118517ds) this.receiverUIType$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<ReceiverItemState, IImageModel> getStatusImg() {
        return (InterfaceC21118517ds) this.statusImg$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<ReceiverItemState, String> getStatusLabel() {
        return (InterfaceC21118517ds) this.statusLabel$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<ReceiverItemState, Boolean> isSelected() {
        return (InterfaceC21118517ds) this.isSelected$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReceiverItemState.class, "receiverUIType", "getReceiverUIType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReceiverItemState.class, "isSelected", "isSelected()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ReceiverItemState.class, "receiver", "getReceiver()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ReceiverItemState.class, "receiverName", "getReceiverName()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ReceiverItemState.class, "avatarImg", "getAvatarImg()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ReceiverItemState.class, "statusImg", "getStatusImg()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ReceiverItemState.class, "statusLabel", "getStatusLabel()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public ReceiverItemState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(ReceiverUIType.MultiReceiver, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.receiverUIType$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.isSelected$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.receiver$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IBaseUser.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.receiverName$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.avatarImg$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.statusImg$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.statusLabel$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
    }
}
