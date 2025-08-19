package com.bytedance.android.live.soloktv.karaokestation.view;

import X.C0XF0;
import X.C270860Acj;
import X.C270910Aco;
import X.C270930Acq;
import X.C271380AdZ;
import X.C652510Pbq;
import X.C653580PdZ;
import X.C655400PgV;
import X.C655420PgX;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C655920PhL;
import X.InterfaceC270890Acm;
import X.InterfaceC271390Ada;
import X.InterfaceC655140Pg5;
import X.InterfaceC655910PhK;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvSongListItemViewHolder;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS470S0000000_5;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class SoloKtvSecondLevelTabFragment extends CommonDefaultSecondLevelTabFragment {
    public static final C655420PgX Companion = new Object() { // from class: X.0PgX
    };
    public final Lazy baseOrderSongViewModel$delegate;
    public final Lazy delayRunnable$delegate;
    public boolean isFirstLoad;
    public final Lazy itemExposureCheckHelper$delegate;
    public final Lazy itemExposureListener$delegate;
    public DialogLoadingView loadingAnimView;
    public C270930Acq pendingEventsData;
    public final Map<String, CopyOnWriteArrayList<Integer>> pendingExposureItemList;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d416c;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/karaokestation/view/SoloKtvSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SoloKtvSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public Function1<C655670Pgw, Unit> getHandleLoadMoreAction() {
        return new ALambdaS899S0100000_15(this, 335);
    }

    public SoloKtvSecondLevelTabFragment() {
        this(new C270860Acj(0, 0, 65535), null);
    }

    private final Function0<Unit> getDelayRunnable() {
        return (Function0) this.delayRunnable$delegate.getValue();
    }

    private final C655690Pgy getItemExposureCheckHelper() {
        return (C655690Pgy) this.itemExposureCheckHelper$delegate.getValue();
    }

    private final C270910Aco getItemExposureListener() {
        return (C270910Aco) this.itemExposureListener$delegate.getValue();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public C0XF0<MusicPanel, RecyclerView.ViewHolder> createCommonSongListItemViewBinder() {
        return new C655920PhL(new InterfaceC655910PhK() { // from class: X.0PgT
            @Override // X.InterfaceC655910PhK
            public final String LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJJI() {
            }

            @Override // X.InterfaceC655910PhK
            public final int LIZ() {
                return C1621630sBy.LJ(R.color.__res_0x7f06226d);
            }

            @Override // X.InterfaceC655910PhK
            public final String LJJJIL() {
                return (String) C668970Q5s.LLJJJIL.getValue(null, C668970Q5s.LIZ[144]);
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJIZ(MusicPanel musicPanel) {
                InterfaceC270890Acm baseOrderSongViewModel = this.LIZ.getBaseOrderSongViewModel();
                if (baseOrderSongViewModel != null) {
                    baseOrderSongViewModel.LJJIZ(musicPanel);
                }
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJ(MusicPanel music, C655900PhJ favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada commonOrderSongViewModel = this.LIZ.getCommonOrderSongViewModel();
                if (commonOrderSongViewModel != null) {
                    commonOrderSongViewModel.LJJIJIL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJI(MusicPanel music, C655900PhJ favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada commonOrderSongViewModel = this.LIZ.getCommonOrderSongViewModel();
                if (commonOrderSongViewModel != null) {
                    commonOrderSongViewModel.LJJJJIZL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655910PhK
            public final void LJJJJ(Context context, MusicPanel musicPanel, SoloKtvSongListItemViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC271390Ada commonOrderSongViewModel = this.LIZ.getCommonOrderSongViewModel();
                if (commonOrderSongViewModel != null) {
                    commonOrderSongViewModel.Di(context, musicPanel, viewHolder);
                }
            }
        });
    }

    public final InterfaceC270890Acm getBaseOrderSongViewModel() {
        return (InterfaceC270890Acm) this.baseOrderSongViewModel$delegate.getValue();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public void recordInitialLoadTime() {
        CommonSongListView musicListRecyclerView;
        ViewTreeObserver viewTreeObserver;
        C653580PdZ.G.getClass();
        final long j = C652510Pbq.LIZ().E;
        if (j > 0 && Intrinsics.areEqual(getSecondLevelTabData().LIZ, "recommend") && (musicListRecyclerView = getMusicListRecyclerView()) != null && (viewTreeObserver = musicListRecyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PgO
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    CommonSongListView musicListRecyclerView2 = this.a.getMusicListRecyclerView();
                    if (musicListRecyclerView2 != null && (viewTreeObserver2 = musicListRecyclerView2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    if (j > 0) {
                        C652520Pbr.LIZ.LIZJ(System.currentTimeMillis() - j, "solo_ktv_order_music", MapsKt__MapsKt.emptyMap());
                        C653580PdZ.G.getClass();
                        C652510Pbq.LIZ().E = 0L;
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() {
        super.initData();
        getItemExposureCheckHelper().LIZIZ(getMusicListRecyclerView(), getItemExposureListener());
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C655400PgV.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 336), 148));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        bind(disposableSubscribe);
        if (Intrinsics.areEqual(getSecondLevelTabData().LIZ, "recently")) {
            KtvCommonEmptyView emptyView = getEmptyView();
            if (emptyView != null) {
                emptyView.LIZJ(0);
            }
            KtvCommonEmptyView emptyView2 = getEmptyView();
            if (emptyView2 != null) {
                emptyView2.setGoSelectMusicAction(AFLambdaS301S0000000_5.get$arr$(683));
            }
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(List<? extends Object> list) {
        return AFLambdaS470S0000000_5.get$arr$(2);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        DialogLoadingView dialogLoadingView;
        KtvCommonEmptyView emptyView;
        super.initView(view);
        if (view != null) {
            dialogLoadingView = (DialogLoadingView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pw5);
        } else {
            dialogLoadingView = null;
        }
        this.loadingAnimView = dialogLoadingView;
        if (Intrinsics.areEqual(getSecondLevelTabData().LIZ, "recently") && (emptyView = getEmptyView()) != null) {
            emptyView.LIZIZ(getSecondLevelTabData().LIZ, true);
        }
    }

    @JvmStatic
    public static final InterfaceC655140Pg5 newInstance(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        return new SoloKtvSecondLevelTabFragment(secondLevelTabData, interfaceC271390Ada);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloKtvSecondLevelTabFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        super(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.isFirstLoad = true;
        this.pendingEventsData = new C270930Acq();
        this.itemExposureCheckHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(113));
        this.baseOrderSongViewModel$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(112));
        this.pendingExposureItemList = new LinkedHashMap();
        this.itemExposureListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, secondLevelTabData, 35));
        this.delayRunnable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, secondLevelTabData, 34));
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void setDataAndNotify(C270860Acj secondLevelTabData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterDataAction) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        Intrinsics.checkNotNullParameter(fillAdapterDataAction, "fillAdapterDataAction");
        if (this.isFirstLoad && secondLevelTabData.LJFF.isEmpty()) {
            KtvCommonEmptyView emptyView = getEmptyView();
            if (emptyView != null) {
                UtilityKotlinExtentionsKt.LJIJI(emptyView);
            }
            DialogLoadingView dialogLoadingView = this.loadingAnimView;
            if (dialogLoadingView != null) {
                dialogLoadingView.LIZ(true);
            }
            View view = getView();
            if (view != null) {
                final Function0<Unit> delayRunnable = getDelayRunnable();
                TimonTransmit.android_view_View_postDelayed(view, new Runnable(delayRunnable) { // from class: X.0PgW
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(delayRunnable, "function");
                        this.a = delayRunnable;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.a.invoke();
                    }
                }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                return;
            }
            return;
        }
        if (this.isFirstLoad) {
            this.isFirstLoad = false;
            DialogLoadingView dialogLoadingView2 = this.loadingAnimView;
            if (dialogLoadingView2 != null) {
                dialogLoadingView2.LIZ(false);
            }
        }
        super.setDataAndNotify(secondLevelTabData, fillAdapterDataAction);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void onSecondLevelTabSelectStateChange(boolean z, SecondLevelTabViewSelectedType secondLevelTabViewSelectedType, C270860Acj c270860Acj) {
        C270860Acj c270860AcjTj;
        String str;
        ArrayList<C270860Acj> arrayList;
        C270860Acj next;
        Intrinsics.checkNotNullParameter(secondLevelTabViewSelectedType, "secondLevelTabViewSelectedType");
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        String str2 = null;
        if (commonOrderSongViewModel != null) {
            c270860AcjTj = commonOrderSongViewModel.Tj(getSecondLevelTabData().LJIIIIZZ);
        } else {
            c270860AcjTj = null;
        }
        if (c270860AcjTj != null && c270860AcjTj.LIZ() && (arrayList = c270860AcjTj.LJIILIIL) != null) {
            Iterator<C270860Acj> it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next.LJII) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C270860Acj c270860Acj2 = next;
            if (c270860Acj2 != null) {
                c270860AcjTj = c270860Acj2;
            }
        }
        if (z && !this.pendingEventsData.LIZ) {
            if (c270860AcjTj != null) {
                str = c270860AcjTj.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, getSecondLevelTabData().LIZ)) {
                this.pendingEventsData.LIZ = true;
                CopyOnWriteArrayList<Integer> copyOnWriteArrayList = this.pendingExposureItemList.get(getSecondLevelTabData().LIZ);
                if (copyOnWriteArrayList != null) {
                    Iterator<Integer> it2 = copyOnWriteArrayList.iterator();
                    while (it2.hasNext()) {
                        Integer next2 = it2.next();
                        C270910Aco itemExposureListener = getItemExposureListener();
                        Intrinsics.checkNotNull(next2);
                        itemExposureListener.LJI(next2.intValue(), false);
                    }
                }
                CopyOnWriteArrayList<Integer> copyOnWriteArrayList2 = this.pendingExposureItemList.get(getSecondLevelTabData().LIZ);
                if (copyOnWriteArrayList2 != null) {
                    copyOnWriteArrayList2.clear();
                }
            }
        }
        if (c270860Acj != null) {
            str2 = c270860Acj.LIZ;
        }
        if (Intrinsics.areEqual(str2, getSecondLevelTabData().LIZ)) {
            if (c270860Acj.LJFF.isEmpty()) {
                if (secondLevelTabViewSelectedType == SecondLevelTabViewSelectedType.Default) {
                    return;
                }
                DialogLoadingView dialogLoadingView = this.loadingAnimView;
                if (dialogLoadingView != null) {
                    dialogLoadingView.LIZ(true);
                }
                KtvCommonEmptyView emptyView = getEmptyView();
                if (emptyView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(emptyView);
                }
                CommonSongListView musicListRecyclerView = getMusicListRecyclerView();
                if (musicListRecyclerView != null) {
                    UtilityKotlinExtentionsKt.LJIL(musicListRecyclerView);
                }
                InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
                if (commonOrderSongViewModel2 != null) {
                    C271380AdZ.LIZIZ(commonOrderSongViewModel2, 0L, true, 0, 6, c270860Acj, 0L, 0L, null, new ALambdaS899S0100000_15(this, 337), 228);
                    return;
                }
                return;
            }
            DialogLoadingView dialogLoadingView2 = this.loadingAnimView;
            if (dialogLoadingView2 != null) {
                dialogLoadingView2.LIZ(true);
            }
            InterfaceC271390Ada commonOrderSongViewModel3 = getCommonOrderSongViewModel();
            if (commonOrderSongViewModel3 != null) {
                C271380AdZ.LIZIZ(commonOrderSongViewModel3, 0L, true, 0, 6, c270860Acj, 0L, 0L, null, new ALambdaS488S0200000_15(c270860Acj, this, 52), 228);
            }
        }
    }
}
