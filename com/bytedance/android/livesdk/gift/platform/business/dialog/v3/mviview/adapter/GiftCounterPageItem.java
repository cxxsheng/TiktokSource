package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter;

import X.AbstractC21111417cj;
import X.C1621630sBy;
import X.C1641050shI;
import X.C21109117cM;
import X.C21111217ch;
import X.C21201317rE;
import X.InterfaceC1479650oUy;
import X.InterfaceC21110517ca;
import X.InterfaceC21118117do;
import Y.ASListenerS0S0301000_43;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CounterData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionEffect;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.ss.android.ugc.aweme.R;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes39.dex */
public final class GiftCounterPageItem extends AbstractC21111417cj<PagerListData, GiftAction> {
    public IntRange LJIIJJI;
    public final InterfaceC21110517ca LJIIL;
    public final int LJIILIIL;
    public final Lazy LJIILJJIL;
    public boolean LJIILL;
    public final RecyclerView LJIILLIIL;

    public final boolean LJIJ() {
        return ((Boolean) this.LJIILJJIL.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ScrollToPositionEffect) {
            ScrollToPositionEffect scrollToPositionEffect = (ScrollToPositionEffect) e;
            if (scrollToPositionEffect.getPagerPosition() == this.LJIIIIZZ && scrollToPositionEffect.getCounterPosition() != -1) {
                RecyclerView.LayoutManager layoutManager = this.LJIILLIIL.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(scrollToPositionEffect.getCounterPosition(), C1641050shI.LIZIZ(2));
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<PagerListData, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(50);
        ALambdaS980S0100000_43 aLambdaS980S0100000_43 = new ALambdaS980S0100000_43(this, 54);
        RecyclerView recyclerView = this.LJIILLIIL;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        c21109117cM.LIZ(aFLambdaS458S0000000_43, aLambdaS980S0100000_43, recyclerView, new ALambdaS927S0100000_43(this, 13));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GiftCounterPageItem(ViewGroup parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C21201317rE.LIZJ().getXmlPreloadOpt()) {
            GiftPanelNitaViewInfo giftPanelNitaViewInfo = GiftPanelNitaViewInfo.TTLIVE_MVI_COUNTER_PAGE;
            int resId = giftPanelNitaViewInfo.getResId();
            String tag = giftPanelNitaViewInfo.getTag();
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, parent);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3fb2, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LJIIJJI = new IntRange(-1, -1);
        InterfaceC21110517ca interfaceC21110517caLIZJ = C21201317rE.LIZJ();
        this.LJIIL = interfaceC21110517caLIZJ;
        this.LJIILIIL = interfaceC21110517caLIZJ.getGcInhibitionTime();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(70));
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIJ, R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        recyclerView.setItemAnimator(null);
        recyclerView.setClipChildren(false);
        if (LJIJ()) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05TF
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent2, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent2, state);
                    if (parent2.getChildAdapterPosition(view) == 0) {
                        outRect.top = (int) UtilityKotlinExtentionsKt.LJIIIZ(58);
                    }
                }
            }, 0);
        }
        final int iLJIIIZ = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070be3);
        final int iLJIIIZ2 = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070be5);
        final int iLJIIIZ3 = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070be4);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLJIIIZ, iLJIIIZ2, iLJIIIZ3) { // from class: X.05St
            public final int a;
            public final int b;
            public final int c;

            {
                this.a = iLJIIIZ;
                this.b = iLJIIIZ2;
                this.c = iLJIIIZ3;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.State state) {
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent2, state);
                int childAdapterPosition = parent2.getChildAdapterPosition(view);
                RecyclerView.Adapter adapter = parent2.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (childAdapterPosition == 0) {
                    outRect.top = this.a;
                }
                if (childAdapterPosition == itemCount - 1) {
                    outRect.bottom = this.c;
                } else {
                    outRect.bottom = this.b;
                }
            }
        });
        recyclerView.addOnScrollListener(new ASListenerS0S0301000_43(recyclerView, this, 1));
        this.LJIILLIIL = recyclerView;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        PagerListData state = (PagerListData) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118117do<PagerListData, CounterData> counterDataList = state.getCounterDataList();
        if (c21111217ch.LIZJ.LIZ(counterDataList) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(counterDataList);
            if (!((Collection) r1).isEmpty()) {
                this.LJIILLIIL.setVisibility(0);
            }
        }
    }
}
