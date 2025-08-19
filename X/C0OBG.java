package X;

import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS10S2200000_14;
import Y.AObjectS152S0100000_14;
import Y.AObserverS244S0100000_14;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.search.common.ECSearchHistoryViewModel;
import com.ss.android.ugc.aweme.search.common.db.ECSearchHistoryDatabase;
import com.ss.android.ugc.aweme.search.common.view.HistoryBanner;
import com.ss.android.ugc.aweme.search.common.view.HistoryChip;
import com.ss.android.ugc.aweme.search.common.view.HistoryView;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0OBG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OBG extends C0OBJ {
    public final C0OBK a;
    public ECSearchHistoryViewModel b;
    public HistoryView c;
    public HistoryBanner d;
    public boolean e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        HistoryBanner historyBanner = this.d;
        if (historyBanner != null) {
            historyBanner.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        HistoryView historyView = this.c;
        if (historyView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(historyView);
            historyView.b = false;
        }
        HistoryBanner historyBanner = this.d;
        if (historyBanner != null) {
            historyBanner.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ViewModelStoreOwner viewModelStoreOwner;
        QViewModelOwner qViewModelOwner;
        QViewModel qViewModelVmOfFragment;
        QContext qContext = getQContext();
        Intrinsics.checkNotNullParameter(qContext, "<this>");
        ComponentCallbacks2 componentCallbacks2LIZ = C0OBO.LIZ(qContext.context());
        ECSearchHistoryViewModel eCSearchHistoryViewModel = null;
        if (componentCallbacks2LIZ instanceof ViewModelStoreOwner) {
            viewModelStoreOwner = (ViewModelStoreOwner) componentCallbacks2LIZ;
        } else {
            viewModelStoreOwner = null;
        }
        if (componentCallbacks2LIZ instanceof QViewModelOwner) {
            qViewModelOwner = (QViewModelOwner) componentCallbacks2LIZ;
        } else {
            qViewModelOwner = null;
        }
        if (viewModelStoreOwner != null && qViewModelOwner != null) {
            qViewModelVmOfFragment = (QViewModel) new ViewModelProvider(viewModelStoreOwner, qViewModelOwner.getFactory()).get(ECSearchHistoryViewModel.class);
        } else {
            qViewModelVmOfFragment = qContext.vmOfFragment(ECSearchHistoryViewModel.class);
        }
        this.b = (ECSearchHistoryViewModel) qViewModelVmOfFragment;
        this.c = (HistoryView) getQuery().find(R.id.w9__res_0x7f0a97d8).view();
        HistoryBanner historyBanner = (HistoryBanner) getQuery().find(R.id.w_g_res_0x7f0a97e0).view();
        this.d = historyBanner;
        if (historyBanner != null) {
            historyBanner.setActionPerformListener(new C06UE() { // from class: X.0OB8
                @Override // X.C06UE
                public final void LIZJ() {
                    HistoryView historyView = this.LIZ.c;
                    if (historyView != null) {
                        historyView.LIZLLL();
                    }
                }

                @Override // X.C06UE
                public final void LIZIZ() {
                    HistoryView historyView = this.LIZ.c;
                    if (historyView != null) {
                        historyView.LIZIZ();
                    }
                    ECSearchHistoryViewModel eCSearchHistoryViewModel2 = this.LIZ.b;
                    if (eCSearchHistoryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCSearchHistoryViewModel2 = null;
                    }
                    eCSearchHistoryViewModel2.Zk1(this.LIZ.getQContext().appContext());
                }

                @Override // X.C06UE
                public final void LIZ() {
                    C617360O3f c617360O3f;
                    HistoryView historyView = this.LIZ.c;
                    if (historyView != null) {
                        IntProgression intProgressionReversed = RangesKt___RangesKt.reversed(RangesKt___RangesKt.until(0, historyView.getChildCount()));
                        int first = intProgressionReversed.getFirst();
                        int last = intProgressionReversed.getLast();
                        int step = intProgressionReversed.getStep();
                        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                            while (true) {
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(historyView, first);
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C617360O3f) && (c617360O3f = (C617360O3f) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(historyView, c617360O3f);
                                    C0OBA c0oba = historyView.a;
                                    if (c0oba != null) {
                                        c0oba.LJ(c617360O3f.getChip(), historyView.getHistoryChipCount());
                                    }
                                }
                                if (first == last) {
                                    break;
                                } else {
                                    first += step;
                                }
                            }
                        }
                        historyView.requestLayout();
                        historyView.LJ(false);
                        C0OBA c0oba2 = historyView.a;
                        if (c0oba2 != null) {
                            c0oba2.LIZ();
                        }
                    }
                }
            });
        }
        HistoryView historyView = this.c;
        if (historyView != null) {
            historyView.setActionListener(new C0OBA() { // from class: X.0OBH
                @Override // X.C0OBA
                public final void LIZIZ() {
                    HistoryBanner historyBanner2 = this.LIZ.d;
                    if (historyBanner2 != null) {
                        historyBanner2.LIZ();
                    }
                    ECSearchHistoryViewModel eCSearchHistoryViewModel2 = this.LIZ.b;
                    if (eCSearchHistoryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCSearchHistoryViewModel2 = null;
                    }
                    eCSearchHistoryViewModel2.e.setValue(Boolean.FALSE);
                }

                @Override // X.C0OBA
                public final void LIZJ() {
                    HistoryBanner historyBanner2 = this.LIZ.d;
                    if (historyBanner2 != null) {
                        historyBanner2.LIZIZ();
                    }
                    ECSearchHistoryViewModel eCSearchHistoryViewModel2 = this.LIZ.b;
                    if (eCSearchHistoryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCSearchHistoryViewModel2 = null;
                    }
                    eCSearchHistoryViewModel2.e.setValue(Boolean.TRUE);
                }

                @Override // X.C0OBA
                public final void LIZ() {
                    Observable observableJust;
                    C0OBG c0obg = this.LIZ;
                    c0obg.e = false;
                    ECSearchHistoryViewModel eCSearchHistoryViewModel2 = c0obg.b;
                    if (eCSearchHistoryViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCSearchHistoryViewModel2 = null;
                    }
                    Context context = this.LIZ.getQContext().context();
                    eCSearchHistoryViewModel2.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    C0OBN c0obn = C0OBM.LIZIZ;
                    c0obn.LIZ().LIZIZ(context);
                    C0OBM c0obmLIZ = c0obn.LIZ();
                    String userId = eCSearchHistoryViewModel2.c;
                    String sourceId = eCSearchHistoryViewModel2.b;
                    Intrinsics.checkNotNullParameter(userId, "userId");
                    Intrinsics.checkNotNullParameter(sourceId, "sourceId");
                    ECSearchHistoryDatabase eCSearchHistoryDatabase = c0obmLIZ.LIZ;
                    if (eCSearchHistoryDatabase != null) {
                        observableJust = Observable.create(new AOSubscribeS10S2200000_14(c0obmLIZ, eCSearchHistoryDatabase, userId, sourceId, 3));
                        Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
                    } else {
                        observableJust = Observable.just(-1);
                        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                    }
                    observableJust.subscribeOn(Schedulers.io()).subscribe();
                    ECSearchHistoryViewModel eCSearchHistoryViewModel3 = this.LIZ.b;
                    if (eCSearchHistoryViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        eCSearchHistoryViewModel3 = null;
                    }
                    eCSearchHistoryViewModel3.Yk1("clear_all", null, null);
                }

                @Override // X.C0OBA
                public final void LIZLLL(HistoryChip chip, String orderOfChip) {
                    Intrinsics.checkNotNullParameter(chip, "chip");
                    Intrinsics.checkNotNullParameter(orderOfChip, "orderOfChip");
                    C0OBI history = chip.getHistory();
                    if (history != null) {
                        C0OBG c0obg = this.LIZ;
                        String str = history.LIZLLL;
                        if (str != null) {
                            C0OBK c0obk = c0obg.a;
                            if (c0obk != null) {
                                c0obk.searchHistory(str);
                            }
                            ECSearchHistoryViewModel eCSearchHistoryViewModel2 = c0obg.b;
                            if (eCSearchHistoryViewModel2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                                eCSearchHistoryViewModel2 = null;
                            }
                            eCSearchHistoryViewModel2.Yk1("click", String.valueOf(chip.getPosition()), str);
                        }
                    }
                }

                @Override // X.C0OBA
                public final void LJ(HistoryChip chip, int i) {
                    Intrinsics.checkNotNullParameter(chip, "chip");
                    C0OBI history = chip.getHistory();
                    if (history != null) {
                        C0OBG c0obg = this.LIZ;
                        C0OBM.LIZIZ.LIZ().LIZ(history).subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(268), 130));
                        ECSearchHistoryViewModel eCSearchHistoryViewModel2 = c0obg.b;
                        if (eCSearchHistoryViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            eCSearchHistoryViewModel2 = null;
                        }
                        eCSearchHistoryViewModel2.Yk1("clear", String.valueOf(chip.getPosition()), history.LIZLLL);
                    }
                    if (i == 0) {
                        HistoryBanner historyBanner2 = this.LIZ.d;
                        if (historyBanner2 != null) {
                            historyBanner2.setVisibility(8);
                        }
                        HistoryView historyView2 = this.LIZ.c;
                        if (historyView2 != null) {
                            historyView2.setVisibility(8);
                        }
                        this.LIZ.e = false;
                    }
                }
            });
        }
        C0OBO.LIZJ(getQContext()).getLifecycle().addObserver(this);
        ECSearchHistoryViewModel eCSearchHistoryViewModel2 = this.b;
        if (eCSearchHistoryViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCSearchHistoryViewModel2 = null;
        }
        eCSearchHistoryViewModel2.f.observe(C0OBO.LIZJ(getQContext()), new AObjectS152S0100000_14(this, 369));
        ECSearchHistoryViewModel eCSearchHistoryViewModel3 = this.b;
        if (eCSearchHistoryViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            eCSearchHistoryViewModel3 = null;
        }
        eCSearchHistoryViewModel3.d.observe(C0OBO.LIZJ(getQContext()), new AObserverS244S0100000_14(this, 12));
        ECSearchHistoryViewModel eCSearchHistoryViewModel4 = this.b;
        if (eCSearchHistoryViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            eCSearchHistoryViewModel = eCSearchHistoryViewModel4;
        }
        eCSearchHistoryViewModel.e.observe(C0OBO.LIZJ(getQContext()), new AObserverS244S0100000_14(this, 13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OBG(Fragment fragment, C0OBK c0obk) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = c0obk;
    }
}
