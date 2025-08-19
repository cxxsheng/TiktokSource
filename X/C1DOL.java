package X;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.ChartItem;
import com.ss.android.ugc.aweme.music.uipack.view.ChartRankView;
import com.ss.android.ugc.aweme.music.uipack.view.helper.WrapLinearLayoutManager;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOL, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DOL extends RecyclerView.ViewHolder {
    public final C1DOO a;
    public C2259191DNy b;
    public final RecyclerView c;
    public final TextView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DOL(View itemView, C1DOM c1dom) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c1dom;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wmm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        WrapLinearLayoutManager wrapLinearLayoutManager = new WrapLinearLayoutManager(itemView.getContext());
        wrapLinearLayoutManager.setInitialPrefetchItemCount(3);
        recyclerView.setLayoutManager(wrapLinearLayoutManager);
        recyclerView.setOverScrollMode(2);
        recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: X.1DOH
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                LinkedList<ChartItem> linkedList;
                C2259191DNy c2259191DNy = this.a.b;
                if (c2259191DNy != null && (linkedList = c2259191DNy.LIZ) != null) {
                    return linkedList.size();
                }
                return 0;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [X.1DOK] */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e43, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                final C1DOL c1dol = this.a;
                return new C1DOI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new C1DON() { // from class: X.1DOK
                    @Override // X.C1DON
                    public final void LIZ(C2259071DNm musicCollectionItem) {
                        Intrinsics.checkNotNullParameter(musicCollectionItem, "musicCollectionItem");
                        C1DOO c1doo = c1dol.a;
                        if (c1doo != null) {
                            c1doo.LIZ(musicCollectionItem);
                        }
                    }
                });
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                LinkedList<ChartItem> linkedList;
                ChartItem chartItem;
                C1DOI c1doi;
                String strLIZJ;
                C2259071DNm chartInfo;
                String strLIZLLL;
                C2259071DNm chartInfo2;
                Long chartBgColor;
                C2259071DNm chartInfo3;
                String strLIZLLL2;
                UrlModel chartHeadCover;
                List<String> urlList;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C2259191DNy c2259191DNy = this.a.b;
                if (c2259191DNy != null && (linkedList = c2259191DNy.LIZ) != null && (chartItem = linkedList.get(i)) != null && (holder instanceof C1DOI) && (c1doi = (C1DOI) holder) != null) {
                    c1doi.b = chartItem;
                    List<Music> chartMusicList = chartItem.getChartMusicList();
                    if (chartMusicList != null) {
                        int size = chartMusicList.size();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1doi.itemView, R.id._035_res_0x7f0ab035);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        C10740041v.LIZ((ChartRankView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, c1doi.b, 0, size);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1doi.itemView, R.id._036_res_0x7f0ab036);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        C10740041v.LIZ((ChartRankView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, c1doi.b, 1, size);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1doi.itemView, R.id._037_res_0x7f0ab037);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        C10740041v.LIZ((ChartRankView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, c1doi.b, 2, size);
                    }
                    ChartItem chartItem2 = c1doi.b;
                    if (chartItem2 != null && (chartHeadCover = chartItem2.getChartHeadCover()) != null && (urlList = chartHeadCover.getUrlList()) != null) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(urlList));
                        if (lightenImageRequestBuilderLoad == null && urlList.size() > 0 && !TextUtils.isEmpty(urlList.get(0))) {
                            lightenImageRequestBuilderLoad = Lighten.load(urlList.get(0));
                        }
                        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1doi.itemView, R.id.m4__res_0x7f0a581b);
                        if (lightenImageRequestBuilderLoad != null) {
                            lightenImageRequestBuilderLoad.with(smartImageView.getContext());
                            lightenImageRequestBuilderLoad.callerId("ChooseMusicChartsViewHolder");
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                        }
                    }
                    ChartItem chartItem3 = c1doi.b;
                    if (chartItem3 != null && (chartInfo3 = chartItem3.getChartInfo()) != null && (strLIZLLL2 = chartInfo3.LIZLLL()) != null) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1doi.itemView, R.id._229_res_0x7f0abca5)).setText(strLIZLLL2);
                    }
                    ChartItem chartItem4 = c1doi.b;
                    if (chartItem4 != null && (chartBgColor = chartItem4.getChartBgColor()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1doi.itemView, R.id.ppn).setBackgroundColor((int) (chartBgColor.longValue() & 4294967295L));
                    }
                    C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
                    HashMap map = new HashMap();
                    ChartItem chartItem5 = c1doi.b;
                    String str = "";
                    if (chartItem5 == null || (chartInfo2 = chartItem5.getChartInfo()) == null || (strLIZJ = chartInfo2.LIZJ()) == null) {
                        strLIZJ = "";
                    }
                    map.put("category_id", strLIZJ);
                    ChartItem chartItem6 = c1doi.b;
                    if (chartItem6 != null && (chartInfo = chartItem6.getChartInfo()) != null && (strLIZLLL = chartInfo.LIZLLL()) != null) {
                        str = strLIZLLL;
                    }
                    map.put("category_detail_name", str);
                    map.put("enter_from", "change_music_page");
                    c1dqsLJIIJ.onEventV3("change_music_page_rank_show", map);
                }
            }
        });
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05Rz
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition == -1) {
                    return;
                }
                outRect.left = UnitUtils.dp2px(6.0d);
                outRect.top = UnitUtils.dp2px(6.0d);
                outRect.right = UnitUtils.dp2px(6.0d);
                outRect.bottom = UnitUtils.dp2px(6.0d);
                if (childAdapterPosition == 0) {
                    outRect.left = UnitUtils.dp2px(16.0d);
                }
                if (parent.getAdapter() != null && childAdapterPosition == r0.getItemCount() - 1) {
                    outRect.right = UnitUtils.dp2px(16.0d);
                }
            }
        });
    }
}
