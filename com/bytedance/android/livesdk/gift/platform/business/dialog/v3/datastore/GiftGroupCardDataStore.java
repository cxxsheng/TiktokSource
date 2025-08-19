package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.AbstractC1443570nYm;
import X.C07VH;
import X.C1443580nYn;
import X.C1650200sw3;
import X.C1651190sxe;
import X.C21201417rF;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftGroupCardDataStore extends BaseMVIDataStore<GiftGroupCardDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ReadOnlyProperty e = LJII(null).LIZ().LIZ(h[0]);
    public final InterfaceC21118217dp f = LJIIIZ();
    public final BehaviorSubject<AbstractC1443570nYm<C1651190sxe>> g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1651190sxe LJIIIIZZ() {
        return (C1651190sxe) this.f.getValue(this, h[1]);
    }

    public final InterfaceC21118217dp<GiftGroupCardDataStore, C1651190sxe> LJIIIZ() {
        return (InterfaceC21118217dp) this.e.getValue(this, h[0]);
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftGroupCardDataStore.class, "selectGroupCard", "getSelectGroupCard()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftGroupCardDataStore.class, "_selectGroupCard", "get_selectGroupCard()Lcom/bytedance/kmp/livesdk/gift/platform/aio/service/client/GroupCardInfo;", 0);
        Reflection.property1(propertyReference1Impl2);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public GiftGroupCardDataStore() {
        BehaviorSubject<AbstractC1443570nYm<C1651190sxe>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C1443580nYn.LIZ);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.g = behaviorSubjectCreateDefault;
    }

    public final void LJIIJ(C1651190sxe c1651190sxe) {
        LIZLLL("updateSelectGroupCard", new ALambdaS505S0200000_32(this, c1651190sxe, 103));
    }
}
