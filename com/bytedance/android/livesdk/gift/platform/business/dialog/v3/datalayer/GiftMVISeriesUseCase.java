package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer;

import X.C07VH;
import X.C1650200sw3;
import X.C21201417rF;
import X.C21248617yr;
import X.C264660AIr;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftMVISeriesUseCase extends BaseMVIDataStore<GiftMVISeriesUseCase> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final GiftExtraRepo e;
    public final ReadOnlyProperty f;
    public SeriesGiftsInfo g;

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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftMVISeriesUseCase.class, "seriesGiftsInfo", "getSeriesGiftsInfo()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        h = new KProperty[]{propertyReference1Impl};
    }

    public GiftMVISeriesUseCase(GiftExtraRepo giftExtraRepo) {
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        this.e = giftExtraRepo;
        this.f = LJFF(C21248617yr.LIZLLL(SeriesGiftsInfo.class)).LIZ().LIZ(h[0]);
        this.g = (SeriesGiftsInfo) ((FlexModel) C21248617yr.LIZLLL(SeriesGiftsInfo.class));
    }

    public final void LJIIIIZZ(SeriesGiftsInfo series) {
        Intrinsics.checkNotNullParameter(series, "series");
        if (C264660AIr.LIZ(series, this.g)) {
            C21201417rF.LIZ.getClass();
            if (C21201417rF.LJJIII.getSeriesInfoOpt()) {
                return;
            }
        }
        LIZLLL("refreshGiftSeries", new ALambdaS505S0200000_32(this, series, 98));
    }

    public final void LJIIIZ(long j) {
        SeriesGiftsInfo seriesGift;
        GiftExtraInfo giftExtraInfoLJIIJ = this.e.LJIIJ(j);
        if (giftExtraInfoLJIIJ == null || (seriesGift = giftExtraInfoLJIIJ.getSeriesGift()) == null) {
            seriesGift = (SeriesGiftsInfo) ((FlexModel) C21248617yr.LIZLLL(SeriesGiftsInfo.class));
        }
        if (C264660AIr.LIZ(seriesGift, this.g)) {
            C21201417rF.LIZ.getClass();
            if (C21201417rF.LJJIII.getSeriesInfoOpt()) {
                return;
            }
        }
        LIZLLL("selectSeriesGiftChange", new ALambdaS505S0200000_32(this, seriesGift, 99));
    }
}
