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
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftGroupItemBusinessState;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GroupViewState extends MVIState<GroupViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty comboEndAnimPosition$delegate;
    public final ReadOnlyProperty comboStartAnimPosition$delegate;
    public final ReadOnlyProperty groupItemList$delegate;
    public final ReadOnlyProperty iconModel$delegate;
    public final ReadOnlyProperty selectedPosition$delegate;
    public final ReadOnlyProperty visibility$delegate;

    public final InterfaceC21118517ds<GroupViewState, Integer> getComboEndAnimPosition() {
        return (InterfaceC21118517ds) this.comboEndAnimPosition$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final InterfaceC21118517ds<GroupViewState, Integer> getComboStartAnimPosition() {
        return (InterfaceC21118517ds) this.comboStartAnimPosition$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final InterfaceC21118117do<GroupViewState, GiftGroupItem> getGroupItemList() {
        return (InterfaceC21118117do) this.groupItemList$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GroupViewState, C1651860syj> getIconModel() {
        return (InterfaceC21118517ds) this.iconModel$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GroupViewState, Integer> getSelectedPosition() {
        return (InterfaceC21118517ds) this.selectedPosition$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GroupViewState, Boolean> getVisibility() {
        return (InterfaceC21118517ds) this.visibility$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupViewState.class, "visibility", "getVisibility()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupViewState.class, "groupItemList", "getGroupItemList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GroupViewState.class, "selectedPosition", "getSelectedPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GroupViewState.class, "iconModel", "getIconModel()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GroupViewState.class, "comboStartAnimPosition", "getComboStartAnimPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(GroupViewState.class, "comboEndAnimPosition", "getComboEndAnimPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public GroupViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.visibility$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.groupItemList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.selectedPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.iconModel$delegate = new C21116717da(new C21117417dh(new C1651860syj((IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), 0L, null, 0L, false, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 67108862), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.comboStartAnimPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.comboEndAnimPosition$delegate = new C21116717da(new C21117417dh(-1, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }

    @Override // com.bytedance.android.anya.MVIState
    public InterfaceC21102317bG toBusinessState(AbstractC1652270szO<GroupViewState, ?> abstractC1652270szO) {
        Intrinsics.checkNotNullParameter(abstractC1652270szO, "<this>");
        InterfaceC21118117do<GroupViewState, GiftGroupItem> groupItemList = getGroupItemList();
        abstractC1652270szO.getClass();
        int iLIZ = AbstractC1652570szs.LIZ(groupItemList);
        for (int i = 0; i < iLIZ; i++) {
            if (((Number) AbstractC1652570szs.LIZIZ(((GiftGroupItem) AbstractC1652270szO.LIZLLL(getGroupItemList(), i)).getComboCount())).intValue() != 0) {
                return new GiftGroupItemBusinessState.GroupCombo(i, ((Number) AbstractC1652570szs.LIZIZ(((GiftGroupItem) AbstractC1652270szO.LIZLLL(getGroupItemList(), i)).getComboCount())).intValue());
            }
        }
        return GiftGroupItemBusinessState.Idle.INSTANCE;
    }
}
