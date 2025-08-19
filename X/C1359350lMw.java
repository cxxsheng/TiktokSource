package X;

import Y.AObjectS166S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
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
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.effectmanager.common.utils.NetworkUtils;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1359350lMw extends BaseInfoStickerListView<InfoStickerEffect> implements InterfaceC1359580lNJ<InfoStickerEffect> {
    public final LifecycleOwner LJJIJ;
    public final InterfaceC1354460lF3<InfoStickerEffect> LJJIJIIJI;
    public final int LJJIJIIJIL;
    public final boolean LJJIJIL;
    public final boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public final String LJJIL;
    public String LJJIZ;
    public int LJJJ;
    public C1359370lMy LJJJI;
    public C1359390lN0 LJJJIL;
    public TextView LJJJJ;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final LifecycleOwner LJIIIZ() {
        return this.LJJIJ;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIIJ() {
        return this.LJJIJIIJIL;
    }

    @Override // X.InterfaceC1359580lNJ
    public final String i1() {
        return this.LJJIZ;
    }

    @Override // X.InterfaceC1359580lNJ
    public final void I7() {
        InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3 = this.LJJIJIIJI;
        if (interfaceC1354460lF3 != null) {
            interfaceC1354460lF3.I7();
        }
    }

    @Override // X.InterfaceC1359580lNJ
    public final void Jg() {
        InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3 = this.LJJIJIIJI;
        if (interfaceC1354460lF3 != null) {
            interfaceC1354460lF3.Jg();
        }
    }

    @Override // X.InterfaceC1359580lNJ
    public final void Kg() {
        TextView textView = this.LJJJJ;
        if (textView != null) {
            textView.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(0, 0));
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lMy, androidx.recyclerview.widget.RecyclerView$Adapter<androidx.recyclerview.widget.RecyclerView$ViewHolder>] */
    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJJI() {
        final RecyclerView.Adapter<RecyclerView.ViewHolder> adapterLJJI = super.LJJI();
        if (this.LJJIJL && !this.LJJIJLIJ) {
            ?? r0 = new AbstractC1021210cZY(this, adapterLJJI) { // from class: X.0lMy
                public final /* synthetic */ C1359350lMw d;

                @Override // X.AbstractC1021210cZY
                public final void LLLLL(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                }

                @Override // X.AbstractC1021210cZY
                public final RecyclerView.ViewHolder LLJLLL(ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    C1359350lMw c1359350lMw = this.d;
                    c1359350lMw.getClass();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3748, parent, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.r_j_res_0x7f0a78b5);
                    c1359350lMw.LJJJJ = textView;
                    if (textView != null) {
                        textView.setText(c1359350lMw.LJJIL);
                    }
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    RecyclerView.ViewHolder viewHolder = new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0eVT
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                    c1359350lMw.getClass();
                    Intrinsics.checkNotNull(viewHolder);
                    return viewHolder;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(adapterLJJI, true);
                    Intrinsics.checkNotNullParameter(adapterLJJI, "delegate");
                    this.d = this;
                }
            };
            this.LJJJI = r0;
            return r0;
        }
        return adapterLJJI;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView, X.InterfaceC1359640lNP
    public final void destroy() {
        MutableLiveData mutableLiveDataG3;
        super.destroy();
        InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3 = this.LJJIJIIJI;
        if (interfaceC1354460lF3 != null && (mutableLiveDataG3 = interfaceC1354460lF3.G3()) != null) {
            mutableLiveDataG3.removeObservers(this.LJJIJ);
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
            this.LJJJIL = c1359390lN0;
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIILL(int i) {
        C1359370lMy c1359370lMy;
        if (this.LJJIJL && !this.LJJIJLIJ && (c1359370lMy = this.LJJJI) != null) {
            i -= c1359370lMy.LLLLJI();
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
        c703340RbdLJJIII.LIZ(CommonUiState.EMPTY, AFLambdaS353S0000000_1.get$arr$(497));
        return c703340RbdLJJIII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZI(RecyclerView.ViewHolder viewHolder) {
        String str;
        MutableLiveData mutableLiveDataMa;
        TextView textView = ((C1359390lN0) viewHolder).a;
        if (textView != null) {
            InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3 = this.LJJIJIIJI;
            if (interfaceC1354460lF3 != null && (mutableLiveDataMa = interfaceC1354460lF3.ma()) != null) {
                str = (String) mutableLiveDataMa.getValue();
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    @Override // X.InterfaceC1359580lNJ
    public final void q8(String str) {
        String str2 = this.LJJIZ;
        InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3 = this.LJJIJIIJI;
        if ((interfaceC1354460lF3 == null || interfaceC1354460lF3.q8(str)) && !Intrinsics.areEqual(str, str2)) {
            Kg();
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJIILIIL(LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        super.LJIILIIL(lifecycle);
        InterfaceC1354460lF3<InfoStickerEffect> interfaceC1354460lF3 = this.LJJIJIIJI;
        if (interfaceC1354460lF3 != null) {
            interfaceC1354460lF3.G3().observe(lifecycle, new AObjectS166S0100000_29(this, 279));
            interfaceC1354460lF3.ma().observe(lifecycle, new AObjectS166S0100000_29(this, 280));
        }
        LJIIJJI().addOnScrollListener(new ASListenerS19S0100000_29(this, 31));
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public RecyclerView LJJIIJ(View content) {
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

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJJIIJZLJL(CommonUiState pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        int i = C0MAD.LIZ[pageState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                super.LJJIIJZLJL(pageState);
                return;
            }
            Jg();
            TextView textView = this.LJJJJ;
            if (textView == null) {
                return;
            }
            textView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this.LIZ, 64.0f)));
            return;
        }
        if (NetworkUtils.isNetworkAvailable(this.LIZ)) {
            Jg();
            TextView textView2 = this.LJJJJ;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(this.LIZ, 64.0f)));
            return;
        }
        super.LJJIIJZLJL(pageState);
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
            if ((viewHolderFindViewHolderForAdapterPosition instanceof C1360290lOS) && (abstractC1359430lN4 = (AbstractC1359430lN4) viewHolderFindViewHolderForAdapterPosition) != null) {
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
    public final void LJ(RecyclerView.ViewHolder holder, int i, InfoStickerEffect sticker, CommonDataState state, Integer num) {
        AbstractC1359430lN4 abstractC1359430lN4;
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((holder instanceof C1360290lOS) && (abstractC1359430lN4 = (AbstractC1359430lN4) holder) != null) {
            int i2 = this.LJJJ;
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
    public C1359350lMw(Context context, LifecycleOwner lifecycle, InterfaceC1354460lF3 interfaceC1354460lF3, InterfaceC1359130lMa interfaceC1359130lMa, ViewGroup viewGroup, int i, String noStickerHint, Function1 function1) {
        boolean z = true;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(noStickerHint, "noStickerHint");
        super(context, lifecycle, interfaceC1354460lF3, interfaceC1359130lMa, viewGroup, i, z, z, z, function1);
        this.LJJIJ = lifecycle;
        this.LJJIJIIJI = interfaceC1354460lF3;
        this.LJJIJIIJIL = i;
        this.LJJIJIL = true;
        this.LJJIJL = true;
        this.LJJIJLIJ = false;
        this.LJJIL = noStickerHint;
    }
}
