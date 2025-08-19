package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.C21248617yr;
import X.InterfaceC21102317bG;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYCardBusinessState;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftDIYViewState extends MVIState<GiftDIYViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty buttonText$delegate;
    public final ReadOnlyProperty buttonVisibility$delegate;
    public final ReadOnlyProperty diyCardList$delegate;
    public final ReadOnlyProperty giftMarketingInfo$delegate;
    public final ReadOnlyProperty originId$delegate;
    public final ReadOnlyProperty schema$delegate;
    public final ReadOnlyProperty selectedPosition$delegate;

    public final InterfaceC21118517ds<GiftDIYViewState, IText> getButtonText() {
        return (InterfaceC21118517ds) this.buttonText$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftDIYViewState, Boolean> getButtonVisibility() {
        return (InterfaceC21118517ds) this.buttonVisibility$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118117do<GiftDIYViewState, GiftDIYCardItem> getDiyCardList() {
        return (InterfaceC21118117do) this.diyCardList$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftDIYViewState, Map<String, Object>> getGiftMarketingInfo() {
        return (InterfaceC21118517ds) this.giftMarketingInfo$delegate.getValue(this, $$delegatedProperties[6]);
    }

    public final InterfaceC21118517ds<GiftDIYViewState, Long> getOriginId() {
        return (InterfaceC21118517ds) this.originId$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftDIYViewState, String> getSchema() {
        return (InterfaceC21118517ds) this.schema$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftDIYViewState, Integer> getSelectedPosition() {
        return (InterfaceC21118517ds) this.selectedPosition$delegate.getValue(this, $$delegatedProperties[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftDIYViewState.class, "diyCardList", "getDiyCardList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftDIYViewState.class, "originId", "getOriginId()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftDIYViewState.class, "buttonText", "getButtonText()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftDIYViewState.class, "schema", "getSchema()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftDIYViewState.class, "buttonVisibility", "getButtonVisibility()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GiftDIYViewState.class, "selectedPosition", "getSelectedPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(GiftDIYViewState.class, "giftMarketingInfo", "getGiftMarketingInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public GiftDIYViewState() {
        C21116717da c21116717da = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.diyCardList$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.originId$delegate = new C21116717da(new C21117417dh(0L, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.buttonText$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IText.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.schema$delegate = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.buttonVisibility$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.selectedPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.giftMarketingInfo$delegate = new C21116717da(new C21117417dh(MapsKt__MapsKt.emptyMap(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
    }

    @Override // com.bytedance.android.anya.MVIState
    public InterfaceC21102317bG toBusinessState(AbstractC1652270szO<GiftDIYViewState, ?> abstractC1652270szO) {
        Intrinsics.checkNotNullParameter(abstractC1652270szO, "<this>");
        InterfaceC21118117do<GiftDIYViewState, GiftDIYCardItem> diyCardList = getDiyCardList();
        abstractC1652270szO.getClass();
        int iLIZ = AbstractC1652570szs.LIZ(diyCardList);
        for (int i = 0; i < iLIZ; i++) {
            if (((Boolean) AbstractC1652570szs.LIZIZ(((GiftDIYCardItem) AbstractC1652270szO.LIZLLL(getDiyCardList(), i)).getSelected())).booleanValue()) {
                return new GiftDIYCardBusinessState.DIYSelected((GiftDIYCardItem) AbstractC1652270szO.LIZLLL(getDiyCardList(), i), i, ((Number) AbstractC1652570szs.LIZIZ(getOriginId())).longValue());
            }
        }
        return GiftDIYCardBusinessState.Idle.INSTANCE;
    }
}
