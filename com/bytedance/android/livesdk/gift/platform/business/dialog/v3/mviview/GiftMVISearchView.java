package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106917c0;
import X.C1215210hcS;
import X.C1486800ogV;
import X.C1628140sMT;
import X.C1641050shI;
import X.C1646450sq0;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21109117cM;
import X.C21111217ch;
import X.C21201317rE;
import X.InterfaceC1479650oUy;
import X.InterfaceC21107417c5;
import X.InterfaceC21110517ca;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import Y.AConsumerS116S0100000_29;
import Y.ASListenerS0S0301000_43;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftGridLayoutManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftSearchViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftSearchItemVisibleChanged;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public final class GiftMVISearchView extends AbstractC21106917c0<GiftPanelState, GiftSearchViewState, GiftAction> {
    public final Context LJIIJ;
    public final ViewGroup LJIIJJI;
    public final ViewGroup LJIIL;
    public C17MI LJIILIIL;
    public Disposable LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public RecyclerView LJIIZILJ;
    public final InterfaceC21110517ca LJIJ;
    public final int LJIJI;
    public final int LJIJJ;
    public boolean LJIJJLI;
    public IntRange LJIL;
    public final Collection<InterfaceC21107417c5<GiftSearchViewState, ?, ?>> LJJ;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<GiftSearchViewState, ?, ?>> LJIILL() {
        return this.LJJ;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIILJJIL = null;
        LJIJ();
    }

    public final void LJIJ() {
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        ViewGroup viewGroup = (ViewGroup) this.LJIILLIIL.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.LJIILIIL = null;
    }

    public final void LJIJI() {
        IntRange intRange;
        LinearLayoutManager linearLayoutManager;
        RecyclerView recyclerView;
        RecyclerView recyclerView2 = this.LJIIZILJ;
        RecyclerView.LayoutManager layoutManager = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        }
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (recyclerView = this.LJIIZILJ) != null) {
            intRange = new IntRange(C1215210hcS.LIZ(linearLayoutManager, recyclerView, 50, true), C1215210hcS.LIZJ(linearLayoutManager, recyclerView, 50, true));
        } else {
            intRange = new IntRange(-1, -1);
        }
        if (!Intrinsics.areEqual(intRange, this.LJIL)) {
            this.LJIL = intRange;
            LJIILJJIL(new OnGiftSearchItemVisibleChanged(intRange));
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        Object value = this.LJIILL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) value, R.id.recycler_view);
        this.LJIIZILJ = recyclerView;
        if (recyclerView != null) {
            int i = this.LJIJI;
            if (i > 0) {
                recyclerView.setItemViewCacheSize(i);
            }
            recyclerView.setLayoutManager(new GiftGridLayoutManager(recyclerView.getContext(), (GiftMVISearchView$onAttach$1$1) new Function4<Integer, RecyclerView.Recycler, RecyclerView.State, Boolean, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVISearchView$onAttach$1$1
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, RecyclerView.Recycler recycler, RecyclerView.State state, Boolean bool) {
                    num.intValue();
                    bool.booleanValue();
                    return Unit.INSTANCE;
                }
            }));
            recyclerView.setItemAnimator(null);
            recyclerView.setClipChildren(false);
            recyclerView.setClipToPadding(false);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0O3S
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    GridLayoutManager gridLayoutManager;
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if (layoutManager instanceof GridLayoutManager) {
                        gridLayoutManager = (GridLayoutManager) layoutManager;
                    } else {
                        gridLayoutManager = null;
                    }
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (gridLayoutManager != null) {
                        int spanGroupIndex = gridLayoutManager.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, gridLayoutManager.getSpanCount());
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        if (adapter != null && spanGroupIndex == (itemCount = (adapter.getItemCount() - 1) / 4) && itemCount > 1) {
                            outRect.bottom = C1641050shI.LIZIZ(58);
                        }
                    }
                }
            });
            recyclerView.addOnScrollListener(new ASListenerS0S0301000_43(recyclerView, this, 0));
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(36);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<GiftSearchViewState, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        RecyclerView recyclerView = this.LJIIZILJ;
        if (recyclerView != null) {
            c21109117cM.LIZ(AFLambdaS458S0000000_43.get$arr$(37), AFLambdaS458S0000000_43.get$arr$(38), recyclerView, new ALambdaS927S0100000_43((BaseMVIView) this, 13));
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final boolean LJIIZILJ(InterfaceC1479650oUy e, Function1<? super InterfaceC1479650oUy, Boolean> dispatchEffect) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(dispatchEffect, "dispatchEffect");
        if (e instanceof GiftTopVisibleChanged) {
            GiftTopVisibleChanged giftTopVisibleChanged = (GiftTopVisibleChanged) e;
            if (giftTopVisibleChanged.isSearch()) {
                if (giftTopVisibleChanged.getVisible() && !this.LJIJJLI) {
                    this.LJIJJLI = true;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJIIZILJ, "translationY", 0.0f, C1641050shI.LIZ(58));
                    objectAnimatorOfFloat.setDuration(350L);
                    objectAnimatorOfFloat.setInterpolator(new C1628140sMT());
                    objectAnimatorOfFloat.start();
                } else if (!giftTopVisibleChanged.getVisible() && this.LJIJJLI) {
                    this.LJIJJLI = false;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.LJIIZILJ, "translationY", C1641050shI.LIZ(58), 0.0f);
                    objectAnimatorOfFloat2.setDuration(350L);
                    objectAnimatorOfFloat2.setInterpolator(new C1628140sMT());
                    objectAnimatorOfFloat2.start();
                }
            }
        }
        return super.LJIIZILJ(e, dispatchEffect);
    }

    public GiftMVISearchView(Context currentContext, ViewGroup containerView, ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIIJ = currentContext;
        this.LJIIJJI = containerView;
        this.LJIIL = parentView;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 31));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 43));
        InterfaceC21110517ca interfaceC21110517caLIZJ = C21201317rE.LIZJ();
        this.LJIJ = interfaceC21110517caLIZJ;
        this.LJIJI = interfaceC21110517caLIZJ.getCachedViewSize();
        this.LJIJJ = interfaceC21110517caLIZJ.getGcInhibitionTime();
        this.LJIL = new IntRange(-1, -1);
        this.LJJ = CollectionsKt__CollectionsJVMKt.listOf(new GiftMVISearchComboView(currentContext, parentView));
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final void LJIILLIIL(C21111217ch c21111217ch, MVIState mVIState, Function1 dispatchDiff) {
        C17MI c17miBD;
        GiftSearchViewState state = (GiftSearchViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dispatchDiff, "dispatchDiff");
        InterfaceC21118517ds<GiftSearchViewState, Boolean> show = state.getShow();
        Object objLIZ = c21111217ch.LIZJ.LIZ(show);
        RecyclerView.LayoutManager layoutManager = null;
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(show);
            if (((Boolean) objLIZ).booleanValue()) {
                RecyclerView recyclerView = this.LJIIZILJ;
                if (recyclerView != null) {
                    recyclerView.setTranslationY(0.0f);
                }
                Disposable disposable = this.LJIILJJIL;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LJIILJJIL = null;
                if (this.LJIILIIL != null) {
                    LJIJ();
                }
                String strLIZLLL = C1646450sq0.LJIIIIZZ().LIZLLL();
                if (C1646450sq0.LJIIIIZZ().LIZIZ()) {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LJIIJ, Uri.parse(strLIZLLL), null);
                } else {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJIIJ, Uri.parse(strLIZLLL), null);
                }
                this.LJIILIIL = c17miBD;
                if (c17miBD != null) {
                    ViewGroup viewGroup = (ViewGroup) this.LJIILLIIL.getValue();
                    if (viewGroup != null) {
                        viewGroup.addView(c17miBD.Md());
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C17NE<?> c17neM8 = c17miBD.m8();
                    if (c17neM8 != null) {
                        c17neM8.load(null, linkedHashMap);
                    }
                }
            } else {
                Disposable disposable2 = this.LJIILJJIL;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.LJIILJJIL = Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS927S0100000_43(this, 323), 6));
                RecyclerView recyclerView2 = this.LJIIZILJ;
                if (recyclerView2 != null) {
                    recyclerView2.setTranslationY(0.0f);
                }
                this.LJIJJLI = false;
            }
        }
        InterfaceC21118117do<GiftSearchViewState, ItemListData> searchItemDataList = state.getSearchItemDataList();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(searchItemDataList);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(searchItemDataList);
            this.LJIL = new IntRange(-1, -1);
            if (((List) objLIZ2).isEmpty()) {
                RecyclerView recyclerView3 = this.LJIIZILJ;
                if (recyclerView3 != null) {
                    layoutManager = recyclerView3.getLayoutManager();
                }
                if (layoutManager instanceof LinearLayoutManager) {
                    layoutManager.scrollToPosition(0);
                }
                RecyclerView recyclerView4 = this.LJIIZILJ;
                if (recyclerView4 != null) {
                    recyclerView4.setVisibility(8);
                }
            } else {
                RecyclerView recyclerView5 = this.LJIIZILJ;
                if (recyclerView5 == null || recyclerView5.getVisibility() != 0) {
                    LJIJI();
                    RecyclerView recyclerView6 = this.LJIIZILJ;
                    if (recyclerView6 != null) {
                        recyclerView6.setVisibility(0);
                    }
                }
            }
        }
        dispatchDiff.invoke(c21111217ch);
    }
}
