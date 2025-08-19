package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.C1651860syj;
import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.C21248617yr;
import X.InterfaceC21102317bG;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftBuffCardBusinessState;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftBuffCardViewState extends MVIState<GiftBuffCardViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty buffCardList$delegate;
    public final ReadOnlyProperty giftMarketingInfo$delegate;
    public final ReadOnlyProperty originGiftModel$delegate;
    public final ReadOnlyProperty originGiftType$delegate;
    public final ReadOnlyProperty selectedPosition$delegate;

    public final InterfaceC21118117do<GiftBuffCardViewState, GiftBuffCardItem> getBuffCardList() {
        return (InterfaceC21118117do) this.buffCardList$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftBuffCardViewState, Map<String, Object>> getGiftMarketingInfo() {
        return (InterfaceC21118517ds) this.giftMarketingInfo$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftBuffCardViewState, C1651860syj> getOriginGiftModel() {
        return (InterfaceC21118517ds) this.originGiftModel$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftBuffCardViewState, Integer> getOriginGiftType() {
        return (InterfaceC21118517ds) this.originGiftType$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118517ds<GiftBuffCardViewState, Integer> getSelectedPosition() {
        return (InterfaceC21118517ds) this.selectedPosition$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftBuffCardViewState.class, "buffCardList", "getBuffCardList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftBuffCardViewState.class, "selectedPosition", "getSelectedPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftBuffCardViewState.class, "originGiftModel", "getOriginGiftModel()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftBuffCardViewState.class, "giftMarketingInfo", "getGiftMarketingInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftBuffCardViewState.class, "originGiftType", "getOriginGiftType()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public GiftBuffCardViewState() {
        C21116717da c21116717da = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.buffCardList$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.selectedPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.originGiftModel$delegate = new C21116717da(new C21117417dh(new C1651860syj((IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), 0L, null, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 67108862), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.giftMarketingInfo$delegate = new C21116717da(new C21117417dh(MapsKt__MapsKt.emptyMap(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.originGiftType$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
    }

    @Override // com.bytedance.android.anya.MVIState
    public InterfaceC21102317bG toBusinessState(AbstractC1652270szO<GiftBuffCardViewState, ?> abstractC1652270szO) {
        Intrinsics.checkNotNullParameter(abstractC1652270szO, "<this>");
        InterfaceC21118117do<GiftBuffCardViewState, GiftBuffCardItem> buffCardList = getBuffCardList();
        abstractC1652270szO.getClass();
        int iLIZ = AbstractC1652570szs.LIZ(buffCardList);
        for (int i = 0; i < iLIZ; i++) {
            if (((Boolean) AbstractC1652570szs.LIZIZ(((GiftBuffCardItem) AbstractC1652270szO.LIZLLL(getBuffCardList(), i)).getSelected())).booleanValue()) {
                return new GiftBuffCardBusinessState.BuffSelected((GiftBuffCardItem) AbstractC1652270szO.LIZLLL(getBuffCardList(), i), i);
            }
        }
        return GiftBuffCardBusinessState.Idle.INSTANCE;
    }
}
