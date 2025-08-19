package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1650200sw3;
import X.C17GF;
import X.InterfaceC21093617Zr;
import Y.AConsumerS120S0100000_33;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class GiftOperationDataStore extends BaseMVIDataStore<GiftOperationDataStore> implements C07VH {
    public final InterfaceC21093617Zr e;
    public boolean f;
    public int g;
    public final CompositeDisposable h;
    public final BehaviorSubject<Integer> i;

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    public final int LJIIIIZZ() {
        Integer value = this.i.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((C17GF) this.e.LJIIJ(Reflection.getOrCreateKotlinClass(C17GF.class), CenterServiceType.BUSINESS_SERVICE)).observeCurrentTopViewMode().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 302), 5)), this.h);
    }

    public GiftOperationDataStore(InterfaceC21093617Zr rpcService) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        this.e = rpcService;
        this.g = -1;
        this.h = new CompositeDisposable();
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(-1);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.i = behaviorSubjectCreateDefault;
    }
}
