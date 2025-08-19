package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Y70, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y70 extends SearchMultiVideoItemViewHolder {
    public static final /* synthetic */ int v = 0;
    public final C0B3T k;
    public SearchHorizontalData l;

    /* renamed from: m, reason: collision with root package name */
    public final Context f2517m;
    public final SearchVideoView n;
    public final LinearGradientDraweeView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public ItemMobParam r;
    public Map<String, ? extends Object> s;

    /* renamed from: t, reason: collision with root package name */
    public final C0Y71 f2518t;
    public C0Y72 u;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final ImageView j2() {
        return this.o;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder
    public final SearchVideoView l2() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoItemViewHolder, X.InterfaceC872110Y3a
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onVideoStatusEventChange(C871930Y2i c871930Y2i) {
        if (c871930Y2i != null && c871930Y2i.LIZJ == 4) {
            SearchHorizontalData searchHorizontalData = this.l;
            Intrinsics.checkNotNull(searchHorizontalData);
            if (searchHorizontalData.getAweme() != null && !c871930Y2i.LJI) {
                SearchHorizontalData searchHorizontalData2 = this.l;
                Intrinsics.checkNotNull(searchHorizontalData2);
                Aweme aweme = searchHorizontalData2.getAweme();
                Intrinsics.checkNotNull(aweme);
                if (TextUtils.equals(aweme.getAid(), c871930Y2i.LJFF)) {
                    SearchVideoDataProvider searchVideoDataProviderT0 = T0();
                    Intrinsics.checkNotNull(searchVideoDataProviderT0);
                    p pVarLIZJ = searchVideoDataProviderT0.LIZJ();
                    Intrinsics.checkNotNull(pVarLIZJ);
                    pVarLIZJ.LIZLLL = -1L;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y70(View itemView, InterfaceC872300Y3t mContainerStatusProvider, a0 scrollManager, C0Y11 mPlayVideoObserver, C0Y8U c0y8u, C0B3T lynxCallback) {
        super(itemView, mContainerStatusProvider, scrollManager, mPlayVideoObserver);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(scrollManager, "scrollManager");
        Intrinsics.checkNotNullParameter(mPlayVideoObserver, "mPlayVideoObserver");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.k = lynxCallback;
        Context context = itemView.getContext();
        this.f2517m = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.video_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SearchVideoView searchVideoView = (SearchVideoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.n = searchVideoView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.o = (LinearGradientDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oa__res_0x7f0a5ff4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        LJJLL(new C872590Y4w(T0(), searchVideoView));
        Intrinsics.checkNotNullExpressionValue(context, "context");
        T0();
        this.f2518t = new C0Y71(context, c0y8u, mContainerStatusProvider, lynxCallback);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ugb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        searchVideoView.setTapContainer((LongPressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        EventBusWrapper.register(this);
    }

    public final void p2(List<SearchHorizontalData> dataList, Map<String, ? extends Object> map, int i, ItemMobParam itemMobParam, boolean z, int i2) throws Resources.NotFoundException {
        Aweme aweme;
        float f;
        int iDip2Px;
        long diggCount;
        Aweme aweme2;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        SearchHorizontalData searchHorizontalData = dataList.get(i);
        this.l = searchHorizontalData;
        if (searchHorizontalData != null && (aweme = searchHorizontalData.getAweme()) != null) {
            this.s = map;
            this.r = itemMobParam;
            this.u = new C0Y72(itemMobParam, this.s);
            C878160YQh c878160YQh = C878160YQh.LIZ;
            ItemMobParam itemMobParam2 = this.r;
            if (itemMobParam2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("itemMobParam");
                itemMobParam2 = null;
            }
            itemMobParam2.LJIIJJI(AFLambdaS353S0000000_1.get$arr$(451));
            c878160YQh.LIZ(itemMobParam2);
            C0Y71 c0y71 = this.f2518t;
            Map<String, ? extends Object> map2 = this.s;
            c0y71.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = dataList.iterator();
            while (it.hasNext()) {
                Aweme aweme3 = ((SearchHorizontalData) it.next()).getAweme();
                if (aweme3 != null) {
                    arrayList.add(aweme3);
                }
            }
            c0y71.g = arrayList;
            c0y71.e = map2;
            c0y71.f = itemMobParam;
            c0y71.h = dataList.get(i);
            c0y71.i = i2;
            c0y71.k = i;
            c0y71.j = new C0Y79(itemMobParam, map2, i);
            SearchVideoDataProvider searchVideoDataProviderT0 = T0();
            if (searchVideoDataProviderT0 != null) {
                searchVideoDataProviderT0.A = i;
            }
            SearchVideoDataProvider searchVideoDataProviderT02 = T0();
            if (searchVideoDataProviderT02 != null) {
                searchVideoDataProviderT02.x = itemMobParam;
            }
            SearchVideoDataProvider searchVideoDataProviderT03 = T0();
            if (searchVideoDataProviderT03 != null) {
                C0Y72 c0y72 = this.u;
                if (c0y72 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mobHelper");
                    c0y72 = null;
                }
                String str = c0y72.LIZ.LJJIIJZLJL.get("search_result_id");
                if (str == null) {
                    str = "";
                }
                searchVideoDataProviderT03.LJIIIZ(str);
            }
            C0Y82 c0y82LLJL = LLJL();
            if (c0y82LLJL != null) {
                c0y82LLJL.l = getAdapterPosition();
            }
            this.n.bind(aweme);
            Context context = this.itemView.getContext();
            if (z) {
                f = 16.0f;
            } else {
                f = 8.0f;
            }
            int iDip2Px2 = (int) UIUtils.dip2Px(context, f);
            float screenWidth = UIUtils.getScreenWidth(context);
            if (screenWidth > UIUtils.dip2Px(context, 375.0f)) {
                iDip2Px = (int) (screenWidth * 0.53333336f);
            } else {
                iDip2Px = (int) UIUtils.dip2Px(context, 200.0f);
            }
            int i3 = (int) (iDip2Px * 1.7777778f);
            ViewGroup.LayoutParams layoutParams = this.n.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = iDip2Px;
            marginLayoutParams.height = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, marginLayoutParams);
            this.o.getLayoutParams().width = iDip2Px;
            this.o.getLayoutParams().height = i3;
            ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams2.rightMargin = iDip2Px2;
            marginLayoutParams2.width = iDip2Px;
            marginLayoutParams2.height = i3;
            C872590Y4w c872590Y4w = (C872590Y4w) LJJJJL();
            if (c872590Y4w != null) {
                c872590Y4w.c = this.f2518t;
            }
            DmtTextView dmtTextView = this.p;
            SearchHorizontalData searchHorizontalData2 = this.l;
            if (searchHorizontalData2 != null && (aweme2 = searchHorizontalData2.getAweme()) != null && (statistics = aweme2.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            dmtTextView.setText(C865630Xqo.LIZ(diggCount));
            Drawable drawable = this.itemView.getResources().getDrawable(R.drawable.__res_0x7f085656);
            drawable.setBounds(0, (int) UIUtils.dip2Px(this.f2517m, 0.5f), (int) UIUtils.dip2Px(this.f2517m, 15.0f), (int) UIUtils.dip2Px(this.f2517m, 15.5f));
            this.p.setCompoundDrawables(drawable, null, null, null);
            String strLIZJ = C207520162h.LIZJ(aweme.getCreateTime() * 1000, this.f2517m);
            this.q.setVisibility(0);
            this.q.setText(strLIZJ);
            h2(aweme, this.o, aweme.getVideo(), "SearchPropSingleHorizontalViewHolder");
            i2(aweme);
            this.k.LIZ("displayCellWithIndex", MapsKt__MapsKt.hashMapOf(TuplesKt.to("index", Integer.valueOf(getPosition())), TuplesKt.to("type", UGCMonitor.TYPE_VIDEO)));
        }
    }
}
