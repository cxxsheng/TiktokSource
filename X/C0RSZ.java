package X;

import Y.AObjectS154S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSZ, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RSZ extends HumbleViewModel implements InterfaceC700250RSa {
    public final LifecycleOwner a;
    public final InterfaceC700130RRo b;
    public final InterfaceC700260RSb c;
    public long d;
    public int e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData g;
    public final MutableLiveData<CommonUiState> h;
    public final MutableLiveData i;
    public final MutableLiveData<List<EffectCategoryModel>> j;
    public final MediatorLiveData k;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC700250RSa
    public final MutableLiveData Ef() {
        return this.g;
    }

    @Override // X.InterfaceC700250RSa
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.i;
    }

    @Override // X.InterfaceC700250RSa
    public final int Oa() {
        return this.e;
    }

    @Override // X.InterfaceC700250RSa
    public final MediatorLiveData getCategoryList() {
        return this.k;
    }

    @Override // X.InterfaceC700250RSa
    public final void g3() {
        this.d = System.currentTimeMillis();
        this.b.LJJIJIIJIL().LJIIIZ().LJIJ(true, true, null, this.b.getConfigure().LJII, null, false).observe(this.a, new AObjectS154S0100000_16(this, 22));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1() {
        /*
            r5 = this;
            X.0RRo r0 = r5.b
            com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository r0 = r0.LJJIJIIJIL()
            X.0G6E r0 = r0.LJIIIZ()
            java.util.List r2 = X.C414600G7j.LIZIZ(r0)
            boolean r0 = r2 instanceof java.util.Collection
            r4 = 0
            if (r0 == 0) goto L70
            r0 = r2
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L70
        L1c:
            X.0RRo r0 = r5.b
            X.0G77 r0 = r0.getConfigure()
            java.lang.String r1 = r0.LJFF
            if (r1 == 0) goto L3b
            X.0RRo r0 = r5.b
            int r0 = X.C701110RVi.LIZ(r0, r1)
            r5.e = r0
        L2e:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r5.f
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L35:
            androidx.lifecycle.MutableLiveData<java.util.List<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel>> r0 = r5.j
            r0.setValue(r2)
            return
        L3b:
            X.0RRo r0 = r5.b
            com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository r0 = r0.LJJIJIIJIL()
            X.0G6E r0 = r0.LJIIIZ()
            java.util.List r3 = X.C414600G7j.LIZIZ(r0)
            int r1 = r3.size()
            X.0RRo r0 = r5.b
            int r0 = r0.LJIIL()
            if (r0 < 0) goto L60
            if (r0 >= r1) goto L60
            X.0RRo r0 = r5.b
            int r4 = r0.LJIIL()
        L5d:
            r5.e = r4
            goto L2e
        L60:
            X.0RRo r0 = r5.b
            int r1 = X.C701110RVi.LIZJ(r0)
            if (r1 < 0) goto L5d
            int r0 = r3.size()
            if (r1 >= r0) goto L5d
            r4 = r1
            goto L5d
        L70:
            java.util.Iterator r1 = r2.iterator()
        L74:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1c
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel r0 = (com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel) r0
            java.lang.String r0 = r0.getKey()
            if (r0 == 0) goto L8c
            int r0 = r0.length()
            if (r0 != 0) goto L74
        L8c:
            X.0RRo r0 = r5.b
            X.0G77 r0 = r0.getConfigure()
            java.lang.String r1 = r0.LJFF
            if (r1 == 0) goto L9f
            X.0RRo r0 = r5.b
            int r0 = X.C701110RVi.LIZ(r0, r1)
            r5.e = r0
            goto L35
        L9f:
            X.0RRo r0 = r5.b
            int r0 = X.C701110RVi.LIZJ(r0)
            r5.e = r0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RSZ.Yk1():void");
    }

    public void wf0(StickerPanelInfoFetcherRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        IStickerRepository.DefaultImpls.fetchPanelInfo$default(this.b.LJJIJIIJIL(), request, null, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RSZ(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC700260RSb monitor) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.a = lifecycleOwner;
        this.b = stickerDataManager;
        this.c = monitor;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.g = mutableLiveData;
        MutableLiveData<CommonUiState> mutableLiveData2 = new MutableLiveData<>();
        this.h = mutableLiveData2;
        this.i = mutableLiveData2;
        MutableLiveData<List<EffectCategoryModel>> mutableLiveData3 = new MutableLiveData<>();
        this.j = mutableLiveData3;
        this.k = C23624097j.LIZ(mutableLiveData3);
        C2314321Fbf.LIZIZ.LJ().LIZ();
        Yk1();
    }
}
