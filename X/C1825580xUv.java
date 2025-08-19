package X;

import Y.AObjectS173S0100000_36;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825580xUv extends StickerAdapter<GenericEffectPanelModel> {
    public final FragmentActivity g;
    public final LifecycleOwner h;
    public final IGenericEffectDataManager i;
    public final GenericEffectPanelActions j;
    public final C1825290xUS k;
    public final MutableLiveData<SearchPropMobEvent> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<String> f3779m;
    public String n;
    public String o;
    public String p;
    public final HashSet<String> q;
    public InterfaceC1826760xWp r;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLIL(BaseStickerViewHolder<GenericEffectPanelModel> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        BaseStickerViewHolder.enableItemTouchScale$default(holder, this.k.LJII.LJIILL, 0.0f, 2, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, 479));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((BaseStickerViewHolder) viewHolder, i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    /* renamed from: LLLLLIL */
    public final void onBindViewHolder(BaseStickerViewHolder<GenericEffectPanelModel> holder, int i) {
        String effectId;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, i);
        GenericEffectPanelModel item = getItem(i);
        if (item != null && i > 0 && (effectId = item.getEffectId()) != null && effectId.length() != 0 && !CollectionsKt___CollectionsKt.contains(this.q, item.getEffectId())) {
            if (Intrinsics.areEqual(this.f3779m.invoke(), ProfileManager.VERSION) && i > 5) {
                return;
            }
            this.q.add(effectId);
            this.l.setValue(new SearchPropMobEvent.GenericEffectShow(this.n, this.o, this.f3779m.invoke(), item, i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1825580xUv(FragmentActivity activity, LifecycleOwner lifecycleOwner, IGenericEffectDataManager stickerDataManager, GenericEffectPanelActions uiActions, InterfaceC1825430xUg listViewModel, C1825290xUS listViewConfigure, MutableLiveData searchPropMobEvent, Function0 panelUnfold) {
        boolean z;
        super(listViewModel, listViewConfigure);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(uiActions, "uiActions");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(searchPropMobEvent, "searchPropMobEvent");
        Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
        this.g = activity;
        this.h = lifecycleOwner;
        this.i = stickerDataManager;
        this.j = uiActions;
        this.k = listViewConfigure;
        this.l = searchPropMobEvent;
        this.f3779m = panelUnfold;
        this.n = "search";
        this.o = "0";
        this.p = "";
        this.q = new HashSet<>();
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZJ() && (activity instanceof C0R65) && ((C0R65) activity).LJJJJZI()) {
            z = true;
        } else {
            z = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z);
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(lifecycleOwner);
        }
        if (!singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(activity);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            LifecycleOwner lifecycleOwner2 = (LifecycleOwner) value;
            this.e = -1;
            stickerDataManager.stickerChanges().LIZ().observe(lifecycleOwner2, new AObjectS173S0100000_36(this, 80));
            MutableLiveData mutableLiveDataLJIIJ = stickerDataManager.stickerChanges().LJIIJ();
            if (mutableLiveDataLJIIJ != null) {
                mutableLiveDataLJIIJ.observe(lifecycleOwner2, new AObjectS173S0100000_36(this, 81));
            }
            listViewModel.ax().observe(lifecycleOwner2, new AObjectS173S0100000_36(this, 82));
            return;
        }
        "single_creation , singleCreationEditPublishMerge call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationEditPublishMerge call value is null !!!");
    }
}
