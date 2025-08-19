package X;

import Y.ACListenerS1S0201000_2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.GradientDrawable;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.android.horizon.progress.IProgressCallback;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.mob.ISearchCommodityMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.GradientColor;
import com.ss.android.ugc.aweme.discover.model.InformationBackgroundColor;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.ShoppingCart;
import com.ss.android.ugc.aweme.discover.model.ThemeGradientColor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS150S1200000_21;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0YKB, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0YKB extends BaseSearchVideoCommodityViewHolder {
    public static final /* synthetic */ int P = 0;
    public final Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> C;
    public final Fragment D;
    public final Integer E;
    public final View F;
    public final View G;
    public C1660130tC4 H;
    public C1660040tBv I;

    /* renamed from: J, reason: collision with root package name */
    public ViewGroup f2588J;
    public final Lazy K;
    public SearchAggregateCommodity L;
    public final View M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public final MutableLiveData<MusicProgressParams> f2589O;

    public Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> K2() {
        return this.C;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        C1660130tC4 c1660130tC4 = this.H;
        if (c1660130tC4 != null) {
            System.currentTimeMillis();
            ISlidesPhotosView iSlidesPhotosView = c1660130tC4.c;
            if (iSlidesPhotosView != null) {
                iSlidesPhotosView.stopLoop();
            }
            System.currentTimeMillis();
        }
        C1660040tBv c1660040tBv = this.I;
        if (c1660040tBv != null) {
            System.currentTimeMillis();
            CommonHorizonView commonHorizonView = c1660040tBv.c;
            if (commonHorizonView != null) {
                commonHorizonView.stopLoop();
            }
            System.currentTimeMillis();
        }
    }

    public final void M2(boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        if (C0Z8X.LIZ(this.itemView.getContext())) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f06010e);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A161823");
        }
        View view = this.M;
        if (view != null) {
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            view.setBackground(gradientDrawable);
            view.setVisibility(0);
        }
    }

    public final void L2(SearchAggregateCommodity searchAggregateCommodity, int i) {
        String str;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        BstSDK.sendEvent(itemView, EventType.INSTANCE.getCLICK());
        searchAggregateCommodity.setButtonType("click_optimize_video");
        ISearchCommodityMobHelper.DefaultImpls.mobClick$default(this.p, "click_photo", null, null, 6, null);
        if (searchAggregateCommodity.isJumpToProductDetail()) {
            String strW2 = w2(searchAggregateCommodity, "artc_video", "alubm_card");
            Context context = getContext();
            if (Intrinsics.areEqual(searchAggregateCommodity.getLevel(), "nature_result")) {
                str = "ec_result";
            } else {
                str = "ec_recommend";
            }
            C0YK4.LJ(context, searchAggregateCommodity, str, LJJJIL(), v2(searchAggregateCommodity, "alubm_card"), "alubm_card", strW2);
        } else {
            searchAggregateCommodity.setBtmSourceToken(w2(searchAggregateCommodity, "artc_video", "alubm_card"));
            Function2<SearchAggregateCommodity, RecyclerView.ViewHolder, Unit> function2K2 = K2();
            if (function2K2 != null) {
                function2K2.invoke(searchAggregateCommodity, this);
            }
        }
        SearchMediaCenter.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.holder.optimize.BaseSearchVideoCommodityViewHolder, X.InterfaceC877010YLw
    public final void LJLZ(String type, final int i, final SearchAggregateCommodity searchAggregateCommodity) throws JSONException, NumberFormatException {
        final ViewGroup viewGroup;
        String startColor;
        String endColor;
        boolean z;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup viewGroup2;
        ShoppingCart shoppingCart;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup3;
        InformationBackgroundColor informationBackgroundColor;
        ThemeGradientColor gradientColor;
        GradientColor dark;
        InformationBackgroundColor informationBackgroundColor2;
        ThemeGradientColor gradientColor2;
        GradientColor dark2;
        InformationBackgroundColor informationBackgroundColor3;
        ThemeGradientColor gradientColor3;
        GradientColor light;
        InformationBackgroundColor informationBackgroundColor4;
        ThemeGradientColor gradientColor4;
        GradientColor light2;
        final ViewGroup viewGroup4;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        Intrinsics.checkNotNullParameter(type, "type");
        this.L = searchAggregateCommodity;
        SmartImageView smartImageView = this.i;
        ViewGroup.LayoutParams layoutParams2 = null;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = null;
        layoutParams2 = null;
        if (smartImageView != null) {
            smartImageView.setBackground(null);
        }
        SearchVideoView searchVideoView = this.h;
        if (searchVideoView != null) {
            searchVideoView.LIZJ();
        }
        if (CommonHorizonUtils.INSTANCE.isHorizonSearchCommodityEnable()) {
            final Aweme aweme = searchAggregateCommodity.getAweme();
            if (this.f2588J == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xdz);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
                this.f2588J = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            final SearchVideoView searchVideoView2 = this.h;
            if (searchVideoView2 != null && (viewGroup4 = this.f2588J) != null) {
                TimonTransmit.android_view_View_post(viewGroup4, new Runnable() { // from class: X.0YKr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Aweme aweme2;
                        Aweme aweme3;
                        Fragment fragment = this.D;
                        String aid = null;
                        if (fragment != null && fragment.getView() != null) {
                            C0YKB c0ykb = this;
                            if (c0ykb.I == null) {
                                c0ykb.I = new C1660040tBv(viewGroup4, this.D);
                                final C0YKB c0ykb2 = this;
                                C1660040tBv c1660040tBv = c0ykb2.I;
                                if (c1660040tBv != null) {
                                    ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.0YKv
                                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                        public final void onPageScrollStateChanged(int i2) {
                                        }

                                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                        public final void onPageScrolled(int i2, float f, int i3) {
                                        }

                                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                        public final void onPageSelected(int i2) {
                                            Aweme aweme4;
                                            Aweme aweme5;
                                            List<ImageUrlStruct> list;
                                            SearchAggregateCommodity searchAggregateCommodity2 = c0ykb2.L;
                                            if (searchAggregateCommodity2 != null && (aweme5 = searchAggregateCommodity2.getAweme()) != null && (list = aweme5.images) != null) {
                                                C0YKB c0ykb3 = c0ykb2;
                                                if (list.size() > 1 && list.size() - 1 == i2) {
                                                    c0ykb3.getClass();
                                                }
                                            }
                                            c0ykb2.getClass();
                                            SearchAggregateCommodity searchAggregateCommodity3 = c0ykb2.L;
                                            if (searchAggregateCommodity3 != null && (aweme4 = searchAggregateCommodity3.getAweme()) != null) {
                                                aweme4.photosCurPos = i2;
                                            }
                                        }
                                    };
                                    CommonHorizonView commonHorizonView = c1660040tBv.c;
                                    if (commonHorizonView != null) {
                                        commonHorizonView.addOnPageChangeListener(onPageChangeListener);
                                    }
                                }
                                final C0YKB c0ykb3 = this;
                                C1660040tBv c1660040tBv2 = c0ykb3.I;
                                if (c1660040tBv2 != null) {
                                    c1660040tBv2.e = new IPlayerContext() { // from class: X.0YKL
                                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                        public final boolean isPlaying() {
                                            return true;
                                        }

                                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                        public final LiveData<MusicProgressParams> getProgressLiveData() {
                                            return c0ykb3.f2589O;
                                        }

                                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                        public final boolean isInFastSpeedMode() {
                                            return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
                                        }

                                        @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                        public final LifecycleOwner getLifeCycleOwner() {
                                            return c0ykb3.D.getViewLifecycleOwner();
                                        }
                                    };
                                    IProgressCallback iProgressCallback = new IProgressCallback() { // from class: X.0YKs
                                        @Override // com.bytedance.android.horizon.progress.IProgressCallback
                                        public final void onProgressChanged(int i2, float f, float f2, long j, boolean z2, long j2) {
                                        }

                                        @Override // com.bytedance.android.horizon.progress.IProgressCallback
                                        public final void onPlayCompleted(int i2) {
                                            Aweme aweme4;
                                            List<ImageUrlStruct> list;
                                            SearchAggregateCommodity searchAggregateCommodity2 = c0ykb3.o;
                                            if (searchAggregateCommodity2 != null && (aweme4 = searchAggregateCommodity2.getAweme()) != null && (list = aweme4.images) != null) {
                                                list.size();
                                            }
                                        }
                                    };
                                    CommonHorizonView commonHorizonView2 = c1660040tBv2.c;
                                    if (commonHorizonView2 != null) {
                                        commonHorizonView2.addProgressCallback(iProgressCallback);
                                    }
                                }
                            }
                            C1660040tBv c1660040tBv3 = this.I;
                            if (c1660040tBv3 != null) {
                                IHorizonProgressEnable iHorizonProgressEnable = new IHorizonProgressEnable() { // from class: X.0YKy
                                    @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
                                    public final boolean checkRepeatEnabled() {
                                        return true;
                                    }

                                    @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
                                    public final boolean checkTaskEnable() {
                                        return true;
                                    }

                                    @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
                                    public final Boolean checkNextEnabled() {
                                        return Boolean.TRUE;
                                    }
                                };
                                CommonHorizonView commonHorizonView3 = c1660040tBv3.c;
                                if (commonHorizonView3 != null) {
                                    commonHorizonView3.r = iHorizonProgressEnable;
                                }
                            }
                            HashMap map = new HashMap();
                            String str = this.LJJJIL().LJIIL;
                            if (str == null) {
                                str = "";
                            }
                            map.put("search_id", str);
                            Function1<? super Aweme, String> function1 = this.LJJJIL().LJIL;
                            SearchAggregateCommodity searchAggregateCommodity2 = this.L;
                            if (searchAggregateCommodity2 != null) {
                                aweme2 = searchAggregateCommodity2.getAweme();
                            } else {
                                aweme2 = null;
                            }
                            String strInvoke = function1.invoke(aweme2);
                            if (strInvoke.length() == 0) {
                                SearchAggregateCommodity searchAggregateCommodity3 = this.L;
                                if (searchAggregateCommodity3 != null && (aweme3 = searchAggregateCommodity3.getAweme()) != null) {
                                    aid = aweme3.getAid();
                                }
                                strInvoke = String.valueOf(aid);
                            }
                            map.put("search_result_id", strInvoke);
                            Aweme aweme4 = aweme;
                            if (aweme4 != null) {
                                C0YKB c0ykb4 = this;
                                SearchVideoView searchVideoView3 = searchVideoView2;
                                C1660040tBv c1660040tBv4 = c0ykb4.I;
                                if (c1660040tBv4 != null) {
                                    searchVideoView3.getWidth();
                                    searchVideoView3.getHeight();
                                    C1660040tBv.LIZ(c1660040tBv4, aweme4, map);
                                }
                            }
                        }
                    }
                });
            }
        } else {
            final Aweme aweme2 = searchAggregateCommodity.getAweme();
            if (this.f2588J == null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xdz);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "null cannot be cast to non-null type android.view.ViewGroup");
                this.f2588J = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            }
            final SearchVideoView searchVideoView3 = this.h;
            if (searchVideoView3 != null && (viewGroup = this.f2588J) != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0YKm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Aweme aweme3;
                        Aweme aweme4;
                        Fragment fragment = this.D;
                        String aid = null;
                        if (fragment != null && fragment.getView() != null) {
                            C0YKB c0ykb = this;
                            if (c0ykb.H == null) {
                                c0ykb.H = new C1660130tC4(viewGroup, this.D, searchVideoView3.getWidth(), searchVideoView3.getHeight());
                                final C0YKB c0ykb2 = this;
                                C1660130tC4 c1660130tC4 = c0ykb2.H;
                                if (c1660130tC4 != null) {
                                    ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.0YKw
                                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                        public final void onPageScrollStateChanged(int i2) {
                                        }

                                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                        public final void onPageScrolled(int i2, float f, int i3) {
                                        }

                                        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                        public final void onPageSelected(int i2) {
                                            Aweme aweme5;
                                            Aweme aweme6;
                                            List<ImageUrlStruct> list;
                                            SearchAggregateCommodity searchAggregateCommodity2 = c0ykb2.L;
                                            if (searchAggregateCommodity2 != null && (aweme6 = searchAggregateCommodity2.getAweme()) != null && (list = aweme6.images) != null) {
                                                C0YKB c0ykb3 = c0ykb2;
                                                if (list.size() > 1 && list.size() - 1 == i2) {
                                                    c0ykb3.getClass();
                                                }
                                            }
                                            c0ykb2.getClass();
                                            SearchAggregateCommodity searchAggregateCommodity3 = c0ykb2.L;
                                            if (searchAggregateCommodity3 != null && (aweme5 = searchAggregateCommodity3.getAweme()) != null) {
                                                aweme5.photosCurPos = i2;
                                            }
                                        }
                                    };
                                    ISlidesPhotosView iSlidesPhotosView = c1660130tC4.c;
                                    if (iSlidesPhotosView != null) {
                                        iSlidesPhotosView.addOnPageChangeListener(onPageChangeListener);
                                    }
                                }
                                final C0YKB c0ykb3 = this;
                                C1660130tC4 c1660130tC42 = c0ykb3.H;
                                if (c1660130tC42 != null) {
                                    c1660130tC42.e = new InterfaceC1661720tEd() { // from class: X.0YKY
                                        @Override // X.InterfaceC1661720tEd
                                        public final void isInFastSpeedMode() {
                                        }

                                        @Override // X.InterfaceC1661720tEd
                                        public final boolean isPlaying() {
                                            return true;
                                        }

                                        @Override // X.InterfaceC1661720tEd
                                        public final MutableLiveData getProgressLiveData() {
                                            return c0ykb3.f2589O;
                                        }

                                        @Override // X.InterfaceC1661720tEd
                                        public final LifecycleOwner getLifeCycleOwner() {
                                            return c0ykb3.D.getViewLifecycleOwner();
                                        }
                                    };
                                    InterfaceC1661730tEe interfaceC1661730tEe = new InterfaceC1661730tEe() { // from class: X.0YKo
                                        @Override // X.InterfaceC1661730tEe
                                        public final void checkNextEnabled() {
                                        }

                                        @Override // X.InterfaceC1661730tEe
                                        public final void checkRepeatEnabled() {
                                        }

                                        @Override // X.InterfaceC1661730tEe
                                        public final boolean checkTaskEnable() {
                                            return true;
                                        }

                                        @Override // X.InterfaceC1661730tEe
                                        public final void onProgressChanged(int i2, float f, float f2, long j, boolean z2, long j2) {
                                        }

                                        @Override // X.InterfaceC1661730tEe
                                        public final void onPlayCompleted(int i2) {
                                            Aweme aweme5;
                                            List<ImageUrlStruct> list;
                                            SearchAggregateCommodity searchAggregateCommodity2 = c0ykb3.o;
                                            if (searchAggregateCommodity2 != null && (aweme5 = searchAggregateCommodity2.getAweme()) != null && (list = aweme5.images) != null) {
                                                list.size();
                                            }
                                        }
                                    };
                                    ISlidesPhotosView iSlidesPhotosView2 = c1660130tC42.c;
                                    if (iSlidesPhotosView2 != null) {
                                        iSlidesPhotosView2.setSlidesProgressCallback(interfaceC1661730tEe);
                                    }
                                }
                            }
                            HashMap map = new HashMap();
                            String str = this.LJJJIL().LJIIL;
                            if (str == null) {
                                str = "";
                            }
                            map.put("search_id", str);
                            Function1<? super Aweme, String> function1 = this.LJJJIL().LJIL;
                            SearchAggregateCommodity searchAggregateCommodity2 = this.L;
                            if (searchAggregateCommodity2 != null) {
                                aweme3 = searchAggregateCommodity2.getAweme();
                            } else {
                                aweme3 = null;
                            }
                            String strInvoke = function1.invoke(aweme3);
                            if (strInvoke.length() == 0) {
                                SearchAggregateCommodity searchAggregateCommodity3 = this.L;
                                if (searchAggregateCommodity3 != null && (aweme4 = searchAggregateCommodity3.getAweme()) != null) {
                                    aid = aweme4.getAid();
                                }
                                strInvoke = String.valueOf(aid);
                            }
                            map.put("search_result_id", strInvoke);
                            Aweme aweme5 = aweme2;
                            if (aweme5 != null) {
                                C0YKB c0ykb4 = this;
                                SearchVideoView searchVideoView4 = searchVideoView3;
                                C1660130tC4 c1660130tC43 = c0ykb4.H;
                                if (c1660130tC43 != null) {
                                    C1660130tC4.LIZ(c1660130tC43, aweme5, searchVideoView4.getWidth(), searchVideoView4.getHeight(), map);
                                }
                            }
                        }
                    }
                });
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lvk);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.biy);
        Commodity commodity = searchAggregateCommodity.getCommodity();
        if (commodity != null && (informationBackgroundColor4 = commodity.getInformationBackgroundColor()) != null && (gradientColor4 = informationBackgroundColor4.getGradientColor()) != null && (light2 = gradientColor4.getLight()) != null) {
            startColor = light2.getStartColor();
        } else {
            startColor = null;
        }
        Commodity commodity2 = searchAggregateCommodity.getCommodity();
        if (commodity2 != null && (informationBackgroundColor3 = commodity2.getInformationBackgroundColor()) != null && (gradientColor3 = informationBackgroundColor3.getGradientColor()) != null && (light = gradientColor3.getLight()) != null) {
            endColor = light.getEndColor();
        } else {
            endColor = null;
        }
        if (C0Z8X.LIZ(getContext())) {
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ != null && !ecommerceServiceLIZIZ.LJJIIZ(getContext())) {
                Commodity commodity3 = searchAggregateCommodity.getCommodity();
                if (commodity3 != null && (informationBackgroundColor2 = commodity3.getInformationBackgroundColor()) != null && (gradientColor2 = informationBackgroundColor2.getGradientColor()) != null && (dark2 = gradientColor2.getDark()) != null) {
                    startColor = dark2.getStartColor();
                } else {
                    startColor = null;
                }
                Commodity commodity4 = searchAggregateCommodity.getCommodity();
                if (commodity4 != null && (informationBackgroundColor = commodity4.getInformationBackgroundColor()) != null && (gradientColor = informationBackgroundColor.getGradientColor()) != null && (dark = gradientColor.getDark()) != null) {
                    endColor = dark.getEndColor();
                } else {
                    endColor = null;
                }
            }
        }
        if (startColor != null && StringUtilsKt.isNonNullOrEmpty(startColor)) {
            z = true;
        } else {
            z = false;
        }
        if (z && endColor != null && StringUtilsKt.isNonNullOrEmpty(endColor)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            C0YMF c0ymf = (C0YMF) this.N.getValue();
            if (c0ymf != null && (viewGroup3 = c0ymf.LIZ) != null) {
                layoutParams = viewGroup3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            }
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMarginStart((int) UIUtils.dip2Px(getContext(), 8.0f));
                marginLayoutParams2.setMarginEnd((int) UIUtils.dip2Px(getContext(), 8.0f));
            }
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(startColor), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(endColor)});
            gradientDrawable.setShape(0);
            gradientDrawable.setGradientType(0);
            float fDip2Px = UIUtils.dip2Px(getContext(), 8.0f);
            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(gradientDrawable);
            }
        } else {
            C0YMF c0ymf2 = (C0YMF) this.N.getValue();
            if (c0ymf2 != null && (viewGroup2 = c0ymf2.LIZ) != null) {
                layoutParams2 = viewGroup2.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(getContext(), 4.0f));
                marginLayoutParams.setMarginEnd((int) UIUtils.dip2Px(getContext(), 4.0f));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            }
        }
        ((CommodityContentRecommendListener) this.K.getValue()).LJIIL(searchAggregateCommodity, this.u);
        Commodity commodity5 = searchAggregateCommodity.getCommodity();
        if (commodity5 != null && (shoppingCart = commodity5.getShoppingCart()) != null) {
            shoppingCart.setBtmId("c6098.d316685");
        }
        super.LJLZ(type, i, searchAggregateCommodity);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        BstSDK.LIZ(itemView);
        u2(searchAggregateCommodity, i, "artc_video", "alubm_card");
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView2 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView2, true);
        ((C0YMF) this.N.getValue()).LIZ.setVisibility(0);
        ((C0YMF) this.N.getValue()).LIZ(searchAggregateCommodity, LJJJIL(), false, this.E);
        LJJLL(new InterfaceC871950Y2k() { // from class: X.0YKR
            @Override // X.InterfaceC871950Y2k
            public final void LIZ() {
            }

            @Override // X.InterfaceC871950Y2k
            public final void LIZJ() {
                this.a.L2(searchAggregateCommodity, i);
            }

            @Override // X.InterfaceC871950Y2k
            public final void LIZIZ(C0Y88 param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS1S0201000_2(i, this, searchAggregateCommodity, 16));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G, new ACListenerS1S0201000_2(i, this, searchAggregateCommodity, 17));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.G, new View.OnLongClickListener() { // from class: X.05Bi
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1353505Bi.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1353505Bi viewOnLongClickListenerC1353505Bi, View view) throws Resources.NotFoundException {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1353505Bi.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.SearchAlbumCommodityDoubleViewHolder$setOnClickListener$4", "com_ss_android_ugc_aweme_discover_commodity_holder_optimize_SearchAlbumCommodityDoubleViewHolder$setOnClickListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C0YKB c0ykb = viewOnLongClickListenerC1353505Bi.a;
                c0ykb.B.LIZLLL(c0ykb.x, null, null);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YKB(View itemView, Fragment fragment, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, Integer num, String str, Function2 function2) {
        SearchPlayerCore searchPlayerCore;
        super(itemView, function2, interfaceC872300Y3t, a0Var, c0y11, fragment, str);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.C = function2;
        this.D = fragment;
        this.E = num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4f__res_0x7f0ac5a7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.F = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p25);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.G = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS197S1100000_21(this, str, 2));
        this.N = LazyKt__LazyJVMKt.lazy(new ALambdaS150S1200000_21(itemView, this, str, 2));
        this.f2589O = new MutableLiveData<>();
        C0Y3F c0y3f = new C0Y3F() { // from class: X.0YKE
            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIIZZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJIIIZ() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLI() {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void LJJLIIIJLJLI() {
            }

            @Override // X.InterfaceC873680Y9b
            public final View LJJLIIIJLLLLLLLZ() {
                return null;
            }

            @Override // X.C0Y3F
            public final void LJJLJLI(int i) {
            }

            @Override // X.InterfaceC873680Y9b
            public final void LLIFFJFJJ() {
            }

            @Override // X.InterfaceC873680Y9b
            public final String M1() {
                return "defaultString";
            }

            @Override // X.C0Y3F
            public final boolean S3() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final OnUIPlayListener getWrapperedListener() {
                return null;
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedPercent(String str2, long j, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBufferedTimeMs(String str2, long j) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onBuffering(this, str2, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onBuffering(boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onCompleteLoaded(String str2, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onDecoderBuffering(String str2, boolean z, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onDecoderBuffering(this, str2, z, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onDecoderBuffering(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onManualResolutionChanged(String str2, ManualResolution manualResolution, int i) {
                OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str2, manualResolution, i);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onMaskInfoCallback(String str2, BarrageMaskData barrageMaskData) {
                OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str2, barrageMaskData);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPausePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPausePlay(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str2, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayCompletedFirstTime(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onPlayFailed(MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str2, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayFailed(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayFailed(this, str2, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayPrepared(String str2) {
                OnUIPlayListener.CC.$default$onPlayPrepared(this, str2);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayProgressChange(String str2, long j, long j2, boolean z) {
                OnUIPlayListener.CC.$default$onPlayProgressChange(this, str2, j, j2, z);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayRelease(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlayStop(String str2, JSONObject jSONObject, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlayStop(this, str2, jSONObject, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onPlaying(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str2, playerEvent);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreRenderSessionMissed(String str2) {
            }

            @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPreparePlay(String str2, PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str2, PlayerFirstFrameEvent playerFirstFrameEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            @Deprecated(message = "")
            public final void onRenderFirstFrameFromResume(String str2) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderReady(PlayerEvent playerEvent) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str2) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onResumePlay(String str2, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str2, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(MediaError mediaError) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRetryOnError(String str2, MediaError mediaError) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onRetryOnError(String str2, MediaError mediaError, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onRetryOnError(this, str2, mediaError, playerEvent);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekEnd(String str2, boolean z) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onSeekStart(String str2, int i, float f) {
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final /* synthetic */ void onSpeedChanged(String str2, float f) {
                OnUIPlayListener.CC.$default$onSpeedChanged(this, str2, f);
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoBitrateChanged(String str2, IResolution iResolution, int i) {
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onVideoSizeChanged(String str2, int i, int i2) {
            }

            @Override // X.C0Y3F, X.InterfaceC873680Y9b
            public final void releaseMedia() {
            }

            @Override // X.C0Y3F, X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                this.a.M2(true);
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str2) {
                this.a.i.setVisibility(0);
                this.a.J2();
                C1660130tC4 c1660130tC4 = this.a.H;
                if (c1660130tC4 != null) {
                    System.currentTimeMillis();
                    ISlidesPhotosView iSlidesPhotosView = c1660130tC4.c;
                    if (iSlidesPhotosView != null) {
                        iSlidesPhotosView.stopLoop();
                    }
                    System.currentTimeMillis();
                }
                C1660040tBv c1660040tBv = this.a.I;
                if (c1660040tBv != null) {
                    System.currentTimeMillis();
                    CommonHorizonView commonHorizonView = c1660040tBv.c;
                    if (commonHorizonView != null) {
                        commonHorizonView.stopLoop();
                    }
                    System.currentTimeMillis();
                }
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str2) {
                this.a.D2();
                C1660130tC4 c1660130tC4 = this.a.H;
                if (c1660130tC4 != null) {
                    System.currentTimeMillis();
                    ISlidesPhotosView iSlidesPhotosView = c1660130tC4.c;
                    if (iSlidesPhotosView != null) {
                        iSlidesPhotosView.startLoop(true, false);
                    }
                    System.currentTimeMillis();
                    Object stickyEvent = EventBus.getDefault().getStickyEvent(C861580XkH.class);
                    if (stickyEvent != null) {
                        EventBus.getDefault().removeStickyEvent(stickyEvent);
                    }
                }
                C1660040tBv c1660040tBv = this.a.I;
                if (c1660040tBv != null) {
                    System.currentTimeMillis();
                    CommonHorizonView commonHorizonView = c1660040tBv.c;
                    if (commonHorizonView != null) {
                        commonHorizonView.startLoop(true);
                    }
                    System.currentTimeMillis();
                    Object stickyEvent2 = EventBus.getDefault().getStickyEvent(C861580XkH.class);
                    if (stickyEvent2 != null) {
                        EventBus.getDefault().removeStickyEvent(stickyEvent2);
                    }
                }
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str2, JSONObject jSONObject) {
                this.a.J2();
            }

            @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public void onPlayerInternalEvent(String str2, int i, JSONObject jSONObject) {
                C0Y3H.onPlayerInternalEvent(this, str2, i, jSONObject);
            }

            @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayProgressChange(String str2, long j, long j2) {
                this.a.f2589O.setValue(new MusicProgressParams(str2, j, j2));
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        };
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 8.0f)));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setClipToOutline(true);
        this.x = true;
        SearchVideoDataProvider dataProvider = this.h.getDataProvider();
        if (dataProvider != null) {
            dataProvider.LIZ(c0y3f);
        }
        this.i.setPlaceholderImage(R.color.__res_0x7f060040);
        InterfaceC872040Y2t core = this.h.getCore();
        if ((core instanceof SearchPlayerCore) && (searchPlayerCore = (SearchPlayerCore) core) != null) {
            searchPlayerCore.setUseFitType(true);
        }
        this.h.setMCoverView(this.i);
        this.M = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z2u);
        M2(true);
    }
}
