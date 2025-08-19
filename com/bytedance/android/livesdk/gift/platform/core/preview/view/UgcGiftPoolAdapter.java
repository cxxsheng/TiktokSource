package com.bytedance.android.livesdk.gift.platform.core.preview.view;

import X.AbstractC21232717wI;
import X.C1415305Zc;
import X.C1621630sBy;
import X.C21232317wE;
import X.C21232417wF;
import X.C21232517wG;
import Y.ACListenerS69S0100000_32;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftPoolViewModel;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class UgcGiftPoolAdapter extends AbstractC21232717wI<InteractGiftViewHolder> {
    public final RecyclerView a;
    public final UgcGiftPoolViewModel b;
    public final List<C21232417wF> c;
    public List<C21232417wF> d;
    public List<Long> e;
    public List<Long> f;
    public int g;
    public String h;

    public final class InteractGiftViewHolder extends RecyclerView.ViewHolder {
        public final View a;
        public final HSImageView b;
        public final TextView c;
        public final TextView d;
        public final TextView e;
        public final Lazy f;
        public final /* synthetic */ UgcGiftPoolAdapter g;

        public final C21232517wG j2() {
            return (C21232517wG) this.f.getValue();
        }

        public final C1415305Zc i2(long j) {
            List<C21232417wF> list = this.g.d;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((C21232417wF) it.next()).LIZ));
            }
            if (arrayList.contains(Long.valueOf(j))) {
                return new C1415305Zc(R.drawable.__res_0x7f086d80, R.string.__res_0x7f119b3d, new ALambdaS557S0200000_32(this.g, this, 31));
            }
            return new C1415305Zc(R.drawable.__res_0x7f086032, R.string.__res_0x7f119b44, new ALambdaS557S0200000_32(this.g, this, 32));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InteractGiftViewHolder(UgcGiftPoolAdapter ugcGiftPoolAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.g = ugcGiftPoolAdapter;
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
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zzv);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(itemView, 77));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS69S0100000_32(this, 6));
        }

        public final void h2(boolean z, C21232417wF c21232417wF) {
            UgcGiftSelectView ugcGiftSelectView;
            if (z) {
                C21232517wG c21232517wGJ2 = j2();
                if (!c21232517wGJ2.LIZIZ || (ugcGiftSelectView = c21232517wGJ2.LIZJ) == null || ugcGiftSelectView.getVisibility() != 0) {
                    c21232417wF.LJFF = true;
                    j2().LIZ(i2(c21232417wF.LIZ));
                    j2().LIZJ(0);
                    j2().LJ();
                    this.a.setVisibility(8);
                    if (this.g.g == 1) {
                        C21232317wE.LIZ().LIZ();
                        j2().LIZLLL();
                        C21232317wE.LIZ().LIZLLL(c21232417wF.LIZIZ, c21232417wF.LIZ, new ALambdaS874S0100000_43(this, 76));
                        return;
                    }
                    return;
                }
                return;
            }
            j2().LIZJ(8);
            j2().getClass();
            j2().LJFF();
            this.a.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // X.AbstractC21232717wI
    public final void LLLLJI(List<C21232417wF> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.c).addAll(data);
        notifyItemInserted(getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3c70, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new InteractGiftViewHolder(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    public UgcGiftPoolAdapter(RecyclerView recyclerView, UgcGiftPoolViewModel viewModel) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = recyclerView;
        this.b = viewModel;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = CollectionsKt__CollectionsKt.emptyList();
        this.f = new ArrayList();
        this.h = "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InteractGiftViewHolder holder = (InteractGiftViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C21232417wF c21232417wF = (C21232417wF) CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (c21232417wF != null) {
            holder.getClass();
            holder.c.setAlpha(1.0f);
            holder.c.setText(c21232417wF.LIZJ);
            holder.d.setVisibility(0);
            TextView textView = holder.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c21232417wF.LIZLLL);
            sb.append(' ');
            sb.append(LiveCoinConfigUtils.INSTANCE.getCurrencyDesc());
            textView.setText(StringBuilderCache.release(sb));
            holder.d.requestLayout();
            IImageModel iImageModel = c21232417wF.LJ;
            if (iImageModel != null) {
                ImageLoader.LJI(holder.b, iImageModel, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b5d), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070b5d));
            }
            holder.j2().LIZIZ(c21232417wF.LJ, c21232417wF.LIZJ, String.valueOf(c21232417wF.LIZLLL), holder.i2(c21232417wF.LIZ));
            holder.h2(c21232417wF.LJFF, c21232417wF);
            holder.a.setBackgroundResource(R.drawable.__res_0x7f086d7e);
            List<C21232417wF> list = holder.g.d;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((C21232417wF) it.next()).LIZ));
            }
            if (arrayList.contains(Long.valueOf(c21232417wF.LIZ))) {
                holder.e.setVisibility(0);
                holder.e.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b39));
                holder.e.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f06233d));
                holder.e.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086847));
                return;
            }
            holder.e.setVisibility(8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002d, code lost:
    
        if (r5.hasNext() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        r3 = (X.C21232417wF) r5.next();
        r1 = r7.LIZ;
        r4 = new java.util.ArrayList(kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r1, 10));
        r2 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        if (r2.hasNext() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        r4.add(java.lang.Long.valueOf(((X.C21232417wF) r2.next()).LIZ));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (r4.contains(java.lang.Long.valueOf(r3.LIZ)) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0068, code lost:
    
        r3.LJFF = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0023, code lost:
    
        r5 = r7.LIZIZ.iterator();
     */
    @Override // X.AbstractC21232717wI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLIL(X.C21231917wA r7, int r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = "ugcGiftData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "clickFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.List<X.17wF> r0 = r7.LIZIZ
            java.util.Iterator r2 = r0.iterator()
        L10:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.17wF r0 = (X.C21232417wF) r0
            boolean r0 = r0.LJFF
            if (r0 == 0) goto L10
            if (r1 != 0) goto L6b
        L23:
            java.util.List<X.17wF> r0 = r7.LIZIZ
            java.util.Iterator r5 = r0.iterator()
        L29:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r3 = r5.next()
            X.17wF r3 = (X.C21232417wF) r3
            java.util.List<X.17wF> r1 = r7.LIZ
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r2 = r1.iterator()
        L46:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r2.next()
            X.17wF r0 = (X.C21232417wF) r0
            long r0 = r0.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r4.add(r0)
            goto L46
        L5c:
            long r0 = r3.LIZ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto L29
            r0 = 1
            r3.LJFF = r0
        L6b:
            java.util.List<X.17wF> r0 = r7.LIZ
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
            r6.d = r0
            java.util.List<java.lang.Long> r0 = r7.LIZJ
            r6.e = r0
            r6.g = r8
            r6.h = r9
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r6.f = r1
            java.util.List<java.lang.Long> r0 = r7.LIZLLL
            r1.addAll(r0)
            java.util.List<X.17wF> r1 = r7.LIZIZ
            java.util.List<X.17wF> r0 = r6.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<X.17wF> r0 = r6.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            r6.notifyDataSetChanged()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftPoolAdapter.LLLLIL(X.17wA, int, java.lang.String):void");
    }
}
