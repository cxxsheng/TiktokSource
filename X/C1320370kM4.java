package X;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.services.CommerceService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.HotSearchAdData;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.searchlegacy.HotSearchTitleTextView;
import com.ss.android.ugc.aweme.main.service.ICommerceService;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320370kM4 extends RecyclerView.ViewHolder implements InterfaceC1320060kLZ<HotSearchItem> {
    public static final /* synthetic */ int k = 0;
    public final int a;
    public final HotSearchTitleTextView b;
    public final boolean c;
    public final TextView d;
    public final RecyclerView e;
    public final RelativeLayout f;
    public C945530abU g;
    public InterfaceC945500abR h;
    public long i;
    public final SmartImageView j;

    @Override // X.InterfaceC1320060kLZ
    public final void LLLLIL(C1313890kBc c1313890kBc) {
        this.h = c1313890kBc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1320370kM4(View itemView, int i) {
        boolean z;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = i;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
        this.f = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mf3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zkr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (HotSearchTitleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.j = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yui), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vvh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext()));
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(UIUtils.dip2Px(UGFileUtilsKt.getContext(), 6.0f));
        smartImageView.getHierarchy().setRoundingParams(roundingParams);
    }

    @Override // X.InterfaceC1320060kLZ
    /* renamed from: h2, reason: merged with bridge method [inline-methods] */
    public final void F0(final HotSearchItem hotSearchItem, final int i) {
        Object objCreateFailure;
        if (hotSearchItem == null) {
            return;
        }
        this.b.setHotSearchItem(hotSearchItem);
        Map<Integer, Integer> map = C2178908Yu.LIZ;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2178908Yu.LIZIZ(context, this.b, hotSearchItem.getLabel(), hotSearchItem.getLabelUrl());
        this.d.setText(this.itemView.getContext().getString(R.string.__res_0x7f1139ff, Integer.valueOf(hotSearchItem.getVideoCount())));
        ViewGroup.LayoutParams layoutParams = this.b.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) UIUtils.dip2Px(this.itemView.getContext(), 0.0f);
        if (hotSearchItem.getUrlModel() != null) {
            if (this.j.getWidth() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                lightenImageRequestBuilderLoad.resize(this.j.getWidth(), this.j.getHeight());
                lightenImageRequestBuilderLoad.into(this.j);
                lightenImageRequestBuilderLoad.display();
            } else {
                try {
                    if (this.a == 1) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                        lightenImageRequestBuilderLoad2.resize(this.j.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07062f), this.j.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07062f));
                        lightenImageRequestBuilderLoad2.into(this.j);
                        lightenImageRequestBuilderLoad2.display();
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(C2227308hI.LIZ(hotSearchItem.getUrlModel()));
                        lightenImageRequestBuilderLoad3.resize(this.j.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07062f), this.j.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070630));
                        lightenImageRequestBuilderLoad3.into(this.j);
                        lightenImageRequestBuilderLoad3.display();
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.lis.rea38", "secon2v", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new AbstractC1033950cu6() { // from class: X.0kM6
            @Override // X.AbstractC1033950cu6
            public final void LIZLLL(MotionEvent event, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1320370kM4 c1320370kM4 = this.b;
                if (jCurrentTimeMillis - c1320370kM4.i < 500) {
                    return;
                }
                c1320370kM4.i = System.currentTimeMillis();
                C1320370kM4 c1320370kM42 = this.b;
                if (!c1320370kM42.c) {
                    c1320370kM42.f.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1EFFFFFF"));
                }
                if (!hotSearchItem.isFromNearby()) {
                    Context context2 = this.b.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_click", (Map<String, String>) C1320190kLm.LIZLLL(context2, hotSearchItem, false, Integer.valueOf(i)), "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder$setContentView$2", "onAction", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "0");
                    Context context3 = this.b.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_click", (Map<String, String>) C1320190kLm.LJI(context3, hotSearchItem, i), "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder$setContentView$2", "onAction", "(Landroid/view/View;Landroid/view/MotionEvent;)V", "0");
                }
                InterfaceC945500abR interfaceC945500abR = this.b.h;
                if (interfaceC945500abR != null) {
                    interfaceC945500abR.LIZ(hotSearchItem, view);
                }
            }
        });
        Activity activity = ViewUtils.getActivity(this.itemView.getContext());
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        C1319970kLQ.LIZ(fragmentActivity, fragmentActivity, new ALambdaS245S0300000_22(fragmentActivity, hotSearchItem, this, 34));
        if (!CollectionUtils.isEmpty(hotSearchItem.getRelatedWords()) && hotSearchItem.getShowRelatedWords()) {
            int i2 = this.a;
            InterfaceC945500abR interfaceC945500abR = this.h;
            if (interfaceC945500abR != null) {
                this.g = new C945530abU(hotSearchItem, interfaceC945500abR, i2);
            }
            ViewUtils.LJIILIIL(this.e, 0);
        } else {
            int i3 = this.a;
            InterfaceC945500abR interfaceC945500abR2 = this.h;
            if (interfaceC945500abR2 != null) {
                this.g = new C945530abU(hotSearchItem, interfaceC945500abR2, i3);
            }
            ViewUtils.LJIILIIL(this.e, 8);
        }
        this.e.setAdapter(this.g);
        if (!hotSearchItem.getHasSentMob() && !hotSearchItem.isFromNearby()) {
            hotSearchItem.setHasSentMob(true);
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_topic_show", (Map<String, String>) C1320190kLm.LIZLLL(context2, hotSearchItem, false, Integer.valueOf(i)), "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder", "bindData", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("trending_words_show", (Map<String, String>) C1320190kLm.LJI(context3, hotSearchItem, i), "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder", "com.ss.android.ugc.aweme.hotspot.list.RealTimeHotSpotViewHolder", "bindData", "(Lcom/ss/android/ugc/aweme/discover/model/HotSearchItem;I)V", "0");
            if (hotSearchItem.isAd()) {
                ICommerceService iCommerceServiceLJIILLIIL = CommerceService.LJIILLIIL();
                HotSearchAdData adData = hotSearchItem.getAdData();
                Intrinsics.checkNotNull(adData);
                iCommerceServiceLJIILLIIL.LJIILIIL("result_ad", "show", "relate_page", null, Long.valueOf(adData.getCreativeId()), null, this.itemView.getContext());
            }
        }
    }
}
