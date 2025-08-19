package X;

import X.C614400NwZ;
import X.C614440Nwd;
import X.C614550Nwo;
import Y.AConsumerS101S0100000_14;
import Y.AOSubscribeS195S0300000_14;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.store.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.store.search.history.HistoryBanner;
import com.bytedance.android.ec.store.search.history.HistoryChip;
import com.bytedance.android.ec.store.search.history.HistoryView;
import com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter;
import com.bytedance.android.shopping.store.repository.searchhistorydb.StoreSearchHistoryDatabase;
import com.bytedance.android.shopping.store.search.viewmodel.ShopSearchViewModel;
import com.bytedance.android.shopping.store.settings.ECShopABSettings;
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

/* renamed from: X.0NwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614400NwZ extends ShopSearchBasePresenter {
    public ShopSearchViewModel b;
    public HistoryView c;
    public HistoryBanner d;
    public final C614430Nwc e = new InterfaceC614530Nwm() { // from class: X.0Nwc
        @Override // X.InterfaceC614530Nwm
        public final C614520Nwl LIZ(HistoryChip chip) {
            FrameLayout.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(chip, "chip");
            if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() != 0) {
                HistoryChip.Style style = chip.getStyle();
                HistoryChip.Style style2 = HistoryChip.Style.TEXT;
                if (style == style2) {
                    int screenWidth = ((ScreenUtils.getScreenWidth() - (ExtensionsKt.LIZ(16) * 2)) - ExtensionsKt.LIZ(16)) / 2;
                    TextView contentTv = chip.getContentTv();
                    if (contentTv != null) {
                        contentTv.setPadding(ExtensionsKt.LIZ(10), ExtensionsKt.LIZ(6), ExtensionsKt.LIZ(10), ExtensionsKt.LIZ(6));
                        contentTv.setTextColor(-1089071069);
                        contentTv.setMaxWidth(screenWidth);
                    }
                }
                Context context = chip.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                final C614520Nwl c614520Nwl = new C614520Nwl(context, chip, false);
                if (chip.getStyle() == style2) {
                    layoutParams = new FrameLayout.LayoutParams(-2, -2);
                } else {
                    layoutParams = new FrameLayout.LayoutParams(ExtensionsKt.LIZ(22), ExtensionsKt.LIZ(22));
                }
                layoutParams.gravity = 17;
                c614520Nwl.addView(chip, layoutParams);
                c614520Nwl.setElevation(0.0f);
                c614520Nwl.setCardBackgroundColor(219551779);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c614520Nwl.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Nwi
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        int height = c614520Nwl.getHeight();
                        if (height > 0) {
                            c614520Nwl.setRadius(height / 2.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c614520Nwl.getViewTreeObserver(), this);
                        }
                    }
                });
                return c614520Nwl;
            }
            return HistoryChip.LIZJ(chip);
        }
    };

    @Override // com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter, androidx.lifecycle.LifecycleEventObserver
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
            historyView.b = null;
            historyView.d = 3;
            historyView.c = false;
        }
        HistoryBanner historyBanner = this.d;
        if (historyBanner != null) {
            historyBanner.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.shopping.store.home.presenter.ShopSearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        super.onBind(qModel);
        this.b = (ShopSearchViewModel) ECQuickUtilKt.vmOfActivitySafe(getQContext(), ShopSearchViewModel.class);
        HistoryView historyView = (HistoryView) getQuery().find(R.id.eh__res_0x7f0a21b3).view();
        this.c = historyView;
        if (historyView != null) {
            historyView.setHistoryChipInitializer(this.e);
        }
        this.d = (HistoryBanner) getQuery().find(R.id.eh9).view();
        if (ECShopABSettings.getEC_SHOP_SEARCH_GUIDE_STYLE() != 0) {
            HistoryBanner historyBanner = this.d;
            if (historyBanner != null) {
                historyBanner.setDeleteIcon(R.drawable.__res_0x7f085b34);
            }
        } else {
            HistoryBanner historyBanner2 = this.d;
            if (historyBanner2 != null) {
                historyBanner2.setDeleteIcon(R.drawable.__res_0x7f085b33);
            }
        }
        HistoryBanner historyBanner3 = this.d;
        if (historyBanner3 != null) {
            historyBanner3.setActionPerformListener(new C06U8() { // from class: X.0Nwa
                @Override // X.C06U8
                public final void LIZIZ() {
                    HistoryView historyView2 = this.LIZ.c;
                    if (historyView2 != null) {
                        historyView2.LIZIZ();
                    }
                }

                @Override // X.C06U8
                public final void LIZJ() {
                    HistoryView historyView2 = this.LIZ.c;
                    if (historyView2 != null) {
                        historyView2.LJ();
                    }
                }

                @Override // X.C06U8
                public final void LIZ() {
                    C614520Nwl c614520Nwl;
                    HistoryView historyView2 = this.LIZ.c;
                    if (historyView2 != null) {
                        IntProgression intProgressionReversed = RangesKt___RangesKt.reversed(RangesKt___RangesKt.until(0, historyView2.getChildCount()));
                        int first = intProgressionReversed.getFirst();
                        int last = intProgressionReversed.getLast();
                        int step = intProgressionReversed.getStep();
                        if (step <= 0 ? !(step >= 0 || last > first) : first <= last) {
                            while (true) {
                                View childAt = historyView2.getChildAt(first);
                                if ((childAt instanceof C614520Nwl) && (c614520Nwl = (C614520Nwl) childAt) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(historyView2, c614520Nwl);
                                    InterfaceC614420Nwb interfaceC614420Nwb = historyView2.a;
                                    if (interfaceC614420Nwb != null) {
                                        interfaceC614420Nwb.LJ(c614520Nwl.getChip(), historyView2.getHistoryChipCount(), true, null);
                                    }
                                }
                                if (first == last) {
                                    break;
                                } else {
                                    first += step;
                                }
                            }
                        }
                        historyView2.requestLayout();
                        historyView2.LJFF(false);
                        InterfaceC614420Nwb interfaceC614420Nwb2 = historyView2.a;
                        if (interfaceC614420Nwb2 != null) {
                            interfaceC614420Nwb2.LIZ();
                        }
                    }
                }
            });
        }
        HistoryView historyView2 = this.c;
        if (historyView2 != null) {
            historyView2.setActionListener(new InterfaceC614420Nwb() { // from class: com.bytedance.android.shopping.store.search.presenter.ShopSearchHistoryPresenter$initSearchHistoryChipGroup$1
                @Override // X.InterfaceC614420Nwb
                public final void LIZIZ() {
                    HistoryBanner historyBanner4 = this.LIZ.d;
                    if (historyBanner4 != null) {
                        historyBanner4.LIZ();
                    }
                    ShopSearchViewModel shopSearchViewModel = this.LIZ.b;
                    if (shopSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel = null;
                    }
                    shopSearchViewModel.k.setValue(Boolean.FALSE);
                }

                @Override // X.InterfaceC614420Nwb
                public final void LIZJ() {
                    HistoryBanner historyBanner4 = this.LIZ.d;
                    if (historyBanner4 != null) {
                        historyBanner4.LIZIZ();
                    }
                    ShopSearchViewModel shopSearchViewModel = this.LIZ.b;
                    if (shopSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel = null;
                    }
                    shopSearchViewModel.k.setValue(Boolean.TRUE);
                }

                @Override // X.InterfaceC614420Nwb
                public final void LIZ() {
                    ShopSearchViewModel shopSearchViewModel = this.LIZ.b;
                    if (shopSearchViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel = null;
                    }
                    shopSearchViewModel.doEventAction("search_history", TuplesKt.to("action_type", "clear_all"), TuplesKt.to("enter_from", "search_store"));
                }

                @Override // X.InterfaceC614420Nwb
                public final void LIZLLL(HistoryChip chip, String orderOfChip) {
                    Intrinsics.checkNotNullParameter(chip, "chip");
                    Intrinsics.checkNotNullParameter(orderOfChip, "orderOfChip");
                    C614440Nwd history = chip.getHistory();
                    String str = null;
                    if (history != null) {
                        C614400NwZ c614400NwZ = this.LIZ;
                        ShopSearchViewModel shopSearchViewModel = c614400NwZ.b;
                        if (shopSearchViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            shopSearchViewModel = null;
                        }
                        QLiveData<String> qLiveData = shopSearchViewModel.e;
                        String str2 = history.LIZLLL;
                        Intrinsics.checkNotNull(str2, "null cannot be cast to non-null type kotlin.String");
                        qLiveData.setValue(str2);
                        ShopSearchViewModel shopSearchViewModel2 = c614400NwZ.b;
                        if (shopSearchViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            shopSearchViewModel2 = null;
                        }
                        shopSearchViewModel2.c.setHistory(true);
                        c614400NwZ.T(ShopSearchBasePresenter.SearchMode.HISTORY);
                    }
                    ShopSearchViewModel shopSearchViewModel3 = this.LIZ.b;
                    if (shopSearchViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        shopSearchViewModel3 = null;
                    }
                    Pair<String, String>[] pairArr = new Pair[4];
                    C614440Nwd history2 = chip.getHistory();
                    if (history2 != null) {
                        str = history2.LIZLLL;
                    }
                    pairArr[0] = TuplesKt.to("search_keyword", str);
                    pairArr[1] = TuplesKt.to("action_type", "click");
                    pairArr[2] = TuplesKt.to("order", orderOfChip);
                    pairArr[3] = TuplesKt.to("enter_from", "search_store");
                    shopSearchViewModel3.doEventAction("search_history", pairArr);
                }

                @Override // X.InterfaceC614420Nwb
                public final void LJ(HistoryChip chip, int i, boolean z, String str) {
                    Observable observableJust;
                    Intrinsics.checkNotNullParameter(chip, "chip");
                    C614440Nwd history = chip.getHistory();
                    if (history != null) {
                        C614550Nwo c614550NwoLIZ = C614550Nwo.LIZIZ.LIZ();
                        StoreSearchHistoryDatabase storeSearchHistoryDatabase = c614550NwoLIZ.LIZ;
                        if (storeSearchHistoryDatabase != null) {
                            observableJust = Observable.create(new AOSubscribeS195S0300000_14(c614550NwoLIZ, storeSearchHistoryDatabase, history, 1));
                            Intrinsics.checkNotNullExpressionValue(observableJust, "create(...)");
                        } else {
                            observableJust = Observable.just(-1);
                            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
                        }
                        observableJust.subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(171), 72));
                    }
                    if (i == 0) {
                        HistoryBanner historyBanner4 = this.LIZ.d;
                        if (historyBanner4 != null) {
                            historyBanner4.setVisibility(8);
                        }
                        HistoryView historyView3 = this.LIZ.c;
                        if (historyView3 != null) {
                            historyView3.setVisibility(8);
                        }
                    }
                    if (!z) {
                        ShopSearchViewModel shopSearchViewModel = this.LIZ.b;
                        String str2 = null;
                        if (shopSearchViewModel == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                            shopSearchViewModel = null;
                        }
                        Pair<String, String>[] pairArr = new Pair[4];
                        C614440Nwd history2 = chip.getHistory();
                        if (history2 != null) {
                            str2 = history2.LIZLLL;
                        }
                        pairArr[0] = TuplesKt.to("search_keyword", str2);
                        pairArr[1] = TuplesKt.to("action_type", "clear");
                        pairArr[2] = TuplesKt.to("order", str);
                        pairArr[3] = TuplesKt.to("enter_from", "search_store");
                        shopSearchViewModel.doEventAction("search_history", pairArr);
                    }
                }
            });
        }
        ShopSearchViewModel shopSearchViewModel = this.b;
        ShopSearchViewModel shopSearchViewModel2 = null;
        if (shopSearchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel = null;
        }
        shopSearchViewModel.doEventAction("search_history", TuplesKt.to("action_type", "show"), TuplesKt.to("enter_from", "search_store"));
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        ShopSearchViewModel shopSearchViewModel3 = this.b;
        if (shopSearchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel3 = null;
        }
        shopSearchViewModel3.g.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 250), false);
        ShopSearchViewModel shopSearchViewModel4 = this.b;
        if (shopSearchViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            shopSearchViewModel4 = null;
        }
        shopSearchViewModel4.h.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 251));
        ShopSearchViewModel shopSearchViewModel5 = this.b;
        if (shopSearchViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            shopSearchViewModel2 = shopSearchViewModel5;
        }
        shopSearchViewModel2.k.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 252));
    }
}
