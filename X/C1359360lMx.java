package X;

import Y.AObjectS166S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.infosticker.view.internal.base.StickerItemViewKt;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1359360lMx extends BaseInfoStickerListView<ProviderEffect> implements InterfaceC1359470lN8<ProviderEffect> {
    public final LifecycleOwner LJJIJ;
    public final InterfaceC1354120lEV<ProviderEffect> LJJIJIIJI;
    public final int LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public String LJJIL;
    public int LJJIZ;
    public C1359380lMz LJJJ;
    public C1359390lN0 LJJJI;

    @Override // X.InterfaceC1359470lN8
    public final void j1() {
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final LifecycleOwner LJIIIZ() {
        return this.LJJIJ;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIIJ() {
        return this.LJJIJIIJIL;
    }

    @Override // X.InterfaceC1359470lN8
    public final String i1() {
        return this.LJJIL;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lMz, androidx.recyclerview.widget.RecyclerView$Adapter<androidx.recyclerview.widget.RecyclerView$ViewHolder>] */
    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJJI() {
        final RecyclerView.Adapter<RecyclerView.ViewHolder> adapterLJJI = super.LJJI();
        if (this.LJJIJL && !this.LJJIJLIJ) {
            ?? r0 = new AbstractC1021210cZY(this, adapterLJJI) { // from class: X.0lMz
                public final /* synthetic */ C1359360lMx d;

                @Override // X.AbstractC1021210cZY
                public final void LLLLL(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    this.d.LJJIIZI(holder);
                }

                @Override // X.AbstractC1021210cZY
                public final RecyclerView.ViewHolder LLJLLL(ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.d.getClass();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3747, parent, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4b);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNull(textView);
                    return new C1359390lN0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, textView);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(adapterLJJI, true);
                    Intrinsics.checkNotNullParameter(adapterLJJI, "delegate");
                    this.d = this;
                }
            };
            this.LJJJ = r0;
            return r0;
        }
        return adapterLJJI;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView, X.InterfaceC1359640lNP
    public final void destroy() {
        MutableLiveData mutableLiveDataI1;
        super.destroy();
        InterfaceC1354120lEV<ProviderEffect> interfaceC1354120lEV = this.LJJIJIIJI;
        if (interfaceC1354120lEV != null && (mutableLiveDataI1 = interfaceC1354120lEV.i1()) != null) {
            mutableLiveDataI1.removeObservers(this.LJJIJ);
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        if (this.LJJIJL && this.LJJIJLIJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJII(), R.id.h68);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.y4b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            C1359390lN0 c1359390lN0 = new C1359390lN0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            c1359390lN0.itemView.setVisibility(0);
            LJJIIZI(c1359390lN0);
            this.LJJJI = c1359390lN0;
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIILL(int i) {
        C1359380lMz c1359380lMz;
        if (this.LJJIJL && !this.LJJIJLIJ && (c1359380lMz = this.LJJJ) != null) {
            i -= c1359380lMz.LLLLJI();
        }
        return super.LJIILL(i);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final View LJJIFFI(ViewGroup viewGroup) throws Throwable {
        if (this.LJJIJL && this.LJJIJLIJ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d3732, viewGroup, this.LJJIJIL);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return super.LJJIFFI(viewGroup);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final C703340Rbd LJJIII(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C703340Rbd c703340RbdLJJIII = super.LJJIII(content);
        c703340RbdLJJIII.LIZ(CommonUiState.EMPTY, AFLambdaS353S0000000_1.get$arr$(496));
        return c703340RbdLJJIII;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJIILIIL(LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        super.LJIILIIL(lifecycle);
        InterfaceC1354120lEV<ProviderEffect> interfaceC1354120lEV = this.LJJIJIIJI;
        if (interfaceC1354120lEV != null) {
            interfaceC1354120lEV.i1().observe(lifecycle, new AObjectS166S0100000_29(this, 263));
            C23624097j.LIZ(interfaceC1354120lEV.ma()).observe(lifecycle, new AObjectS166S0100000_29(this, 264));
        }
        LJIIJJI().addOnScrollListener(new ASListenerS19S0100000_29(this, 30));
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView LJJIIJ(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        RecyclerView recyclerViewLJJIIJ = super.LJJIIJ(content);
        if (this.LJJIJIIJIL >= 4) {
            Context context = content.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerViewLJJIIJ.setFadingEdgeLength((int) UIUtils.dip2Px(context, 8.0f));
            recyclerViewLJJIIJ.setVerticalFadingEdgeEnabled(true);
            Context context2 = content.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            int iDip2Px = (int) UIUtils.dip2Px(context2, 3.0f);
            recyclerViewLJJIIJ.setPadding(iDip2Px, 0, iDip2Px, 0);
        }
        return recyclerViewLJJIIJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZI(RecyclerView.ViewHolder holder) {
        C1359390lN0 c1359390lN0;
        TextView textView;
        MutableLiveData mutableLiveDataMa;
        Intrinsics.checkNotNullParameter(holder, "holder");
        String str = null;
        if ((holder instanceof C1359390lN0) && (c1359390lN0 = (C1359390lN0) holder) != null && (textView = c1359390lN0.a) != null) {
            InterfaceC1354120lEV<ProviderEffect> interfaceC1354120lEV = this.LJJIJIIJI;
            if (interfaceC1354120lEV != null && (mutableLiveDataMa = interfaceC1354120lEV.ma()) != null) {
                str = (String) mutableLiveDataMa.getValue();
            }
            textView.setText(str);
        }
    }

    public final void LJJIJ(int i) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        AbstractC1359430lN4 abstractC1359430lN4;
        boolean z;
        RecyclerView.LayoutManager layoutManager = LJIIJJI().getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) > (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition())) {
            return;
        }
        while (true) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = LJIIJJI().findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C1360280lOR) && (abstractC1359430lN4 = (AbstractC1359430lN4) viewHolderFindViewHolderForAdapterPosition) != null) {
                CircleDraweeView imageView = abstractC1359430lN4.a.getImageView();
                if ((imageView instanceof C591850N3c) && imageView != null) {
                    if (i == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    imageView.LJI(z);
                }
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.ViewHolder LJI(ViewGroup parent, int i, final Function3<? super ProviderEffect, ? super Integer, ? super CommonDataState, Unit> clickListener) {
        Pair<FrameLayout, EffectResourceStickerView> pairLIZJ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        if (this.LJJIJIIJIL >= 4) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            pairLIZJ = StickerItemViewKt.LIZLLL(context);
        } else {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            pairLIZJ = StickerItemViewKt.LIZJ(context2);
        }
        final FrameLayout first = pairLIZJ.getFirst();
        final EffectResourceStickerView second = pairLIZJ.getSecond();
        return new AbstractC1359430lN4<ProviderEffect>(first, second, clickListener) { // from class: X.0lOR
            @Override // X.AbstractC1359430lN4
            public final void LJJJI(ProviderEffect providerEffect) {
                String url;
                ProviderEffect stickerData = providerEffect;
                Intrinsics.checkNotNullParameter(stickerData, "stickerData");
                ProviderEffect.StickerBean sticker_info = stickerData.getSticker_info();
                if (sticker_info != null && (url = sticker_info.getUrl()) != null && url.length() > 0) {
                    this.a.getImageView().getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    C677510Qb4.LIZIZ(this.a.getImageView(), url, Bitmap.Config.ARGB_8888);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(first, second, clickListener);
                Intrinsics.checkNotNullParameter(first, "itemView");
                Intrinsics.checkNotNullParameter(second, "view");
                Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            }
        };
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJ(RecyclerView.ViewHolder holder, int i, ProviderEffect sticker, CommonDataState state, Integer num) {
        AbstractC1359430lN4 abstractC1359430lN4;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((holder instanceof C1360280lOR) && (abstractC1359430lN4 = (AbstractC1359430lN4) holder) != null) {
            int i2 = this.LJJIZ;
            abstractC1359430lN4.h2(sticker, i, state, num);
            CircleDraweeView imageView = abstractC1359430lN4.a.getImageView();
            if ((imageView instanceof C591850N3c) && imageView != null) {
                if (i2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                imageView.LJI(z);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1359360lMx(Context context, LifecycleOwner lifecycle, InterfaceC1354120lEV interfaceC1354120lEV, InterfaceC1359130lMa interfaceC1359130lMa, ViewGroup viewGroup, int i, boolean z, Function1 function1) {
        boolean z2 = true;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        super(context, lifecycle, interfaceC1354120lEV, interfaceC1359130lMa, viewGroup, i, z2, z2, z2, function1);
        this.LJJIJ = lifecycle;
        this.LJJIJIIJI = interfaceC1354120lEV;
        this.LJJIJIIJIL = i;
        this.LJJIJIL = true;
        this.LJJIJL = true;
        this.LJJIJLIJ = z;
    }
}
