package com.bytedance.android.livesdk.gift.platform.core.preview.view;

import X.AbstractC21232717wI;
import X.C1415305Zc;
import X.C1621630sBy;
import X.C1641990sio;
import X.C21198317qk;
import X.C21231917wA;
import X.C21232217wD;
import X.C21232317wE;
import X.C21232417wF;
import X.C21232517wG;
import Y.ACListenerS69S0100000_32;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.PanelOperationState;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UgcGiftSaleAdapter extends AbstractC21232717wI<InteractGiftViewHolder> {
    public final Context a;
    public final RecyclerView b;
    public final UgcGiftDialogViewModel c;
    public final List<C21232417wF> d;
    public List<Long> e;
    public final List<Long> f;
    public int g;
    public String h;

    public final class InteractGiftViewHolder extends RecyclerView.ViewHolder {
        public final View a;
        public final HSImageView b;
        public final TextView c;
        public final TextView d;
        public final Lazy e;
        public final TextView f;
        public final /* synthetic */ UgcGiftSaleAdapter g;

        public final C21232517wG j2() {
            return (C21232517wG) this.e.getValue();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final C1415305Zc i2(long j) {
            if (C21232217wD.LIZ[((PanelOperationState) this.g.c.e.c).ordinal()] == 1) {
                if (this.g.e.contains(Long.valueOf(j))) {
                    return new C1415305Zc(R.drawable.__res_0x7f086d80, R.string.__res_0x7f119b3a, new ALambdaS557S0200000_32(this.g, this, 33));
                }
                return new C1415305Zc(R.drawable.__res_0x7f086d85, R.string.__res_0x7f119b3b, new ALambdaS557S0200000_32(this.g, this, 34));
            }
            return new C1415305Zc(R.drawable.__res_0x7f086d80, R.string.__res_0x7f119b3d, new ALambdaS557S0200000_32(this.g, this, 35));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InteractGiftViewHolder(UgcGiftSaleAdapter ugcGiftSaleAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.g = ugcGiftSaleAdapter;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.emv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j0n);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j02);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f43);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(itemView, 80));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zzv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS69S0100000_32(this, 7));
        }

        public final void h2(boolean z, C21232417wF c21232417wF) {
            UgcGiftSelectView ugcGiftSelectView;
            if (z) {
                C21232517wG c21232517wGJ2 = j2();
                if (!c21232517wGJ2.LIZIZ || (ugcGiftSelectView = c21232517wGJ2.LIZJ) == null || ugcGiftSelectView.getVisibility() != 0) {
                    j2().LIZJ(0);
                    j2().LJ();
                    this.a.setVisibility(8);
                    c21232417wF.LJFF = true;
                    j2().LIZ(i2(c21232417wF.LIZ));
                    if (this.g.g == 1) {
                        C21232317wE.LIZ().LIZ();
                        j2().LIZLLL();
                        C21232317wE.LIZ().LIZLLL(c21232417wF.LIZIZ, c21232417wF.LIZ, new ALambdaS874S0100000_43(this, 79));
                        return;
                    }
                    return;
                }
                return;
            }
            j2().LIZJ(8);
            j2().getClass();
            this.a.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // X.AbstractC21232717wI
    public final void LLLLL() {
        InteractGiftViewHolder interactGiftViewHolder;
        long j;
        this.c.LIZ(this.e, this.f, PanelOperationState.Top);
        Iterator it = ((ArrayList) this.d).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((C21232417wF) it.next()).LJFF) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0 && 1 != 0) {
            int iIntValue = numValueOf.intValue();
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(iIntValue);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof InteractGiftViewHolder) && (interactGiftViewHolder = (InteractGiftViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(this.d, iIntValue);
                if (c21232417wF != null) {
                    j = c21232417wF.LIZ;
                } else {
                    j = 0;
                }
                interactGiftViewHolder.j2().LIZ(interactGiftViewHolder.i2(j));
            }
        }
    }

    @Override // X.AbstractC21232717wI
    public final void LLLLLIL() {
        InteractGiftViewHolder interactGiftViewHolder;
        long j;
        Iterator it = ((ArrayList) this.d).iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((C21232417wF) it.next()).LJFF) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0 && 1 != 0) {
            int iIntValue = numValueOf.intValue();
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(iIntValue);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof InteractGiftViewHolder) && (interactGiftViewHolder = (InteractGiftViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(this.d, iIntValue);
                if (c21232417wF != null) {
                    j = c21232417wF.LIZ;
                } else {
                    j = 0;
                }
                interactGiftViewHolder.j2().LIZ(interactGiftViewHolder.i2(j));
            }
        }
    }

    public final void LLLLLILLIL(int i) {
        List<Long> list = this.e;
        if (list.size() >= 4) {
            CollectionsKt__MutableCollectionsKt.removeLast(list);
        }
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c21232417wF != null) {
            this.e.add(0, Long.valueOf(c21232417wF.LIZ));
        }
        C1641990sio.LIZ(i, 0, this.d);
        notifyDataSetChanged();
        C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f119b4a), 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c70, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new InteractGiftViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InteractGiftViewHolder holder = (InteractGiftViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (c21232417wF != null) {
            holder.getClass();
            holder.c.setText(c21232417wF.LIZJ);
            holder.d.setVisibility(0);
            TextView textView = holder.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c21232417wF.LIZLLL);
            sb.append(' ');
            LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
            sb.append(liveCoinConfigUtils.getCurrencyDesc());
            textView.setText(StringBuilderCache.release(sb));
            holder.d.requestLayout();
            IImageModel iImageModel = c21232417wF.LJ;
            if (iImageModel != null) {
                ImageLoader.LJI(holder.b, iImageModel, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b5d), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b5d));
            }
            C21232517wG c21232517wGJ2 = holder.j2();
            IImageModel iImageModel2 = c21232417wF.LJ;
            String str = c21232417wF.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c21232417wF.LIZLLL);
            sb2.append(' ');
            sb2.append(liveCoinConfigUtils.getCurrencyDesc());
            c21232517wGJ2.LIZIZ(iImageModel2, str, StringBuilderCache.release(sb2), holder.i2(c21232417wF.LIZ));
            holder.h2(c21232417wF.LJFF, c21232417wF);
            if (holder.g.e.contains(Long.valueOf(c21232417wF.LIZ))) {
                holder.f.setVisibility(0);
                holder.f.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b4c));
                holder.f.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06233f));
                holder.f.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08684a));
                return;
            }
            holder.f.setVisibility(8);
        }
    }

    public UgcGiftSaleAdapter(Context context, RecyclerView recyclerView, UgcGiftDialogViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = context;
        this.b = recyclerView;
        this.c = viewModel;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = "";
    }

    @Override // X.AbstractC21232717wI
    public final void LLLLIL(C21231917wA ugcGiftData, int i, String clickFrom) {
        Intrinsics.checkNotNullParameter(ugcGiftData, "ugcGiftData");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        this.g = i;
        this.h = clickFrom;
        ((ArrayList) this.f).clear();
        this.e.clear();
        this.e.addAll(ugcGiftData.LIZJ);
        ((ArrayList) this.f).addAll(ugcGiftData.LIZLLL);
        List<C21232417wF> list = ugcGiftData.LIZ;
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(list);
        notifyDataSetChanged();
    }
}
