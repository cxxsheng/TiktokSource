package X;

import X.C614600Nwt;
import X.C614620Nwv;
import X.C614630Nww;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS195S0300000_14;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.window.base.repository.searchhistorydb.WindowSearchHistoryDatabase;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryChip;
import com.bytedance.android.ec.window.base.search.history.ECWindowHistoryView;
import com.bytedance.android.ec.window.base.search.history.WindowHistoryBanner;
import com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter;
import com.bytedance.android.window.shop.search.viewmodel.WindowSearchViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Nwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614620Nwv extends WindowSearchBasePresenter {
    public WindowSearchViewModel b;
    public ECWindowHistoryView c;
    public WindowHistoryBanner d;

    @Override // com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        WindowHistoryBanner windowHistoryBanner = this.d;
        if (windowHistoryBanner != null) {
            windowHistoryBanner.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        ECWindowHistoryView eCWindowHistoryView = this.c;
        if (eCWindowHistoryView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(eCWindowHistoryView);
            eCWindowHistoryView.b = null;
            eCWindowHistoryView.d = 3;
            eCWindowHistoryView.c = false;
        }
        WindowHistoryBanner windowHistoryBanner = this.d;
        if (windowHistoryBanner != null) {
            windowHistoryBanner.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.window.shop.search.presenter.WindowSearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        this.b = (WindowSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), WindowSearchViewModel.class);
        this.c = (ECWindowHistoryView) getQuery().find(R.id.eh__res_0x7f0a21b3).view();
        WindowHistoryBanner windowHistoryBanner = (WindowHistoryBanner) getQuery().find(R.id.eh9).view();
        this.d = windowHistoryBanner;
        if (windowHistoryBanner != null) {
            windowHistoryBanner.setActionPerformListener(new C06UA() { // from class: X.0Nwx
                @Override // X.C06UA
                public final void LIZIZ() {
                    ECWindowHistoryView eCWindowHistoryView = this.LIZ.c;
                    if (eCWindowHistoryView != null) {
                        eCWindowHistoryView.LIZIZ();
                    }
                }

                @Override // X.C06UA
                public final void LIZJ() {
                    ECWindowHistoryView eCWindowHistoryView = this.LIZ.c;
                    if (eCWindowHistoryView != null) {
                        eCWindowHistoryView.LJ();
                    }
                }

                @Override // X.C06UA
                public final void LIZ() {
                    C614650Nwy c614650Nwy;
                    ECWindowHistoryView eCWindowHistoryView = this.LIZ.c;
                    if (eCWindowHistoryView != null) {
                        IntProgression intProgressionReversed = RangesKt___RangesKt.reversed(RangesKt___RangesKt.until(0, eCWindowHistoryView.getChildCount()));
                        int first = intProgressionReversed.getFirst();
                        int last = intProgressionReversed.getLast();
                        int step = intProgressionReversed.getStep();
                        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                            while (true) {
                                View childAt = eCWindowHistoryView.getChildAt(first);
                                if ((childAt instanceof C614650Nwy) && (c614650Nwy = (C614650Nwy) childAt) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(eCWindowHistoryView, c614650Nwy);
                                    InterfaceC614730Nx6 interfaceC614730Nx6 = eCWindowHistoryView.a;
                                    if (interfaceC614730Nx6 != null) {
                                        interfaceC614730Nx6.LIZLLL(c614650Nwy.getChip(), eCWindowHistoryView.getHistoryChipCount(), true, null);
                                    }
                                }
                                if (first == last) {
                                    break;
                                } else {
                                    first += step;
                                }
                            }
                        }
                        eCWindowHistoryView.requestLayout();
                        eCWindowHistoryView.LJFF(false);
                        InterfaceC614730Nx6 interfaceC614730Nx62 = eCWindowHistoryView.a;
                        if (interfaceC614730Nx62 != null) {
                            interfaceC614730Nx62.LIZ();
                        }
                    }
                }
            });
        }
        ECWindowHistoryView eCWindowHistoryView = this.c;
        if (eCWindowHistoryView != null) {
            eCWindowHistoryView.setActionListener(new InterfaceC614730Nx6() { // from class: com.bytedance.android.window.shop.search.presenter.WindowSearchHistoryPresenter$initSearchHistoryChipGroup$1
                @Override // X.InterfaceC614730Nx6
                public final void LIZIZ() {
                    WindowHistoryBanner windowHistoryBanner2 = this.LIZ.d;
                    if (windowHistoryBanner2 != null) {
                        windowHistoryBanner2.LIZ();
                    }
                    WindowSearchViewModel windowSearchViewModel = this.LIZ.b;
                    if (windowSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        windowSearchViewModel = null;
                    }
                    windowSearchViewModel.j.setValue(Boolean.FALSE);
                }

                @Override // X.InterfaceC614730Nx6
                public final void LIZJ() {
                    WindowHistoryBanner windowHistoryBanner2 = this.LIZ.d;
                    if (windowHistoryBanner2 != null) {
                        windowHistoryBanner2.LIZIZ();
                    }
                    WindowSearchViewModel windowSearchViewModel = this.LIZ.b;
                    if (windowSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        windowSearchViewModel = null;
                    }
                    windowSearchViewModel.j.setValue(Boolean.TRUE);
                }

                @Override // X.InterfaceC614730Nx6
                public final void LIZ() {
                    WindowSearchViewModel windowSearchViewModel = this.LIZ.b;
                    if (windowSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        windowSearchViewModel = null;
                    }
                    windowSearchViewModel.doEventAction("search_history", TuplesKt.to("action_type", "clear_all"), TuplesKt.to("enter_from", "search_window"));
                }

                @Override // X.InterfaceC614730Nx6
                public final void LJ(ECWindowHistoryChip chip, String orderOfChip) {
                    Intrinsics.checkNotNullParameter(chip, "chip");
                    Intrinsics.checkNotNullParameter(orderOfChip, "orderOfChip");
                    C614630Nww history = chip.getHistory();
                    String str = null;
                    if (history != null) {
                        C614620Nwv c614620Nwv = this.LIZ;
                        WindowSearchViewModel windowSearchViewModel = c614620Nwv.b;
                        if (windowSearchViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            windowSearchViewModel = null;
                        }
                        QLiveData<String> qLiveData = windowSearchViewModel.e;
                        String str2 = history.LIZLLL;
                        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                        qLiveData.setValue(str2);
                        WindowSearchViewModel windowSearchViewModel2 = c614620Nwv.b;
                        if (windowSearchViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            windowSearchViewModel2 = null;
                        }
                        windowSearchViewModel2.c.setHistory(true);
                        c614620Nwv.T(WindowSearchBasePresenter.SearchMode.HISTORY);
                    }
                    WindowSearchViewModel windowSearchViewModel3 = this.LIZ.b;
                    if (windowSearchViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        windowSearchViewModel3 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[4];
                    C614630Nww history2 = chip.getHistory();
                    if (history2 != null) {
                        str = history2.LIZLLL;
                    }
                    pairArr[0] = TuplesKt.to("search_keyword", str);
                    pairArr[1] = TuplesKt.to("action_type", "click");
                    pairArr[2] = TuplesKt.to("order", orderOfChip);
                    pairArr[3] = TuplesKt.to("enter_from", "search_window");
                    windowSearchViewModel3.doEventAction("search_history", pairArr);
                }

                @Override // X.InterfaceC614730Nx6
                public final void LIZLLL(ECWindowHistoryChip chip, int i, boolean z, String str) {
                    Observable observableJust;
                    Intrinsics.checkNotNullParameter(chip, "chip");
                    C614630Nww history = chip.getHistory();
                    if (history != null) {
                        C614600Nwt c614600NwtLIZ = C614600Nwt.LIZIZ.LIZ();
                        WindowSearchHistoryDatabase windowSearchHistoryDatabase = c614600NwtLIZ.LIZ;
                        if (windowSearchHistoryDatabase != null) {
                            observableJust = Observable.create(new AOSubscribeS195S0300000_14(c614600NwtLIZ, windowSearchHistoryDatabase, history, 8));
                            Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
                        } else {
                            observableJust = Observable.just(-1);
                            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                        }
                        observableJust.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(237), 101));
                    }
                    if (i == 0) {
                        WindowHistoryBanner windowHistoryBanner2 = this.LIZ.d;
                        if (windowHistoryBanner2 != null) {
                            windowHistoryBanner2.setVisibility(8);
                        }
                        ECWindowHistoryView eCWindowHistoryView2 = this.LIZ.c;
                        if (eCWindowHistoryView2 != null) {
                            eCWindowHistoryView2.setVisibility(8);
                        }
                    }
                    if (!z) {
                        WindowSearchViewModel windowSearchViewModel = this.LIZ.b;
                        String str2 = null;
                        if (windowSearchViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            windowSearchViewModel = null;
                        }
                        Pair<String, String>[] pairArr = new Pair[4];
                        C614630Nww history2 = chip.getHistory();
                        if (history2 != null) {
                            str2 = history2.LIZLLL;
                        }
                        pairArr[0] = TuplesKt.to("search_keyword", str2);
                        pairArr[1] = TuplesKt.to("action_type", "clear");
                        pairArr[2] = TuplesKt.to("order", str);
                        pairArr[3] = TuplesKt.to("enter_from", "search_window");
                        windowSearchViewModel.doEventAction("search_history", pairArr);
                    }
                }
            });
        }
        WindowSearchViewModel windowSearchViewModel = this.b;
        WindowSearchViewModel windowSearchViewModel2 = null;
        if (windowSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel = null;
        }
        windowSearchViewModel.doEventAction("search_history", TuplesKt.to("action_type", "show"), TuplesKt.to("enter_from", "search_window"));
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        WindowSearchViewModel windowSearchViewModel3 = this.b;
        if (windowSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel3 = null;
        }
        windowSearchViewModel3.f.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 349), false);
        WindowSearchViewModel windowSearchViewModel4 = this.b;
        if (windowSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            windowSearchViewModel4 = null;
        }
        windowSearchViewModel4.g.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 350));
        WindowSearchViewModel windowSearchViewModel5 = this.b;
        if (windowSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            windowSearchViewModel2 = windowSearchViewModel5;
        }
        windowSearchViewModel2.j.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 351));
    }
}
