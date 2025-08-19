package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftCustomBarViewState extends MVIState<GiftCustomBarViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty customData$delegate;
    public final ReadOnlyProperty giftImage$delegate;
    public final ReadOnlyProperty giftName$delegate;
    public final ReadOnlyProperty isSelected$delegate;

    public final InterfaceC21118517ds<GiftCustomBarViewState, CustomData> getCustomData() {
        return (InterfaceC21118517ds) this.customData$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftCustomBarViewState, IImageModel> getGiftImage() {
        return (InterfaceC21118517ds) this.giftImage$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftCustomBarViewState, String> getGiftName() {
        return (InterfaceC21118517ds) this.giftName$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftCustomBarViewState, Boolean> isSelected() {
        return (InterfaceC21118517ds) this.isSelected$delegate.getValue(this, $$delegatedProperties[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftCustomBarViewState.class, "giftName", "getGiftName()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftCustomBarViewState.class, "giftImage", "getGiftImage()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftCustomBarViewState.class, "customData", "getCustomData()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftCustomBarViewState.class, "isSelected", "isSelected()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftCustomBarViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.giftName$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.giftImage$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.customData$delegate = new C21116717da(new C21117417dh(new CustomData((SubscribeGiftPackInfo) ((FlexModel) C21248617yr.LIZLLL(SubscribeGiftPackInfo.class)), GiftPreviewInfo.UNLOCKED), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.isSelected$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
