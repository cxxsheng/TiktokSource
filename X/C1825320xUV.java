package X;

import Y.AObjectS154S0100000_16;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825320xUV extends AbstractSearchViewContainer<Effect> {
    public final InterfaceC700130RRo H0;
    public final FragmentActivity V;
    public final LifecycleOwner W;

    /* renamed from: X, reason: collision with root package name */
    public final C0RSW f3776X;

    /* renamed from: Y, reason: collision with root package name */
    public final InterfaceC1825450xUi f3777Y;
    public final Function0<Unit> Z;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final boolean LJJIIZI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final void LJIL() {
        this.H0.stickerChanges().LIZ().observe(this.W, new AObjectS154S0100000_16(this, 21));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final List<Pair<String, Long>> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(this.H0.getConfigure().LIZ, "teen-mode-default")) {
            arrayList.add(new Pair(LJI().getResources().getString(R.string.__res_0x7f118a49), 0L));
            arrayList.add(new Pair(LJI().getResources().getString(R.string.__res_0x7f118a4a), 0L));
            return arrayList;
        }
        arrayList.add(new Pair(LJI().getResources().getString(R.string.__res_0x7f11860f), 0L));
        arrayList.add(new Pair(LJI().getResources().getString(R.string.__res_0x7f118610), 0L));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final StickerAdapter LJIIIIZZ(AbstractSearchViewContainer$initRecyclerView$stickerLayoutManager$1 layoutManager) {
        SearchStickerAdapter searchStickerAdapter;
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        C1818720xJr c1818720xJr = this.g.LJIILIIL;
        if (c1818720xJr.LIZ) {
            searchStickerAdapter = c1818720xJr.LIZJ;
            Intrinsics.checkNotNull(searchStickerAdapter);
        } else {
            FragmentActivity fragmentActivity = this.V;
            LifecycleOwner lifecycleOwner = this.W;
            InterfaceC700130RRo interfaceC700130RRo = this.H0;
            C0RSW c0rsw = this.f3776X;
            searchStickerAdapter = new SearchStickerAdapter(fragmentActivity, lifecycleOwner, interfaceC700130RRo, c0rsw.LJ, this.f3777Y, c0rsw.LJFF, this.C, new ALambdaS867S0100000_36(this, 880));
        }
        StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
        IStickerMob iStickerMob = this.f3776X.LIZJ;
        InterfaceC700130RRo interfaceC700130RRo2 = this.H0;
        stickerIconLoadListener.getClass();
        searchStickerAdapter.r = StickerIconLoadListener.LIZ(layoutManager, "", "", iStickerMob, interfaceC700130RRo2);
        return searchStickerAdapter;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final void LJJIFFI(C1825330xUW<Effect> data) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(data, "data");
        StickerAdapter<Effect> stickerAdapterLJIIJJI = LJIIJJI();
        Intrinsics.checkNotNull(stickerAdapterLJIIJJI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.view.internal.search.SearchStickerAdapter");
        SearchStickerAdapter searchStickerAdapter = (SearchStickerAdapter) stickerAdapterLJIIJJI;
        searchStickerAdapter.getClass();
        if (data.LIZ) {
            str = "recommend";
        } else {
            str = "search";
        }
        searchStickerAdapter.n = str;
        searchStickerAdapter.o = data.LIZJ;
        searchStickerAdapter.p = data.LIZLLL;
        for (Effect effect : data.LIZIZ) {
            if (data.LIZ) {
                str2 = "prop_recommend";
            } else {
                str2 = "prop_search";
            }
            effect.setSearchType(str2);
        }
        searchStickerAdapter.setData(data.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer
    public final void LJJIIJZLJL(String keyword, boolean z, boolean z2, boolean z3, boolean z4) {
        String effectId;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC1825450xUi interfaceC1825450xUi = this.f3777Y;
        String str = this.H0.getConfigure().LIZ;
        Pair[] pairArr = new Pair[1];
        Effect currentEffect = this.H0.getCurrentEffect();
        if (currentEffect == null || (effectId = currentEffect.getEffectId()) == null) {
            effectId = "";
        }
        pairArr[0] = TuplesKt.to("effect_id", effectId);
        interfaceC1825450xUi.Jw0(new C0G6P(str, keyword, MapsKt__MapsKt.mutableMapOf(pairArr), z, z2, z3, z4));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1825320xUV(FragmentActivity activity, LifecycleOwner lifecycleOwner, View contentView, C0RSW requiredDependency, InterfaceC1825450xUi searchListViewModel, int i, int i2, C1826370xWC stickerViewConfigure, Function0<Unit> function0) {
        super(activity, lifecycleOwner, contentView, searchListViewModel, i, i2, stickerViewConfigure, function0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(searchListViewModel, "searchListViewModel");
        Intrinsics.checkNotNullParameter(stickerViewConfigure, "stickerViewConfigure");
        this.V = activity;
        this.W = lifecycleOwner;
        this.f3776X = requiredDependency;
        this.f3777Y = searchListViewModel;
        this.Z = function0;
        this.H0 = requiredDependency.LIZ;
        LJIJ();
        LJIILL();
        LJIILIIL();
        LJIILJJIL();
        LJIIZILJ();
        LJIILLIIL();
    }
}
