package X;

import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder;
import com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem;
import com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882200YcR extends RecyclerView.Adapter<SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder> {
    public final ItemMobParam a;
    public final RecommendWordMob b;
    public final SearchResultParam c;
    public final ECSearchParam d;
    public final Integer e;
    public List<? extends RelatedSearchWordItem> f;
    public int g;
    public String h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends RelatedSearchWordItem> list = this.f;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0011 A[RETURN] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemViewType(int r4) {
        /*
            r3 = this;
            java.util.List<? extends com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem> r0 = r3.f
            r2 = 0
            if (r0 == 0) goto Lb
            java.lang.Object r2 = r0.get(r4)
            com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem r2 = (com.ss.android.ugc.aweme.discover.model.RelatedSearchWordItem) r2
        Lb:
            int r0 = r3.g
            r1 = 1
            switch(r0) {
                case 2: goto L22;
                case 3: goto L12;
                case 4: goto L24;
                case 5: goto L26;
                case 6: goto L28;
                case 7: goto L2a;
                default: goto L11;
            }
        L11:
            return r1
        L12:
            if (r2 == 0) goto L11
            com.ss.android.ugc.aweme.discover.model.suggest.Word r0 = r2.getWord()
            if (r0 == 0) goto L11
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r0.getWordImg()
            if (r0 == 0) goto L11
            r1 = 3
            return r1
        L22:
            r1 = 2
            return r1
        L24:
            r1 = 4
            return r1
        L26:
            r1 = 5
            return r1
        L28:
            r1 = 6
            return r1
        L2a:
            r1 = 7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C882200YcR.getItemViewType(int):int");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        RelatedSearchWordItem relatedSearchWordItem;
        SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder viewHolder2 = (SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        List<? extends RelatedSearchWordItem> list = this.f;
        if (list != null && (relatedSearchWordItem = list.get(i)) != null) {
            viewHolder2.LJJII(this.a);
            viewHolder2.h = this.d;
            viewHolder2.i = this.c;
            viewHolder2.s2(relatedSearchWordItem, i, this.b, this.h);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f76, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.e, 6);
                    }
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f6a, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    final Integer num = this.e;
                    return new SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, num) { // from class: X.0YcV
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, num, 4);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "itemView");
                        }

                        @Override // com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder
                        public final void s2(RelatedSearchWordItem relatedSearchWordItem, int i2, RecommendWordMob recommendWordMob, String str) {
                            UrlModel wordImg;
                            Intrinsics.checkNotNullParameter(relatedSearchWordItem, "relatedSearchWordItem");
                            Intrinsics.checkNotNullParameter(recommendWordMob, "recommendWordMob");
                            super.s2(relatedSearchWordItem, i2, recommendWordMob, str);
                            Word word = relatedSearchWordItem.getWord();
                            if (word != null) {
                                wordImg = word.getWordImg();
                            } else {
                                wordImg = null;
                            }
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(wordImg));
                            lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l_4_res_0x7f0a52a6));
                            lightenImageRequestBuilderLoad.display();
                        }
                    };
                }
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f68, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                final Integer num2 = this.e;
                return new SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, num2) { // from class: X.0YcT
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, true, 6.0f, num2);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "itemView");
                    }

                    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder
                    public final void s2(RelatedSearchWordItem relatedSearchWordItem, int i2, RecommendWordMob recommendWordMob, String str) {
                        UrlModel wordImg;
                        Intrinsics.checkNotNullParameter(relatedSearchWordItem, "relatedSearchWordItem");
                        Intrinsics.checkNotNullParameter(recommendWordMob, "recommendWordMob");
                        super.s2(relatedSearchWordItem, i2, recommendWordMob, str);
                        Word word = relatedSearchWordItem.getWord();
                        if (word != null) {
                            wordImg = word.getWordImg();
                        } else {
                            wordImg = null;
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(wordImg));
                        lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l_4_res_0x7f0a52a6));
                        lightenImageRequestBuilderLoad.display();
                    }
                };
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f69, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            final Integer num3 = this.e;
            return new SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, num3) { // from class: X.0YcU
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, num3, 4);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "itemView");
                }

                @Override // com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder
                public final void s2(RelatedSearchWordItem relatedSearchWordItem, int i2, RecommendWordMob recommendWordMob, String str) {
                    UrlModel wordImg;
                    Intrinsics.checkNotNullParameter(relatedSearchWordItem, "relatedSearchWordItem");
                    Intrinsics.checkNotNullParameter(recommendWordMob, "recommendWordMob");
                    super.s2(relatedSearchWordItem, i2, recommendWordMob, str);
                    Word word = relatedSearchWordItem.getWord();
                    if (word != null) {
                        wordImg = word.getWordImg();
                    } else {
                        wordImg = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(wordImg));
                    lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l_4_res_0x7f0a52a6));
                    lightenImageRequestBuilderLoad.display();
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f77, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        final Integer num4 = this.e;
        return new SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, num4) { // from class: X.0YcS
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, num4, 6);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "itemView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.l_4_res_0x7f0a52a6).setOutlineProvider(new ViewOutlineProvider() { // from class: X.046Z
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C938603ev.LIZ(4));
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.l_4_res_0x7f0a52a6).setClipToOutline(true);
                if (num4 != null) {
                    int iIntValue = num4.intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id.l_4_res_0x7f0a52a6).setBackgroundColor(C1184560gp1.LIZIZ(getContext(), R.color.__res_0x7f06002d, iIntValue, false));
                    ((AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, R.id._3lo_res_0x7f0ac033)).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C1184560gp1.LIZJ(R.drawable.__res_0x7f0854ab, iIntValue, getContext()), (Drawable) null);
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityRelatedWordsViewHolder.RelatedSearchViewHolder
            public final void s2(RelatedSearchWordItem relatedSearchWordItem, int i2, RecommendWordMob recommendWordMob, String str) {
                UrlModel wordImg;
                Intrinsics.checkNotNullParameter(relatedSearchWordItem, "relatedSearchWordItem");
                Intrinsics.checkNotNullParameter(recommendWordMob, "recommendWordMob");
                super.s2(relatedSearchWordItem, i2, recommendWordMob, str);
                Word word = relatedSearchWordItem.getWord();
                if (word != null) {
                    wordImg = word.getWordImg();
                } else {
                    wordImg = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(wordImg));
                lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.l_4_res_0x7f0a52a6));
                lightenImageRequestBuilderLoad.display();
            }
        };
    }

    public C882200YcR(ItemMobParam itemMobParam, RecommendWordMob recommendWordMob, SearchResultParam searchResultParam, ECSearchParam eCSearchParam, Integer num) {
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(recommendWordMob, "recommendWordMob");
        this.a = itemMobParam;
        this.b = recommendWordMob;
        this.c = searchResultParam;
        this.d = eCSearchParam;
        this.e = num;
        this.g = 1;
    }
}
