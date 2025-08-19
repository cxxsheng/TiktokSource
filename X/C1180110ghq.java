package X;

import Y.AUListenerS191S0100000_3;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV3$itemClickListener$1;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommonListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.NoneScrollViewPager;
import com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.customview.NumberScrollContainer;
import com.ss.android.ugc.aweme.discover.commodity.mob.TrendingTabShowMobEvent;
import com.ss.android.ugc.aweme.discover.commodity.view.BezierView;
import com.ss.android.ugc.aweme.discover.model.GSAttachedText;
import com.ss.android.ugc.aweme.discover.model.GradientStruct;
import com.ss.android.ugc.aweme.discover.model.GsLabel;
import com.ss.android.ugc.aweme.discover.model.GsSalesInfo;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import com.ss.android.ugc.aweme.discover.model.GsTitle;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.ecommerce.api.srp.ECSearchBizScene;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0ghq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180110ghq extends FrameLayout implements ICommodityGuideSearchHeadViewV2 {
    public final SmartImageView A;
    public final CardView B;
    public final ConstraintLayout C;
    public final FrameLayout D;
    public boolean E;
    public boolean F;
    public final String G;
    public final boolean a;
    public int b;
    public final boolean c;
    public final ECSearchBizScene d;
    public DmtTabLayout e;
    public final FrameLayout f;
    public final NoneScrollViewPager g;
    public final DmtTextView h;
    public final View i;
    public String j;
    public final View k;
    public final C1180170ghw l;

    /* renamed from: m, reason: collision with root package name */
    public SearchResultParam f2998m;
    public Fragment n;
    public ECSearchParam o;
    public final ILargeFontModeService p;
    public CommonListener q;
    public final BezierView r;
    public final RelativeLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final C1180210gi0 f2999t;
    public final C1180100ghp u;
    public final CommodityGuideSearchHeadViewV3$itemClickListener$1 v;
    public GuideSearchWordsV2 w;
    public String x;
    public String y;
    public Boolean z;

    public final boolean getCanPullUp() {
        return this.a;
    }

    public final ECSearchBizScene getSearchBizScene() {
        return this.d;
    }

    public final String getTAG() {
        return this.G;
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
        GuideSearchWordsV2 guideSearchWordsV2 = this.w;
        if (guideSearchWordsV2 != null && (tabs = guideSearchWordsV2.getTabs()) != null) {
            return tabs.size();
        }
        return 0;
    }

    public final boolean LIZ() {
        List<GsTab> tabs;
        List<GuideSearchWord> wordList;
        GuideSearchWord guideSearchWord;
        List<GSAttachedText> attachedTextList;
        GuideSearchWordsV2 guideSearchWordsV2 = this.w;
        if (guideSearchWordsV2 == null || (tabs = guideSearchWordsV2.getTabs()) == null) {
            return false;
        }
        boolean z = false;
        for (GsTab gsTab : tabs) {
            if (gsTab != null && (wordList = gsTab.getWordList()) != null && (guideSearchWord = wordList.get(0)) != null && (attachedTextList = guideSearchWord.getAttachedTextList()) != null && attachedTextList.size() > 0) {
                z = true;
            }
        }
        return z;
    }

    public final int getWordsNum() {
        List<GsTab> tabs;
        int size;
        List<GuideSearchWord> wordList;
        GuideSearchWordsV2 guideSearchWordsV2 = this.w;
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float LIZJ() {
        /*
            r3 = this;
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r3.p
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()
            float r1 = r0.getFontScale()
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 < 0) goto L19
            com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService r0 = r3.p
            com.ss.ugc.aweme.large_font_mode_api.enums.FontMode r0 = r0.getFontMode()
            r0.getFontScale()
        L19:
            com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2 r0 = r3.w
            r1 = 0
            if (r0 == 0) goto L7f
            java.util.List r0 = r0.getTabs()
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r0.get(r1)
            com.ss.android.ugc.aweme.discover.model.GsTab r0 = (com.ss.android.ugc.aweme.discover.model.GsTab) r0
            if (r0 == 0) goto L7f
            java.util.List r0 = r0.getWordList()
            if (r0 == 0) goto L7f
            java.lang.Object r2 = r0.get(r1)
            com.ss.android.ugc.aweme.discover.model.GuideSearchWord r2 = (com.ss.android.ugc.aweme.discover.model.GuideSearchWord) r2
            if (r2 == 0) goto L80
            java.util.List r0 = r2.getAttachedTextList()
            if (r0 == 0) goto L80
            int r0 = r0.size()
        L44:
            r1 = 1
            if (r0 > r1) goto L7c
            if (r2 == 0) goto L56
            r2.isExpandMinHeightForAttachedText()
        L4c:
            r2.getHasLabel()
        L4f:
            if (r0 > r1) goto L56
            if (r2 == 0) goto L56
            r2.getHasLabel()
        L56:
            com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2 r0 = r3.w
            if (r0 == 0) goto L63
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L63
            r0.intValue()
        L63:
            com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2 r0 = r3.w
            if (r0 == 0) goto L85
            java.lang.Integer r0 = r0.getType()
            if (r0 == 0) goto L85
            int r0 = r0.intValue()
            if (r0 != r1) goto L85
            boolean r0 = r3.LIZ()
            if (r0 == 0) goto L82
            r0 = 1124335616(0x43040000, float:132.0)
            return r0
        L7c:
            if (r2 == 0) goto L4f
            goto L4c
        L7f:
            r2 = 0
        L80:
            r0 = 0
            goto L44
        L82:
            r0 = 1122500608(0x42e80000, float:116.0)
            return r0
        L85:
            boolean r0 = r3.LIZ()
            if (r0 == 0) goto L8e
            r0 = 1122238464(0x42e40000, float:114.0)
            return r0
        L8e:
            r0 = 1120272384(0x42c60000, float:99.0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1180110ghq.LIZJ():float");
    }

    public final void setECSearchParams(ECSearchParam eCSearchParam) {
        this.o = eCSearchParam;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setIsPreChunkData(Boolean bool) {
        this.z = bool;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setSearchResultParam(SearchResultParam searchResultParam) {
        this.f2998m = searchResultParam;
    }

    public final void setUiMode(int i) {
        this.b = i;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    public void setAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.n = fragment;
        C1180170ghw c1180170ghw = this.l;
        if (c1180170ghw != null) {
            c1180170ghw.g = fragment;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.com355", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchHeadViewV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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

    public final void LIZLLL(GuideSearchWordsV2 guideSearchWordsV2) {
        List<GsTab> tabs;
        List<GsTab> tabs2;
        List<GuideSearchWord> wordList;
        String text;
        List<GuideSearchWord> wordList2;
        String text2;
        if (guideSearchWordsV2 != null && (tabs = guideSearchWordsV2.getTabs()) != null) {
            boolean z = false;
            boolean z2 = false;
            for (GsTab gsTab : tabs) {
                if (gsTab != null && (wordList2 = gsTab.getWordList()) != null) {
                    for (GuideSearchWord guideSearchWord : wordList2) {
                        List<GSAttachedText> attachedTextList = guideSearchWord.getAttachedTextList();
                        if (attachedTextList != null && attachedTextList.size() > 0) {
                            z = true;
                        }
                        GsLabel label = guideSearchWord.getLabel();
                        if (label != null && (text2 = label.getText()) != null && StringExtKt.isNotNullOrEmpty(text2)) {
                            z2 = true;
                        }
                        guideSearchWord.setViewWord(guideSearchWord.getWord());
                    }
                }
            }
            if ((z || z2) && guideSearchWordsV2 != null && (tabs2 = guideSearchWordsV2.getTabs()) != null) {
                for (GsTab gsTab2 : tabs2) {
                    if (gsTab2 != null && (wordList = gsTab2.getWordList()) != null) {
                        for (GuideSearchWord guideSearchWord2 : wordList) {
                            List<GSAttachedText> attachedTextList2 = guideSearchWord2.getAttachedTextList();
                            if (attachedTextList2 == null || attachedTextList2.size() <= 0) {
                                guideSearchWord2.setExpandMinHeightForAttachedText(z);
                            }
                            GsLabel label2 = guideSearchWord2.getLabel();
                            if (label2 == null || (text = label2.getText()) == null || !StringExtKt.isNotNullOrEmpty(text)) {
                                guideSearchWord2.setExpandMinHeightForLabel(z2);
                            }
                            guideSearchWord2.setHasLabel(z2);
                        }
                    }
                }
            }
        }
    }

    public final void LJFF(GsTab gsTab, int i) {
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
        trendingTabShowMobEvent.LJZ(this.y);
        trendingTabShowMobEvent.LJJLIIJ(0);
        trendingTabShowMobEvent.post();
    }

    public final void LJI(DmtTabLayout.Tab tab, boolean z) {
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
                    GuideSearchWordsV2 guideSearchWordsV2 = this.w;
                    if (guideSearchWordsV2 != null && (tabs5 = guideSearchWordsV2.getTabs()) != null) {
                        size2 = tabs5.size();
                    } else {
                        size2 = 0;
                    }
                    if (iIntValue >= size2) {
                        return;
                    }
                    if (z) {
                        GuideSearchWordsV2 guideSearchWordsV22 = this.w;
                        if (guideSearchWordsV22 != null && (tabs4 = guideSearchWordsV22.getTabs()) != null && (gsTab3 = tabs4.get(number.intValue())) != null && (title3 = gsTab3.getTitle()) != null && (selectedTextColor = title3.getSelectedTextColor()) != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(selectedTextColor));
                        }
                        ViewExtensionFunctionsKt.setBold(textView, true, false);
                    } else {
                        GuideSearchWordsV2 guideSearchWordsV23 = this.w;
                        if (guideSearchWordsV23 != null && (tabs3 = guideSearchWordsV23.getTabs()) != null && (gsTab2 = tabs3.get(number.intValue())) != null && (title2 = gsTab2.getTitle()) != null && (unselectedTextColor = title2.getUnselectedTextColor()) != null) {
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(unselectedTextColor));
                        }
                        ViewExtensionFunctionsKt.setBold(textView, false, false);
                    }
                }
                View customView2 = tab.getCustomView();
                if (customView2 != null && (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView2, R.id.zs9)) != null) {
                    int iIntValue2 = number.intValue();
                    GuideSearchWordsV2 guideSearchWordsV24 = this.w;
                    if (guideSearchWordsV24 != null && (tabs2 = guideSearchWordsV24.getTabs()) != null) {
                        size = tabs2.size();
                    } else {
                        size = 0;
                    }
                    if (iIntValue2 >= size) {
                        return;
                    }
                    if (z) {
                        GuideSearchWordsV2 guideSearchWordsV25 = this.w;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    public final void LJ(CardView cardView, GsSalesInfo gsSalesInfo) {
        String startColor;
        String endColor;
        String borderColor;
        T tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        String string;
        String suffixText;
        String textColor;
        String textColor2;
        int iIntValue;
        int i;
        Long amount;
        String str;
        ArrayList<String> avatarImages;
        String str2;
        ArrayList<String> avatarImages2;
        String str3;
        ArrayList<String> avatarImages3;
        GradientStruct backgroundGradientColor;
        GradientStruct backgroundGradientColor2;
        if (gsSalesInfo != null && (backgroundGradientColor2 = gsSalesInfo.getBackgroundGradientColor()) != null) {
            startColor = backgroundGradientColor2.getStartColor();
        } else {
            startColor = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor);
        if (gsSalesInfo != null && (backgroundGradientColor = gsSalesInfo.getBackgroundGradientColor()) != null) {
            endColor = backgroundGradientColor.getEndColor();
        } else {
            endColor = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(endColor);
        GradientDrawable gradientDrawable = new GradientDrawable();
        ?? r1 = 0;
        int i2 = 1;
        gradientDrawable.setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.LIZ(10.0f));
        if (cardView != null) {
            cardView.setBackground(gradientDrawable);
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        int iDp2px = DuxUnitExtensionKt.dp2px(1);
        String str4 = "white";
        if (gsSalesInfo == null || (borderColor = gsSalesInfo.getBorderColor()) == null) {
            borderColor = "white";
        }
        gradientDrawable2.setStroke(iDp2px, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(borderColor));
        gradientDrawable2.setCornerRadius(DuxUnitExtensionKt.dp2px(8));
        if (cardView != null) {
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id._03s_res_0x7f0ab028);
            if (smartImageView != null) {
                smartImageView.setBackground(gradientDrawable2);
                if (gsSalesInfo != null && (avatarImages3 = gsSalesInfo.getAvatarImages()) != null) {
                    str3 = (String) CollectionsKt___CollectionsKt.getOrNull(avatarImages3, 0);
                } else {
                    str3 = null;
                }
                LIZIZ(smartImageView, str3, gradientDrawable2);
            }
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id._03t_res_0x7f0ab029);
            if (smartImageView2 != null) {
                smartImageView2.setBackground(gradientDrawable2);
                if (gsSalesInfo != null && (avatarImages2 = gsSalesInfo.getAvatarImages()) != null) {
                    str2 = (String) CollectionsKt___CollectionsKt.getOrNull(avatarImages2, 1);
                } else {
                    str2 = null;
                }
                LIZIZ(smartImageView2, str2, gradientDrawable2);
            }
            SmartImageView smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id._03u_res_0x7f0ab02a);
            if (smartImageView3 != null) {
                smartImageView3.setBackground(gradientDrawable2);
                if (gsSalesInfo != null && (avatarImages = gsSalesInfo.getAvatarImages()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.getOrNull(avatarImages, 2);
                } else {
                    str = null;
                }
                LIZIZ(smartImageView3, str, gradientDrawable2);
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (cardView != null) {
            tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.sf__res_0x7f0a79ec);
        } else {
            tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = 0;
        }
        objectRef.element = tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (cardView != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(cardView, R.id.zhi);
        } else {
            textView = null;
        }
        if (gsSalesInfo == null || (amount = gsSalesInfo.getAmount()) == null || (string = amount.toString()) == null) {
            string = "2938820";
        }
        NumberScrollContainer numberScrollContainer = (NumberScrollContainer) objectRef.element;
        if (numberScrollContainer != null) {
            if (gsSalesInfo == null || (textColor2 = gsSalesInfo.getTextColor()) == null) {
                textColor2 = "white";
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(textColor2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(numberScrollContainer);
            numberScrollContainer.setOrientation(0);
            int length = string.length();
            int i3 = 0;
            while (i3 < length) {
                Context context = numberScrollContainer.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C1695806dl c1695806dl = new C1695806dl(context);
                Integer num = NumberOperationKt.toInt(String.valueOf(string.charAt(i3)));
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 9;
                }
                c1695806dl.a = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
                c1695806dl.setEnabled(r1);
                c1695806dl.setScrollBarSize(r1);
                c1695806dl.addView(c1695806dl.b, new FrameLayout.LayoutParams(-2, -2));
                c1695806dl.b.setOrientation(i2);
                c1695806dl.b.setPadding(0, DuxUnitExtensionKt.dp2px(2), 0, (int) DuxUnitExtensionKt.LIZ(2.5f));
                if (iIntValue >= 0 && iIntValue <= 9) {
                    i = iIntValue;
                } else {
                    i = 9;
                }
                do {
                    LinearLayout linearLayout = c1695806dl.b;
                    Context context2 = c1695806dl.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                    duxTextView.setText(String.valueOf(i));
                    duxTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
                    Context context3 = duxTextView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    duxTextView.setTypeface(C1189850gxY.LIZ(context3, LivePhotoEditExperiments.DEFAULT));
                    duxTextView.setTextSize(1, 13.0f);
                    linearLayout.addView(duxTextView);
                    i++;
                } while (i <= 9);
                int i4 = 0;
                do {
                    LinearLayout linearLayout2 = c1695806dl.b;
                    Context context4 = c1695806dl.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    DuxTextView duxTextView2 = new DuxTextView(context4, null, 0);
                    duxTextView2.setText(String.valueOf(i4));
                    duxTextView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3);
                    Context context5 = duxTextView2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                    duxTextView2.setTypeface(C1189850gxY.LIZ(context5, LivePhotoEditExperiments.DEFAULT));
                    duxTextView2.setTextSize(1, 13.0f);
                    linearLayout2.addView(duxTextView2);
                    i4++;
                } while (i4 <= iIntValue);
                numberScrollContainer.addView(c1695806dl);
                numberScrollContainer.a.add(c1695806dl);
                i3++;
                i2 = 1;
                r1 = 0;
            }
        }
        if (textView != null) {
            if (gsSalesInfo != null && (textColor = gsSalesInfo.getTextColor()) != null) {
                str4 = textColor;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str4));
        }
        TimonTransmit.android_view_View_postDelayed(this, new Runnable() { // from class: X.06dm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NumberScrollContainer numberScrollContainer2 = objectRef.element;
                if (numberScrollContainer2 != null) {
                    int i5 = 0;
                    for (Object obj : numberScrollContainer2.a) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C1695806dl c1695806dl2 = (C1695806dl) obj;
                        long j = i5 * 100;
                        c1695806dl2.getClass();
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, c1695806dl2.b.getHeight());
                        c1695806dl2.c = valueAnimatorOfInt;
                        if (valueAnimatorOfInt != null) {
                            valueAnimatorOfInt.setDuration(800L);
                        }
                        ValueAnimator valueAnimator = c1695806dl2.c;
                        if (valueAnimator != null) {
                            valueAnimator.setStartDelay(j);
                        }
                        ValueAnimator valueAnimator2 = c1695806dl2.c;
                        if (valueAnimator2 != null) {
                            valueAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
                        }
                        ValueAnimator valueAnimator3 = c1695806dl2.c;
                        if (valueAnimator3 != null) {
                            valueAnimator3.addUpdateListener(new AUListenerS191S0100000_3(c1695806dl2, 51));
                        }
                        ValueAnimator valueAnimator4 = c1695806dl2.c;
                        if (valueAnimator4 != null) {
                            valueAnimator4.start();
                        }
                        i5 = i6;
                    }
                }
            }
        }, 1000L);
        if (textView != null) {
            if (gsSalesInfo != null) {
                suffixText = gsSalesInfo.getSuffixText();
            } else {
                suffixText = null;
            }
            textView.setText(suffixText);
        }
    }

    public final void LIZIZ(SmartImageView smartImageView, String str, Drawable drawable) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            boolean z = true;
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(CollectionsKt__CollectionsKt.arrayListOf(str)));
            lightenImageRequestBuilderLoad.callerId(this.G);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilderLoad.into(smartImageView);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            if (drawable == null) {
                z = false;
            }
            builderNewBuilder.roundAsCircle(z);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.display();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:264:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0080  */
    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.ICommodityGuideSearchHeadViewV2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2 r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommonListener r24) {
        /*
            Method dump skipped, instructions count: 1843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1180110ghq.bindData(com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommonListener):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0gi0] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ghp] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV3$itemClickListener$1] */
    public C1180110ghq(final Context context, boolean z, int i, boolean z2, ECSearchBizScene searchBizScene, int i2) throws Throwable {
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
        this.f2999t = new InterfaceC1180260gi5() { // from class: X.0gi0
            @Override // X.InterfaceC1180260gi5
            public final void LIZ(int i3) {
                C1180110ghq c1180110ghq = this.LIZ;
                DmtTabLayout dmtTabLayout2 = c1180110ghq.e;
                if (dmtTabLayout2 != null) {
                    if (i3 == 1) {
                        if (dmtTabLayout2.getSelectedTabPosition() > 0) {
                            BezierView bezierView = c1180110ghq.r;
                            if (bezierView != null) {
                                bezierView.seta(dmtTabLayout2.getSelectedTabPosition());
                            }
                            DmtTabLayout.Tab tabAt = dmtTabLayout2.getTabAt(dmtTabLayout2.getSelectedTabPosition() - 1);
                            if (tabAt != null) {
                                tabAt.LIZIZ();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i3 != 2 || dmtTabLayout2.getSelectedTabPosition() >= dmtTabLayout2.getTabCount() - 1) {
                        return;
                    }
                    BezierView bezierView2 = c1180110ghq.r;
                    if (bezierView2 != null) {
                        bezierView2.seta(dmtTabLayout2.getSelectedTabPosition() + 2);
                    }
                    DmtTabLayout.Tab tabAt2 = dmtTabLayout2.getTabAt(dmtTabLayout2.getSelectedTabPosition() + 1);
                    if (tabAt2 == null) {
                        return;
                    }
                    tabAt2.LIZIZ();
                }
            }
        };
        this.u = new InterfaceC1180350giE() { // from class: X.0ghp
            @Override // X.InterfaceC1180350giE
            public final void LIZIZ(int i3) {
                C1180110ghq c1180110ghq;
                CommonListener commonListener;
                if (i3 == 0 && (commonListener = (c1180110ghq = this.LIZ).q) != null) {
                    commonListener.layoutStart(i3, c1180110ghq.z);
                }
            }

            @Override // X.InterfaceC1180350giE
            public final void LIZ(int i3) {
                C1180110ghq c1180110ghq;
                CommonListener commonListener;
                C1180110ghq c1180110ghq2;
                CommonListener commonListener2;
                int tabNum = this.LIZ.getTabNum();
                if (tabNum > 3) {
                    tabNum = 3;
                }
                if (C333301Ay.LIZ()) {
                    if (i3 == 0 && (commonListener2 = (c1180110ghq2 = this.LIZ).q) != null) {
                        commonListener2.layoutEnd(i3, c1180110ghq2.z);
                        return;
                    }
                    return;
                }
                if (i3 != tabNum - 1 || (commonListener = (c1180110ghq = this.LIZ).q) == null) {
                    return;
                }
                commonListener.layoutEnd(i3, c1180110ghq.z);
            }
        };
        this.v = new InterfaceC1179700ghB() { // from class: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV3$itemClickListener$1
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
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.CommodityGuideSearchHeadViewV3$itemClickListener$1.Cl(com.ss.android.ugc.aweme.discover.model.GuideSearchWord, com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra, com.ss.android.ugc.aweme.search.filter.FilterOption):void");
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2fcb, this, true);
        this.s = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_i_res_0x7f0a4603);
        this.A = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_k_res_0x7f0a4605);
        this.C = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w5_);
        this.r = (BezierView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bwt);
        this.B = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_j_res_0x7f0a4604);
        this.D = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ng);
        this.f = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j___res_0x7f0a45f8);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eyl);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nvv);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zs__res_0x7f0aa81c);
        C1180170ghw c1180170ghw = new C1180170ghw(context, z, this.b);
        this.l = c1180170ghw;
        final NoneScrollViewPager noneScrollViewPager = (NoneScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_f_res_0x7f0a4600);
        noneScrollViewPager.setScroll(false);
        noneScrollViewPager.setAdapter(c1180170ghw);
        noneScrollViewPager.setOffscreenPageLimit(2);
        noneScrollViewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0ghx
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
                C1180110ghq c1180110ghq = this;
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(noneScrollViewPager2, i3);
                    C1180170ghw c1180170ghw2 = c1180110ghq.l;
                    if (c1180170ghw2 != null) {
                        c1180170ghw2.LJJ(i3);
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchHeadViewV3$1$1", "opagsel1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
        this.g = noneScrollViewPager;
        DmtTabLayout dmtTabLayout2 = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j_c_res_0x7f0a45fd);
        if (dmtTabLayout2 != null) {
            if (iLargeFontModeServiceLIZ.getFontMode().getFontScale() >= 1.0f) {
                iLargeFontModeServiceLIZ.getFontMode().getFontScale();
            }
            C1044620dBJ.LJJJLL(dmtTabLayout2, (int) UIUtils.dip2Px(dmtTabLayout2.getContext(), 31.0f));
            dmtTabLayout2.setupWithViewPager(this.g);
            dmtTabLayout2.setTabMode(0);
            dmtTabLayout2.setTabMinWidth(0);
            dmtTabLayout2.setAutoFillWhenScrollable(false);
            dmtTabLayout2.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0gi2
                @Override // X.InterfaceC1214170ham
                public final void LIZ(DmtTabLayout.Tab tab) {
                    if (tab.LIZ()) {
                        return;
                    }
                    this.a.E = true;
                    tab.LIZIZ();
                }
            });
            dmtTabLayout2.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0ghd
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
                    this.a.LJI(tab, false);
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
                    throw new UnsupportedOperationException("Method not decompiled: X.C1179980ghd.onTabSelected(com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout$Tab):void");
                }
            });
            dmtTabLayout = dmtTabLayout2;
        }
        this.e = dmtTabLayout;
        this.G = "shuang11SloganImage";
    }
}
