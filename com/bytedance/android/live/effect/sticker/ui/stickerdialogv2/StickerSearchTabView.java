package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import X.AbstractC1432490nGu;
import X.AbstractC1432720nHH;
import X.C0XNL;
import X.C1304104wm;
import X.C1431410nFA;
import X.C1431860nFt;
import X.C1432260nGX;
import X.C1432400nGl;
import X.C1432410nGm;
import X.C1432570nH2;
import X.C1432580nH3;
import X.C1432590nH4;
import X.C1432600nH5;
import X.C1432840nHT;
import X.C1434660nKP;
import X.C1621630sBy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.RecommendKeywordView;
import com.bytedance.android.live.effect.sticker.ui.StickerSearchBox;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerBaseViewModelKt;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerSearchViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.widget.FlowLayout;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.SearchEffectModel;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS158S1200000_30;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class StickerSearchTabView extends AbstractC1432490nGu {
    public final WeakReference<LifecycleOwner> d;
    public final String e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    public final String getPanel() {
        return this.e;
    }

    private final TextView getEmptySearchResultTextView() {
        return (TextView) this.g.getValue();
    }

    private final FlowLayout getRecommendKeywordContainer() {
        return (FlowLayout) this.i.getValue();
    }

    private final TextView getSearchRecommendTextView() {
        return (TextView) this.h.getValue();
    }

    public final LoadingStatusView getLoading() {
        return (LoadingStatusView) this.j.getValue();
    }

    public final LiveStickerDialogListAdapter getSearchAdapter() {
        return (LiveStickerDialogListAdapter) this.l.getValue();
    }

    public final StickerSearchBox getSearchBox() {
        return (StickerSearchBox) this.k.getValue();
    }

    public final StickerSearchViewModel getSearchViewModel() {
        return (StickerSearchViewModel) C1431410nFA.LIZ(getScene(), StickerSearchViewModel.class);
    }

    public final RecyclerView getStickerRecyclerView() {
        return (RecyclerView) this.f.getValue();
    }

    @Override // X.AbstractC1432490nGu
    public final void E1() {
        C1432400nGl c1432400nGl;
        StickerDialogUIViewModel uiViewModel;
        D1(getLoading(), new ACListenerS40S0100000_2(this, 339));
        RecyclerView stickerRecyclerView = getStickerRecyclerView();
        if (stickerRecyclerView != null) {
            stickerRecyclerView.setAdapter(getSearchAdapter());
        }
        RecyclerView stickerRecyclerView2 = getStickerRecyclerView();
        if (stickerRecyclerView2 != null) {
            stickerRecyclerView2.setLayoutManager(new SSGridLayoutManager(getContext(), 5, 1));
        }
        FlowLayout recommendKeywordContainer = getRecommendKeywordContainer();
        if (recommendKeywordContainer != null) {
            recommendKeywordContainer.setItemSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
            recommendKeywordContainer.setLineSpacing(UtilityKotlinExtentionsKt.LJIIJ(12));
        }
        StickerSearchBox searchBox = getSearchBox();
        if (searchBox != null) {
            searchBox.H1(false);
            searchBox.E1(false);
            searchBox.setOnChangeListener(new C1432840nHT() { // from class: X.0nGv
                @Override // X.InterfaceC1280804t1
                public final void LIZJ(String newContent, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(newContent, "newContent");
                }

                @Override // X.C1432840nHT, X.InterfaceC1280804t1
                public final void LIZIZ() {
                    InterfaceC1616790s4A interfaceC1616790s4A;
                    StickerSearchViewModel searchViewModel = this.LIZ.getSearchViewModel();
                    if (searchViewModel != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) searchViewModel.k.LIZ(searchViewModel, StickerSearchViewModel.f5791m[2])) != null) {
                        interfaceC1616790s4A.LIZ(Unit.INSTANCE);
                    }
                }

                @Override // X.C1432840nHT, X.InterfaceC1280804t1
                public final void LIZLLL() {
                    InterfaceC1616790s4A interfaceC1616790s4A;
                    StickerSearchViewModel searchViewModel = this.LIZ.getSearchViewModel();
                    if (searchViewModel != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) searchViewModel.j.LIZ(searchViewModel, StickerSearchViewModel.f5791m[1])) != null) {
                        interfaceC1616790s4A.LIZ(Unit.INSTANCE);
                    }
                }

                @Override // X.C1432840nHT, X.InterfaceC1280804t1
                public final void LJ() {
                    InterfaceC1616790s4A interfaceC1616790s4A;
                    StickerSearchViewModel searchViewModel = this.LIZ.getSearchViewModel();
                    if (searchViewModel != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) searchViewModel.i.LIZ(searchViewModel, StickerSearchViewModel.f5791m[0])) != null) {
                        interfaceC1616790s4A.LIZ(Unit.INSTANCE);
                    }
                }
            });
        }
        StickerDialogUIViewModel uiViewModel2 = getUiViewModel();
        if (uiViewModel2 != null && (c1432400nGl = uiViewModel2.h) != null && Intrinsics.areEqual(c1432400nGl.LIZJ, LiveStickerDialog.Companion.SpecialTabType.SEARCH.getTabKey()) && (uiViewModel = getUiViewModel()) != null && !uiViewModel.f5790t) {
            StickerDialogUIViewModel uiViewModel3 = getUiViewModel();
            if (uiViewModel3 != null) {
                uiViewModel3.f5790t = true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1432400nGl.LJIIJ = jCurrentTimeMillis;
            c1432400nGl.LJIIJJI = jCurrentTimeMillis;
            c1432400nGl.LJIIL = jCurrentTimeMillis;
            C1432260nGX.LJIILL("0", c1432400nGl, getScene().getPage());
        }
    }

    @Override // X.AbstractC1432490nGu
    public final void I1() {
        MutableLiveData<StickerSearchViewModel.SearchStatus> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        MutableLiveData<AbstractC1432720nHH<SearchEffectModel, C1432580nH3>> mutableLiveData3;
        MutableLiveData<Sticker> mutableLiveData4;
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ADl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<Sticker> interfaceC1616790s4ACl1;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt interfaceC1162204Zt;
        Disposable disposableLIZ;
        super.I1();
        StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
        if (stickerDataViewModel != null && (interfaceC1162204Zt = (InterfaceC1162204Zt) stickerDataViewModel.f5787m.LIZ(stickerDataViewModel, StickerDataViewModel.v[0])) != null && (disposableLIZ = StickerBaseViewModelKt.LIZ(interfaceC1162204Zt, new ALambdaS914S0100000_30(this, 838))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, getCompositeDisposable());
        }
        StickerDialogUIViewModel uiViewModel = getUiViewModel();
        if (uiViewModel != null && (interfaceC1616790s4ACl1 = uiViewModel.cl1()) != null && (publishSubjectOnEvent2 = interfaceC1616790s4ACl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 839), 367))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, getCompositeDisposable());
        }
        StickerDialogUIViewModel uiViewModel2 = getUiViewModel();
        if (uiViewModel2 != null && (interfaceC1616790s4ADl1 = uiViewModel2.dl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ADl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 840), 367))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, getCompositeDisposable());
        }
        LifecycleOwner lifecycleOwner = this.d.get();
        if (lifecycleOwner != null) {
            StickerDialogUIViewModel uiViewModel3 = getUiViewModel();
            if (uiViewModel3 != null && (mutableLiveData4 = uiViewModel3.n) != null) {
                mutableLiveData4.observe(lifecycleOwner, new C1304104wm(new ALambdaS914S0100000_30(this, 841)));
            }
            StickerSearchViewModel searchViewModel = getSearchViewModel();
            if (searchViewModel != null && (mutableLiveData3 = searchViewModel.f) != null) {
                mutableLiveData3.observe(lifecycleOwner, new C1304104wm(new ALambdaS914S0100000_30(this, 842)));
            }
            StickerSearchViewModel searchViewModel2 = getSearchViewModel();
            if (searchViewModel2 != null && (mutableLiveData2 = searchViewModel2.g) != null) {
                mutableLiveData2.observe(lifecycleOwner, new C1304104wm(new ALambdaS914S0100000_30(this, 843)));
            }
            StickerSearchViewModel searchViewModel3 = getSearchViewModel();
            if (searchViewModel3 != null && (mutableLiveData = searchViewModel3.h) != null) {
                mutableLiveData.observe(lifecycleOwner, new C1304104wm(new ALambdaS914S0100000_30(this, 844)));
            }
        }
    }

    @Override // X.AbstractC1432490nGu, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerSearchTabView", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_StickerSearchTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void L1(C1432410nGm c1432410nGm) {
        StickerSearchBox searchBox;
        TextView emptySearchResultTextView = getEmptySearchResultTextView();
        String strLJJIII = c1432410nGm.LIZ;
        if (strLJJIII.length() == 0) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119620);
        }
        emptySearchResultTextView.setText(strLJJIII);
        String str = c1432410nGm.LIZJ;
        if (str.length() > 0 && (searchBox = getSearchBox()) != null) {
            searchBox.setSearchHint(str);
        }
        List<String> list = c1432410nGm.LIZIZ;
        LiveEffectScene scene = getScene();
        FlowLayout recommendKeywordContainer = getRecommendKeywordContainer();
        if (recommendKeywordContainer != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(recommendKeywordContainer);
        }
        for (String str2 : list) {
            if (getContext() != null && str2.length() > 0 && (!StringsKt__StringsKt.isBlank(str2))) {
                Context context = getContext();
                Intrinsics.checkNotNull(context);
                RecommendKeywordView recommendKeywordView = new RecommendKeywordView(context);
                recommendKeywordView.setKeyword(str2);
                recommendKeywordView.setOnClick(new ALambdaS158S1200000_30(this, str2, scene, 5));
                FlowLayout recommendKeywordContainer2 = getRecommendKeywordContainer();
                if (recommendKeywordContainer2 != null) {
                    recommendKeywordContainer2.addView(recommendKeywordView);
                }
            }
        }
    }

    public final void P1(String str) {
        boolean z;
        StickerSearchBox searchBox = getSearchBox();
        if (searchBox != null) {
            searchBox.D1(str);
        }
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            LoadingStatusView loading = getLoading();
            if (loading != null) {
                loading.LIZ();
            }
            TextView emptySearchResultTextView = getEmptySearchResultTextView();
            if (emptySearchResultTextView != null) {
                emptySearchResultTextView.setVisibility(8);
            }
            RecyclerView stickerRecyclerView = getStickerRecyclerView();
            if (stickerRecyclerView != null) {
                stickerRecyclerView.setVisibility(4);
            }
            TextView searchRecommendTextView = getSearchRecommendTextView();
            if (searchRecommendTextView != null) {
                searchRecommendTextView.setVisibility(0);
            }
            FlowLayout recommendKeywordContainer = getRecommendKeywordContainer();
            if (recommendKeywordContainer != null) {
                recommendKeywordContainer.setVisibility(0);
                return;
            }
            return;
        }
        TextView searchRecommendTextView2 = getSearchRecommendTextView();
        if (searchRecommendTextView2 != null) {
            searchRecommendTextView2.setVisibility(4);
        }
        FlowLayout recommendKeywordContainer2 = getRecommendKeywordContainer();
        if (recommendKeywordContainer2 == null) {
            return;
        }
        recommendKeywordContainer2.setVisibility(4);
    }

    public final void Q1(StickerSearchViewModel.SearchStatus searchStatus) {
        int i = C1432600nH5.LIZ[searchStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            RecyclerView stickerRecyclerView = getStickerRecyclerView();
            if (stickerRecyclerView != null) {
                stickerRecyclerView.setVisibility(4);
            }
            TextView emptySearchResultTextView = getEmptySearchResultTextView();
            if (emptySearchResultTextView != null) {
                emptySearchResultTextView.setVisibility(8);
            }
            LoadingStatusView loading = getLoading();
            if (loading != null) {
                loading.LIZLLL();
                return;
            }
            return;
        }
        getSearchAdapter().LLLLIL(CollectionsKt__CollectionsKt.emptyList());
        LoadingStatusView loading2 = getLoading();
        if (loading2 != null) {
            loading2.LIZ();
        }
        TextView emptySearchResultTextView2 = getEmptySearchResultTextView();
        if (emptySearchResultTextView2 != null) {
            emptySearchResultTextView2.setVisibility(8);
        }
        RecyclerView stickerRecyclerView2 = getStickerRecyclerView();
        if (stickerRecyclerView2 != null) {
            stickerRecyclerView2.setVisibility(4);
        }
        TextView searchRecommendTextView = getSearchRecommendTextView();
        if (searchRecommendTextView != null) {
            searchRecommendTextView.setVisibility(0);
        }
        FlowLayout recommendKeywordContainer = getRecommendKeywordContainer();
        if (recommendKeywordContainer != null) {
            recommendKeywordContainer.setVisibility(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T1(AbstractC1432720nHH<? extends SearchEffectModel, C1432580nH3> abstractC1432720nHH) {
        LoadingStatusView loading;
        boolean z;
        RecyclerView stickerRecyclerView = getStickerRecyclerView();
        if (stickerRecyclerView != null) {
            stickerRecyclerView.setAdapter(getSearchAdapter());
        }
        if (abstractC1432720nHH instanceof C1432570nH2) {
            LoadingStatusView loading2 = getLoading();
            if (loading2 != null) {
                loading2.LIZ();
            }
            C1432570nH2 c1432570nH2 = (C1432570nH2) abstractC1432720nHH;
            boolean zAreEqual = Intrinsics.areEqual(((SearchEffectModel) c1432570nH2.LIZ).getUse_hot(), Boolean.TRUE);
            C1432580nH3 c1432580nH3 = (C1432580nH3) c1432570nH2.LIZIZ;
            boolean z2 = true;
            if (c1432580nH3 != null) {
                z = c1432580nH3.LIZIZ;
            } else {
                z = true;
            }
            int i = 0;
            if (z || !zAreEqual) {
                z2 = false;
            }
            List<Effect> effectList = ((SearchEffectModel) c1432570nH2.LIZ).getEffectList();
            if (effectList == null) {
                effectList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effectList, 10));
            Iterator<T> it = effectList.iterator();
            while (it.hasNext()) {
                arrayList.add(C1434660nKP.LIZLLL((Effect) it.next(), this.e));
            }
            LiveStickerDialogListAdapter searchAdapter = getSearchAdapter();
            List<Sticker> listEmptyList = arrayList;
            if (z2) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            searchAdapter.LLLLIL(listEmptyList);
            if (z2) {
                RecyclerView stickerRecyclerView2 = getStickerRecyclerView();
                if (stickerRecyclerView2 != null) {
                    stickerRecyclerView2.setVisibility(4);
                }
                TextView searchRecommendTextView = getSearchRecommendTextView();
                if (searchRecommendTextView != null) {
                    searchRecommendTextView.setVisibility(0);
                }
                FlowLayout recommendKeywordContainer = getRecommendKeywordContainer();
                if (recommendKeywordContainer != null) {
                    recommendKeywordContainer.setVisibility(0);
                }
                TextView emptySearchResultTextView = getEmptySearchResultTextView();
                if (emptySearchResultTextView != null) {
                    emptySearchResultTextView.setVisibility(8);
                    return;
                }
                return;
            }
            RecyclerView stickerRecyclerView3 = getStickerRecyclerView();
            if (stickerRecyclerView3 != null) {
                stickerRecyclerView3.setVisibility(0);
            }
            TextView emptySearchResultTextView2 = getEmptySearchResultTextView();
            if (emptySearchResultTextView2 != null) {
                if (!zAreEqual) {
                    i = 8;
                }
                emptySearchResultTextView2.setVisibility(i);
                return;
            }
            return;
        }
        if ((abstractC1432720nHH instanceof C1432590nH4) && (loading = getLoading()) != null) {
            loading.LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerSearchTabView(Context mContext, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene, WeakReference lifecycleOwner) {
        super(mContext, R.layout.__res_0x7f0d3b37, type, scene);
        String panel = C1431860nFt.LIZJ;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.d = lifecycleOwner;
        this.e = panel;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 555));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 550));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 554));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 552));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 551));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 553));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS304S0300000_30(type, scene, this, 10));
    }
}
