package X;

import Y.ACListenerS7S0201000_13;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAdGraphics;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS597S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YG0, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YG0 extends C0YJO implements InterfaceC872890Y6a, WeakHandler.IHandler {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f2571J = 0;
    public int A;
    public C1290904ue B;
    public final SearchIntermediateViewModel C;
    public int D;
    public boolean E;
    public final int F;
    public final Function2<SearchCommodityAdGraphics, Integer, Unit> G;
    public final Lazy H;
    public final C0YG1 I;
    public final InterfaceC872300Y3t w;
    public AwemeRawAd x;
    public final Lazy y;
    public List<SearchCommodityAdGraphics> z;

    @Override // X.C0YJO, X.InterfaceC877010YLw
    public final void LJJIL() {
    }

    public final void K2() {
        QmiHandler.removeMessages2((Handler) this.y.getValue(), this.F);
    }

    @Override // X.C0YJO
    public final void A2() {
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, false);
    }

    public final void L2() {
        if (!this.E) {
            return;
        }
        QmiHandler.removeMessages2((Handler) this.y.getValue(), this.F);
        Message messageObtainMessage = ((Handler) this.y.getValue()).obtainMessage(this.F);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.what = this.F;
        ((Handler) this.y.getValue()).sendMessageDelayed(messageObtainMessage, 4000L);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        QmiHandler.removeMessages2((Handler) this.y.getValue(), this.F);
    }

    public final void J2(int i) {
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.x, "othershow", null);
        c19818112ZcLJ.LIZLLL("image", "refer");
        c19818112ZcLJ.LIZJ(Integer.valueOf(i), "index");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int itemCount;
        if (message != null && message.what == this.F) {
            ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.znt);
            int currentItem = viewPager2.getCurrentItem() + 1;
            this.A = currentItem;
            C1290904ue c1290904ue = this.B;
            if (c1290904ue != null) {
                itemCount = c1290904ue.getItemCount();
            } else {
                itemCount = 0;
            }
            if (currentItem == itemCount - 1) {
                this.A = 0;
                viewPager2.setCurrentItem(0, false);
            } else {
                viewPager2.setCurrentItem(this.A);
            }
        }
        L2();
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String creativeIdStr;
        UrlModel trackUrlList;
        Long creativeId;
        C0YG3 c0yg3LLLLLZL;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        String logExtra = null;
        C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", this.x, "show", null);
        AwemeRawAd awemeRawAd = this.x;
        if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
        ISendTrackService.LIZ.getClass();
        ISendTrackService iSendTrackServiceLIZ = C930390aD4.LIZ();
        AwemeRawAd awemeRawAd2 = this.x;
        if (awemeRawAd2 != null) {
            trackUrlList = awemeRawAd2.getTrackUrlList();
        } else {
            trackUrlList = null;
        }
        AwemeRawAd awemeRawAd3 = this.x;
        if (awemeRawAd3 != null) {
            creativeId = awemeRawAd3.getCreativeId();
        } else {
            creativeId = null;
        }
        AwemeRawAd awemeRawAd4 = this.x;
        if (awemeRawAd4 != null) {
            logExtra = awemeRawAd4.getLogExtra();
        }
        iSendTrackServiceLIZ.LIZ("show", trackUrlList, creativeId, logExtra);
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(this.itemView);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        itemMobParamLJJJIL.LJJLJ = btmSDK.createReportParams("c88580.d716617", pageFinderVia);
        Context context = getContext();
        ItemMobParam itemMobParamLJJJIL2 = LJJJIL();
        AwemeRawAd awemeRawAd5 = this.x;
        Intrinsics.checkNotNullParameter(context, "context");
        ISearchService.LIZ.getClass();
        ISearchService iSearchServiceLIZIZ = ISearchService.Companion.LIZIZ();
        if (iSearchServiceLIZIZ != null && (c0yg3LLLLLZL = iSearchServiceLIZIZ.LLLLLZL()) != null) {
            c0yg3LLLLLZL.logSearchResultShowOuter(context, itemMobParamLJJJIL2, awemeRawAd5, "");
        }
        L2();
        List<SearchCommodityAdGraphics> list = this.z;
        if (list != null && list.size() == 1) {
            J2(1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0YG1] */
    public C0YG0(final View itemView, InterfaceC872300Y3t provider) {
        super(itemView, null, 254);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.w = provider;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 210));
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        Context context = itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        companion.getClass();
        this.C = SearchIntermediateViewModel.Companion.LIZIZ((FragmentActivity) context);
        this.F = 1;
        this.G = new ALambdaS597S0200000_21(this, itemView, 1);
        this.H = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 211));
        C0YN2.LJIIJ(itemView, 16, true, true, true, true);
        C0YN2.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pkb), 16, false, false, true, true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.znt).setOutlineProvider(new ViewOutlineProvider() { // from class: X.046a
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C938603ev.LIZ(16));
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.znt).setClipToOutline(true);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        ((ComponentActivity) context2).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0YG2
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.K2();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                this.a.K2();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                this.a.L2();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                this.a.K2();
            }
        });
        this.I = new ViewPager2.OnPageChangeCallback() { // from class: X.0YG1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                if (i != 0) {
                    if (i == 1) {
                        this.a.K2();
                        return;
                    }
                    return;
                }
                this.a.L2();
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                int size;
                super.onPageSelected(i);
                List<SearchCommodityAdGraphics> list = this.a.z;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                int i2 = i % size;
                C0YG0 c0yg0 = this.a;
                int i3 = c0yg0.D % size;
                c0yg0.M2(i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pkb), i2), true);
                this.a.M2(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pkb), i3), false);
                this.a.D = i2;
            }
        };
    }

    @Override // X.C0YJO
    public final void s2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        int size;
        int i2;
        int size2;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        this.x = searchAggregateCommodity.getAwemeRawAd();
        this.z = searchAggregateCommodity.getAdImageList();
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.znt);
        viewPager2.unregisterOnPageChangeCallback(this.I);
        viewPager2.getContext();
        C1290904ue c1290904ue = new C1290904ue(this.z, this.G);
        this.B = c1290904ue;
        viewPager2.setAdapter(c1290904ue);
        List<SearchCommodityAdGraphics> list = this.z;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size <= 1) {
            i2 = 0;
        } else {
            i2 = (size * 50) / 2;
            if (i2 % size != 0) {
                while (i2 % size != 0) {
                    i2++;
                }
            }
        }
        this.A = i2;
        this.D = i2;
        viewPager2.setCurrentItem(i2, false);
        viewPager2.registerOnPageChangeCallback(this.I);
        List<SearchCommodityAdGraphics> list2 = this.z;
        if (list2 != null) {
            size2 = list2.size();
        } else {
            size2 = 0;
        }
        List<SearchCommodityAdGraphics> list3 = this.z;
        if (list3 != null && !list3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z && size2 > 1) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pkb));
            float screenWidth = (ScreenUtils.getScreenWidth(getContext()) - UIUtils.dip2Px(getContext(), 16.0f)) / size2;
            List<SearchCommodityAdGraphics> list4 = this.z;
            if (list4 != null) {
                int i3 = 0;
                for (Object obj : list4) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    SearchCommodityAdGraphics searchCommodityAdGraphics = (SearchCommodityAdGraphics) obj;
                    View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2f40, (ViewGroup) null);
                    if (i3 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    M2(0, viewInflate, z2);
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.width = (int) screenWidth;
                    layoutParams.height = (int) UIUtils.dip2Px(viewInflate.getContext(), 40.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xjh)).setText(searchCommodityAdGraphics.getDesc());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS7S0201000_13(this, viewInflate, i3, 1));
                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pkb)).addView(viewInflate);
                    i3 = i4;
                }
            }
            this.E = true;
            L2();
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pkb).setVisibility(8);
        }
        C0YG4.LJI(this.x, (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.wsh));
        NextLiveData<Integer> nextLiveDataYl1 = this.C.yl1();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        nextLiveDataYl1.observe((ComponentActivity) context, (Observer) this.H.getValue());
    }

    public final void M2(int i, View view, boolean z) {
        if (view != null) {
            if (z) {
                ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m62)).setVisibility(0);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.white));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh)).setTypeface(Typeface.DEFAULT_BOLD);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060781));
                J2(i + 1);
                return;
            }
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m62)).setVisibility(8);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060765));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xjh)).setTypeface(Typeface.DEFAULT);
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060934));
        }
    }
}
