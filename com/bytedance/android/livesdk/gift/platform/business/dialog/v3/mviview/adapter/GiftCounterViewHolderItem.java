package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter;

import X.C1621630sBy;
import X.C1641050shI;
import X.C1646420spx;
import X.C1649720svH;
import X.C1652320szT;
import X.C21109117cM;
import X.C21111217ch;
import X.C21201317rE;
import X.InterfaceC1479650oUy;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import Y.ACListenerS43S0100000_6;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.NitaInflateUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CounterData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SmoothScrollEffect;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftPanelNitaViewInfo;
import com.bytedance.android.livesdk.gift.util.GiftImageLoader;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftCounterViewHolderItem extends BaseMVIListItem<CounterData, GiftAction> {
    public final int LJIIJJI;
    public final RecyclerView LJIIL;
    public final HSImageView LJIILIIL;
    public final HSImageView LJIILJJIL;
    public final TextView LJIILL;
    public final View LJIILLIIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILJJIL, new ACListenerS43S0100000_6(this, 248));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIILL, new ACListenerS43S0100000_6(this, 249));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIJ(C21109117cM<CounterData, GiftAction> c21109117cM) {
        Intrinsics.checkNotNullParameter(c21109117cM, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(51);
        ALambdaS969S0100000_32 aLambdaS969S0100000_32 = new ALambdaS969S0100000_32(this, 32);
        RecyclerView recyclerView = this.LJIIL;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        c21109117cM.LIZ(aFLambdaS458S0000000_43, aLambdaS969S0100000_32, recyclerView, new ALambdaS927S0100000_43(this, 13));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof ScrollToPositionEffect) {
            ScrollToPositionEffect scrollToPositionEffect = (ScrollToPositionEffect) e;
            if (scrollToPositionEffect.getPagerPosition() == this.LJIIJJI && scrollToPositionEffect.getCounterPosition() == LJIILL()) {
                RecyclerView.LayoutManager layoutManager = this.LJIIL.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(scrollToPositionEffect.getPosition(), C1641050shI.LIZIZ(2));
                    return true;
                }
                return true;
            }
            return false;
        }
        if (e instanceof SmoothScrollEffect) {
            SmoothScrollEffect smoothScrollEffect = (SmoothScrollEffect) e;
            if (smoothScrollEffect.getPagerPosition() == this.LJIIJJI && smoothScrollEffect.getCounterPosition() == LJIILL() && smoothScrollEffect.getTopicPagerPosition() == -1) {
                RecyclerView.LayoutManager layoutManager2 = this.LJIIL.getLayoutManager();
                if (layoutManager2 instanceof LinearLayoutManager) {
                    layoutManager2.smoothScrollToPosition(this.LJIIL, new RecyclerView.State(), smoothScrollEffect.getPosition());
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GiftCounterViewHolderItem(ViewGroup parent, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C21201317rE.LIZJ().getXmlPreloadOpt()) {
            GiftPanelNitaViewInfo giftPanelNitaViewInfo = GiftPanelNitaViewInfo.TTLIVE_BASE_COUNTER_VIEW_ITEM;
            int resId = giftPanelNitaViewInfo.getResId();
            String tag = giftPanelNitaViewInfo.getTag();
            Context context = parent.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = NitaInflateUtil.LIZ(tag, (Activity) context, resId, parent);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3806, parent, false);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new CounterData());
        this.LJIIJJI = i;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.j1z);
        recyclerView.setLayoutManager(new SSGridLayoutManager(recyclerView.getContext(), 4, 1));
        recyclerView.setItemAnimator(null);
        recyclerView.setClipChildren(false);
        recyclerView.setClipToPadding(false);
        final int iLIZIZ = C1641050shI.LIZIZ(0);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ) { // from class: X.0O3R
            public final int a;
            public final int b = 0;

            {
                this.a = iLIZIZ;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent2, RecyclerView.State state) {
                GridLayoutManager gridLayoutManager;
                int itemCount;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent2, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent2, state);
                RecyclerView.LayoutManager layoutManager = parent2.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    gridLayoutManager = (GridLayoutManager) layoutManager;
                } else {
                    gridLayoutManager = null;
                }
                int childAdapterPosition = parent2.getChildAdapterPosition(view);
                if (gridLayoutManager != null) {
                    int spanGroupIndex = gridLayoutManager.getSpanSizeLookup().getSpanGroupIndex(childAdapterPosition, gridLayoutManager.getSpanCount());
                    if (spanGroupIndex == 0) {
                        outRect.top = this.a;
                    } else {
                        outRect.top = -this.b;
                    }
                    RecyclerView.Adapter adapter = parent2.getAdapter();
                    if (adapter != null && spanGroupIndex == (itemCount = (adapter.getItemCount() - 1) / 4) && itemCount > 1) {
                        outRect.bottom = C1641050shI.LIZIZ(58);
                    }
                }
            }
        });
        this.LJIIL = recyclerView;
        this.LJIILIIL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.e_k_res_0x7f0a2629);
        this.LJIILJJIL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.kgj);
        this.LJIILL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.kgk);
        this.LJIILLIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIIIZ, R.id.e_i_res_0x7f0a2627);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        boolean z;
        boolean z2;
        int iArgb;
        int iArgb2;
        boolean z3;
        CounterData state = (CounterData) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<CounterData, IImageModel> counterHeaderImg = state.getCounterHeaderImg();
        Object objLIZ = c21111217ch.LIZJ.LIZ(counterHeaderImg);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(counterHeaderImg);
            HSImageView counterToolbarImageView = this.LJIILIIL;
            Intrinsics.checkNotNullExpressionValue(counterToolbarImageView, "counterToolbarImageView");
            LJIILLIIL(counterToolbarImageView, (IImageModel) objLIZ, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bbf), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bbe));
        }
        InterfaceC21118517ds<CounterData, C1652320szT> h5EntranceModel = state.getH5EntranceModel();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(h5EntranceModel);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(h5EntranceModel);
            C1652320szT c1652320szT = (C1652320szT) objLIZ2;
            String str = c1652320szT.LIZ;
            if (str != null && str.length() != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                this.LJIILJJIL.setVisibility(8);
                this.LJIILL.setVisibility(8);
            } else {
                String str2 = c1652320szT.LIZIZ;
                if (str2 != null && str2.length() != 0) {
                    this.LJIILL.setVisibility(0);
                    this.LJIILL.setText(c1652320szT.LIZIZ);
                } else {
                    this.LJIILL.setVisibility(8);
                }
                IImageModel iImageModel = c1652320szT.LIZJ;
                if (iImageModel != null && iImageModel.isValid()) {
                    this.LJIILJJIL.setVisibility(0);
                    HSImageView h5EntranceIcon = this.LJIILJJIL;
                    Intrinsics.checkNotNullExpressionValue(h5EntranceIcon, "h5EntranceIcon");
                    LJIILLIIL(h5EntranceIcon, c1652320szT.LIZJ, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bbd), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bbc));
                } else {
                    this.LJIILJJIL.setVisibility(8);
                }
            }
        }
        InterfaceC21118117do<CounterData, ItemListData> itemDataList = state.getItemDataList();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(itemDataList);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(itemDataList);
            if (!((List) objLIZ3).isEmpty()) {
                this.LJIIL.setVisibility(0);
            }
        }
        InterfaceC21118517ds<CounterData, C1649720svH> bgColorModel = state.getBgColorModel();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(bgColorModel);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(bgColorModel);
            C1649720svH c1649720svH = (C1649720svH) objLIZ4;
            int[] iArr = c1649720svH.LIZ;
            if (iArr.length >= 3) {
                int[] iArr2 = c1649720svH.LIZIZ;
                if (iArr2.length >= 3) {
                    if (iArr.length >= 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (iArr2.length >= 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z) {
                        iArgb = Color.argb(iArr[3], Color.red(iArr[0]), Color.green(c1649720svH.LIZ[1]), Color.blue(c1649720svH.LIZ[2]));
                    } else {
                        iArgb = Color.argb(255, iArr[0], iArr[1], iArr[2]);
                    }
                    if (z2) {
                        int[] iArr3 = c1649720svH.LIZIZ;
                        iArgb2 = Color.argb(iArr3[3], iArr3[0], iArr3[1], iArr3[2]);
                    } else {
                        int[] iArr4 = c1649720svH.LIZIZ;
                        iArgb2 = Color.argb(255, iArr4[0], iArr4[1], iArr4[2]);
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArgb, iArgb2});
                    gradientDrawable.setGradientType(0);
                    gradientDrawable.setCornerRadius(C1641050shI.LIZ(6));
                    this.LJIILLIIL.setBackground(gradientDrawable);
                }
            }
        }
    }

    public static void LJIILLIIL(HSImageView hSImageView, IImageModel iImageModel, int i, int i2) {
        if (((Boolean) C1646420spx.LJIIL.getValue(null, C1646420spx.LIZ[11])).booleanValue()) {
            GiftImageLoader.LIZ.getClass();
            GiftImageLoader.LIZ(hSImageView, iImageModel, null, 300, i, i2, null, null, false, true, "");
        } else {
            ImageLoader.LJFF(hSImageView, iImageModel);
        }
    }
}
