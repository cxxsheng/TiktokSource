package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftRechargeViewState extends MVIState<GiftRechargeViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty iconViewParams$delegate;
    public final ReadOnlyProperty rechargeViewParams$delegate;
    public final ReadOnlyProperty showExchangeDouyinDiamond$delegate;
    public final ReadOnlyProperty showIncomeToCoins$delegate;

    public final InterfaceC21118517ds<GiftRechargeViewState, RechargeIconParams> getIconViewParams() {
        return (InterfaceC21118517ds) this.iconViewParams$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftRechargeViewState, RechargeViewParams> getRechargeViewParams() {
        return (InterfaceC21118517ds) this.rechargeViewParams$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftRechargeViewState, Boolean> getShowExchangeDouyinDiamond() {
        return (InterfaceC21118517ds) this.showExchangeDouyinDiamond$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftRechargeViewState, Boolean> getShowIncomeToCoins() {
        return (InterfaceC21118517ds) this.showIncomeToCoins$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftRechargeViewState.class, "rechargeViewParams", "getRechargeViewParams()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftRechargeViewState.class, "iconViewParams", "getIconViewParams()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftRechargeViewState.class, "showIncomeToCoins", "getShowIncomeToCoins()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftRechargeViewState.class, "showExchangeDouyinDiamond", "getShowExchangeDouyinDiamond()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftRechargeViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(new RechargeViewParams("", R.color.__res_0x7f061f92, 0.0f, null, false), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.rechargeViewParams$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.iconViewParams$delegate = new C21116717da(new C21117417dh(new RechargeIconParams((IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class)), 0, 8), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        Boolean bool = Boolean.FALSE;
        this.showIncomeToCoins$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.showExchangeDouyinDiamond$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
