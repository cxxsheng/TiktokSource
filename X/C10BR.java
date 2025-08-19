package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.game.section.MiniGameNormalSection;
import com.ss.android.ugc.aweme.pad_impl.channel.viewmodel.ChannelDataViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BR, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10BR extends C10BA {
    public C19244910Aq Q;
    public C19244910Aq R;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        ArrayList<C19244910Aq> sectionList;
        ArrayList<C19244910Aq> sectionList2;
        C19244910Aq c19244910Aq;
        ChannelPageResponse channelPageResponse = this.A;
        if (channelPageResponse != null && (sectionList = channelPageResponse.getSectionList()) != null) {
            int size = sectionList.size() - 1;
            if (i < 0) {
                return i;
            }
            if (i < size) {
                ChannelPageResponse channelPageResponse2 = this.A;
                if (channelPageResponse2 != null && (sectionList2 = channelPageResponse2.getSectionList()) != null && (c19244910Aq = sectionList2.get(i)) != null) {
                    return c19244910Aq.LJIIJJI();
                }
                return 0;
            }
            if (i == size) {
                return 10000;
            }
            return 10001;
        }
        return i;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.10B5
                public int a;
                public int b;
                public final int c = 2;
                public int d;
                public int e;
                public boolean f;

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int size;
                    ArrayList<C19244910Aq> sectionList;
                    ChannelPageResponse channelPageResponse;
                    ArrayList<C19244910Aq> sectionList2;
                    C19243710Ae c19243710AeLIZLLL;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (!this.f && (channelPageResponse = this.g.A) != null && (sectionList2 = channelPageResponse.getSectionList()) != null) {
                        C10BR c10br = this.g;
                        C19244910Aq c19244910Aq = sectionList2.get(sectionList2.size() - 1);
                        Intrinsics.checkNotNullExpressionValue(c19244910Aq, "get(...)");
                        C19244910Aq c19244910Aq2 = c19244910Aq;
                        if (c19244910Aq2.LIZLLL() != null) {
                            float fDip2Px = UIUtils.dip2Px(c10br.z, r6.LJFF());
                            float fDip2Px2 = UIUtils.dip2Px(c10br.z, r6.LIZJ());
                            this.a = (int) fDip2Px;
                            this.b = (int) fDip2Px2;
                        }
                        C19243410Ab c19243410AbLJI = c19244910Aq2.LJI();
                        if (c19243410AbLJI != null && (c19243710AeLIZLLL = c19243410AbLJI.LIZLLL()) != null) {
                            this.d = (int) UIUtils.dip2Px(c10br.z, c19243710AeLIZLLL.LIZIZ());
                            this.e = (int) UIUtils.dip2Px(c10br.z, c19243710AeLIZLLL.LIZLLL());
                        }
                        this.f = true;
                    }
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    if (this.g.getItemViewType(childAdapterPosition) != 10001) {
                        return;
                    }
                    ChannelPageResponse channelPageResponse2 = this.g.A;
                    if (channelPageResponse2 != null && (sectionList = channelPageResponse2.getSectionList()) != null) {
                        size = sectionList.size();
                    } else {
                        size = 0;
                    }
                    int i = childAdapterPosition - size;
                    int i2 = this.c;
                    if (i % i2 == 0) {
                        outRect.left = this.d;
                        outRect.right = this.b / 2;
                    } else {
                        outRect.left = this.b / 2;
                        outRect.right = this.e;
                    }
                    if (i >= i2) {
                        outRect.top = this.a;
                    }
                }
            });
            ((GridLayoutManager) layoutManager).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.10Bd
                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.getItemViewType(i) == 10001) {
                        return 1;
                    }
                    return 2;
                }
            });
        }
    }

    @Override // X.C10BA
    public final void LLLLZLLIL(C10BH response) {
        ArrayList<C19244910Aq> sectionList;
        ArrayList<C19244910Aq> sectionList2;
        Intrinsics.checkNotNullParameter(response, "response");
        ChannelPageResponse channelPageResponseLIZ = response.LIZ.LIZ();
        int i = -1;
        if (channelPageResponseLIZ != null && (sectionList = channelPageResponseLIZ.getSectionList()) != null) {
            Iterator<C19244910Aq> it = sectionList.iterator();
            int i2 = 0;
            int i3 = -1;
            while (it.hasNext()) {
                C19244910Aq next = it.next();
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C19244910Aq c19244910Aq = next;
                if (c19244910Aq.LJIIJJI() == PadChannelSectionType.MINI_GAME_LAST_PLAY.getType()) {
                    this.Q = c19244910Aq;
                    i = i2;
                } else if (c19244910Aq.LJIIJJI() == PadChannelSectionType.MINI_GAME_COLLECTION.getType()) {
                    this.R = c19244910Aq;
                    i3 = i2;
                }
                i2 = i4;
            }
            if (i >= 0 && i3 >= 0 && channelPageResponseLIZ != null && (sectionList2 = channelPageResponseLIZ.getSectionList()) != null) {
                sectionList2.remove(i3);
            }
        }
        super.LLLLZLLIL(response);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PadChannelSectionType padChannelSectionType = PadChannelSectionType.BANNER;
        if (i == padChannelSectionType.getType()) {
            Context context = this.z;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2042, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C19248310By(context, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, padChannelSectionType);
        }
        PadChannelSectionType padChannelSectionType2 = PadChannelSectionType.RADIUS_BANNER;
        if (i == padChannelSectionType2.getType()) {
            Context context2 = this.z;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2042, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new C19248310By(context2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, padChannelSectionType2);
        }
        PadChannelSectionType padChannelSectionType3 = PadChannelSectionType.THREE_BANNER;
        if (i == padChannelSectionType3.getType()) {
            Context context3 = this.z;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2042, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            return new C19248310By(context3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, padChannelSectionType3);
        }
        if (i != PadChannelSectionType.MINI_GAME_LAST_PLAY.getType() && i != PadChannelSectionType.MINI_GAME_COLLECTION.getType()) {
            if (i == 10000) {
                final Context context4 = this.z;
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2071, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                return new C10BO(context4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4) { // from class: X.10BN
                    public final DmtTextView f;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
                        Intrinsics.checkNotNullParameter(context4, "context");
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "itemView");
                        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, R.id.sut);
                    }

                    @Override // X.C10BO
                    public final void h2(RecyclerView mRecyclerView, C19244910Aq section, int i2) {
                        C19243710Ae c19243710AeLIZLLL;
                        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
                        Intrinsics.checkNotNullParameter(section, "section");
                        super.h2(mRecyclerView, section, i2);
                        this.f.setText(C19243510Ac.LIZ(section.LJIIIIZZ()));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("bindView ");
                        sb.append((Object) this.f.getText());
                        C109X.LIZLLL("MiniGameNormalSection", StringBuilderCache.release(sb));
                        C19243410Ab c19243410AbLJI = section.LJI();
                        if (c19243410AbLJI != null && (c19243710AeLIZLLL = c19243410AbLJI.LIZLLL()) != null) {
                            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            marginLayoutParams.topMargin = C10BO.i2(Integer.valueOf(c19243710AeLIZLLL.LJ()));
                            marginLayoutParams.leftMargin = C10BO.i2(Integer.valueOf(c19243710AeLIZLLL.LIZIZ()));
                            marginLayoutParams.rightMargin = C10BO.i2(Integer.valueOf(c19243710AeLIZLLL.LIZLLL()));
                            marginLayoutParams.bottomMargin = C10BO.i2(Integer.valueOf(c19243710AeLIZLLL.LIZ()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
                        }
                    }
                };
            }
            if (i == 10001) {
                return new C10BX(parent);
            }
            ChannelDataViewModel channelDataViewModel = this.y;
            Context context5 = this.z;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2070, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, "inflate(...)");
            return new MiniGameNormalSection(channelDataViewModel, context5, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        }
        Context context6 = this.z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2072, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6, "inflate(...)");
        return new C10BS(context6, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ArrayList<C19244910Aq> sectionList;
        C19244910Aq c19244910Aq;
        ArrayList<C19244910Aq> sectionList2;
        C19244810Ap c19244810Ap;
        ArrayList<C19244910Aq> sectionList3;
        C19244910Aq c19244910Aq2;
        T t2;
        ArrayList<C19244910Aq> sectionList4;
        C19244910Aq c19244910Aq3;
        if (viewHolder instanceof C19248310By) {
            ChannelPageResponse channelPageResponse = this.A;
            if (channelPageResponse != null && (sectionList4 = channelPageResponse.getSectionList()) != null && (c19244910Aq3 = sectionList4.get(i)) != null) {
                ((C10BO) viewHolder).h2(this.x, c19244910Aq3, i);
                return;
            }
            return;
        }
        if (viewHolder instanceof C10BS) {
            C10BS c10bs = (C10BS) viewHolder;
            C19244910Aq c19244910Aq4 = this.Q;
            C19244910Aq c19244910Aq5 = this.R;
            RecyclerView parentRecyclerView = this.x;
            c10bs.getClass();
            Intrinsics.checkNotNullParameter(parentRecyclerView, "parentRecyclerView");
            if (c19244910Aq4 == null) {
                t2 = c19244910Aq5;
            } else {
                t2 = c19244910Aq4;
            }
            c10bs.a = t2;
            c10bs.b = false;
            c10bs.g = c19244910Aq5;
            c10bs.h = c19244910Aq4;
            c10bs.c = Integer.valueOf(i);
            if (c19244910Aq4 != null) {
                DmtTextView padLastPlayTitle = c10bs.i;
                Intrinsics.checkNotNullExpressionValue(padLastPlayTitle, "padLastPlayTitle");
                RecyclerView lastPlayRecycleView = c10bs.k;
                Intrinsics.checkNotNullExpressionValue(lastPlayRecycleView, "lastPlayRecycleView");
                c10bs.l2(parentRecyclerView, c19244910Aq4, padLastPlayTitle, lastPlayRecycleView);
            }
            if (c19244910Aq5 != null) {
                DmtTextView gameCollectionTitle = c10bs.j;
                Intrinsics.checkNotNullExpressionValue(gameCollectionTitle, "gameCollectionTitle");
                RecyclerView collectionRecycleView = c10bs.l;
                Intrinsics.checkNotNullExpressionValue(collectionRecycleView, "collectionRecycleView");
                c10bs.l2(parentRecyclerView, c19244910Aq5, gameCollectionTitle, collectionRecycleView);
                ArrayList<C19244810Ap> arrayListLIZJ = c19244910Aq5.LIZJ();
                if (arrayListLIZJ == null || !arrayListLIZJ.isEmpty()) {
                    return;
                }
            }
            c10bs.f3882m.setVisibility(4);
            return;
        }
        if (viewHolder instanceof C10BN) {
            ChannelPageResponse channelPageResponse2 = this.A;
            if (channelPageResponse2 != null && (sectionList3 = channelPageResponse2.getSectionList()) != null && (c19244910Aq2 = sectionList3.get(i)) != null) {
                ((C10BO) viewHolder).h2(this.x, c19244910Aq2, i);
                return;
            }
            return;
        }
        if (viewHolder instanceof C10BX) {
            ChannelPageResponse channelPageResponse3 = this.A;
            if (channelPageResponse3 == null || (sectionList2 = channelPageResponse3.getSectionList()) == null) {
                return;
            }
            int size = i - sectionList2.size();
            C19244910Aq c19244910Aq6 = sectionList2.get(sectionList2.size() - 1);
            Intrinsics.checkNotNullExpressionValue(c19244910Aq6, "get(...)");
            C19244910Aq c19244910Aq7 = c19244910Aq6;
            ArrayList<C19244810Ap> arrayListLIZJ2 = c19244910Aq7.LIZJ();
            if (arrayListLIZJ2 != null && (c19244810Ap = arrayListLIZJ2.get(size)) != null) {
                ((C10BY) viewHolder).h2(new C19246010Bb(c19244810Ap, C19243510Ac.LIZ(c19244910Aq7.LJIIIIZZ()), sectionList2.size() - 1));
                return;
            }
            return;
        }
        ChannelPageResponse channelPageResponse4 = this.A;
        if (channelPageResponse4 == null || (sectionList = channelPageResponse4.getSectionList()) == null || (c19244910Aq = sectionList.get(i)) == null) {
            return;
        }
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.channel.game.section.MiniGameNormalSection");
        ((C10BO) viewHolder).h2(this.x, c19244910Aq, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10BR(C10CJ pageKey, RecyclerView recyclerView, ChannelDataViewModel mainViewModel, Context ctx) {
        super(pageKey, "", recyclerView, mainViewModel, ctx);
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(mainViewModel, "mainViewModel");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }
}
