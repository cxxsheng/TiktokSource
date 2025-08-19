package X;

import Y.AObjectS173S0100000_36;
import Y.ASListenerS24S0100000_36;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.gamora.recorder.sticker.page.LoadingStickerModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825180xUH extends StickerCategoryFragment {
    public static final /* synthetic */ int B = 0;
    public boolean A;
    public boolean z;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/gamora/recorder/sticker/page/CategoryEffectPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CategoryEffectPageFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final InterfaceC1825220xUL<Effect> HV() {
        final InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        final InterfaceC691960QyN clickController = getClickController();
        final InterfaceC708930Rke tagHandler = getTagHandler();
        final boolean z = getRequiredDependency().LJFF.LJIILIIL;
        return new C707800Rip(this, stickerDataManager, clickController, tagHandler, z) { // from class: X.0Riq
            public String p;
            public int q;
            public int r;
            public int s;

            /* renamed from: t, reason: collision with root package name */
            public boolean f2095t;
            public int u;

            @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
            public final InterfaceC709010Rkm<Effect> Zk1() {
                return new C03UP();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C707800Rip
            public final void bl1(List<? extends Effect> effectList) {
                Intrinsics.checkNotNullParameter(effectList, "effectList");
                ((InterfaceC709010Rkm) this.l.getValue()).LIZ(this.u, effectList);
                getListDataInternal().setValue(effectList);
                this.u += effectList.size();
            }

            @Override // X.C707800Rip, X.InterfaceC1825220xUL
            public final void loadData(String categoryKey) {
                int iNextFetchCount;
                Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
                if (StringsKt__StringsKt.isBlank(categoryKey) || this.f2095t) {
                    return;
                }
                this.f2095t = true;
                this.p = categoryKey;
                if (this.q == 0) {
                    iNextFetchCount = CategoryEffectFetchByPageExperiment.firstFetchCount();
                } else {
                    iNextFetchCount = CategoryEffectFetchByPageExperiment.nextFetchCount();
                }
                LiveData<LiveDataWrapper<CategoryEffectModel>> liveDataLIZIZ = getStickerDataManager().LJJIJIIJIL().LJIIIZ().LIZIZ(true, false, this.p, this.q, this.r, this.s, iNextFetchCount, null);
                liveDataLIZIZ.removeObserver(this.o);
                liveDataLIZIZ.observe(getLifecycleOwner(), this.o);
            }

            @Override // X.C707800Rip
            public final void handleLoadResult(LiveDataWrapper<CategoryEffectModel> wrapper) {
                List<Effect> effects;
                int cursor;
                int sortingPosition;
                boolean hasMore;
                LoadingStickerModel loadingStickerModel;
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                LiveDataWrapper.STATUS status = wrapper.LIZIZ;
                if (status != null) {
                    int i = C414290G6e.LIZ[status.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                CategoryEffectModel categoryEffectModel = wrapper.LIZ;
                                ArrayList arrayList = null;
                                if (categoryEffectModel != null) {
                                    effects = categoryEffectModel.getEffects();
                                } else {
                                    effects = null;
                                }
                                if (this.n) {
                                    if (effects != null) {
                                        arrayList = new ArrayList();
                                        for (Object obj : effects) {
                                            if (!((Effect) obj).isBusiness()) {
                                                arrayList.add(obj);
                                            }
                                        }
                                    }
                                    effects = arrayList;
                                }
                                if (wrapper.LJ) {
                                    this.q = 0;
                                    this.u = 0;
                                    this.h.setValue(Unit.INSTANCE);
                                }
                                this.q++;
                                if (categoryEffectModel != null) {
                                    cursor = categoryEffectModel.getCursor();
                                } else {
                                    cursor = 0;
                                }
                                this.r = cursor;
                                if (categoryEffectModel != null) {
                                    sortingPosition = categoryEffectModel.getSortingPosition();
                                } else {
                                    sortingPosition = 0;
                                }
                                this.s = sortingPosition;
                                if (effects != null && !effects.isEmpty()) {
                                    bl1(effects);
                                }
                                if (categoryEffectModel != null) {
                                    hasMore = categoryEffectModel.getHasMore();
                                } else {
                                    hasMore = false;
                                }
                                this.f.setValue(Boolean.valueOf(hasMore));
                                this.i.setValue(CommonUiState.NONE);
                                if (categoryEffectModel != null && categoryEffectModel.getHasMore()) {
                                    loadingStickerModel = new LoadingStickerModel();
                                    loadingStickerModel.setStatus(LiveDataWrapper.STATUS.LOADING);
                                } else {
                                    loadingStickerModel = new LoadingStickerModel();
                                    loadingStickerModel.setStatus(LiveDataWrapper.STATUS.SUCCESS);
                                    loadingStickerModel.setTextRes(Integer.valueOf(R.string.__res_0x7f113069));
                                }
                                this.g.setValue(loadingStickerModel);
                                this.f2095t = false;
                                return;
                            }
                            return;
                        }
                        if (this.q == 0) {
                            this.i.setValue(CommonUiState.ERROR);
                            LoadingStickerModel loadingStickerModel2 = new LoadingStickerModel();
                            loadingStickerModel2.setStatus(LiveDataWrapper.STATUS.INIT);
                            this.g.setValue(loadingStickerModel2);
                        } else {
                            this.i.setValue(CommonUiState.NONE);
                            LoadingStickerModel loadingStickerModel3 = new LoadingStickerModel();
                            loadingStickerModel3.setStatus(LiveDataWrapper.STATUS.ERROR);
                            loadingStickerModel3.setTextRes(Integer.valueOf(R.string.__res_0x7f11306a));
                            this.g.setValue(loadingStickerModel3);
                        }
                        this.f2095t = false;
                        return;
                    }
                    if (this.q == 0) {
                        this.i.setValue(CommonUiState.LOADING);
                        LoadingStickerModel loadingStickerModel4 = new LoadingStickerModel();
                        loadingStickerModel4.setStatus(LiveDataWrapper.STATUS.INIT);
                        this.g.setValue(loadingStickerModel4);
                        return;
                    }
                    this.i.setValue(CommonUiState.NONE);
                    LoadingStickerModel loadingStickerModel5 = new LoadingStickerModel();
                    loadingStickerModel5.setStatus(LiveDataWrapper.STATUS.LOADING);
                    this.g.setValue(loadingStickerModel5);
                }
            }

            @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
            public final List<Effect> Yk1(C709000Rkl<Effect> request, int i) {
                List listFilterNotNull;
                Intrinsics.checkNotNullParameter(request, "request");
                int i2 = request.LIZIZ;
                int i3 = request.LIZJ;
                C0G6E c0g6eLJIIIZ = getStickerDataManager().LJJIJIIJIL().LJIIIZ();
                List<EffectCategoryModel> listLIZIZ = C414600G7j.LIZIZ(c0g6eLJIIIZ);
                if (i3 > 0 && listLIZIZ.size() > i3) {
                    List<CategoryEffectModel> listLJIILJJIL = c0g6eLJIIIZ.LJIILJJIL(listLIZIZ.get(i3).getKey());
                    if (listLJIILJJIL != null && (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(listLJIILJJIL)) != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator it = listFilterNotNull.iterator();
                        while (it.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((CategoryEffectModel) it.next()).getEffects());
                        }
                        if (arrayList != null && !arrayList.isEmpty()) {
                            if (i == 1) {
                                return CollectionsKt__CollectionsJVMKt.listOf(C701110RVi.LIZIZ(getStickerDataManager(), arrayList, i2));
                            }
                            return C701110RVi.LIZLLL(getStickerDataManager(), arrayList, i2, i);
                        }
                    }
                    return CollectionsKt__CollectionsKt.emptyList();
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, stickerDataManager, clickController, tagHandler, null, z, 16);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                Intrinsics.checkNotNullParameter(clickController, "clickController");
                Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
                this.p = "";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final CategoryStickerAdapter IV() {
        final InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        final InterfaceC708930Rke tagHandler = getTagHandler();
        final InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
        final C1825290xUS c1825290xUS = getRequiredDependency().LJFF;
        final InterfaceC700110RRm interfaceC700110RRm = getOptionalDependency().LIZJ;
        getOptionalDependency().getClass();
        final C1825260xUP optionalDependency = getOptionalDependency();
        final EffectCategoryModel curEffectCategory = getCurEffectCategory();
        final int position = getPosition();
        return new CategoryStickerAdapter(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, optionalDependency, curEffectCategory, position) { // from class: X.0xTu
            /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.effectmanager.effect.model.Effect] */
            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
            public final Effect getItem(int i) {
                if (i == getItemCount() - 1) {
                    return this.f;
                }
                return super.getItem(i);
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
            public final BaseStickerViewHolder<Effect> LLLLLJIL(ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e21, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new BaseStickerViewHolder<Effect>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Rir
                    public final View a;
                    public final View b;
                    public final TextView c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_t_res_0x7f0a5325);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.l_v);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    }

                    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
                    public final void bindDataActual(Effect effect, int i) {
                        Effect data = effect;
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (data instanceof LoadingStickerModel) {
                            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            LoadingStickerModel loadingStickerModel = (LoadingStickerModel) data;
                            Integer textRes = loadingStickerModel.getTextRes();
                            if (textRes != null) {
                                this.c.setText(this.a.getContext().getText(textRes.intValue()));
                            }
                            LiveDataWrapper.STATUS status = loadingStickerModel.getStatus();
                            LiveDataWrapper.STATUS status2 = LiveDataWrapper.STATUS.LOADING;
                            if (status != status2 && loadingStickerModel.getStatus() != LiveDataWrapper.STATUS.ERROR) {
                                marginLayoutParams.width = 0;
                                marginLayoutParams.height = 0;
                                marginLayoutParams.bottomMargin = 0;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                                this.c.setVisibility(8);
                                this.b.setVisibility(8);
                                return;
                            }
                            marginLayoutParams.width = -1;
                            marginLayoutParams.height = C427150GiE.LIZ(56.0d);
                            marginLayoutParams.bottomMargin = C427150GiE.LIZ(75.0d);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                            if (loadingStickerModel.getStatus() == status2) {
                                this.c.setVisibility(8);
                                this.b.setVisibility(0);
                            } else {
                                this.c.setVisibility(0);
                                this.b.setVisibility(8);
                            }
                        }
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, optionalDependency, curEffectCategory, position);
                Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
                Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
                Intrinsics.checkNotNullParameter(c1825290xUS, "listViewConfigure");
                Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final void CV() {
        getListViewModel().getListData().observe(this, new AObjectS173S0100000_36(this, 118));
        getListViewModel().AC().observe(this, new AObjectS173S0100000_36(this, 119));
        getListViewModel().ji1().observe(this, new AObjectS173S0100000_36(this, 120));
        getListViewModel().Y40().observe(this, new AObjectS173S0100000_36(this, BuildConfig.VERSION_CODE));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        getRecyclerView().addOnScrollListener(new ASListenerS24S0100000_36(this, 11));
    }
}
