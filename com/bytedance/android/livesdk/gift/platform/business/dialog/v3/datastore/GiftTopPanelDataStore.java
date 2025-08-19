package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C21116817db;
import X.C21117317dg;
import X.InterfaceC21093617Zr;
import X.InterfaceC21103317bQ;
import X.InterfaceC21118217dp;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class GiftTopPanelDataStore extends BaseMVIDataStore<GiftTopPanelDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final InterfaceC21093617Zr e;
    public final ReadOnlyProperty f;
    public final InterfaceC21118217dp g;
    public final CompositeDisposable h;

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTopPanelDataStore.class, "componentHeight", "getComponentHeight()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTopPanelDataStore.class, "_height", "get_height()I", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((InterfaceC21103317bQ) this.e.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21103317bQ.class), CenterServiceType.BUSINESS_SERVICE)).observeAboveComponentSize().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 314), 165)), this.h);
    }

    public GiftTopPanelDataStore(InterfaceC21093617Zr rpcService) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        this.e = rpcService;
        C21117317dg c21117317dgLIZ = LJFF(0).LIZ();
        KProperty<Object>[] kPropertyArr = i;
        C21116817db c21116817dbLIZ = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.f = c21116817dbLIZ;
        this.g = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[0]);
        this.h = new CompositeDisposable();
    }
}
