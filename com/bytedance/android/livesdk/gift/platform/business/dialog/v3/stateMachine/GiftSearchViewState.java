package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.C1651860syj;
import X.C21116717da;
import X.C21117417dh;
import X.C21117817dl;
import X.InterfaceC21102317bG;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchBusinessState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftSearchViewState extends MVIState<GiftSearchViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty comboState$delegate;
    public final ReadOnlyProperty searchItemDataList$delegate;
    public final ReadOnlyProperty show$delegate;

    /* loaded from: classes39.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ComboState.values().length];
            try {
                iArr[ComboState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.stateMachine.GiftSearchViewState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final InterfaceC21118617dt<GiftSearchViewState, GiftComboState> getComboState() {
        return (InterfaceC21118617dt) this.comboState$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118117do<GiftSearchViewState, ItemListData> getSearchItemDataList() {
        return (InterfaceC21118117do) this.searchItemDataList$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftSearchViewState, Boolean> getShow() {
        return (InterfaceC21118517ds) this.show$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftSearchViewState.class, "show", "getShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftSearchViewState.class, "searchItemDataList", "getSearchItemDataList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftSearchViewState.class, "comboState", "getComboState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public GiftSearchViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.show$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.searchItemDataList$delegate = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.comboState$delegate = new C21116717da(new SubStatePropertyImpl(GiftComboState.class, new GiftComboState(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
    }

    @Override // com.bytedance.android.anya.MVIState
    public /* bridge */ /* synthetic */ InterfaceC21102317bG toBusinessState(AbstractC1652270szO abstractC1652270szO) {
        return toBusinessState((AbstractC1652270szO<GiftSearchViewState, ?>) abstractC1652270szO);
    }

    @Override // com.bytedance.android.anya.MVIState
    public GiftSearchBusinessState toBusinessState(AbstractC1652270szO<GiftSearchViewState, ?> abstractC1652270szO) {
        Intrinsics.checkNotNullParameter(abstractC1652270szO, "<this>");
        SelectedStatus selectedStatus = SelectedStatus.IDLE;
        InterfaceC21118117do<GiftSearchViewState, ItemListData> searchItemDataList = getSearchItemDataList();
        abstractC1652270szO.getClass();
        int iLIZ = AbstractC1652570szs.LIZ(searchItemDataList);
        C1651860syj c1651860syj = null;
        int i = -1;
        for (int i2 = 0; i2 < iLIZ; i2++) {
            ItemListData itemListData = (ItemListData) AbstractC1652270szO.LIZLLL(getSearchItemDataList(), i2);
            Object objLIZIZ = AbstractC1652570szs.LIZIZ(itemListData.getItemStatus());
            if (objLIZIZ == ItemStatus.SELECTED || objLIZIZ == ItemStatus.GONE) {
                if (i == -1) {
                    c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData());
                    selectedStatus = (SelectedStatus) AbstractC1652570szs.LIZIZ(itemListData.getSelectedStatus());
                    i = i2;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("more than one search selected: ");
                    sb.append(i2);
                    sb.append(" and ");
                    sb.append(i);
                    ALogger.e("GiftSearchViewState", StringBuilderCache.release(sb));
                }
            }
        }
        if (i == -1) {
            return new GiftSearchBusinessState.Idle();
        }
        if (WhenMappings.$EnumSwitchMapping$0[((ComboState) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(getComboState())).getComboStatus())).ordinal()] == 1) {
            return new GiftSearchBusinessState.GiftSelected(i, c1651860syj, selectedStatus);
        }
        return new GiftSearchBusinessState.GiftCombo(i, ((Number) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(getComboState())).getComboNum())).intValue(), (ComboState) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(getComboState())).getComboStatus()), c1651860syj);
    }
}
