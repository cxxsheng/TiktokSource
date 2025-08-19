package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftDIYCardItem extends MVIState<GiftDIYCardItem> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty diyCardInfo$delegate;
    public final ReadOnlyProperty expireTime$delegate;
    public final ReadOnlyProperty giftIcon$delegate;
    public final ReadOnlyProperty selectType$delegate;
    public final ReadOnlyProperty selected$delegate;
    public final ReadOnlyProperty showRemindDot$delegate;

    public final InterfaceC21118517ds<GiftDIYCardItem, DIYGiftCardInfo> getDiyCardInfo() {
        return (InterfaceC21118517ds) this.diyCardInfo$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftDIYCardItem, String> getExpireTime() {
        return (InterfaceC21118517ds) this.expireTime$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<GiftDIYCardItem, IImageModel> getGiftIcon() {
        return (InterfaceC21118517ds) this.giftIcon$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftDIYCardItem, DIYCardSelectType> getSelectType() {
        return (InterfaceC21118517ds) this.selectType$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftDIYCardItem, Boolean> getSelected() {
        return (InterfaceC21118517ds) this.selected$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftDIYCardItem, Boolean> getShowRemindDot() {
        return (InterfaceC21118517ds) this.showRemindDot$delegate.getValue(this, $$delegatedProperties[4]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftDIYCardItem.class, "diyCardInfo", "getDiyCardInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftDIYCardItem.class, "selected", "getSelected()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftDIYCardItem.class, "giftIcon", "getGiftIcon()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftDIYCardItem.class, "selectType", "getSelectType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftDIYCardItem.class, "showRemindDot", "getShowRemindDot()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftDIYCardItem.class, "expireTime", "getExpireTime()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public GiftDIYCardItem() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(DIYGiftCardInfo.class), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.diyCardInfo$delegate = c21116717da.LIZ(kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        this.selected$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.giftIcon$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.selectType$delegate = new C21116717da(new C21117417dh(DIYCardSelectType.IDLE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.showRemindDot$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.expireTime$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }
}
