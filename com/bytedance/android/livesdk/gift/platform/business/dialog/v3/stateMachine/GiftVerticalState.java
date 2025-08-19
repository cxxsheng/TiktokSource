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
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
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
public final class GiftVerticalState extends MVIState<GiftVerticalState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty comboState$delegate;
    public final ReadOnlyProperty currentPagePosition$delegate;
    public final ReadOnlyProperty panelDataExtra$delegate;
    public final ReadOnlyProperty panelList$delegate;

    /* loaded from: classes39.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ComboState.values().length];
            try {
                iArr[ComboState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.stateMachine.GiftVerticalState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final InterfaceC21118617dt<GiftVerticalState, GiftComboState> getComboState() {
        return (InterfaceC21118617dt) this.comboState$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftVerticalState, Integer> getCurrentPagePosition() {
        return (InterfaceC21118517ds) this.currentPagePosition$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftVerticalState, GiftPanelDataExtra> getPanelDataExtra() {
        return (InterfaceC21118517ds) this.panelDataExtra$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118117do<GiftVerticalState, PagerListData> getPanelList() {
        return (InterfaceC21118117do) this.panelList$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftVerticalState.class, "panelList", "getPanelList()Lcom/bytedance/android/anya/StateListProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftVerticalState.class, "comboState", "getComboState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftVerticalState.class, "currentPagePosition", "getCurrentPagePosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftVerticalState.class, "panelDataExtra", "getPanelDataExtra()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftVerticalState() {
        C21116717da c21116717da = new C21116717da(new C21117817dl(CollectionsKt__CollectionsKt.emptyList(), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.panelList$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.comboState$delegate = new C21116717da(new SubStatePropertyImpl(GiftComboState.class, new GiftComboState(), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.currentPagePosition$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.panelDataExtra$delegate = new C21116717da(new C21117417dh(new GiftPanelDataExtra(0, 0L, -1L, ""), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }

    @Override // com.bytedance.android.anya.MVIState
    public /* bridge */ /* synthetic */ InterfaceC21102317bG toBusinessState(AbstractC1652270szO abstractC1652270szO) {
        return toBusinessState((AbstractC1652270szO<GiftVerticalState, ?>) abstractC1652270szO);
    }

    @Override // com.bytedance.android.anya.MVIState
    public GiftListBusinessState toBusinessState(AbstractC1652270szO<GiftVerticalState, ?> abstractC1652270szO) {
        Intrinsics.checkNotNullParameter(abstractC1652270szO, "<this>");
        SelectedStatus selectedStatus = SelectedStatus.IDLE;
        InterfaceC21118117do<GiftVerticalState, PagerListData> panelList = getPanelList();
        abstractC1652270szO.getClass();
        int iLIZ = AbstractC1652570szs.LIZ(panelList);
        C1651860syj c1651860syj = null;
        long jIntValue = -1;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < iLIZ; i5++) {
            InterfaceC21118117do<PagerListData, ItemListData> itemDataList = ((PagerListData) AbstractC1652270szO.LIZLLL(getPanelList(), i5)).getItemDataList();
            long jLongValue = ((Number) AbstractC1652570szs.LIZIZ(((PagerListData) AbstractC1652270szO.LIZLLL(getPanelList(), i5)).getSelectedTopicId())).longValue();
            int iLIZ2 = AbstractC1652570szs.LIZ(itemDataList);
            int i6 = 0;
            while (true) {
                if (i6 >= iLIZ2) {
                    break;
                }
                ItemListData itemListData = (ItemListData) AbstractC1652270szO.LIZLLL(itemDataList, i6);
                Object objLIZIZ = AbstractC1652570szs.LIZIZ(itemListData.getItemStatus());
                if (objLIZIZ == ItemStatus.SELECTED || objLIZIZ == ItemStatus.GONE) {
                    if (i2 == -1) {
                        c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(itemListData.getItemData());
                        selectedStatus = (SelectedStatus) AbstractC1652570szs.LIZIZ(itemListData.getSelectedStatus());
                        i = i5;
                        jIntValue = jLongValue;
                        i2 = i6;
                        i3 = -1;
                        i4 = -1;
                        break;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("more than one selected: ");
                    sb.append(i6);
                    sb.append(" and ");
                    sb.append(i2);
                    ALogger.e("GiftVerticalState", StringBuilderCache.release(sb));
                }
                i6++;
            }
            int iLIZ3 = AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(getPanelList(), i5)).getTopicPagerListData());
            for (int i7 = 0; i7 < iLIZ3; i7++) {
                TopicPagerListData topicPagerListData = (TopicPagerListData) AbstractC1652270szO.LIZLLL(((PagerListData) AbstractC1652270szO.LIZLLL(getPanelList(), i5)).getTopicPagerListData(), i7);
                int iLIZ4 = AbstractC1652570szs.LIZ(topicPagerListData.getItemDataList());
                for (int i8 = 0; i8 < iLIZ4; i8++) {
                    ItemListData itemListData2 = (ItemListData) AbstractC1652270szO.LIZLLL(topicPagerListData.getItemDataList(), i8);
                    if (AbstractC1652570szs.LIZIZ(itemListData2.getItemStatus()) == ItemStatus.SELECTED || AbstractC1652570szs.LIZIZ(itemListData2.getItemStatus()) == ItemStatus.GONE) {
                        if (i2 == -1) {
                            c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(itemListData2.getItemData());
                            selectedStatus = (SelectedStatus) AbstractC1652570szs.LIZIZ(itemListData2.getSelectedStatus());
                            jIntValue = ((Number) AbstractC1652570szs.LIZIZ(topicPagerListData.getTopicId())).intValue();
                            i = i5;
                            i4 = i7;
                            i2 = i8;
                            i3 = -1;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("more than one selected: page is ");
                            sb2.append(i5);
                            sb2.append(", topic is ");
                            sb2.append(i7);
                            sb2.append(", selected position is ");
                            sb2.append(i2);
                            ALogger.e("GiftVerticalState", StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
            int iLIZ5 = AbstractC1652570szs.LIZ(((PagerListData) AbstractC1652270szO.LIZLLL(getPanelList(), i5)).getCounterDataList());
            for (int i9 = 0; i9 < iLIZ5; i9++) {
                CounterData counterData = (CounterData) AbstractC1652270szO.LIZLLL(((PagerListData) AbstractC1652270szO.LIZLLL(getPanelList(), i5)).getCounterDataList(), i9);
                int iLIZ6 = AbstractC1652570szs.LIZ(counterData.getItemDataList());
                for (int i10 = 0; i10 < iLIZ6; i10++) {
                    ItemListData itemListData3 = (ItemListData) AbstractC1652270szO.LIZLLL(counterData.getItemDataList(), i10);
                    if (AbstractC1652570szs.LIZIZ(itemListData3.getItemStatus()) == ItemStatus.SELECTED || AbstractC1652570szs.LIZIZ(itemListData3.getItemStatus()) == ItemStatus.GONE) {
                        if (i2 == -1) {
                            c1651860syj = (C1651860syj) AbstractC1652570szs.LIZIZ(itemListData3.getItemData());
                            selectedStatus = (SelectedStatus) AbstractC1652570szs.LIZIZ(itemListData3.getSelectedStatus());
                            i = i5;
                            i3 = i9;
                            i2 = i10;
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("more than one selected: page is ");
                            sb3.append(i5);
                            sb3.append(", counter is ");
                            sb3.append(i9);
                            sb3.append(", selected position is ");
                            sb3.append(i2);
                            ALogger.e("GiftVerticalState", StringBuilderCache.release(sb3));
                        }
                    }
                }
            }
        }
        if (i2 == -1) {
            return new GiftListBusinessState.Idle();
        }
        if (WhenMappings.$EnumSwitchMapping$0[((ComboState) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(getComboState())).getComboStatus())).ordinal()] == 1) {
            return new GiftListBusinessState.GiftSelected(i, i2, c1651860syj, selectedStatus, i3, i4, jIntValue);
        }
        return new GiftListBusinessState.GiftCombo(i, i2, ((Number) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(getComboState())).getComboNum())).intValue(), (ComboState) AbstractC1652570szs.LIZIZ(((GiftComboState) AbstractC1652570szs.LIZIZ(getComboState())).getComboStatus()), c1651860syj, i3, i4);
    }
}
