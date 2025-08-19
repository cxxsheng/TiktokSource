package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import kotlin.Pair;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftBuffCardItem extends MVIState<GiftBuffCardItem> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty buffInfo$delegate;
    public final ReadOnlyProperty expireTime$delegate;
    public final ReadOnlyProperty selected$delegate;
    public final ReadOnlyProperty showAnim$delegate;

    public final InterfaceC21118517ds<GiftBuffCardItem, IGiftBuffInfo> getBuffInfo() {
        return (InterfaceC21118517ds) this.buffInfo$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftBuffCardItem, Pair<Long, Long>> getExpireTime() {
        return (InterfaceC21118517ds) this.expireTime$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InterfaceC21118517ds<GiftBuffCardItem, Boolean> getSelected() {
        return (InterfaceC21118517ds) this.selected$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118517ds<GiftBuffCardItem, Boolean> getShowAnim() {
        return (InterfaceC21118517ds) this.showAnim$delegate.getValue(this, $$delegatedProperties[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftBuffCardItem.class, "buffInfo", "getBuffInfo()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftBuffCardItem.class, "selected", "getSelected()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftBuffCardItem.class, "expireTime", "getExpireTime()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftBuffCardItem.class, "showAnim", "getShowAnim()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public GiftBuffCardItem() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IGiftBuffInfo.class), this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.buffInfo$delegate = c21116717da.LIZ(kPropertyArr[0]);
        Boolean bool = Boolean.FALSE;
        this.selected$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.expireTime$delegate = new C21116717da(new C21117417dh(new Pair(0L, 0L), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.showAnim$delegate = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
