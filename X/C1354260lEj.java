package X;

import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.main1.InfoStickerListMetaNewViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.main1.InfoStickerListNewViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.provider.InfoStickerProviderListViewModel;
import com.ss.android.ugc.tools.infosticker.view.internal.search.InfoStickerSearchListViewModel;
import com.ss.android.ugc.tools.repository.api.ICukaieRawDataFixedIterator;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354260lEj extends HumbleViewModel implements InterfaceC1354280lEl {
    public final Context a;
    public final LifecycleOwner b;
    public final InterfaceC1354200lEd c;
    public final InterfaceC1354150lEY d;
    public final InterfaceC1354460lF3<InfoStickerEffect> e;
    public final InterfaceC1354240lEh<EffectCategoryModel, InfoStickerEffect> f;
    public final InterfaceC1359130lMa<InfoStickerEffect> g;
    public final InterfaceC1354430lF0<InfoStickerEffect> h;
    public final InterfaceC1359130lMa<InfoStickerEffect> i;
    public final InterfaceC1354120lEV<ProviderEffect> j;
    public final InterfaceC1359130lMa<ProviderEffect> k;
    public final InterfaceC1359130lMa<InfoStickerEffect> l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC700280RSd f3263m;
    public final Function1<C1354750lFW, InterfaceC1354430lF0<InfoStickerEffect>> n;
    public final Function0<InterfaceC1359130lMa<InfoStickerEffect>> o;
    public final LinkedBlockingQueue<InfoStickerEffect> p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f3264t;
    public final C1354270lEk u;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC700280RSd BV0() {
        return this.f3263m;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1354240lEh<EffectCategoryModel, InfoStickerEffect> Bj1() {
        return this.f;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1359130lMa<InfoStickerEffect> RQ() {
        return this.l;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1359130lMa<InfoStickerEffect> g60() {
        return this.i;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1359130lMa<InfoStickerEffect> lT() {
        return this.g;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1359130lMa<ProviderEffect> my() {
        return this.k;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1354460lF3<InfoStickerEffect> nM() {
        return this.e;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1354120lEV<ProviderEffect> pJ() {
        return this.j;
    }

    @Override // X.InterfaceC1354280lEl
    public final InterfaceC1354430lF0<InfoStickerEffect> za1() {
        return this.h;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.p.clear();
        this.f3264t.dispose();
        C0H1V.LJ(this.u);
    }

    public final void Yk1() {
        if (!isDestroyed() && this.q && !this.r && !NetUtils.LIZLLL(this.a)) {
            this.r = true;
            InfoStickerEffect infoStickerEffectPoll = this.p.poll();
            if (infoStickerEffectPoll == null) {
                this.r = false;
            } else {
                this.f3264t.add(this.c.LIZJ(infoStickerEffectPoll).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1212), 183), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1213), 183)));
            }
        }
    }

    @Override // X.InterfaceC1354280lEl
    public final void hS0(boolean z) {
        this.q = z;
        if (z) {
            Yk1();
        }
    }

    @Override // X.InterfaceC1354280lEl
    public final void sM0(List<InfoStickerEffect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (isDestroyed()) {
            return;
        }
        this.p.addAll(effects);
        if (!this.s) {
            C0H1V.LIZJ(this.a);
            C0H1V.LJ(this.u);
            this.s = true;
        }
        Yk1();
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0lEk] */
    public C1354260lEj(Context context, final Scene lifecycleOwner, final InterfaceC1354200lEd stickerRepository, InterfaceC1354150lEY stickerProviderRepository, InfoStickerSearchListViewModel innerSearchListViewModel, InfoStickerListNewViewModel infoStickerListNewViewModel, Function1 function1, int i) {
        C1354190lEc c1354190lEc;
        BaseInfoStickerListViewModel<InfoStickerEffect> baseInfoStickerListViewModel;
        C1354190lEc c1354190lEc2;
        InfoStickerProviderListViewModel infoStickerProviderListViewModel;
        InfoStickerProviderListViewModel infoStickerProviderListViewModel2;
        InfoStickerSearchListViewModel infoStickerSearchListViewModel;
        InfoStickerListMetaNewViewModel infoStickerListMetaNewViewModel;
        Function1 aLambdaS502S0200000_29 = function1;
        if ((i & 64) != 0) {
            c1354190lEc = new C1354190lEc(lifecycleOwner, stickerRepository);
        } else {
            c1354190lEc = null;
        }
        if ((i & 128) != 0) {
            baseInfoStickerListViewModel = new BaseInfoStickerListViewModel<InfoStickerEffect>(lifecycleOwner, stickerRepository) { // from class: X.0lEa
                public final InterfaceC1354200lEd e;
                public C1354750lFW f;
                public ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> g;

                @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner2, event);
                }

                @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
                public final Single<List<InfoStickerEffect>> Yk1() {
                    InterfaceC1354200lEd interfaceC1354200lEd = this.e;
                    C1354750lFW c1354750lFW = this.f;
                    if (c1354750lFW != null) {
                        ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> iCukaieRawDataFixedIteratorLIZIZ = interfaceC1354200lEd.LIZIZ(c1354750lFW);
                        this.g = iCukaieRawDataFixedIteratorLIZIZ;
                        return iCukaieRawDataFixedIteratorLIZIZ.next();
                    }
                    "ListMeta not fetched yet".toString();
                    throw new IllegalArgumentException("ListMeta not fetched yet");
                }

                @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel
                public final Single<List<InfoStickerEffect>> Zk1() {
                    Single<List<InfoStickerEffect>> next;
                    ICukaieRawDataFixedIterator<InfoStickerEffect, CategoryEffectModel> iCukaieRawDataFixedIterator = this.g;
                    if (iCukaieRawDataFixedIterator == null || (next = iCukaieRawDataFixedIterator.next()) == null) {
                        Single<List<InfoStickerEffect>> singleError = Single.error(new IllegalStateException("Illegal method invoke order, should request data before request more."));
                        Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
                        return singleError;
                    }
                    return next;
                }

                @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListViewModel, X.InterfaceC1354430lF0
                public final void Ww0(AbstractC1354770lFY meta) {
                    Intrinsics.checkNotNullParameter(meta, "meta");
                    if (meta instanceof C1354750lFW) {
                        this.f = (C1354750lFW) meta;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(lifecycleOwner);
                    Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
                    Intrinsics.checkNotNullParameter(stickerRepository, "repository");
                    this.e = stickerRepository;
                }
            };
        } else {
            baseInfoStickerListViewModel = null;
        }
        if ((i & 256) != 0) {
            c1354190lEc2 = new C1354190lEc(lifecycleOwner, stickerRepository);
        } else {
            c1354190lEc2 = null;
        }
        if ((i & 512) != 0) {
            infoStickerProviderListViewModel = new InfoStickerProviderListViewModel(lifecycleOwner, stickerProviderRepository);
        } else {
            infoStickerProviderListViewModel = null;
        }
        if ((i & 1024) != 0 && (infoStickerProviderListViewModel instanceof InterfaceC1359130lMa)) {
            infoStickerProviderListViewModel2 = infoStickerProviderListViewModel;
        } else {
            infoStickerProviderListViewModel2 = null;
        }
        if ((i & 2048) != 0) {
            infoStickerSearchListViewModel = innerSearchListViewModel;
        } else {
            infoStickerSearchListViewModel = null;
        }
        if ((i & 4096) != 0) {
            infoStickerListMetaNewViewModel = new InfoStickerListMetaNewViewModel(lifecycleOwner, stickerRepository);
        } else {
            infoStickerListMetaNewViewModel = null;
        }
        aLambdaS502S0200000_29 = (i & 8192) != 0 ? new ALambdaS502S0200000_29(lifecycleOwner, stickerRepository, 186) : aLambdaS502S0200000_29;
        ALambdaS554S0200000_29 aLambdaS554S0200000_29 = (i & 16384) != 0 ? new ALambdaS554S0200000_29(lifecycleOwner, stickerRepository, 137) : null;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerRepository, "stickerRepository");
        Intrinsics.checkNotNullParameter(stickerProviderRepository, "stickerProviderRepository");
        Intrinsics.checkNotNullParameter(innerSearchListViewModel, "innerSearchListViewModel");
        super(lifecycleOwner);
        this.a = context;
        this.b = lifecycleOwner;
        this.c = stickerRepository;
        this.d = stickerProviderRepository;
        this.e = innerSearchListViewModel;
        this.f = infoStickerListNewViewModel;
        this.g = c1354190lEc;
        this.h = baseInfoStickerListViewModel;
        this.i = c1354190lEc2;
        this.j = infoStickerProviderListViewModel;
        this.k = infoStickerProviderListViewModel2;
        this.l = infoStickerSearchListViewModel;
        this.f3263m = infoStickerListMetaNewViewModel;
        this.n = aLambdaS502S0200000_29;
        this.o = aLambdaS554S0200000_29;
        if (infoStickerListMetaNewViewModel != null) {
            infoStickerListMetaNewViewModel.d.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 262));
        }
        this.p = new LinkedBlockingQueue<>();
        this.f3264t = new CompositeDisposable();
        this.u = new C0H1W() { // from class: X.0lEk
            @Override // X.C0H1W
            public final void LIZ() {
            }

            @Override // X.C0H1W
            public final void LIZIZ() {
                if (NetUtils.LIZLLL(this.LIZ.a)) {
                    this.LIZ.Yk1();
                }
            }
        };
    }
}
