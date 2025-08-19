package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore;

import X.AbstractC1443570nYm;
import X.C07VH;
import X.C1579790r6U;
import X.C1650200sw3;
import X.C1651860syj;
import X.C21201417rF;
import X.C21230317vu;
import X.C21248617yr;
import X.InterfaceC1649530suy;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.model.IGiftPanelTopBar;
import com.bytedance.vcloud.vctrace.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftMVICarnivalDataStore extends BaseMVIDataStore<GiftMVICarnivalDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final InterfaceC1649530suy e;
    public final BehaviorSubject<AbstractC1443570nYm<IGiftPanelTopBar>> f;
    public final ReadOnlyProperty g;
    public final String h;
    public final CompositeDisposable i;
    public C1651860syj j;
    public int k;

    @Override // com.bytedance.android.anya.BaseMVIDataStore
    public final boolean LIZJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LIZ();
    }

    @Override // X.C07VH
    public final void onStop() {
        LJIIIIZZ();
        this.i.dispose();
        this.j = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftMVICarnivalDataStore.class, "giftPanelTopBarMessage", "getGiftPanelTopBarMessage()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        l = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.e.q61().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 301), BuildConfig.VERSION_CODE)), this.i);
    }

    public final IGiftPanelTopBar LJIIIZ() {
        IGiftPanelTopBar giftPanelTopBar = this.e.getGiftPanelTopBar();
        if (giftPanelTopBar == null) {
            C21201417rF.LIZ.getClass();
            if (C21201417rF.LJJIII.getCarnivalMsgOpt()) {
                return giftPanelTopBar;
            }
        }
        LIZLLL("getLatestTopBarMessage", new ALambdaS505S0200000_32(giftPanelTopBar, this, 104));
        return giftPanelTopBar;
    }

    public final void LJIIIIZZ() {
        boolean z;
        String strValueOf;
        String strValueOf2;
        C1651860syj c1651860syj = this.j;
        if (c1651860syj == null) {
            return;
        }
        if (!c1651860syj.LJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            strValueOf = String.valueOf(Long.valueOf(c1651860syj.LIZIZ));
        } else {
            strValueOf = null;
        }
        C1651860syj c1651860syj2 = this.j;
        if (c1651860syj2 != null && c1651860syj2.LJ) {
            strValueOf2 = String.valueOf(Long.valueOf(c1651860syj2.LIZIZ));
        } else {
            strValueOf2 = null;
        }
        this.e.H01().onNext(new C21230317vu(this.k, strValueOf, strValueOf2, false, 8));
        this.j = null;
        this.k = 0;
    }

    public final void LJIIJ(C1651860syj iconModel) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        if (Intrinsics.areEqual(iconModel, this.j)) {
            return;
        }
        this.j = iconModel;
    }

    public GiftMVICarnivalDataStore(InterfaceC1649530suy carnivalInRoomMessageService) {
        Intrinsics.checkNotNullParameter(carnivalInRoomMessageService, "carnivalInRoomMessageService");
        this.e = carnivalInRoomMessageService;
        BehaviorSubject<AbstractC1443570nYm<IGiftPanelTopBar>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(C1579790r6U.LIZ(carnivalInRoomMessageService.getGiftPanelTopBar()));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.f = behaviorSubjectCreateDefault;
        this.g = LJFF(C21248617yr.LIZLLL(IGiftPanelTopBar.class)).LIZ().LIZ(l[0]);
        this.h = "嘉年华";
        this.i = new CompositeDisposable();
    }
}
