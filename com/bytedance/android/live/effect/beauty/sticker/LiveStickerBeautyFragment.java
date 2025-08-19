package com.bytedance.android.live.effect.beauty.sticker;

import X.C04YA;
import X.C07IB;
import X.C1424680n4J;
import X.C1431820nFp;
import X.C1431860nFt;
import X.C1432030nGA;
import X.C1432190nGQ;
import X.C1435400nLb;
import X.InterfaceC1360980lPZ;
import X.InterfaceC1427960n9b;
import X.InterfaceC1432120nGJ;
import X.InterfaceC1436400nND;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS371S0200000_30;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.beauty.sticker.LiveStickerBeautyFragment;
import com.bytedance.android.live.effect.sticker.MultiAnchorEffectHelper;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveStickerBeautyFragment extends C04YA {
    public final LiveEffectContextFactoryDelegate$Type c;
    public final String d;
    public final String e;
    public final long f;
    public Map<Integer, View> g;
    public Sticker h;
    public final Lazy j;
    public final CompositeDisposable k;
    public MultiAnchorEffectHelper l;

    /* renamed from: m, reason: collision with root package name */
    public final C1431820nFp f5778m;
    public final C1432190nGQ n;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/effect/beauty/sticker/LiveStickerBeautyFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveStickerBeautyFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.g.clear();
    }

    public final C1432030nGA vV() {
        return (C1432030nGA) this.j.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (this.l != null) {
            MultiAnchorEffectHelper.LJIIJ = 0;
            MultiAnchorEffectHelper.LJIIIZ = false;
        }
        this.k.clear();
    }

    public final void uV() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(this.c).LIZIZ().LJIIJ().LIZIZ(this.d, this.n, false, false, false, false);
    }

    public final void wV() {
        long id;
        List<String> list = LiveEffectContext.LJII;
        this.h = (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(this.c).LIZ().getCurrentSticker(C1431860nFt.LIZJ));
        C1432030nGA c1432030nGAVV = vV();
        Sticker sticker = this.h;
        if (sticker != null) {
            id = sticker.getId();
        } else {
            id = 0;
        }
        Sticker sticker2 = this.h;
        long j = c1432030nGAVV.d;
        c1432030nGAVV.d = id;
        int iIndexOf = ((ArrayList) c1432030nGAVV.f).indexOf(Long.valueOf(id));
        if (sticker2 != null && iIndexOf >= 0 && iIndexOf < ((ArrayList) c1432030nGAVV.e).size()) {
            ((ArrayList) c1432030nGAVV.e).set(iIndexOf, sticker2);
        }
        if (((ArrayList) c1432030nGAVV.f).contains(Long.valueOf(j)) && j != c1432030nGAVV.d) {
            c1432030nGAVV.notifyItemChanged(((ArrayList) c1432030nGAVV.f).indexOf(Long.valueOf(j)), 1);
        }
        if (((ArrayList) c1432030nGAVV.f).contains(Long.valueOf(c1432030nGAVV.d))) {
            c1432030nGAVV.notifyItemChanged(iIndexOf, 1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            wV();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.g.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.g.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        wV();
        C1432030nGA c1432030nGAVV = vV();
        InterfaceC1360980lPZ interfaceC1360980lPZ = new InterfaceC1360980lPZ() { // from class: X.0nFf
            @Override // X.InterfaceC1360980lPZ
            public final void LIZ(Sticker sticker, C1431610nFU c1431610nFU) {
                HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("event_page", this.LIZ.e));
                if (sticker == null) {
                    List<String> list = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(this.LIZ.c).LIZ().LLLLLLL(C1431860nFt.LIZJ, "LiveStickerBeautyFragment_onSelectNull", mapHashMapOf);
                } else {
                    List<String> list2 = LiveEffectContext.LJII;
                    C1435400nLb.LIZ(this.LIZ.c).LIZ().LLLLLZ(C1431860nFt.LIZJ, this.LIZ.h, sticker, "LiveStickerBeautyFragment_onSelectNew", mapHashMapOf, c1431610nFU, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                    LiveStickerBeautyFragment liveStickerBeautyFragment = this.LIZ;
                    C1432260nGX.LJIIIZ(sticker, "", liveStickerBeautyFragment.c, liveStickerBeautyFragment.e, false, "");
                }
                this.LIZ.h = sticker;
            }
        };
        c1432030nGAVV.getClass();
        c1432030nGAVV.g = interfaceC1360980lPZ;
        C1432030nGA c1432030nGAVV2 = vV();
        InterfaceC1432120nGJ interfaceC1432120nGJ = new InterfaceC1432120nGJ() { // from class: X.0nGG
            @Override // X.InterfaceC1432120nGJ
            public final void LIZ(int i, Sticker sticker) {
                Intrinsics.checkNotNullParameter(sticker, "sticker");
                LiveStickerBeautyFragment liveStickerBeautyFragment = this.LIZ;
                liveStickerBeautyFragment.getClass();
                C1432260nGX.LJIIJJI(String.valueOf(sticker.getId()), sticker.isVideoUsedSticker(), i, "", liveStickerBeautyFragment.c, liveStickerBeautyFragment.e, sticker.getTopTips(), sticker.getStickerType(), "");
            }
        };
        c1432030nGAVV2.getClass();
        c1432030nGAVV2.h = interfaceC1432120nGJ;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3af9, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 321));
        Context context = getContext();
        if (context != null) {
            liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
            int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
        }
        LoadingStatusView loadingStatusView = (LoadingStatusView) _$_findCachedViewById(R.id.y23);
        if (loadingStatusView != null) {
            C07IB c07ib = new C07IB(getContext());
            c07ib.LIZLLL = viewInflate;
            c07ib.LIZIZ = liveDoubleColorBallAnimationView;
            loadingStatusView.setBuilder(c07ib);
        }
        LoadingStatusView loadingStatusView2 = (LoadingStatusView) _$_findCachedViewById(R.id.y23);
        if (loadingStatusView2 != null) {
            loadingStatusView2.LIZLLL();
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.y24);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.y24);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(vV());
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.y24);
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05S7
                public final int a = 10;
                public final int b = 3;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view2, parent, state);
                    int childAdapterPosition = parent.getChildAdapterPosition(view2);
                    if (childAdapterPosition == 0) {
                        outRect.set(C1621630sBy.LIZJ(this.a), 0, 0, 0);
                        return;
                    }
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition == itemCount - 1) {
                        outRect.set(0, 0, C1621630sBy.LIZJ(this.a), 0);
                    } else {
                        outRect.set(C1621630sBy.LIZJ(this.b), 0, C1621630sBy.LIZJ(this.b), 0);
                    }
                }
            });
        }
        RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R.id.y24);
        if (recyclerView4 != null) {
            recyclerView4.setHasFixedSize(true);
        }
        uV();
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1424680n4J.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 793), 355)), this.k);
        long j = this.f;
        if (j > 0) {
            this.l = MultiAnchorEffectHelper.Companion.LIZLLL(this.f5778m, String.valueOf(j), "");
        }
        MultiAnchorEffectHelper multiAnchorEffectHelper = this.l;
        if (multiAnchorEffectHelper != null) {
            MultiAnchorEffectHelper.LJIIJ = 1;
            MultiAnchorEffectHelper.LJIIIZ = true;
            multiAnchorEffectHelper.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3b00, viewGroup, false);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nFp] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0nGQ] */
    public LiveStickerBeautyFragment(LiveEffectContextFactoryDelegate$Type type, String panelValue, String eventPage, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(panelValue, "panelValue");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        this.c = type;
        this.d = panelValue;
        this.e = eventPage;
        this.f = j;
        this.g = new LinkedHashMap();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 499));
        this.k = new CompositeDisposable();
        this.f5778m = new InterfaceC1427960n9b() { // from class: X.0nFp
            @Override // X.InterfaceC1427960n9b
            public final void LIZ(List<? extends Effect> effectList) {
                Intrinsics.checkNotNullParameter(effectList, "effectList");
                LiveStickerBeautyFragment liveStickerBeautyFragment = this.LIZ;
                if (!liveStickerBeautyFragment.isDestroyed()) {
                    C1432030nGA c1432030nGAVV = liveStickerBeautyFragment.vV();
                    c1432030nGAVV.getClass();
                    ((ArrayList) c1432030nGAVV.p).clear();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effectList, 10));
                    Iterator<? extends Effect> it = effectList.iterator();
                    while (it.hasNext()) {
                        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(it.next());
                        stickerLIZIZ.setTopTips("主播在用");
                        arrayList.add(stickerLIZIZ);
                    }
                    ((ArrayList) c1432030nGAVV.p).addAll(arrayList);
                    if (!c1432030nGAVV.l && ((ArrayList) c1432030nGAVV.e).size() > 1) {
                        Iterator it2 = ((ArrayList) c1432030nGAVV.p).iterator();
                        int i = 1;
                        while (it2.hasNext()) {
                            Sticker sticker = (Sticker) it2.next();
                            ((ArrayList) c1432030nGAVV.e).add(i, sticker);
                            ((ArrayList) c1432030nGAVV.f).add(i, Long.valueOf(sticker.getId()));
                            i++;
                        }
                    }
                    liveStickerBeautyFragment.vV().notifyDataSetChanged();
                }
            }
        };
        this.n = new InterfaceC1436400nND() { // from class: X.0nGQ
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.y23);
                if (loadingStatusView != null) {
                    loadingStatusView.LIZJ();
                }
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
                List<Effect> allCategoryEffects;
                boolean z;
                List<Effect> listEmptyList;
                if (effectChannelResponse != null) {
                    allCategoryEffects = effectChannelResponse.getAllCategoryEffects();
                } else {
                    allCategoryEffects = null;
                }
                if (allCategoryEffects != null && !allCategoryEffects.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1436050nMe.LIZLLL(1000, this.LIZ.d, "Empty effect list");
                    LoadingStatusView loadingStatusView = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.y23);
                    if (loadingStatusView != null) {
                        loadingStatusView.LIZJ();
                        return;
                    }
                    return;
                }
                List<String> list = LiveEffectContext.LJII;
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1435400nLb.LIZ(this.LIZ.c).LIZIZ().LJIIJ().LIZLLL(C1431860nFt.LJFF));
                if (effectChannelResponse == null || (listEmptyList = effectChannelResponse.getAllCategoryEffects()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                mutableList.addAll(listEmptyList);
                final C1432030nGA c1432030nGAVV = this.LIZ.vV();
                c1432030nGAVV.getClass();
                if (!c1432030nGAVV.l) {
                    c1432030nGAVV.l = true;
                    ((ArrayList) c1432030nGAVV.e).clear();
                    ((ArrayList) c1432030nGAVV.f).clear();
                    ((ArrayList) c1432030nGAVV.e).add(null);
                    ((ArrayList) c1432030nGAVV.f).add(0L);
                    Observable.create(new AOSubscribeS371S0200000_30(mutableList, c1432030nGAVV, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<Boolean>() { // from class: X.0lPY
                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                            c1432030nGAVV.notifyDataSetChanged();
                            c1432030nGAVV.l = false;
                        }

                        @Override // io.reactivex.Observer
                        public final /* bridge */ /* synthetic */ void onNext(Boolean bool) {
                            bool.booleanValue();
                        }
                    });
                }
                LoadingStatusView loadingStatusView2 = (LoadingStatusView) this.LIZ._$_findCachedViewById(R.id.y23);
                if (loadingStatusView2 == null) {
                    return;
                }
                loadingStatusView2.LIZ();
            }
        };
    }
}
