package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftGroupItem extends MVIState<GiftGroupItem> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty comboCount$delegate;
    public final ReadOnlyProperty groupInfo$delegate;
    public final ReadOnlyProperty mostlyUsedInfo$delegate;
    public final ReadOnlyProperty selected$delegate;

    public final InterfaceC21118517ds<GiftGroupItem, Integer> getComboCount() {
        return (InterfaceC21118517ds) this.comboCount$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftGroupItem, GiftGroupInfo> getGroupInfo() {
        return (InterfaceC21118517ds) this.groupInfo$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftGroupItem, GiftGroupMostlyUsedInfo> getMostlyUsedInfo() {
        return (InterfaceC21118517ds) this.mostlyUsedInfo$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final InterfaceC21118517ds<GiftGroupItem, Boolean> getSelected() {
        return (InterfaceC21118517ds) this.selected$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftGroupItem.class, "groupInfo", "getGroupInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftGroupItem.class, "selected", "getSelected()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftGroupItem.class, "comboCount", "getComboCount()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftGroupItem.class, "mostlyUsedInfo", "getMostlyUsedInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftGroupItem() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(GiftGroupInfo.class), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.groupInfo$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.selected$delegate = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.comboCount$delegate = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.mostlyUsedInfo$delegate = new C21116717da(new C21117417dh(new GiftGroupMostlyUsedInfo(false, false, false), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
