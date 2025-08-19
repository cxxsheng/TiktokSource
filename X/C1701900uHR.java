package X;

import X.C1701930uHU;
import Y.ACListenerS42S0100000_4;
import Y.ASListenerS0S1000000_46;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeStats;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerBigCard;
import com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerListBigCard;
import com.ss.android.ugc.aweme.ml.video.channel.card.MLChannelBannerSmallCard;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.FormatVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoCliPaddingConfig;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PageLayoutSetting;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.PreloadViewHolderOpt;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelPlayableCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.model.MLChannelStaticCardModel;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.history.PadWatchHistoryCard;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v1.card.recommendUser.PadRecommendUserCard;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$2;
import com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$5;
import com.ss.android.ugc.aweme.ml.video.channel.utils.VideoChannelLiveAnimUtils;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.diff.C2FeedPayloads;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2FeedState;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0uHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701900uHR {
    public static final void LIZJ(C2Feed c2Feed) {
        RecyclerView recyclerView;
        int i = 0;
        c2Feed.LJIIZILJ(new MLChannelPlayableCardModel(new Aweme(), false, false));
        MLChannelStaticCardModel mLChannelStaticCardModel = new MLChannelStaticCardModel(new Aweme(), i, 14);
        int iLJI = MLChannelPerfOpt1.LIZ().LJI();
        if (iLJI > 5 && (recyclerView = c2Feed.e) != null) {
            recyclerView.getRecycledViewPool().setMaxRecycledViews(c2Feed.n.b.LIZJ(mLChannelStaticCardModel), iLJI);
        }
        int iLIZLLL = MLChannelPerfOpt1.LIZ().LIZLLL();
        if (iLIZLLL > 0) {
            do {
                c2Feed.LJIIZILJ(mLChannelStaticCardModel);
                i++;
            } while (i < iLIZLLL);
        }
    }

    public static final void LIZIZ(C2Feed c2Feed, List<? extends AbsCard> cards, C0M4N dispatcher) {
        Intrinsics.checkNotNullParameter(c2Feed, "<this>");
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        for (AbsCard absCard : cards) {
            absCard.setDispatcher(dispatcher);
            c2Feed.addCard(absCard);
        }
    }

    public static final C2Feed LIZ(C2203591B6c lifeCycleOwner, final Fragment fragment, ViewGroup parent, final C1B52 viewModel) {
        RecyclerView.LayoutManager layoutManager;
        Object layoutManager2;
        float f;
        DisplayMetrics displayMetrics;
        RecyclerView.ItemDecoration c0oc7;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerView;
        C0UH2 c0uh2;
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C2Feed c2FeedWithConfig = C2Feed.Companion.withConfig(parent, new ALambdaS268S0300000_46(lifeCycleOwner, viewModel, fragment, 35));
        MLVideoChannelCacheManager.LIZ.getClass();
        RecyclerView recyclerView2 = c2FeedWithConfig.getRecyclerView();
        if (recyclerView2 != null) {
            recyclerView2.setItemAnimator(null);
        }
        RecyclerView recyclerView3 = c2FeedWithConfig.getRecyclerView();
        if (recyclerView3 != null) {
            layoutManager = recyclerView3.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            final ALambdaS917S0100000_33 aLambdaS917S0100000_33 = new ALambdaS917S0100000_33(c2FeedWithConfig, 482);
            gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup(aLambdaS917S0100000_33) { // from class: X.0BBc
                public final Function1<Integer, Boolean> LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(aLambdaS917S0100000_33, "predicate");
                    this.LIZ = aLambdaS917S0100000_33;
                }

                @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                public final int getSpanSize(int i) {
                    if (this.LIZ.invoke(Integer.valueOf(i)).booleanValue()) {
                        return 2;
                    }
                    return 1;
                }
            });
        }
        RecyclerView recyclerView4 = c2FeedWithConfig.getRecyclerView();
        if (recyclerView4 != null) {
            layoutManager2 = recyclerView4.getLayoutManager();
        } else {
            layoutManager2 = null;
        }
        if ((layoutManager2 instanceof C0UH2) && (c0uh2 = (C0UH2) layoutManager2) != null) {
            c0uh2.LIZJ(new ALambdaS930S0100000_46(c2FeedWithConfig, 660));
        }
        if (C2384211IEu.LIZIZ.LJIJI()) {
            RecyclerView recyclerView5 = c2FeedWithConfig.getRecyclerView();
            if (recyclerView5 != null) {
                recyclerView5.setPadding(0, 0, 0, 0);
            }
        } else if (!PageLayoutSetting.LIZ()) {
            if (CardUIOpt2.LIZ()) {
                f = 2;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            } else {
                f = 4;
                displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            RecyclerView recyclerView6 = c2FeedWithConfig.getRecyclerView();
            if (recyclerView6 != null) {
                recyclerView6.setClipToPadding(((Boolean) MLVideoCliPaddingConfig.LIZ.getValue()).booleanValue());
            }
            RecyclerView recyclerView7 = c2FeedWithConfig.getRecyclerView();
            if (recyclerView7 != null) {
                recyclerView7.setPadding(iRoundToInt, 0, iRoundToInt, 0);
            }
            RecyclerView recyclerView8 = c2FeedWithConfig.getRecyclerView();
            if (recyclerView8 != null) {
                if (CardUIOpt2.LIZ()) {
                    c0oc7 = new C0OC9();
                } else {
                    c0oc7 = new C0OC7();
                }
                recyclerView8.addItemDecoration(c0oc7);
            }
        }
        final C2272741Dqn c2272741Dqn = new C2272741Dqn(lifeCycleOwner, c2FeedWithConfig.getRecyclerView());
        int i = C1B69.LIZ[viewModel.bl1().ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1700640uFP(fragment, c2272741Dqn));
                arrayList.add(new C1700630uFO(fragment, c2272741Dqn));
                arrayList.add(new C1700650uFQ(fragment, c2272741Dqn));
                arrayList.add(new AbstractC1700400uF1(fragment) { // from class: X.0uFB
                    public final Fragment d;

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getEventName() {
                        return "homepage_mediumvideo_card_monitor";
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                    public final float getInvisiblePercentThrottle() {
                        return 0.49f;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getMobCardName() {
                        return "LivePlayingDoubleColumnCard";
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                    public final float getVisiblePercentThrottle() {
                        return 0.51f;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final int layoutId() {
                        return R.layout.__res_0x7f0d2612;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final boolean isMeetCondition(C2Model c2Model) {
                        return c2Model instanceof C945380abF;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.d = fragment;
                    }

                    @Override // X.InterfaceC1700700uFV
                    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new AbstractC945340abB(itemView, this.d, getDispatcher(), card) { // from class: X.0aWG
                            public C10933049g i;

                            @Override // X.AbstractC945340abB
                            public final SmartImageView getCoverView() {
                                return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5b);
                            }

                            @Override // X.AbstractC945340abB
                            public final SmartImageView m2() {
                                return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9__res_0x7f0a657b);
                            }

                            @Override // X.AbstractC945340abB
                            public final DuxTextView o2() {
                                return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_k_res_0x7f0a6586);
                            }

                            @Override // X.AbstractC945340abB
                            public final DuxTextView p2() {
                                return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5__res_0x7f0a1895);
                            }

                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
                            public final void i2() {
                                ViewParent parent2;
                                AnimatorSet animatorSet;
                                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9__res_0x7f0a657a);
                                C10933049g c10933049g = this.i;
                                if (c10933049g != null && viewGroup != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c10933049g);
                                }
                                Map<FrameLayout, C942390aWQ> map = VideoChannelLiveAnimUtils.LIZ;
                                if (viewGroup != null) {
                                    parent2 = viewGroup.getParent();
                                } else {
                                    parent2 = null;
                                }
                                if ((parent2 instanceof FrameLayout) && parent2 != null) {
                                    VideoChannelLiveAnimUtils.LIZ.remove(parent2);
                                }
                                if (VideoChannelLiveAnimUtils.LIZ.isEmpty() && (animatorSet = (AnimatorSet) VideoChannelLiveAnimUtils.LIZIZ.getValue()) != null) {
                                    animatorSet.cancel();
                                }
                                this.i = null;
                            }

                            @Override // X.AbstractC945340abB
                            public final void l2(InterfaceC945350abC interfaceC945350abC) {
                                C945380abF c945380abF;
                                Room roomLIZ;
                                String displayMiddle;
                                if ((interfaceC945350abC instanceof C945380abF) && (c945380abF = (C945380abF) interfaceC945350abC) != null && (roomLIZ = c945380abF.LIZ()) != null) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_q_res_0x7f0a658c);
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_m_res_0x7f0a6588);
                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_f_res_0x7f0a6581);
                                    RoomViewStats viewStats = roomLIZ.getViewStats();
                                    if (viewStats != null && !viewStats.isHidden() && (displayMiddle = viewStats.getDisplayMiddle()) != null && displayMiddle.length() != 0 && viewStats.getDisplayValue() != 0) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                                        if (viewStats.isPCU()) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
                                        } else {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                                        }
                                        textView.setText(viewStats.getDisplayMiddle());
                                        return;
                                    }
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                                }
                            }

                            @Override // X.AbstractC945340abB
                            public final void k2(InterfaceC945350abC interfaceC945350abC) {
                                C945380abF c945380abF;
                                Room roomLIZ;
                                int i2;
                                String str;
                                if ((interfaceC945350abC instanceof C945380abF) && (c945380abF = (C945380abF) interfaceC945350abC) != null && (roomLIZ = c945380abF.LIZ()) != null) {
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_g_res_0x7f0a6582);
                                    if (appCompatTextView != null) {
                                        if (roomLIZ.isMergeVSRoom() && roomLIZ.isMergeFirstShow()) {
                                            i2 = R.drawable.__res_0x7f0848d7;
                                        } else {
                                            i2 = R.drawable.__res_0x7f0848e2;
                                        }
                                        appCompatTextView.setBackgroundResource(i2);
                                        if (roomLIZ.isMergeVSRoom() && roomLIZ.isMergeFirstShow()) {
                                            str = "首播中";
                                        } else {
                                            str = "直播中";
                                        }
                                        appCompatTextView.setText(str);
                                    }
                                    DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_c_res_0x7f0a657e);
                                    if (roomLIZ.isPaidRoom()) {
                                        duxTextView.setVisibility(0);
                                        PaidLiveData paidLiveData = roomLIZ.paidLiveData;
                                        if (paidLiveData != null && paidLiveData.viewRight == 1) {
                                            AbstractC945340abB.r2(C922990a18.LIZIZ(44), duxTextView);
                                            duxTextView.setText("已购买");
                                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                            duxTextView.setBackgroundResource(R.drawable.__res_0x7f0848ee);
                                            return;
                                        }
                                        AbstractC945340abB.r2(C922990a18.LIZIZ(32), duxTextView);
                                        duxTextView.setText("付费");
                                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#733206"));
                                        duxTextView.setBackgroundResource(R.drawable.__res_0x7f0848ef);
                                        return;
                                    }
                                    duxTextView.setVisibility(8);
                                }
                            }

                            @Override // X.AbstractC945340abB
                            public final void q2(InterfaceC945350abC model) {
                                C945380abF c945380abF;
                                Room roomLIZ;
                                Intrinsics.checkNotNullParameter(model, "model");
                                super.q2(model);
                                if ((model instanceof C945380abF) && (c945380abF = (C945380abF) model) != null && (roomLIZ = c945380abF.LIZ()) != null) {
                                    Context context = this.itemView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    C923160a1P c923160a1P = new C923160a1P(context, roomLIZ);
                                    AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                                    abstractC922680a0d.LJ = "homepage_mediumvideo";
                                    abstractC922680a0d.LJFF = "live_cover";
                                    Bundle bundle = new Bundle();
                                    bundle.putString("live.intent.extra.PULL_STREAM_DATA", roomLIZ.getMultiStreamData());
                                    bundle.putString("live.intent.extra.PULL_SDK_PARAMS", roomLIZ.getSdkParams());
                                    Bundle bundle2 = new Bundle();
                                    FragmentBundleDataDelegateKt.put(bundle2, "show_order", String.valueOf(getAdapterPosition()));
                                    FragmentBundleDataDelegateKt.put(bundle2, "is_medium_video_page", "2");
                                    FragmentBundleDataDelegateKt.put(bundle2, "data_type", "live");
                                    FragmentBundleDataDelegateKt.put(bundle2, "card_type", "small");
                                    FragmentBundleDataDelegateKt.put(bundle2, "id", String.valueOf(roomLIZ.getId()));
                                    bundle.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle2);
                                    c923160a1P.LIZIZ.LJII = bundle;
                                    LiveOuterService.LLLLLLIL().LJJLIL();
                                    C620150ODy.LIZ.LIZJ(c923160a1P);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC945340abB
                            public final void j2(InterfaceC945350abC model) {
                                C945380abF c945380abF;
                                boolean z;
                                Room roomLIZ;
                                Intrinsics.checkNotNullParameter(model, "model");
                                super.j2(model);
                                FrameLayout frameLayout = null;
                                if (model instanceof C945380abF) {
                                    c945380abF = (C945380abF) model;
                                } else {
                                    c945380abF = null;
                                }
                                if (c945380abF != null && (roomLIZ = c945380abF.LIZ()) != null && roomLIZ.isMergeFirstShow()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9__res_0x7f0a657a);
                                if (viewGroup != null) {
                                    if (this.i == null) {
                                        Context context = this.itemView.getContext();
                                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                        C10933049g c10933049g = new C10933049g(context);
                                        if (z) {
                                            c10933049g.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0075FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15B1F4"));
                                        } else {
                                            c10933049g.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"));
                                        }
                                        int iDp2px = UnitUtils.dp2px(1.5d);
                                        c10933049g.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
                                        c10933049g.setId(R.id._4c7_res_0x7f0ac528);
                                        SceneContextHookUtil.setViewInvokePoint(c10933049g, "com.ss.android.ugc.aweme.ml.video.channel.card.playable.live.LivePlayingDoubleColumnCardHolder.prepareLiveAnimation()");
                                        this.i = c10933049g;
                                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                                        layoutParams.width = UnitUtils.dp2px(23.0d);
                                        layoutParams.height = UnitUtils.dp2px(23.0d);
                                        layoutParams.gravity = 17;
                                        viewGroup.addView(this.i, layoutParams);
                                    }
                                    ViewGroup[] viewGroupArr = new ViewGroup[3];
                                    C10933049g c10933049g2 = this.i;
                                    Intrinsics.checkNotNull(c10933049g2);
                                    ViewParent parent2 = c10933049g2.getParent();
                                    if (!(parent2 instanceof ViewGroup)) {
                                        parent2 = null;
                                    }
                                    viewGroupArr[0] = parent2;
                                    C10933049g c10933049g3 = this.i;
                                    Intrinsics.checkNotNull(c10933049g3);
                                    ViewParent parent3 = c10933049g3.getParent().getParent();
                                    if (!(parent3 instanceof ViewGroup)) {
                                        parent3 = null;
                                    }
                                    viewGroupArr[1] = parent3;
                                    C10933049g c10933049g4 = this.i;
                                    Intrinsics.checkNotNull(c10933049g4);
                                    ViewParent parent4 = c10933049g4.getParent().getParent().getParent();
                                    if (!(parent4 instanceof ViewGroup)) {
                                        parent4 = null;
                                    }
                                    viewGroupArr[2] = parent4;
                                    int i2 = 0;
                                    do {
                                        C1041703vY c1041703vY = viewGroupArr[i2];
                                        if (c1041703vY != 0) {
                                            c1041703vY.setClipChildren(false);
                                            c1041703vY.setClipToPadding(false);
                                        }
                                        i2++;
                                    } while (i2 < 3);
                                    Map<FrameLayout, C942390aWQ> map = VideoChannelLiveAnimUtils.LIZ;
                                    ViewParent parent5 = viewGroup.getParent();
                                    if (parent5 instanceof FrameLayout) {
                                        frameLayout = (FrameLayout) parent5;
                                    }
                                    VideoChannelLiveAnimUtils.LIZ(frameLayout, this.i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o9__res_0x7f0a657b));
                                }
                                if (C1BG0.LIZ()) {
                                    Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{m2(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_m_res_0x7f0a6588), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_g_res_0x7f0a6582), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_c_res_0x7f0a657e)}).iterator();
                                    while (it.hasNext()) {
                                        C1BG0.LIZIZ((View) it.next());
                                    }
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                            public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
                                InterfaceC942300aWH interfaceC942300aWH;
                                Intrinsics.checkNotNullParameter(contextState, "contextState");
                                Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
                                super.onCardDisplay(contextState, cardCallback);
                                C2Model mCurrentData = getMCurrentData();
                                Aweme aweme = null;
                                if ((mCurrentData instanceof InterfaceC945350abC) && (interfaceC942300aWH = (InterfaceC942300aWH) mCurrentData) != null) {
                                    aweme = interfaceC942300aWH.getAweme();
                                }
                                C2203401B5j.LJIIJ("live_cover", getAdapterPosition(), aweme, "small");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(itemView, fragment, c0m4n, card);
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                Intrinsics.checkNotNullParameter(card, "mDisplayListener");
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                            }
                        };
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                        InterfaceC945350abC interfaceC945350abC;
                        AbstractC945340abB abstractC945340abB;
                        if ((c2Model instanceof InterfaceC945350abC) && (interfaceC945350abC = (InterfaceC945350abC) c2Model) != null && (c2ItemViewHolder instanceof C942290aWG) && (abstractC945340abB = (AbstractC945340abB) c2ItemViewHolder) != null) {
                            abstractC945340abB.j2(interfaceC945350abC);
                        }
                        PageMonitor.LIZIZ(c2Model);
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if (holder instanceof C942290aWG) {
                            AnonymousClass0976.LJFF(8, itemView);
                        }
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                        C945380abF c945380abF;
                        Aweme aweme;
                        IRoom liveRoom;
                        String title;
                        String str;
                        ChanFeedLiveStruct chanFeedLiveStruct;
                        Intrinsics.checkNotNullParameter(contextState, "contextState");
                        C2Model mCurrentData = null;
                        if (c2ItemViewHolder != null) {
                            mCurrentData = c2ItemViewHolder.getMCurrentData();
                        }
                        if ((mCurrentData instanceof C945380abF) && (c945380abF = (C945380abF) mCurrentData) != null && (aweme = c945380abF.a) != null) {
                            ChanFeedLiveStruct chanFeedLiveStruct2 = aweme.chanFeedLive;
                            if (chanFeedLiveStruct2 == null || (str = chanFeedLiveStruct2.title) == null || str.length() <= 0 ? (liveRoom = aweme.getLiveRoom()) == null || (title = liveRoom.getTitle()) == null : (chanFeedLiveStruct = aweme.chanFeedLive) == null || (title = chanFeedLiveStruct.title) == null) {
                                title = "";
                            }
                            C0M4N dispatcher = getDispatcher();
                            if (dispatcher != null) {
                                dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", c2ItemViewHolder.getAdapterPosition(), title, contextState.LIZIZ, this.d), false);
                            }
                        }
                    }
                });
                arrayList.add(new AbstractC1700400uF1(fragment) { // from class: X.0uFA
                    public final Fragment d;

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getEventName() {
                        return "homepage_mediumvideo_card_monitor";
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                    public final float getInvisiblePercentThrottle() {
                        return 0.49f;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getMobCardName() {
                        return "LiveReplayDoubleColumnCard";
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                    public final float getVisiblePercentThrottle() {
                        return 0.51f;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final int layoutId() {
                        return R.layout.__res_0x7f0d2613;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final boolean isMeetCondition(C2Model c2Model) {
                        return c2Model instanceof C945370abE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.d = fragment;
                    }

                    @Override // X.InterfaceC1700700uFV
                    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new AbstractC945340abB(itemView, this.d, getDispatcher(), card) { // from class: X.0aWF
                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
                            public final void i2() {
                            }

                            @Override // X.AbstractC945340abB
                            public final SmartImageView getCoverView() {
                                return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5b);
                            }

                            @Override // X.AbstractC945340abB
                            public final SmartImageView m2() {
                                return (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_o);
                            }

                            @Override // X.AbstractC945340abB
                            public final DuxTextView o2() {
                                return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_w);
                            }

                            @Override // X.AbstractC945340abB
                            public final DuxTextView p2() {
                                return (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.c5__res_0x7f0a1895);
                            }

                            @Override // X.AbstractC945340abB
                            public final void l2(InterfaceC945350abC interfaceC945350abC) {
                                C945370abE c945370abE;
                                Aweme aweme;
                                ChanFeedLiveStruct chanFeedLiveStruct;
                                Episode episode;
                                String upRightStatusStr;
                                if ((interfaceC945350abC instanceof C945370abE) && (c945370abE = (C945370abE) interfaceC945350abC) != null && (aweme = c945370abE.a) != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null && (episode = chanFeedLiveStruct.replay) != null) {
                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_s);
                                    EpisodeStats episodeStats = episode.episodeTopRightStats;
                                    if (episodeStats == null || (upRightStatusStr = episodeStats.getUpRightStatusStr()) == null) {
                                        upRightStatusStr = "";
                                    }
                                    textView.setText(upRightStatusStr);
                                }
                            }

                            @Override // X.AbstractC945340abB
                            public final void j2(InterfaceC945350abC model) {
                                Intrinsics.checkNotNullParameter(model, "model");
                                super.j2(model);
                                if (C1BG0.LIZ()) {
                                    Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{m2(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_r), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_t)}).iterator();
                                    while (it.hasNext()) {
                                        C1BG0.LIZIZ((View) it.next());
                                    }
                                }
                            }

                            @Override // X.AbstractC945340abB
                            public final void k2(InterfaceC945350abC interfaceC945350abC) {
                                C945370abE c945370abE;
                                Aweme aweme;
                                ChanFeedLiveStruct chanFeedLiveStruct;
                                Episode episode;
                                if ((interfaceC945350abC instanceof C945370abE) && (c945370abE = (C945370abE) interfaceC945350abC) != null && (aweme = c945370abE.a) != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null && (episode = chanFeedLiveStruct.replay) != null) {
                                    DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o_r);
                                    ReplayPaidInfo replayPaidInfo = episode.replayPaidInfo;
                                    if (replayPaidInfo != null && replayPaidInfo.isPaidEpisode()) {
                                        duxTextView.setVisibility(0);
                                        ReplayPaidInfo replayPaidInfo2 = episode.replayPaidInfo;
                                        if (replayPaidInfo2 != null && replayPaidInfo2.hasViewRight()) {
                                            AbstractC945340abB.r2(C922990a18.LIZIZ(44), duxTextView);
                                            duxTextView.setText("已购买");
                                            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                            duxTextView.setBackgroundResource(R.drawable.__res_0x7f0848ee);
                                            return;
                                        }
                                        AbstractC945340abB.r2(C922990a18.LIZIZ(32), duxTextView);
                                        duxTextView.setText("付费");
                                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#733206"));
                                        duxTextView.setBackgroundResource(R.drawable.__res_0x7f0848ef);
                                        return;
                                    }
                                    duxTextView.setVisibility(8);
                                }
                            }

                            @Override // X.AbstractC945340abB
                            public final void q2(InterfaceC945350abC model) {
                                C945370abE c945370abE;
                                Aweme aweme;
                                ChanFeedLiveStruct chanFeedLiveStruct;
                                Episode episode;
                                EpisodeVideoModelContainer episodeVideoModelContainer;
                                Intrinsics.checkNotNullParameter(model, "model");
                                super.q2(model);
                                String str = null;
                                if ((model instanceof C945370abE) && (c945370abE = (C945370abE) model) != null && (aweme = c945370abE.a) != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null && (episode = chanFeedLiveStruct.replay) != null) {
                                    Context context = this.itemView.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                    C937500aOX c937500aOX = new C937500aOX(context, episode.id);
                                    EpisodeVideo episodeVideo = episode.video;
                                    if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
                                        str = episodeVideoModelContainer.json;
                                    }
                                    c937500aOX.LIZJ = str;
                                    Bundle bundle = new Bundle();
                                    bundle.putString("enter_from_merge", "homepage_mediumvideo");
                                    bundle.putString("enter_method", "live_cover");
                                    Bundle bundle2 = new Bundle();
                                    bundle2.putString("show_order", String.valueOf(getAdapterPosition()));
                                    bundle2.putString("is_medium_video_page", "2");
                                    bundle2.putString("data_type", "live");
                                    bundle2.putString("card_type", "small");
                                    bundle2.putString("id", String.valueOf(episode.id));
                                    bundle.putBundle("replay_log_params", bundle2);
                                    c937500aOX.LJFF = bundle;
                                    LiveOuterService.LLLLLLIL().LJJLIL();
                                    C620150ODy.LIZ.LJIIIIZZ(c937500aOX, bundle);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
                            public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
                                InterfaceC942300aWH interfaceC942300aWH;
                                Intrinsics.checkNotNullParameter(contextState, "contextState");
                                Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
                                super.onCardDisplay(contextState, cardCallback);
                                C2Model mCurrentData = getMCurrentData();
                                Aweme aweme = null;
                                if ((mCurrentData instanceof InterfaceC945350abC) && (interfaceC942300aWH = (InterfaceC942300aWH) mCurrentData) != null) {
                                    aweme = interfaceC942300aWH.getAweme();
                                }
                                C2203401B5j.LJIIJJI("live_cover", getAdapterPosition(), aweme, "small");
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(itemView, fragment, c0m4n, card);
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                Intrinsics.checkNotNullParameter(card, "mDisplayListener");
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                            }
                        };
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                        InterfaceC945350abC interfaceC945350abC;
                        AbstractC945340abB abstractC945340abB;
                        if ((c2Model instanceof InterfaceC945350abC) && (interfaceC945350abC = (InterfaceC945350abC) c2Model) != null && (c2ItemViewHolder instanceof C942280aWF) && (abstractC945340abB = (AbstractC945340abB) c2ItemViewHolder) != null) {
                            abstractC945340abB.j2(interfaceC945350abC);
                        }
                        PageMonitor.LIZIZ(c2Model);
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        if (holder instanceof C942280aWF) {
                            AnonymousClass0976.LJFF(8, itemView);
                        }
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                        C945370abE c945370abE;
                        Aweme aweme;
                        ChanFeedLiveStruct chanFeedLiveStruct;
                        Episode episode;
                        String str;
                        String str2;
                        ChanFeedLiveStruct chanFeedLiveStruct2;
                        Intrinsics.checkNotNullParameter(contextState, "contextState");
                        C2Model mCurrentData = null;
                        if (c2ItemViewHolder != null) {
                            mCurrentData = c2ItemViewHolder.getMCurrentData();
                        }
                        if ((mCurrentData instanceof C945370abE) && (c945370abE = (C945370abE) mCurrentData) != null && (aweme = c945370abE.a) != null) {
                            ChanFeedLiveStruct chanFeedLiveStruct3 = aweme.chanFeedLive;
                            if (chanFeedLiveStruct3 == null || (str2 = chanFeedLiveStruct3.title) == null || str2.length() <= 0 ? (chanFeedLiveStruct = aweme.chanFeedLive) == null || (episode = chanFeedLiveStruct.replay) == null || (str = episode.title) == null : (chanFeedLiveStruct2 = aweme.chanFeedLive) == null || (str = chanFeedLiveStruct2.title) == null) {
                                str = "";
                            }
                            C0M4N dispatcher = getDispatcher();
                            if (dispatcher != null) {
                                dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", c2ItemViewHolder.getAdapterPosition(), str, contextState.LIZIZ, this.d), false);
                            }
                        }
                    }
                });
                arrayList.add(new C1700510uFC(fragment, c2272741Dqn));
                if (CompilationDistributionStyleExperiment.LIZ()) {
                    arrayList.add(new AbstractC1700400uF1(fragment) { // from class: X.0uF5
                        public final Fragment d;

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                        public final String getEventName() {
                            return "homepage_mediumvideo_card_monitor";
                        }

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                        public final String getMobCardName() {
                            return "DoubleColumnCardForCompilationSubject";
                        }

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                        public final int layoutId() {
                            return R.layout.__res_0x7f0d25d2;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(fragment);
                            Intrinsics.checkNotNullParameter(fragment, "fragment");
                            this.d = fragment;
                        }

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                        public final boolean isMeetCondition(C2Model c2Model) {
                            Aweme aweme;
                            MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model);
                            if (mLChannelStaticCardModelLIZLLL != null) {
                                aweme = mLChannelStaticCardModelLIZLLL.a;
                            } else {
                                aweme = null;
                            }
                            return C1699130uCy.LJ(aweme);
                        }

                        @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                        public final Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model) {
                            Aweme aweme;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model);
                            if (mLChannelStaticCardModelLIZLLL != null && (aweme = mLChannelStaticCardModelLIZLLL.a) != null) {
                                C1701850uHM.LIZ(aweme, linkedHashMap);
                            }
                            return linkedHashMap;
                        }

                        @Override // X.InterfaceC1700700uFV
                        public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                            Intrinsics.checkNotNullParameter(itemView, "itemView");
                            Intrinsics.checkNotNullParameter(card, "card");
                            return new SpecialVideoCardHolder(itemView, this.d, getDispatcher(), card) { // from class: X.0tuV
                                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
                                public final void l2(View itemView2, MLChannelStaticCardModel model) {
                                    Intrinsics.checkNotNullParameter(itemView2, "itemView");
                                    Intrinsics.checkNotNullParameter(model, "model");
                                }

                                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder
                                public final void z2(MLChannelStaticCardModel model) {
                                    Intrinsics.checkNotNullParameter(model, "model");
                                }

                                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder
                                public final Integer C2(Aweme aweme) {
                                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                                    Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f0848cc);
                                    numValueOf.intValue();
                                    if (aweme.getMixInfo() != null && ((Boolean) CompilationDistributionStyleExperiment.LJ.getValue()).booleanValue()) {
                                        return numValueOf;
                                    }
                                    return null;
                                }

                                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder
                                public final void A2(Aweme aweme, TextView textView) {
                                    long j;
                                    MixStatisStruct mixStatisStruct;
                                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                                    if (textView != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append((char) 20849);
                                        MixStruct mixInfo = aweme.getMixInfo();
                                        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                                            j = mixStatisStruct.updatedToEpisode;
                                        } else {
                                            j = 0;
                                        }
                                        sb.append(j);
                                        sb.append((char) 38598);
                                        textView.setText(StringBuilderCache.release(sb));
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder
                                public final void x2(Aweme aweme, TextView textView) {
                                    String str;
                                    float f2;
                                    String str2;
                                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                                    String str3 = "";
                                    if (((Boolean) CompilationDistributionStyleExperiment.LJ.getValue()).booleanValue()) {
                                        if (textView != null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("合集·");
                                            MixStruct mixInfo = aweme.getMixInfo();
                                            if (mixInfo != null && (str2 = mixInfo.mixName) != null) {
                                                str3 = str2;
                                            }
                                            sb.append(str3);
                                            textView.setText(StringBuilderCache.release(sb));
                                            ViewExtensionsKt.LJIIIIZZ(textView);
                                        }
                                    } else if (((Boolean) CompilationDistributionStyleExperiment.LIZLLL.getValue()).booleanValue()) {
                                        if (textView != null) {
                                            Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f082d1f);
                                            if (drawable != null) {
                                                if (C1BG0.LIZ()) {
                                                    f2 = 1.15f;
                                                } else {
                                                    f2 = 1.0f;
                                                }
                                                float f3 = 16;
                                                drawable.setBounds(0, 0, (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f2), (int) (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f2));
                                                DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
                                            } else {
                                                drawable = null;
                                            }
                                            C2219308g0 c2219308g0 = new C2219308g0(drawable);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("  合集·");
                                            MixStruct mixInfo2 = aweme.getMixInfo();
                                            if (mixInfo2 != null && (str = mixInfo2.mixName) != null) {
                                                str3 = str;
                                            }
                                            sb2.append(str3);
                                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringBuilderCache.release(sb2));
                                            spannableStringBuilder.setSpan(c2219308g0, 0, 1, 33);
                                            textView.setText(spannableStringBuilder);
                                            ViewExtensionsKt.LJIIIIZZ(textView);
                                        }
                                    } else if (textView != null) {
                                        ViewExtensionsKt.makeGone(textView);
                                    }
                                    if (!PageLayoutSetting.LJFF() && !PageLayoutSetting.LIZJ()) {
                                        if (textView != null) {
                                            textView.setLines(2);
                                        }
                                    } else {
                                        if (textView == null) {
                                            return;
                                        }
                                        textView.setMaxLines(2);
                                    }
                                }

                                @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.SpecialVideoCardHolder, com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
                                public final void r2(MLChannelStaticCardModel model, View itemView2, int i2) {
                                    long j;
                                    MixStatisStruct mixStatisStruct;
                                    Intrinsics.checkNotNullParameter(model, "model");
                                    Intrinsics.checkNotNullParameter(itemView2, "itemView");
                                    Aweme aweme = model.a;
                                    if (aweme == null) {
                                        return;
                                    }
                                    super.r2(model, itemView2, i2);
                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.c5m);
                                    if (textView != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        MixStruct mixInfo = aweme.getMixInfo();
                                        if (mixInfo != null && (mixStatisStruct = mixInfo.statis) != null) {
                                            j = mixStatisStruct.playVV;
                                        } else {
                                            j = 0;
                                        }
                                        sb.append(C1HGI.LIZIZ(j));
                                        sb.append("播放");
                                        textView.setText(StringBuilderCache.release(sb));
                                        ViewExtensionsKt.LJIIIIZZ(textView);
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.c5g);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.rje);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.stb);
                                    if (((Boolean) CompilationDistributionStyleExperiment.LIZLLL.getValue()).booleanValue()) {
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                                            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                                        }
                                    } else {
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 == null) {
                                            return;
                                        }
                                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(itemView, fragment, c0m4n, card);
                                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                                    Intrinsics.checkNotNullParameter(card, "mDisplayListener");
                                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                                }
                            };
                        }

                        @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                        public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                            MLChannelStaticCardModel mLChannelStaticCardModel;
                            Aweme aweme;
                            String str;
                            Intrinsics.checkNotNullParameter(contextState, "contextState");
                            super.onCardDisplay(contextState, c2ItemViewHolder);
                            C2Model mCurrentData = null;
                            if (c2ItemViewHolder != null) {
                                mCurrentData = c2ItemViewHolder.getMCurrentData();
                            }
                            if ((mCurrentData instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) mCurrentData) != null && (aweme = mLChannelStaticCardModel.a) != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("合集·");
                                MixStruct mixInfo = aweme.getMixInfo();
                                if (mixInfo == null || (str = mixInfo.mixName) == null) {
                                    str = "";
                                }
                                sb.append(str);
                                String strRelease = StringBuilderCache.release(sb);
                                C0M4N dispatcher = getDispatcher();
                                if (dispatcher != null) {
                                    dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", c2ItemViewHolder.getAdapterPosition(), strRelease, contextState.LIZIZ, this.d), false);
                                }
                            }
                        }
                    });
                }
                arrayList.add(new AbstractC1700400uF1(fragment) { // from class: X.0uF6
                    public final Fragment d;

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getEventName() {
                        return "homepage_mediumvideo_card_monitor";
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final String getMobCardName() {
                        return "DoubleColumnCardForFormat";
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final int layoutId() {
                        return R.layout.__res_0x7f0d25ce;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.d = fragment;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final boolean isMeetCondition(C2Model c2Model) {
                        Aweme aweme;
                        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model);
                        if (mLChannelStaticCardModelLIZLLL != null && (aweme = mLChannelStaticCardModelLIZLLL.a) != null && aweme.lvideoBrief != null) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final Map<String, String> onCardPerfMobExtraProvide(C2Model c2Model) {
                        Aweme aweme;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model);
                        if (mLChannelStaticCardModelLIZLLL != null && (aweme = mLChannelStaticCardModelLIZLLL.a) != null) {
                            C1701850uHM.LIZ(aweme, linkedHashMap);
                        }
                        return linkedHashMap;
                    }

                    @Override // X.InterfaceC1700700uFV
                    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new FormatVideoCardHolder(itemView, this.d, getDispatcher(), card);
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                    public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                        C2Model mCurrentData;
                        MLChannelStaticCardModel mLChannelStaticCardModel;
                        Aweme aweme;
                        AlbumInfoStruct albumInfoStruct;
                        AlbumInfoStruct albumInfoStruct2;
                        Intrinsics.checkNotNullParameter(contextState, "contextState");
                        super.onCardDisplay(contextState, c2ItemViewHolder);
                        String desc = null;
                        if (c2ItemViewHolder != null) {
                            mCurrentData = c2ItemViewHolder.getMCurrentData();
                        } else {
                            mCurrentData = null;
                        }
                        if ((mCurrentData instanceof MLChannelStaticCardModel) && (mLChannelStaticCardModel = (MLChannelStaticCardModel) mCurrentData) != null && (aweme = mLChannelStaticCardModel.a) != null) {
                            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
                            if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.title != null) {
                                if (lVideoBriefStruct != null && (albumInfoStruct2 = lVideoBriefStruct.albumInfo) != null) {
                                    desc = albumInfoStruct2.title;
                                }
                            } else {
                                desc = aweme.getDesc();
                            }
                            C0M4N dispatcher = getDispatcher();
                            if (dispatcher != null) {
                                dispatcher.Ej0(new C2203451B5o(aweme, "homepage_mediumvideo", c2ItemViewHolder.getAdapterPosition(), desc, contextState.LIZIZ, this.d), false);
                            }
                        }
                    }
                });
                arrayList.add(new C1700430uF4(fragment));
                arrayList.add(new C1700430uF4(fragment) { // from class: X.0uF3
                    public final Fragment e;

                    @Override // X.C1700430uF4, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final int layoutId() {
                        return R.layout.__res_0x7f0d25d1;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.e = fragment;
                    }

                    @Override // X.C1700430uF4, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final boolean isMeetCondition(C2Model c2Model) {
                        Aweme aweme;
                        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL;
                        MLChannelStaticCardModel mLChannelStaticCardModelLIZLLL2 = AbstractC1700400uF1.LIZLLL(c2Model);
                        if (mLChannelStaticCardModelLIZLLL2 == null || (aweme = mLChannelStaticCardModelLIZLLL2.a) == null || aweme.lvideoBrief != null || (mLChannelStaticCardModelLIZLLL = AbstractC1700400uF1.LIZLLL(c2Model)) == null || !mLChannelStaticCardModelLIZLLL.f) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final void onCreateCard(View itemView) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        super.onCreateCard(itemView);
                        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c4__res_0x7f0a186b);
                        if (viewGroup != null) {
                            Context context = itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            RadiusLayout radiusLayout = new RadiusLayout(context, null, 6, 0);
                            radiusLayout.setId(R.id.c6f);
                            SceneContextHookUtil.setViewInvokePoint(radiusLayout, "com.ss.android.ugc.aweme.ml.video.channel.card.double.autoplay.DoubleColumnPlayCard.onCreateCard()");
                            float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                            radiusLayout.LJIIIIZZ(fApplyDimension, fApplyDimension, 0.0f, 0.0f);
                            radiusLayout.setBackgroundResource(R.color.__res_0x7f0603d9);
                            viewGroup.addView(radiusLayout, 0, new FrameLayout.LayoutParams(-1, -1));
                        }
                    }

                    @Override // X.C1700430uF4, X.InterfaceC1700700uFV
                    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new C1686350tsM(itemView, this.e, getDispatcher(), card);
                    }
                });
                arrayList.add(new MLChannelBannerSmallCard(fragment));
                arrayList.add(new MLChannelBannerListBigCard(fragment));
                arrayList.add(new MLChannelBannerBigCard(fragment));
                LIZIZ(c2FeedWithConfig, arrayList, viewModel);
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new PadRecommendUserCard(fragment, viewModel));
                arrayList2.add(new C1700430uF4(fragment) { // from class: X.0uF2
                    public final Fragment e;
                    public IC2ClickListener f;

                    @Override // X.C1700430uF4, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                    public final int layoutId() {
                        return R.layout.__res_0x7f0d25d3;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        this.e = fragment;
                    }

                    @Override // X.C1700430uF4, X.InterfaceC1700700uFV
                    public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(card, "card");
                        return new NormalVideoCardHolder(itemView, this.e, getDispatcher(), card) { // from class: X.0ttG

                            /* renamed from: t, reason: collision with root package name */
                            public final LottieAnimationView f3645t;
                            public final View u;
                            public final View v;

                            @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder
                            public final void x2(View itemView2, Aweme aweme) {
                                Intrinsics.checkNotNullParameter(itemView2, "itemView");
                                Intrinsics.checkNotNullParameter(aweme, "aweme");
                                if (C2384211IEu.LIZIZ.LJII()) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.pf__res_0x7f0a670f);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                        ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                        return;
                                    }
                                    return;
                                }
                                super.x2(itemView2, aweme);
                            }

                            @Override // com.ss.android.ugc.aweme.ml.video.channel.card.holder.NormalVideoCardHolder, com.ss.android.ugc.aweme.ml.video.channel.card.holder.AbsDoubleColumnHolder
                            public final void r2(MLChannelStaticCardModel model, View itemView2, int i2) {
                                Intrinsics.checkNotNullParameter(model, "model");
                                Intrinsics.checkNotNullParameter(itemView2, "itemView");
                                super.r2(model, itemView2, i2);
                                if (model.d) {
                                    View view = this.u;
                                    if (view != null) {
                                        ViewExtensionsKt.makeGone(view);
                                    }
                                    View view2 = this.v;
                                    if (view2 != null) {
                                        ViewExtensionsKt.LJIIIIZZ(view2);
                                    }
                                    LottieAnimationView lottieAnimationView = this.f3645t;
                                    if (lottieAnimationView != null) {
                                        lottieAnimationView.setImageAssetsFolder("player_anim");
                                        lottieAnimationView.setAnimation("player_anim/ml_feed_item_playing_white.json");
                                        lottieAnimationView.playAnimation();
                                        return;
                                    }
                                    return;
                                }
                                View view3 = this.u;
                                if (view3 != null) {
                                    ViewExtensionsKt.LJIIIIZZ(view3);
                                }
                                View view4 = this.v;
                                if (view4 != null) {
                                    ViewExtensionsKt.makeGone(view4);
                                }
                                this.f3645t.pauseAnimation();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(itemView, fragment, c0m4n, card);
                                Intrinsics.checkNotNullParameter(itemView, "itemView");
                                Intrinsics.checkNotNullParameter(card, "mDisplayListener");
                                Intrinsics.checkNotNullParameter(fragment, "fragment");
                                this.f3645t = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ph0);
                                this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.faz);
                                this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kno);
                            }
                        };
                    }

                    @Override // X.AbstractC1700400uF1, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                    public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
                        Intrinsics.checkNotNullParameter(itemView, "itemView");
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        super.onHolderCreated(itemView, holder);
                        AnonymousClass0976.LJFF(8, itemView);
                        this.f = holder.e;
                        holder.e = new IC2ClickListener() { // from class: X.0tvk
                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
                            public final boolean onLongClick(C2Model c2Model, C2ItemViewHolder holder2) {
                                Intrinsics.checkNotNullParameter(holder2, "holder");
                                return false;
                            }

                            @Override // com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
                            public final void onClick(C2Model c2Model, C2ItemViewHolder holder2) {
                                String aid;
                                String string;
                                Intrinsics.checkNotNullParameter(holder2, "holder");
                                EventBusWrapper.post(new C2008607n7(holder2.getAdapterPosition()));
                                if ((c2Model instanceof MLChannelStaticCardModel) && c2Model != null) {
                                    MLChannelStaticCardModel mLChannelStaticCardModel = (MLChannelStaticCardModel) c2Model;
                                    Aweme aweme = mLChannelStaticCardModel.a;
                                    Integer numValueOf = Integer.valueOf(holder2.getAdapterPosition());
                                    Map<String, Integer> map = C1688550tvu.LIZIZ;
                                    Aweme aweme2 = mLChannelStaticCardModel.a;
                                    String str = "";
                                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                        aid = "";
                                    }
                                    Integer num = (Integer) ((LinkedHashMap) map).get(aid);
                                    if (num != null && (string = num.toString()) != null) {
                                        str = string;
                                    }
                                    C2203401B5j.LIZJ(aweme, numValueOf, str);
                                }
                            }
                        };
                    }
                });
                LIZIZ(c2FeedWithConfig, arrayList2, viewModel);
            }
        } else {
            Map cards = MapsKt__MapsKt.mapOf(new Pair("big_card", new C1700510uFC(fragment, c2272741Dqn) { // from class: X.0uFD
                public final Fragment f;
                public final InterfaceC1686590tsk g;

                @Override // X.AbstractC1700670uFS, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final int layoutId() {
                    return R.layout.__res_0x7f0d25e8;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment, c2272741Dqn);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(c2272741Dqn, "focusScroller");
                    this.f = fragment;
                    this.g = c2272741Dqn;
                }

                @Override // X.C1700510uFC, X.InterfaceC1700700uFV
                public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    Intrinsics.checkNotNullParameter(card, "card");
                    C21331418Td.LIZIZ("PlayableFullSpanCard getCustomizedHolder");
                    return new C1686580tsj(itemView, card, this.f, getDispatcher(), this.g);
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onHolderCreated(itemView, holder);
                    AnonymousClass0976.LJFF(8, itemView);
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                    MLChannelPlayableCardModel mLChannelPlayableCardModel;
                    Aweme aweme;
                    C0M4N dispatcher;
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    C2Model mCurrentData = null;
                    if (c2ItemViewHolder != null) {
                        mCurrentData = c2ItemViewHolder.getMCurrentData();
                    }
                    if ((mCurrentData instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) mCurrentData) != null && (aweme = mLChannelPlayableCardModel.a) != null && (dispatcher = getDispatcher()) != null) {
                        dispatcher.Ej0(new C2203451B5o(aweme, C2384211IEu.LIZIZ.LJIILLIIL(), c2ItemViewHolder.getAdapterPosition(), null, contextState.LIZIZ, this.f), false);
                    }
                    C1BUW.LIZIZ.LIZLLL("homepage_mediumvideo");
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                    C1686580tsj c1686580tsj;
                    MLChannelPlayableCardModel mLChannelPlayableCardModel;
                    if ((c2ItemViewHolder instanceof C1686580tsj) && (c1686580tsj = (C1686580tsj) c2ItemViewHolder) != null && c2Model != null && (c2Model instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) != null) {
                        View itemView = c1686580tsj.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c1686580tsj.getAdapterPosition();
                        c1686580tsj.z2(mLChannelPlayableCardModel, itemView, null);
                    }
                    super.onBindData(c2Model, c2ItemViewHolder);
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder, C2FeedPayloads payloads) {
                    C1686580tsj c1686580tsj;
                    MLChannelPlayableCardModel mLChannelPlayableCardModel;
                    Intrinsics.checkNotNullParameter(payloads, "payloads");
                    if ((c2ItemViewHolder instanceof C1686580tsj) && (c1686580tsj = (C1686580tsj) c2ItemViewHolder) != null && c2Model != null && (c2Model instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) != null) {
                        View itemView = c1686580tsj.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c1686580tsj.getAdapterPosition();
                        c1686580tsj.z2(mLChannelPlayableCardModel, itemView, payloads);
                    }
                    super.onBindData(c2Model, c2ItemViewHolder, payloads);
                }
            }), new Pair("middle_card", new C1700510uFC(fragment, c2272741Dqn) { // from class: X.0uFD
                public final Fragment f;
                public final InterfaceC1686590tsk g;

                @Override // X.AbstractC1700670uFS, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final int layoutId() {
                    return R.layout.__res_0x7f0d25e8;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fragment, c2272741Dqn);
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Intrinsics.checkNotNullParameter(c2272741Dqn, "focusScroller");
                    this.f = fragment;
                    this.g = c2272741Dqn;
                }

                @Override // X.C1700510uFC, X.InterfaceC1700700uFV
                public final C2ItemViewHolder LIZ(View itemView, AbsCard card) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    Intrinsics.checkNotNullParameter(card, "card");
                    C21331418Td.LIZIZ("PlayableFullSpanCard getCustomizedHolder");
                    return new C1686580tsj(itemView, card, this.f, getDispatcher(), this.g);
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
                public final void onHolderCreated(View itemView, C2ItemViewHolder holder) {
                    Intrinsics.checkNotNullParameter(itemView, "itemView");
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    super.onHolderCreated(itemView, holder);
                    AnonymousClass0976.LJFF(8, itemView);
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener
                public final void onCardDisplay(CardContextState contextState, C2ItemViewHolder c2ItemViewHolder) {
                    MLChannelPlayableCardModel mLChannelPlayableCardModel;
                    Aweme aweme;
                    C0M4N dispatcher;
                    Intrinsics.checkNotNullParameter(contextState, "contextState");
                    C2Model mCurrentData = null;
                    if (c2ItemViewHolder != null) {
                        mCurrentData = c2ItemViewHolder.getMCurrentData();
                    }
                    if ((mCurrentData instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) mCurrentData) != null && (aweme = mLChannelPlayableCardModel.a) != null && (dispatcher = getDispatcher()) != null) {
                        dispatcher.Ej0(new C2203451B5o(aweme, C2384211IEu.LIZIZ.LJIILLIIL(), c2ItemViewHolder.getAdapterPosition(), null, contextState.LIZIZ, this.f), false);
                    }
                    C1BUW.LIZIZ.LIZLLL("homepage_mediumvideo");
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
                    C1686580tsj c1686580tsj;
                    MLChannelPlayableCardModel mLChannelPlayableCardModel;
                    if ((c2ItemViewHolder instanceof C1686580tsj) && (c1686580tsj = (C1686580tsj) c2ItemViewHolder) != null && c2Model != null && (c2Model instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) != null) {
                        View itemView = c1686580tsj.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c1686580tsj.getAdapterPosition();
                        c1686580tsj.z2(mLChannelPlayableCardModel, itemView, null);
                    }
                    super.onBindData(c2Model, c2ItemViewHolder);
                }

                @Override // X.C1700510uFC, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
                public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder, C2FeedPayloads payloads) {
                    C1686580tsj c1686580tsj;
                    MLChannelPlayableCardModel mLChannelPlayableCardModel;
                    Intrinsics.checkNotNullParameter(payloads, "payloads");
                    if ((c2ItemViewHolder instanceof C1686580tsj) && (c1686580tsj = (C1686580tsj) c2ItemViewHolder) != null && c2Model != null && (c2Model instanceof MLChannelPlayableCardModel) && (mLChannelPlayableCardModel = (MLChannelPlayableCardModel) c2Model) != null) {
                        View itemView = c1686580tsj.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        c1686580tsj.getAdapterPosition();
                        c1686580tsj.z2(mLChannelPlayableCardModel, itemView, payloads);
                    }
                    super.onBindData(c2Model, c2ItemViewHolder, payloads);
                }
            }), new Pair("small_card", new C1700460uF7(fragment)), new Pair("recommend_user_card", new PadRecommendUserCard(fragment, viewModel)), new Pair("watch_history_card", new PadWatchHistoryCard(fragment)));
            Intrinsics.checkNotNullParameter(cards, "cards");
            for (Map.Entry entry : cards.entrySet()) {
                C2384211IEu.LIZIZ.LIZ(entry.getValue().getClass().getName().hashCode(), (String) entry.getKey());
                AbsCard absCard = (AbsCard) entry.getValue();
                absCard.setDispatcher(viewModel);
                c2FeedWithConfig.addCard(absCard);
            }
        }
        if (PageLayoutSetting.LIZ() && (recyclerView = c2FeedWithConfig.getRecyclerView()) != null) {
            recyclerView.setItemViewCacheSize(5);
        }
        c2FeedWithConfig.LJJI(new C1305300jxl() { // from class: X.1B0y
            @Override // com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
            public final void onLoadMore() {
                viewModel.dl1(true);
            }

            @Override // X.C1305300jxl, com.ss.android.ugc.aweme.o.c2feed.core.data.ILoadListener
            public final void onLoadMoreFooterShow() {
                C789390Ur8.LIZJ.LIZIZ();
                viewModel.dl1(false);
            }
        }, C2Feed.LoadMoreOrRefresh.LoadMore, false, true);
        if (MLChannelPerfOpt1.LIZ().LIZ() == 1) {
            View view = fragment.getView();
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.bl9)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(c2FeedWithConfig, 426));
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            InterfaceC2202461B1t interfaceC2202461B1t = new InterfaceC2202461B1t() { // from class: X.0uHT
                @Override // X.InterfaceC2202461B1t
                public final void LIZ(C2FeedState pre, C2FeedState c2FeedState) {
                    Intrinsics.checkNotNullParameter(pre, "pre");
                    Intrinsics.checkNotNullParameter(c2FeedState, "new");
                    View view2 = c2FeedWithConfig.c;
                    View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    int[] iArr = C1B69.LIZIZ;
                    int i2 = iArr[pre.ordinal()];
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                int i3 = iArr[c2FeedState.ordinal()];
                                if (i3 != 1) {
                                    if (i3 != 2 && i3 != 3) {
                                        return;
                                    }
                                    if (view3 != null) {
                                        ViewExtensionsKt.LJIIIIZZ(view3);
                                    }
                                    ViewExtensionsKt.makeGone(view2);
                                    return;
                                }
                                if (view3 != null) {
                                    ViewExtensionsKt.makeGone(view3);
                                }
                                ViewExtensionsKt.LJIIIIZZ(view2);
                                return;
                            }
                            return;
                        }
                        int i4 = iArr[c2FeedState.ordinal()];
                        if (i4 != 1) {
                            if (i4 != 2 && i4 != 3) {
                                if (i4 != 4) {
                                    return;
                                }
                            } else {
                                if (view3 != null) {
                                    ViewExtensionsKt.LJIIIIZZ(view3);
                                }
                                ViewExtensionsKt.makeGone(view2);
                                return;
                            }
                        }
                        if (view3 != null) {
                            ViewExtensionsKt.makeGone(view3);
                        }
                        ViewExtensionsKt.LJIIIIZZ(view2);
                        return;
                    }
                    int i5 = iArr[c2FeedState.ordinal()];
                    if (i5 != 1) {
                        if (i5 != 2 && i5 != 3) {
                            if (i5 != 4) {
                                return;
                            }
                        } else {
                            if (view3 != null) {
                                ViewExtensionsKt.LJIIIIZZ(view3);
                            }
                            ViewExtensionsKt.makeGone(view2);
                            return;
                        }
                    }
                    if (view3 != null) {
                        ViewExtensionsKt.makeGone(view3);
                    }
                    ViewExtensionsKt.LJIIIIZZ(view2);
                }
            };
            List<InterfaceC2202461B1t> list = c2FeedWithConfig.l;
            if (list != null) {
                ((ArrayList) list).add(interfaceC2202461B1t);
            }
        }
        C374230Ef4.LIZ(viewModel, lifeCycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1701930uHU) obj).LIZIZ);
            }
        }, new MLVideoChannelListViewKt$observeUIState$2(c2FeedWithConfig, null));
        C374230Ef4.LIZIZ(viewModel, lifeCycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1701930uHU) obj).LIZJ;
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.ui.MLVideoChannelListViewKt$observeUIState$4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1701930uHU) obj).LIZLLL;
            }
        }, new MLVideoChannelListViewKt$observeUIState$5(c2FeedWithConfig, viewModel, null));
        if (C2384211IEu.LIZIZ.LJIJI()) {
            C1B7M.LIZIZ(viewModel, lifeCycleOwner, Reflection.getOrCreateKotlinClass(C1687180tth.class), new ALambdaS917S0100000_33(viewModel, 484));
        }
        RecyclerView recyclerView9 = c2FeedWithConfig.getRecyclerView();
        if (recyclerView9 != null) {
            recyclerView9.addOnScrollListener(new ASListenerS0S1000000_46(1));
        }
        if (((Boolean) PreloadViewHolderOpt.LIZ.getValue()).booleanValue()) {
            MLVideoChannelCacheManager.LIZ.getClass();
            if (MLVideoChannelCacheManager.LJ()) {
                LIZJ(c2FeedWithConfig);
            }
            return c2FeedWithConfig;
        }
        LIZJ(c2FeedWithConfig);
        return c2FeedWithConfig;
    }
}
