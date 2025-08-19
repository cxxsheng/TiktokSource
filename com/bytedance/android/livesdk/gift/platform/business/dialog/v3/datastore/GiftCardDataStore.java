package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.C07VH;
import X.C1646450sq0;
import X.C1649330sue;
import X.C1649750svK;
import X.C1650200sw3;
import X.C17I2;
import X.C17I3;
import X.C21117317dg;
import X.C21201417rF;
import X.InterfaceC21093617Zr;
import X.InterfaceC21118217dp;
import Y.AConsumerS120S0100000_33;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftCardDataStore extends BaseMVIDataStore<GiftCardDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] u;
    public final InterfaceC21093617Zr e;
    public final C1649750svK f;
    public final GiftDialogStateDataStore g;
    public final GiftLogService h;
    public final ReadOnlyProperty i;
    public final ReadOnlyProperty j;
    public final InterfaceC21118217dp k;
    public final InterfaceC21118217dp l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6476m;
    public final ReadOnlyProperty n;
    public final CompositeDisposable o;
    public HashMap<String, String> p;
    public HashMap<String, String> q;
    public HashMap<String, String> r;
    public HashMap<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    public HashMap<String, String> f6477t;

    @Override // X.C07VH
    public final void onStop() {
        this.o.clear();
    }

    public final DIYGiftCardInfo LJIIIIZZ() {
        return (DIYGiftCardInfo) this.l.getValue(this, u[3]);
    }

    public final InterfaceC21118217dp<GiftCardDataStore, IGiftBuffInfo> LJIIIZ() {
        return (InterfaceC21118217dp) this.i.getValue(this, u[0]);
    }

    public final InterfaceC21118217dp<GiftCardDataStore, DIYGiftCardInfo> LJIIJ() {
        return (InterfaceC21118217dp) this.j.getValue(this, u[1]);
    }

    public final IGiftBuffInfo LJIIJJI() {
        return (IGiftBuffInfo) this.k.getValue(this, u[2]);
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        if (C1650200sw3.LIZ()) {
            C21201417rF.LIZ.getClass();
            if (C21201417rF.LJJIII.getNewBatchReduceOpt()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIILIIL() {
        C21201417rF.LIZ.getClass();
        if (!C21201417rF.LIZJ()) {
            return;
        }
        this.p = C1649330sue.LJII();
        this.q = C1649330sue.LJI();
        this.r = C1649330sue.LJFF();
        this.s = C1649330sue.LIZJ();
        this.f6477t = C1649330sue.LIZLLL();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftCardDataStore.class, "selectedBuffCard", "getSelectedBuffCard()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftCardDataStore.class, "selectedDIYCard", "getSelectedDIYCard()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftCardDataStore.class, "_selectedBuffCard", "get_selectedBuffCard()Lcom/bytedance/android/livesdk/gift/model/IGiftBuffInfo;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftCardDataStore.class, "_selectedDIYCard", "get_selectedDIYCard()Lcom/bytedance/android/livesdk/gift/model/DIYGiftCardInfo;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(GiftCardDataStore.class, "currentDIYSelectPosition", "getCurrentDIYSelectPosition()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        u = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C07VH
    public final void onStart() {
        if (C1646450sq0.LJII().LIZJ() || C1646450sq0.LJII().LIZLLL()) {
            C1649330sue.LJII();
            C1649330sue.LIZIZ();
            C1649330sue.LJI();
            C1649330sue.LJFF();
            C1649330sue.LIZJ();
            C1649330sue.LIZLLL();
        }
        if (C1646450sq0.LJII().LIZJ()) {
            RxUtilKt.LIZIZ(((C17I2) this.e.LJIIJ(Reflection.getOrCreateKotlinClass(C17I2.class), CenterServiceType.BUSINESS_SERVICE)).observeCurrentSelectCard().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS916S0100000_32(this, 300), 4)), this.o);
        }
        if (C1646450sq0.LJII().LIZLLL()) {
            RxUtilKt.LIZIZ(((C17I3) this.e.LJIIJ(Reflection.getOrCreateKotlinClass(C17I3.class), CenterServiceType.BUSINESS_SERVICE)).observeCurrentSelectCard().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS927S0100000_43(this, 302), 4)), this.o);
        }
    }

    public GiftCardDataStore(InterfaceC21093617Zr rpcService, C1649750svK diyservice, GiftDialogStateDataStore giftDialogStateDataStore, GiftLogService giftLogService) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(diyservice, "diyservice");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftLogService, "giftLogService");
        this.e = rpcService;
        this.f = diyservice;
        this.g = giftDialogStateDataStore;
        this.h = giftLogService;
        C21117317dg c21117317dgLIZ = LJII(null).LIZ();
        KProperty<Object>[] kPropertyArr = u;
        this.i = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.j = LJII(null).LIZ().LIZ(kPropertyArr[1]);
        this.k = LJIIIZ();
        this.l = LJIIJ();
        this.n = LJFF(-1).LIZ().LIZ(kPropertyArr[4]);
        this.o = new CompositeDisposable();
        this.p = new HashMap<>();
        this.q = new HashMap<>();
        this.r = new HashMap<>();
        this.s = new HashMap<>();
        this.f6477t = new HashMap<>();
    }
}
