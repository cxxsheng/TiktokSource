package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTopBuffContainerViewState extends MVIState<GiftTopBuffContainerViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty showCard$delegate = new C21116717da(new C21117417dh(new ShowBuffCardData(false, null, 0, "", (IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class)), CollectionsKt__CollectionsKt.emptyList(), 0, null, null, null), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ($$delegatedProperties[0]);

    public final InterfaceC21118517ds<GiftTopBuffContainerViewState, ShowBuffCardData> getShowCard() {
        return (InterfaceC21118517ds) this.showCard$delegate.getValue(this, $$delegatedProperties[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopBuffContainerViewState.class, "showCard", "getShowCard()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }
}
