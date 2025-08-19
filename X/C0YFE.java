package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtraImage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS434S0000000_21;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFE, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YFE implements C0YFN {
    public final View LIZ;
    public final View LIZIZ;
    public final DmtTextView LIZJ;
    public final ViewGroup LIZLLL;
    public final DmtTextView LJ;
    public final ImageView LJFF;
    public Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> LJI;
    public Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> LJII;
    public final C0YFF LJIIIIZZ;

    @Override // X.C0YFN
    public final View getContainer() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YFF, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public C0YFE(ConstraintLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_m_res_0x7f0a91e7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LIZLLL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kx3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJFF = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.LJI = AFLambdaS434S0000000_21.get$arr$(11);
        this.LJII = AFLambdaS482S0000000_21.get$arr$(11);
        ?? r3 = new BaseAdapter<SearchCommodityAwemeExtra>() { // from class: X.0YFF
            @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final int getBasicItemCount() {
                int basicItemCount = super.getBasicItemCount();
                if (basicItemCount > 4) {
                    return 4;
                }
                return basicItemCount;
            }

            {
                setShowFooter(false);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C0YFG.n;
                Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick = this.x.LJI;
                Intrinsics.checkNotNullParameter(onClick, "onClick");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d317f, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C0YFG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, onClick);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0YFG c0yfg;
                C2226908hE c2226908hE;
                C2226908hE c2226908hE2;
                String uri;
                List<String> urlList;
                int width;
                int height;
                SearchCommodityAwemeExtraImage searchCommodityAwemeExtraImage;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                ViewGroup.LayoutParams layoutParams = null;
                if ((viewHolder instanceof C0YFG) && (c0yfg = (C0YFG) viewHolder) != null) {
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    SearchCommodityAwemeExtra commodity = (SearchCommodityAwemeExtra) obj;
                    Intrinsics.checkNotNullParameter(commodity, "commodity");
                    c0yfg.l = commodity;
                    c0yfg.f2563m = i;
                    c0yfg.h.setVisibility(0);
                    List<SearchCommodityAwemeExtraImage> elasticImages = commodity.getElasticImages();
                    if (elasticImages != null && (searchCommodityAwemeExtraImage = (SearchCommodityAwemeExtraImage) CollectionsKt___CollectionsKt.getOrNull(elasticImages, 0)) != null) {
                        c2226908hE = new C2226908hE(searchCommodityAwemeExtraImage.getUri(), searchCommodityAwemeExtraImage.getUrlList());
                    } else {
                        c2226908hE = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hE);
                    lightenImageRequestBuilderLoad.callerId("SearchMultiCommoditySubHolderStyle3");
                    lightenImageRequestBuilderLoad.into(c0yfg.i);
                    lightenImageRequestBuilderLoad.display();
                    if (commodity.getStatusIcon() == null) {
                        c2226908hE2 = null;
                    } else {
                        SearchCommodityAwemeExtraImage statusIcon = commodity.getStatusIcon();
                        if (statusIcon != null) {
                            uri = statusIcon.getUri();
                        } else {
                            uri = null;
                        }
                        SearchCommodityAwemeExtraImage statusIcon2 = commodity.getStatusIcon();
                        if (statusIcon2 != null) {
                            urlList = statusIcon2.getUrlList();
                        } else {
                            urlList = null;
                        }
                        c2226908hE2 = new C2226908hE(uri, urlList);
                    }
                    if (c2226908hE2 == null) {
                        c0yfg.j.setVisibility(8);
                    } else {
                        c0yfg.j.setVisibility(0);
                        SmartImageView smartImageView = c0yfg.j;
                        ViewGroup.LayoutParams layoutParams2 = smartImageView.getLayoutParams();
                        if (layoutParams2 != null) {
                            SearchCommodityAwemeExtraImage statusIcon3 = commodity.getStatusIcon();
                            if (statusIcon3 != null) {
                                width = statusIcon3.getWidth();
                                if (width > 43) {
                                    width = 43;
                                }
                            } else {
                                width = 0;
                            }
                            layoutParams2.width = (int) C938603ev.LIZ(width);
                            SearchCommodityAwemeExtraImage statusIcon4 = commodity.getStatusIcon();
                            if (statusIcon4 != null) {
                                height = statusIcon4.getHeight();
                            } else {
                                height = 0;
                            }
                            layoutParams2.height = (int) C938603ev.LIZ(height);
                            layoutParams = layoutParams2;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(c2226908hE2);
                        lightenImageRequestBuilderLoad2.callerId("SearchMultiCommoditySubHolderStyle3");
                        lightenImageRequestBuilderLoad2.into(c0yfg.j);
                        lightenImageRequestBuilderLoad2.display();
                    }
                    Integer price = commodity.getPrice();
                    if (price != null) {
                        c0yfg.k.setVisibility(0);
                        c0yfg.k.LJ(11.0f, 11.0f, 11.0f, price.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0yfg.itemView.getContext(), R.color.ConstTextInverse), false);
                    } else {
                        c0yfg.k.setVisibility(8);
                    }
                }
                Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> function3 = this.x.LJII;
                Integer numValueOf = Integer.valueOf(i);
                Object obj2 = this.mItems.get(i);
                View itemView = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                function3.invoke(numValueOf, obj2, itemView);
            }
        };
        this.LJIIIIZZ = r3;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        recyclerView.setAdapter(r3);
    }

    @Override // X.C0YFN
    public void LIZ(Aweme aweme, List<SearchCommodityAwemeExtra> list, C874810YDk c874810YDk, ItemMobParam itemMobParam, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, Function3<? super Integer, ? super SearchCommodityAwemeExtra, ? super View, Unit> onBind) {
        C0YFI c0yfiLIZ;
        C0YFI c0yfiLIZ2;
        String strLIZJ;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onBind, "onBind");
        setData(list);
        this.LJI = onClick;
        this.LJII = onBind;
        this.LIZIZ.setVisibility(0);
        String strLIZ = null;
        if (c874810YDk != null && (c0yfiLIZ2 = c874810YDk.LIZ()) != null && (strLIZJ = c0yfiLIZ2.LIZJ()) != null) {
            this.LIZJ.setText(strLIZJ);
        }
        DmtTextView dmtTextView = this.LJ;
        if (c874810YDk != null && (c0yfiLIZ = c874810YDk.LIZ()) != null) {
            strLIZ = c0yfiLIZ.LIZ();
        }
        dmtTextView.setText(strLIZ);
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS40S0100000_2(onClick, 1879));
        }
    }
}
