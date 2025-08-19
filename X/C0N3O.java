package X;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.ChannelAdapter;
import com.bytedance.android.shopping.mall.homepage.card.headercard.channel.ChannelLayoutManager;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N3O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N3O extends AbstractC590900Mzl<HeaderCardData> {
    public final float LIZLLL;
    public final RecyclerView LJ;
    public final View LJFF;
    public final ChannelAdapter LJI;

    @Override // X.InterfaceC586770Mt6
    public final String getName() {
        return "CHANNEL_AREA";
    }

    @Override // X.InterfaceC586770Mt6
    public final void onCreate() {
        RecyclerView recyclerView = this.LJ;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
            recyclerView.setLayoutManager(new ChannelLayoutManager(this.LJI, this.LIZIZ));
            ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
            Double dValueOf = Double.valueOf(0.5d);
            Context context = this.LIZIZ;
            eCDensityUtil.getClass();
            final int iLIZJ = ECDensityUtil.LIZJ(dValueOf, context, true);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ) { // from class: X.0NPD
                public final int a;

                {
                    this.a = iLIZJ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    GridLayoutManager gridLayoutManager;
                    int i;
                    int i2;
                    int i3;
                    int spanSize;
                    GridLayoutManager gridLayoutManager2;
                    GridLayoutManager.SpanSizeLookup spanSizeLookup;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                        int spanCount = gridLayoutManager.getSpanCount();
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        if (adapter != null) {
                            int itemCount = adapter.getItemCount();
                            int i4 = 0;
                            int i5 = 0;
                            int i6 = 0;
                            int i7 = 0;
                            for (int i8 = 0; i8 < itemCount; i8++) {
                                RecyclerView.LayoutManager layoutManager2 = parent.getLayoutManager();
                                if ((layoutManager2 instanceof GridLayoutManager) && (gridLayoutManager2 = (GridLayoutManager) layoutManager2) != null && (spanSizeLookup = gridLayoutManager2.getSpanSizeLookup()) != null) {
                                    spanSize = spanSizeLookup.getSpanSize(i8);
                                } else {
                                    spanSize = 0;
                                }
                                if (i8 <= childAdapterPosition) {
                                    i6 += spanSize;
                                }
                                if (i8 < childAdapterPosition) {
                                    i7 += spanSize;
                                }
                                i5 += spanSize;
                            }
                            int i9 = this.a;
                            if (i5 - i6 < spanCount) {
                                i = 0;
                            } else {
                                i = i9;
                            }
                            if (i6 % spanCount == 0) {
                                i2 = 0;
                            } else {
                                i2 = i9;
                            }
                            if (i6 <= spanCount) {
                                i3 = 0;
                            } else {
                                i3 = i9;
                            }
                            if (i7 % spanCount != 0) {
                                i4 = i9;
                            }
                            outRect.set(i4, i3, i2, i);
                        }
                    }
                }
            });
            recyclerView.setAdapter(this.LJI);
            ChannelAdapter channelAdapter = this.LJI;
            channelAdapter.getClass();
            channelAdapter.d = recyclerView;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N3O(View cardView, C590830Mze mallContext) {
        super(cardView, mallContext);
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        Intrinsics.checkNotNullParameter(mallContext, "mallContext");
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context = this.LIZIZ;
        eCDensityUtil.getClass();
        this.LIZLLL = ECDensityUtil.LIZJ(12, context, true);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.vfy);
        if (recyclerView != null) {
            recyclerView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0N3P
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    if (view != null && outline != null) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ.LIZLLL);
                    }
                }
            });
            recyclerView.setClipToOutline(true);
        } else {
            recyclerView = null;
        }
        this.LJ = recyclerView;
        this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id._4my_res_0x7f0ac6b1);
        this.LJI = new ChannelAdapter(mallContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    @Override // X.InterfaceC586770Mt6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "itemId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            if (r5 == 0) goto L73
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$MiddleArea r0 = r5.getMiddleArea()
            if (r0 == 0) goto L68
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$ChannelCards r0 = r0.getActivityList()
            if (r0 == 0) goto L68
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto L66
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$MiddleArea r0 = r5.getMiddleArea()
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$ChannelCards r0 = r0.getActivityList()
            java.util.List r0 = r0.getData()
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L68
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$MiddleArea r0 = r5.getMiddleArea()
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$ChannelCards r0 = r0.getActivityList()
            java.util.List r0 = r0.getData()
        L3e:
            if (r0 == 0) goto L73
            java.util.Iterator r2 = r0.iterator()
        L44:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r0 = r2.next()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L44
            java.util.Iterator r1 = r0.iterator()
        L56:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r1.next()
            if (r0 == 0) goto L56
            r3.add(r0)
            goto L56
        L66:
            if (r5 == 0) goto L73
        L68:
            com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData$ChannelCards r0 = r5.getChannelCards()
            if (r0 == 0) goto L73
            java.util.List r0 = r0.getData()
            goto L3e
        L73:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L8a
            android.view.View r1 = r4.LJFF
            if (r1 == 0) goto L82
            r0 = 8
            r1.setVisibility(r0)
        L82:
            com.bytedance.android.shopping.mall.homepage.card.headercard.channel.ChannelAdapter r0 = r4.LJI
            r0.c = r3
            r0.notifyDataSetChanged()
            return
        L8a:
            android.view.View r1 = r4.LJFF
            if (r1 == 0) goto L82
            r0 = 0
            r1.setVisibility(r0)
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0N3O.LIZ(com.bytedance.android.shopping.mall.homepage.card.headercard.model.HeaderCardData, java.lang.String):void");
    }
}
