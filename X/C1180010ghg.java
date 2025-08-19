package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV2$itemClickListener$1;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommonListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.NoneScrollViewPager;
import com.ss.android.ugc.aweme.discover.commodity.mob.TrendingTabShowMobEvent;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import com.ss.android.ugc.aweme.discover.model.GsTitle;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180010ghg extends FrameLayout implements ICommodityGuideSearchHeadViewV2 {
    public final boolean a;
    public final int b;
    public final boolean c;
    public final ECSearchBizScene d;
    public DmtTabLayout e;
    public final FrameLayout f;
    public final NoneScrollViewPager g;
    public final DmtTextView h;
    public final View i;
    public String j;
    public final View k;
    public final C1180020ghh l;

    /* renamed from: m, reason: collision with root package name */
    public SearchResultParam f2995m;
    public Fragment n;
    public ECSearchParam o;
    public final ILargeFontModeService p;
    public CommonListener q;
    public final C1180080ghn r;
    public final C1180090gho s;

    /* renamed from: t, reason: collision with root package name */
    public final CommodityGuideSearchHeadViewV2$itemClickListener$1 f2996t;
    public GuideSearchWordsV2 u;
    public String v;
    public String w;
    public Boolean x;
    public boolean y;
    public boolean z;

    public final boolean getCanPullUp() {
        return this.a;
    }

    public final ECSearchBizScene getSearchBizScene() {
        return this.d;
    }

    public final int getUiMode() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public int getViewHeight() {
        return getHeight();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public int getViewVisibility() {
        return getVisibility();
    }

    public ViewGroup getParentView() {
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) parent;
    }

    public final int getTabNum() {
        List<GsTab> tabs;
        GuideSearchWordsV2 guideSearchWordsV2 = this.u;
        if (guideSearchWordsV2 != null && (tabs = guideSearchWordsV2.getTabs()) != null) {
            return tabs.size();
        }
        return 0;
    }

    public final int getWordsNum() {
        List<GsTab> tabs;
        int size;
        List<GuideSearchWord> wordList;
        GuideSearchWordsV2 guideSearchWordsV2 = this.u;
        int i = 0;
        if (guideSearchWordsV2 != null && (tabs = guideSearchWordsV2.getTabs()) != null) {
            i = 0;
            for (GsTab gsTab : tabs) {
                if (gsTab != null && (wordList = gsTab.getWordList()) != null) {
                    size = wordList.size();
                } else {
                    size = 0;
                }
                i += size;
            }
        }
        return i;
    }

    public final void setECSearchParams(ECSearchParam eCSearchParam) {
        this.o = eCSearchParam;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setIsPreChunkData(Boolean bool) {
        this.x = bool;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setSearchResultParam(SearchResultParam searchResultParam) {
        this.f2995m = searchResultParam;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.n = fragment;
        C1180020ghh c1180020ghh = this.l;
        if (c1180020ghh != null) {
            c1180020ghh.h = fragment;
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setViewVisibility(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommodityGuideSearchHeadViewV2 setViewVisibility: ");
        if (i == 0) {
            str = "VISIBLE";
        } else {
            str = "GONE";
        }
        sb.append(str);
        Logger.d("GuideSearchOpt", StringBuilderCache.release(sb));
        setVisibility(i);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.com315", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchHeadViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setViewPagerVisibility(int i) {
        String str;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setViewPagerVisibility: ");
        if (i == 0) {
            str = "VISIBLE";
        } else {
            str = "GONE";
        }
        sb.append(str);
        Logger.d("GuideSearchOpt", StringBuilderCache.release(sb));
        View view = this.k;
        if (view != null) {
            view.setVisibility(i);
        }
        C1180050ghk c1180050ghkLIZ = C1180040ghj.LIZ(this.n);
        if (c1180050ghkLIZ != null) {
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            c1180050ghkLIZ.c = z;
            if (z) {
                c1180050ghkLIZ.Yk1();
            }
        }
    }

    public final void LIZ(GsTab gsTab, int i) {
        String str;
        String name;
        TrendingTabShowMobEvent trendingTabShowMobEvent = new TrendingTabShowMobEvent();
        trendingTabShowMobEvent.LLIIL("guide_search");
        String str2 = "search_order_center";
        if (C1178790gfi.LIZ(getContext())) {
            str = "search_order_center";
        } else {
            str = "ecommerce";
        }
        trendingTabShowMobEvent.LJZI(str);
        if (!C1178790gfi.LIZ(getContext())) {
            str2 = "search_ecommerce";
        }
        trendingTabShowMobEvent.LJJIJIIJI(str2);
        trendingTabShowMobEvent.LLFFF(gsTab.getId());
        GsTitle title = gsTab.getTitle();
        if (title != null) {
            name = title.getName();
        } else {
            name = null;
        }
        trendingTabShowMobEvent.LLFF(name);
        trendingTabShowMobEvent.LLFII(Integer.valueOf(i));
        trendingTabShowMobEvent.LJJLIIIJ(this.j);
        trendingTabShowMobEvent.LJJLL(this.j);
        trendingTabShowMobEvent.LJZ(this.w);
        trendingTabShowMobEvent.LJJLIIJ(0);
        trendingTabShowMobEvent.post();
    }

    public final void LIZIZ(DmtTabLayout.Tab tab, boolean z) {
        Object obj;
        SimpleDraweeView simpleDraweeView;
        int size;
        List<GsTab> tabs;
        GsTab gsTab;
        GsTitle title;
        String selectedIcon;
        List<GsTab> tabs2;
        TextView textView;
        int size2;
        List<GsTab> tabs3;
        GsTab gsTab2;
        GsTitle title2;
        String unselectedTextColor;
        List<GsTab> tabs4;
        GsTab gsTab3;
        GsTitle title3;
        String selectedTextColor;
        List<GsTab> tabs5;
        if (tab != null && (obj = tab.LIZ) != null && (obj instanceof Integer)) {
            Number number = (Number) obj;
            if (number.intValue() >= 0) {
                View customView = tab.getCustomView();
                if (customView != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.zs__res_0x7f0aa81f)) != null) {
                    int iIntValue = number.intValue();
                    GuideSearchWordsV2 guideSearchWordsV2 = this.u;
                    if (guideSearchWordsV2 != null && (tabs5 = guideSearchWordsV2.getTabs()) != null) {
                        size2 = tabs5.size();
                    } else {
                        size2 = 0;
                    }
                    if (iIntValue >= size2) {
                        return;
                    }
                    if (z) {
                        GuideSearchWordsV2 guideSearchWordsV22 = this.u;
                        if (guideSearchWordsV22 != null && (tabs4 = guideSearchWordsV22.getTabs()) != null && (gsTab3 = tabs4.get(number.intValue())) != null && (title3 = gsTab3.getTitle()) != null && (selectedTextColor = title3.getSelectedTextColor()) != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(selectedTextColor));
                        }
                        ViewExtensionFunctionsKt.setBold(textView, true, false);
                    } else {
                        GuideSearchWordsV2 guideSearchWordsV23 = this.u;
                        if (guideSearchWordsV23 != null && (tabs3 = guideSearchWordsV23.getTabs()) != null && (gsTab2 = tabs3.get(number.intValue())) != null && (title2 = gsTab2.getTitle()) != null && (unselectedTextColor = title2.getUnselectedTextColor()) != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(unselectedTextColor));
                        }
                        ViewExtensionFunctionsKt.setBold(textView, false, false);
                    }
                }
                View customView2 = tab.getCustomView();
                if (customView2 != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id.zs9)) != null) {
                    int iIntValue2 = number.intValue();
                    GuideSearchWordsV2 guideSearchWordsV24 = this.u;
                    if (guideSearchWordsV24 != null && (tabs2 = guideSearchWordsV24.getTabs()) != null) {
                        size = tabs2.size();
                    } else {
                        size = 0;
                    }
                    if (iIntValue2 >= size) {
                        return;
                    }
                    if (z) {
                        GuideSearchWordsV2 guideSearchWordsV25 = this.u;
                        if (guideSearchWordsV25 != null && (tabs = guideSearchWordsV25.getTabs()) != null && (gsTab = tabs.get(number.intValue())) != null && (title = gsTab.getTitle()) != null && (selectedIcon = title.getSelectedIcon()) != null) {
                            simpleDraweeView.setImageURI(selectedIcon);
                            simpleDraweeView.setVisibility(0);
                            return;
                        } else {
                            simpleDraweeView.setVisibility(8);
                            return;
                        }
                    }
                    simpleDraweeView.setVisibility(8);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02e5 A[Catch: all -> 0x02ee, TryCatch #1 {all -> 0x02ee, blocks: (B:193:0x02ce, B:194:0x02d1, B:199:0x02e0, B:201:0x02e5, B:202:0x02ea), top: B:276:0x02ce }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014a  */
    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2 r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommonListener r20) {
        /*
            Method dump skipped, instructions count: 1053
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1180010ghg.bindData(com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommonListener):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0ghn] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0gho] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV2$itemClickListener$1] */
    public C1180010ghg(final Context context, boolean z, int i, boolean z2, ECSearchBizScene searchBizScene, int i2) throws Throwable {
        super(context, null, 0);
        z = (i2 & 8) != 0 ? false : z;
        i = (i2 & 16) != 0 ? 16 : i;
        z2 = (i2 & 32) != 0 ? false : z2;
        searchBizScene = (i2 & 64) != 0 ? ECSearchBizScene.HYBRID_SEARCH : searchBizScene;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchBizScene, "searchBizScene");
        DmtTabLayout dmtTabLayout = null;
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = searchBizScene;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        this.p = iLargeFontModeServiceLIZ;
        SettingsManager.getInstance().getIntValue("guide_search_item_len", 15);
        this.r = new InterfaceC1180260gi5() { // from class: X.0ghn
            @Override // X.InterfaceC1180260gi5
            public final void LIZ(int i3) {
                DmtTabLayout.Tab tabAt;
                DmtTabLayout.Tab tabAt2;
                DmtTabLayout dmtTabLayout2 = this.LIZ.e;
                if (dmtTabLayout2 != null) {
                    if (i3 == 1) {
                        if (dmtTabLayout2.getSelectedTabPosition() > 0 && (tabAt2 = dmtTabLayout2.getTabAt(dmtTabLayout2.getSelectedTabPosition() - 1)) != null) {
                            tabAt2.LIZIZ();
                            return;
                        }
                        return;
                    }
                    if (i3 != 2 || dmtTabLayout2.getSelectedTabPosition() >= dmtTabLayout2.getTabCount() - 1 || (tabAt = dmtTabLayout2.getTabAt(dmtTabLayout2.getSelectedTabPosition() + 1)) == null) {
                        return;
                    }
                    tabAt.LIZIZ();
                }
            }
        };
        this.s = new InterfaceC1180350giE() { // from class: X.0gho
            @Override // X.InterfaceC1180350giE
            public final void LIZIZ(int i3) {
                C1180010ghg c1180010ghg;
                CommonListener commonListener;
                if (i3 == 0 && (commonListener = (c1180010ghg = this.LIZ).q) != null) {
                    commonListener.layoutStart(i3, c1180010ghg.x);
                }
            }

            @Override // X.InterfaceC1180350giE
            public final void LIZ(int i3) {
                C1180010ghg c1180010ghg;
                CommonListener commonListener;
                C1180010ghg c1180010ghg2;
                CommonListener commonListener2;
                int tabNum = this.LIZ.getTabNum();
                if (tabNum > 3) {
                    tabNum = 3;
                }
                if (C333301Ay.LIZ()) {
                    if (i3 == 0 && (commonListener2 = (c1180010ghg2 = this.LIZ).q) != null) {
                        commonListener2.layoutEnd(i3, c1180010ghg2.x);
                        return;
                    }
                    return;
                }
                if (i3 != tabNum - 1 || (commonListener = (c1180010ghg = this.LIZ).q) == null) {
                    return;
                }
                commonListener.layoutEnd(i3, c1180010ghg.x);
            }
        };
        this.f2996t = new InterfaceC1179700ghB() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV2$itemClickListener$1
            /* JADX WARN: Removed duplicated region for block: B:101:0x04f5  */
            /* JADX WARN: Removed duplicated region for block: B:104:0x0681  */
            /* JADX WARN: Removed duplicated region for block: B:107:0x0691  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x04df A[PHI: r3
              0x04df: PHI (r3v5 java.util.Map<java.lang.String, java.lang.String>) = (r3v9 java.util.Map<java.lang.String, java.lang.String>), (r3v8 java.util.Map<java.lang.String, java.lang.String>) binds: [B:91:0x04d3, B:93:0x04dd] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC1179700ghB
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void Cl(com.ss.android.ugc.aweme.discover.model.GuideSearchWord r323, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra r324, com.ss.android.ugc.aweme.search.filter.FilterOption r325) {
                /*
                    Method dump skipped, instructions count: 3102
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV2$itemClickListener$1.Cl(com.ss.android.ugc.aweme.discover.model.GuideSearchWord, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra, com.ss.android.ugc.aweme.search.filter.FilterOption):void");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2fca, this, true);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j___res_0x7f0a45f8);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eyl);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nvv);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zs__res_0x7f0aa81c);
        C1180020ghh c1180020ghh = new C1180020ghh(context, z, i);
        this.l = c1180020ghh;
        final NoneScrollViewPager noneScrollViewPager = (NoneScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_f_res_0x7f0a4600);
        noneScrollViewPager.setScroll(false);
        noneScrollViewPager.setAdapter(c1180020ghh);
        noneScrollViewPager.setOffscreenPageLimit(2);
        noneScrollViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0ghi
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i3, float f, int i4) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i3) {
                Unit unit;
                NoneScrollViewPager noneScrollViewPager2 = noneScrollViewPager;
                C1180010ghg c1180010ghg = this;
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(noneScrollViewPager2, i3);
                    C1180020ghh c1180020ghh2 = c1180010ghg.l;
                    if (c1180020ghh2 != null) {
                        c1180020ghh2.LJJ(i3);
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == null) {
                        unit = Unit.INSTANCE;
                    } else {
                        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.j_b_res_0x7f0a45fc);
                        if (recyclerView != null) {
                            recyclerView.scrollToPosition(0);
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchHeadViewV2$1$1", "opagsel1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        this.g = noneScrollViewPager;
        DmtTabLayout dmtTabLayout2 = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_c_res_0x7f0a45fd);
        if (dmtTabLayout2 != null) {
            C1044620dBJ.LJJJLL(dmtTabLayout2, (int) UIUtils.dip2Px(dmtTabLayout2.getContext(), 20 * (iLargeFontModeServiceLIZ.getFontMode().getFontScale() >= 1.0f ? iLargeFontModeServiceLIZ.getFontMode().getFontScale() : 1.0f)));
            dmtTabLayout2.setupWithViewPager(this.g);
            dmtTabLayout2.setTabMode(0);
            dmtTabLayout2.setTabMinWidth(0);
            dmtTabLayout2.setAutoFillWhenScrollable(false);
            dmtTabLayout2.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0gi1
                @Override // X.InterfaceC1214170ham
                public final void LIZ(DmtTabLayout.Tab tab) {
                    if (tab.LIZ()) {
                        return;
                    }
                    this.a.y = true;
                    tab.LIZIZ();
                }
            });
            dmtTabLayout2.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0ghc
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                    Object obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTabReselected tab = ");
                    sb.append(tab);
                    sb.append(", index = ");
                    if (tab != null) {
                        obj = tab.LIZ;
                    } else {
                        obj = null;
                    }
                    sb.append(obj);
                    Logger.d("GuideSearchOpt", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    Object obj;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTabUnselected tab = ");
                    sb.append(tab);
                    sb.append(", index = ");
                    if (tab != null) {
                        obj = tab.LIZ;
                    } else {
                        obj = null;
                    }
                    sb.append(obj);
                    Logger.d("GuideSearchOpt", StringBuilderCache.release(sb));
                    this.a.LIZIZ(tab, false);
                }

                /* JADX WARN: Removed duplicated region for block: B:93:0x01d3  */
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onTabSelected(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.Tab r18) {
                    /*
                        Method dump skipped, instructions count: 486
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1179970ghc.onTabSelected(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab):void");
                }
            });
            dmtTabLayout = dmtTabLayout2;
        }
        this.e = dmtTabLayout;
    }
}
