package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer;

import X.C07VH;
import X.C0AKX;
import X.C1650200sw3;
import X.C21201417rF;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS56S0210000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftMVIMarketingUseCase extends BaseMVIDataStore<GiftMVIMarketingUseCase> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final GiftExtraRepo e;
    public final Pair<IGiftMarketingInfo, Boolean> f;
    public final ReadOnlyProperty g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    public final InterfaceC21118217dp<GiftMVIMarketingUseCase, Pair<IGiftMarketingInfo, Boolean>> LJIIIIZZ() {
        return (InterfaceC21118217dp) this.g.getValue(this, h[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftMVIMarketingUseCase.class, "marketingInfo", "getMarketingInfo()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public GiftMVIMarketingUseCase(GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        this.e = giftExtraRepo;
        IGiftMarketingInfo.Companion.getClass();
        Pair<IGiftMarketingInfo, Boolean> pair = new Pair<>(C0AKX.LJIILL.getValue(), Boolean.FALSE);
        this.f = pair;
        this.g = LJFF(pair).LIZ().LIZ(h[0]);
    }

    public final void LJIIIZ(long j, boolean z) {
        IGiftMarketingInfo value;
        GiftExtraInfo giftExtraInfoLJIIJ = this.e.LJIIJ(j);
        if (giftExtraInfoLJIIJ == null || (value = giftExtraInfoLJIIJ.getGiftMarketingInfo()) == null) {
            IGiftMarketingInfo.Companion.getClass();
            value = C0AKX.LJIILL.getValue();
        }
        if (Intrinsics.areEqual(this.f, new Pair(value, Boolean.valueOf(z)))) {
            C21201417rF.LIZ.getClass();
            if (C21201417rF.LJJIII.getMarkingInfoOpt()) {
                return;
            }
        }
        LIZLLL("marketingInfoChanged", new ALambdaS56S0210000_32(this, value, z, 1));
    }
}
