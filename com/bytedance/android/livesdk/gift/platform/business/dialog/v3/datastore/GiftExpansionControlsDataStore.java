package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C21116817db;
import X.C21117317dg;
import X.InterfaceC21093617Zr;
import X.InterfaceC21104917bg;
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
public final class GiftExpansionControlsDataStore extends BaseMVIDataStore<GiftExpansionControlsDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final InterfaceC21093617Zr e;
    public final ReadOnlyProperty f;
    public final InterfaceC21118217dp g;
    public int h;
    public final CompositeDisposable i;

    @Override // X.C07VH
    public final void onStop() {
        this.i.clear();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftExpansionControlsDataStore.class, "width", "getWidth()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftExpansionControlsDataStore.class, "_width", "get_width()I", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((InterfaceC21104917bg) this.e.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21104917bg.class), CenterServiceType.BUSINESS_SERVICE)).observeExpansionControlsViewWidth().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 303), 164)), this.i);
    }

    public GiftExpansionControlsDataStore(InterfaceC21093617Zr rpcService) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        this.e = rpcService;
        C21117317dg c21117317dgLIZ = LJFF(133).LIZ();
        KProperty<Object>[] kPropertyArr = j;
        C21116817db c21116817dbLIZ = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.f = c21116817dbLIZ;
        this.g = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[0]);
        this.i = new CompositeDisposable();
    }
}
