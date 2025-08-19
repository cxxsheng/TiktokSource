package Y;

import X.C098S;
import X.C0G0D;
import X.C10ME;
import X.C1334180kiL;
import X.C19948512ue;
import X.C1DZD;
import X.C2239511CeI;
import X.C2261681DXn;
import X.C2261691DXo;
import X.C2262271DZu;
import X.C2262281DZv;
import X.C2262291DZw;
import X.C2262381Da5;
import X.InterfaceC1062900den;
import X.InterfaceC1334200kiN;
import X.InterfaceC1512505pI;
import X.InterfaceC2262811Dam;
import X.InterfaceC2262901Dav;
import android.animation.Animator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.presenter.ClickDescFeedLayerReturnBtnPresenter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.interaction.mention.userlist.AtFriendView$initList$1;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.profile.experiment.ProfileGradientViewTranslationSetting;
import com.ss.android.ugc.aweme.profile.tab.locateaweme.PostLocateAwemePresenter;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.PostTabListScrollComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabPreloadOptComponent;
import com.ss.android.ugc.aweme.profile.util.SmartPostLoadCntHelper;
import com.ss.android.ugc.aweme.setting.OtherProfileScrollOptExperiment;
import com.ss.android.ugc.aweme.social.PrivateAdapter;
import com.ss.android.ugc.aweme.video.opt.VideoPlayOptKt;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes44.dex */
public class ASListenerS34S0100000_48 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) throws JSONException {
        switch (this.$t) {
            case 3:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 6:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 7:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 8:
                onScrolled$4(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS34S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$6(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((PostTabPreloadOptComponent) aSListenerS34S0100000_48.l0).xl();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            C2262281DZv c2262281DZv = (C2262281DZv) aSListenerS34S0100000_48.l0;
            if (!c2262281DZv.s) {
                VideoPlayOptKt.LIZJ(c2262281DZv.f4738t, new ALambdaS879S0100000_48(c2262281DZv, 449));
            }
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        AbsPostAwemeModel absPostAwemeModelLJIILIIL;
        FeedItemList data;
        PostAwemeAdapter postAwemeAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (absPostAwemeModelLJIILIIL = ((PostLocateAwemePresenter) aSListenerS34S0100000_48.l0).LJIILIIL()) != null && (data = absPostAwemeModelLJIILIIL.getData()) != null && data.getLocateFrom() != 0 && data.isForwardHasMore() && (postAwemeAdapter = ((PostLocateAwemePresenter) aSListenerS34S0100000_48.l0).LJII) != null) {
            postAwemeAdapter.i(true);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        C2261681DXn c2261681DXn;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            CollectTabVideoFragment collectTabVideoFragment = (CollectTabVideoFragment) aSListenerS34S0100000_48.l0;
            if (!collectTabVideoFragment.L) {
                VideoPlayOptKt.LIZJ(collectTabVideoFragment.K, new ALambdaS879S0100000_48(collectTabVideoFragment, 460));
            }
            CollectTabVideoFragment collectTabVideoFragment2 = (CollectTabVideoFragment) aSListenerS34S0100000_48.l0;
            if (collectTabVideoFragment2.f11860O && (c2261681DXn = collectTabVideoFragment2.f11861X) != null) {
                c2261681DXn.LLLZL();
            }
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        PrivateAdapter privateAdapter;
        boolean z;
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (privateAdapter = ((C2262271DZu) aSListenerS34S0100000_48.l0).s) != null && privateAdapter.LLLZIL(MemoriesEntranceType.LOCAL)) {
            int basicItemViewType = ((C2262271DZu) aSListenerS34S0100000_48.l0).s.getBasicItemViewType(((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition());
            C2262271DZu c2262271DZu = (C2262271DZu) aSListenerS34S0100000_48.l0;
            if (basicItemViewType == 14) {
                z = true;
            } else {
                z = false;
            }
            c2262271DZu.T = z;
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        C2261681DXn c2261681DXn;
        if (i == 0) {
            C2262291DZw c2262291DZw = (C2262291DZw) aSListenerS34S0100000_48.l0;
            if (!c2262291DZw.G) {
                VideoPlayOptKt.LIZJ(16, new AObjectS525S0100000_48(c2262291DZw, 13));
            }
            C2262291DZw c2262291DZw2 = (C2262291DZw) aSListenerS34S0100000_48.l0;
            if (c2262291DZw2.f4739J && (c2261681DXn = c2262291DZw2.f4740O) != null) {
                c2261681DXn.LLLZL();
            }
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        AtFriendView$initList$1 atFriendView$initList$1 = ((C2239511CeI) aSListenerS34S0100000_48.l0).c;
        if (atFriendView$initList$1 == null) {
            return;
        }
        int iFindLastVisibleItemPosition = atFriendView$initList$1.findLastVisibleItemPosition();
        int itemCount = atFriendView$initList$1.getItemCount();
        if (iFindLastVisibleItemPosition >= ((C2239511CeI) aSListenerS34S0100000_48.l0).g && itemCount - iFindLastVisibleItemPosition < 8) {
            if (Intrinsics.areEqual(recyclerView.getAdapter(), ((C2239511CeI) aSListenerS34S0100000_48.l0).e)) {
                C2239511CeI c2239511CeI = (C2239511CeI) aSListenerS34S0100000_48.l0;
                if (c2239511CeI.j) {
                    c2239511CeI.getClass();
                    InterfaceC1062900den interfaceC1062900den = c2239511CeI.f4647m;
                    if (interfaceC1062900den != null) {
                        interfaceC1062900den.LJIILIIL(false, true);
                        return;
                    }
                    return;
                }
            }
            if (!Intrinsics.areEqual(recyclerView.getAdapter(), ((C2239511CeI) aSListenerS34S0100000_48.l0).f)) {
                return;
            }
            C2239511CeI c2239511CeI2 = (C2239511CeI) aSListenerS34S0100000_48.l0;
            if (!c2239511CeI2.k || c2239511CeI2.h) {
                return;
            }
            c2239511CeI2.h = true;
            InterfaceC1062900den interfaceC1062900den2 = c2239511CeI2.f4647m;
            if (interfaceC1062900den2 == null) {
                return;
            }
            interfaceC1062900den2.LJFF(c2239511CeI2.l, false, true);
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        RecyclerView.Adapter adapter;
        Integer numValueOf4;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorScaleX2;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2;
        ViewPropertyAnimator duration2;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorScaleX3;
        ViewPropertyAnimator viewPropertyAnimatorScaleY3;
        ViewPropertyAnimator duration3;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScrollStateChanged: ");
        sb.append(i);
        sb.append(" recyclerView: ");
        sb.append(recyclerView.getVisibility());
        sb.append(" itemCount = ");
        RecyclerView.Adapter adapter2 = recyclerView.getAdapter();
        Integer numValueOf5 = null;
        if (adapter2 != null) {
            numValueOf = Integer.valueOf(adapter2.getItemCount());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("scrollY = ");
        LayerMaskNestedScrollView layerMaskNestedScrollView = ((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).u;
        if (layerMaskNestedScrollView != null) {
            numValueOf2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView));
        } else {
            numValueOf2 = null;
        }
        sb.append(numValueOf2);
        sb.append("videoPauseDistance = ");
        sb.append(((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).w);
        sb.append("returnFeedBtn = ");
        FrameLayout frameLayout3 = ((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).s;
        if (frameLayout3 != null) {
            numValueOf3 = Integer.valueOf(frameLayout3.getVisibility());
        } else {
            numValueOf3 = null;
        }
        sb.append(numValueOf3);
        StringBuilderCache.release(sb);
        if (recyclerView.getVisibility() != 8 && ((adapter = recyclerView.getAdapter()) == null || adapter.getItemCount() != 0)) {
            LayerMaskNestedScrollView layerMaskNestedScrollView2 = ((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).u;
            if (layerMaskNestedScrollView2 != null) {
                numValueOf4 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView2));
            } else {
                numValueOf4 = null;
            }
            int iLJI = C0G0D.LJI(numValueOf4);
            ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter = (ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0;
            if (iLJI >= clickDescFeedLayerReturnBtnPresenter.w) {
                if (i != 0) {
                    if (i == 1 && (frameLayout = clickDescFeedLayerReturnBtnPresenter.s) != null && frameLayout.getVisibility() == 0 && (frameLayout2 = ((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).s) != null && (viewPropertyAnimatorAnimate3 = frameLayout2.animate()) != null && (viewPropertyAnimatorScaleX3 = viewPropertyAnimatorAnimate3.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY3 = viewPropertyAnimatorScaleX3.scaleY(0.0f)) != null && (duration3 = viewPropertyAnimatorScaleY3.setDuration(200L)) != null) {
                        final ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter2 = (ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0;
                        ViewPropertyAnimator listener = duration3.setListener(new Animator.AnimatorListener() { // from class: X.1DVU
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                FrameLayout frameLayout4 = clickDescFeedLayerReturnBtnPresenter2.s;
                                if (frameLayout4 != null) {
                                    frameLayout4.setVisibility(8);
                                }
                            }
                        });
                        if (listener != null) {
                            listener.start();
                        }
                    }
                } else {
                    LayerMaskNestedScrollView layerMaskNestedScrollView3 = clickDescFeedLayerReturnBtnPresenter.u;
                    if (layerMaskNestedScrollView3 != null) {
                        numValueOf5 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(layerMaskNestedScrollView3));
                    }
                    int iLJI2 = C0G0D.LJI(numValueOf5);
                    ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter3 = (ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0;
                    if (iLJI2 > clickDescFeedLayerReturnBtnPresenter3.w) {
                        if (!clickDescFeedLayerReturnBtnPresenter3.v) {
                            clickDescFeedLayerReturnBtnPresenter3.v = true;
                            Task.call(new Callable() { // from class: X.01xr
                                public final /* synthetic */ String a = "recommend_page";
                                public final /* synthetic */ String b = "list";

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                    eventMapBuilder.appendParam("enter_from", this.a);
                                    eventMapBuilder.appendParam("show_method", this.b);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("return_feed_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.LayerMaskMobEvent$returnFeedShow$1", "call", "()V", "0");
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                        FrameLayout frameLayout4 = ((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).s;
                        if (frameLayout4 != null && (viewPropertyAnimatorAnimate2 = frameLayout4.animate()) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.0f)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(200L)) != null) {
                            final ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter4 = (ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0;
                            ViewPropertyAnimator listener2 = duration2.setListener(new Animator.AnimatorListener() { // from class: X.1DVV
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationRepeat(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    FrameLayout frameLayout5 = clickDescFeedLayerReturnBtnPresenter4.s;
                                    if (frameLayout5 != null) {
                                        frameLayout5.setVisibility(0);
                                    }
                                }
                            });
                            if (listener2 != null) {
                                listener2.start();
                            }
                        }
                    }
                }
                super.onScrollStateChanged(recyclerView, i);
                return;
            }
        }
        FrameLayout frameLayout5 = ((ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0).s;
        if (frameLayout5 != null && (viewPropertyAnimatorAnimate = frameLayout5.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(0.0f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(200L)) != null) {
            final ClickDescFeedLayerReturnBtnPresenter clickDescFeedLayerReturnBtnPresenter5 = (ClickDescFeedLayerReturnBtnPresenter) aSListenerS34S0100000_48.l0;
            ViewPropertyAnimator listener3 = duration.setListener(new Animator.AnimatorListener() { // from class: X.1DVT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FrameLayout frameLayout6 = clickDescFeedLayerReturnBtnPresenter5.s;
                    if (frameLayout6 != null) {
                        frameLayout6.setVisibility(8);
                    }
                }
            });
            if (listener3 != null) {
                listener3.start();
            }
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i) {
        Boolean boolIsMyProfile;
        Aweme aweme;
        String aid;
        String str;
        String aid2;
        String authorUid;
        FeedItemList data;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1) {
                PostTabListScrollComponent postTabListScrollComponent = (PostTabListScrollComponent) aSListenerS34S0100000_48.l0;
                if (postTabListScrollComponent.e == -1) {
                    postTabListScrollComponent.e = System.currentTimeMillis();
                    return;
                }
                return;
            }
            return;
        }
        AbsPostAwemeModel absPostAwemeModelOT = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).oT();
        String authorUid2 = null;
        if (absPostAwemeModelOT != null && (data = absPostAwemeModelOT.getData()) != null && data.getLocateFrom() != 0 && data.isForwardHasMore()) {
            ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).gC(0, true);
        }
        if (((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).e > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            PostTabListScrollComponent postTabListScrollComponent2 = (PostTabListScrollComponent) aSListenerS34S0100000_48.l0;
            long j = jCurrentTimeMillis - postTabListScrollComponent2.e;
            postTabListScrollComponent2.e = -1L;
            C1DZD c1dzdPy = postTabListScrollComponent2.py();
            if (c1dzdPy != null) {
                boolIsMyProfile = c1dzdPy.isMyProfile();
            } else {
                boolIsMyProfile = null;
            }
            boolean zLIZIZ = C098S.LIZIZ(boolIsMyProfile);
            C2262381Da5 c2262381Da5LJIIJ = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIIJ();
            if (c2262381Da5LJIIJ != null) {
                aweme = c2262381Da5LJIIJ.LJII;
            } else {
                aweme = null;
            }
            long j2 = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).f;
            if (j > 0 && j2 != 0) {
                C19948512ue c19948512ue = new C19948512ue();
                c19948512ue.LJIIJJI(Long.valueOf(j2), "distance");
                c19948512ue.LJIIJJI(Long.valueOf(j), "duration");
                String str2 = "";
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                c19948512ue.LJIIJJI(aid, "enter_aweme_id");
                if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                    str2 = authorUid;
                }
                c19948512ue.LJIIJJI(str2, "author_id");
                if (zLIZIZ) {
                    str = "my_detail_slide";
                } else {
                    str = "user_detail_slide";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RVScroll isMySelf=");
                sb.append(zLIZIZ);
                sb.append(" 滚动停止 时间=");
                sb.append(j);
                sb.append(" 距离=");
                sb.append(j2);
                sb.append(" enterAwemeId:");
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                sb.append(aid2);
                sb.append(" userId:");
                if (aweme != null) {
                    authorUid2 = aweme.getAuthorUid();
                }
                sb.append(authorUid2);
                SmartPostLoadCntHelper.LIZIZ(StringBuilderCache.release(sb));
                SmartServiceManager.Companion.instance().onNotifyCommonEvent(str, c19948512ue);
            }
        }
        ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).f = 0L;
        if (!ProfileGradientViewTranslationSetting.LIZ() || recyclerView.canScrollVertically(-1)) {
            return;
        }
        ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJJIII(0L);
    }

    public static final void onScrolled$4(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i, int i2) throws JSONException {
        super.onScrolled(recyclerView, i, i2);
        C2261681DXn c2261681DXn = ((C2262291DZw) aSListenerS34S0100000_48.l0).f4740O;
        if (c2261681DXn != null && c2261681DXn.LLLZLZ() > 0) {
            C2262291DZw c2262291DZw = (C2262291DZw) aSListenerS34S0100000_48.l0;
            c2262291DZw.f4740O.LLLZZ(c2262291DZw.x.isLoading());
        }
    }

    public static final void onScrolled$0(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        PostLocateAwemePresenter postLocateAwemePresenter = (PostLocateAwemePresenter) aSListenerS34S0100000_48.l0;
        if (postLocateAwemePresenter.LJIILL) {
            postLocateAwemePresenter.LJIILJJIL = postLocateAwemePresenter.LJIIZILJ(1.0f);
            PostLocateAwemePresenter postLocateAwemePresenter2 = (PostLocateAwemePresenter) aSListenerS34S0100000_48.l0;
            if (postLocateAwemePresenter2.LJIILJJIL) {
                postLocateAwemePresenter2.LJJIII(true);
                ((PostLocateAwemePresenter) aSListenerS34S0100000_48.l0).LJJIIJZLJL(recyclerView);
            }
            PostLocateAwemePresenter postLocateAwemePresenter3 = (PostLocateAwemePresenter) aSListenerS34S0100000_48.l0;
            boolean z = postLocateAwemePresenter3.LJIILJJIL;
            if (!postLocateAwemePresenter3.LJIJ && postLocateAwemePresenter3.LJIL != PostLocateAwemePresenter.VisibleState.Dismissed) {
                if (z) {
                    postLocateAwemePresenter3.LJIILLIIL();
                } else {
                    postLocateAwemePresenter3.LJJIIZ();
                }
            }
            ((PostLocateAwemePresenter) aSListenerS34S0100000_48.l0).LJJIJ(!OtherProfileScrollOptExperiment.isOptOpened);
        }
    }

    public static final void onScrolled$1(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i, int i2) throws JSONException {
        RecyclerView recyclerView2;
        int iIntValue;
        int iLLLZIL;
        CollectTabVideoFragment collectTabVideoFragment;
        C2261681DXn c2261681DXn;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C2261681DXn c2261681DXn2 = ((CollectTabVideoFragment) aSListenerS34S0100000_48.l0).f11861X;
        if (c2261681DXn2 != null) {
            Intrinsics.checkNotNull(c2261681DXn2);
            if (c2261681DXn2.LLLZLZ() > 0 && (c2261681DXn = (collectTabVideoFragment = (CollectTabVideoFragment) aSListenerS34S0100000_48.l0).f11861X) != null) {
                c2261681DXn.LLLZZ(collectTabVideoFragment.z.isLoading());
            }
        }
        if (((CollectTabVideoFragment) aSListenerS34S0100000_48.l0).getUserVisibleHint() && (recyclerView2 = ((CollectTabVideoFragment) aSListenerS34S0100000_48.l0).o) != null && recyclerView2.getLayoutManager() != null) {
            RecyclerView.LayoutManager layoutManager = ((CollectTabVideoFragment) aSListenerS34S0100000_48.l0).y;
            if (layoutManager instanceof WrapGridLayoutManager) {
                iIntValue = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
            } else {
                if (!(layoutManager instanceof StaggeredGridLayoutManager)) {
                    return;
                }
                int[] iArrFindLastVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findLastVisibleItemPositions(null);
                Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(iArrFindLastVisibleItemPositions);
                if (numMaxOrNull == null) {
                    return;
                } else {
                    iIntValue = numMaxOrNull.intValue();
                }
            }
            if (iIntValue > 0) {
                CollectTabVideoFragment collectTabVideoFragment2 = (CollectTabVideoFragment) aSListenerS34S0100000_48.l0;
                C2261681DXn c2261681DXn3 = collectTabVideoFragment2.f11861X;
                int iLLLZLZ = 0;
                if (c2261681DXn3 != null) {
                    iLLLZIL = c2261681DXn3.LLLZIL();
                } else {
                    iLLLZIL = 0;
                }
                collectTabVideoFragment2.p1 = (iIntValue - iLLLZIL) + 1;
                CollectTabVideoFragment collectTabVideoFragment3 = (CollectTabVideoFragment) aSListenerS34S0100000_48.l0;
                C2261681DXn c2261681DXn4 = collectTabVideoFragment3.f11861X;
                if (c2261681DXn4 != null) {
                    iLLLZLZ = c2261681DXn4.LLLZLZ();
                }
                collectTabVideoFragment3.u1 = iLLLZLZ;
                CollectTabVideoFragment collectTabVideoFragment4 = (CollectTabVideoFragment) aSListenerS34S0100000_48.l0;
                collectTabVideoFragment4.p1 = RangesKt___RangesKt.coerceAtMost(collectTabVideoFragment4.p1, collectTabVideoFragment4.u1);
            }
        }
    }

    public static final void onScrolled$2(ASListenerS34S0100000_48 aSListenerS34S0100000_48, RecyclerView recyclerView, int i, int i2) throws JSONException {
        InterfaceC2262901Dav interfaceC2262901DavYb;
        Boolean boolValueOf;
        InterfaceC2262811Dam interfaceC2262811DamQK0;
        PostAwemeAdapter postAwemeAdapterLJIILIIL;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        PostAwemeAdapter postAwemeAdapterLJIILIIL2;
        C10ME c10me;
        int iLLLZL;
        int iComputeVerticalScrollOffset;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        long j = i2;
        ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).f += j;
        if (ProfileGradientViewTranslationSetting.LIZ()) {
            if (i2 == 0) {
                ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJJIII(0L);
            } else {
                PostTabListScrollComponent postTabListScrollComponent = (PostTabListScrollComponent) aSListenerS34S0100000_48.l0;
                long j2 = postTabListScrollComponent.g;
                if (j2 < 1073741823) {
                    postTabListScrollComponent.LJJIII(j2 + j);
                }
            }
        }
        boolean zLJIILIIL = false;
        if (i2 == 0) {
            PostTabListScrollComponent postTabListScrollComponent2 = (PostTabListScrollComponent) aSListenerS34S0100000_48.l0;
            RecyclerView recyclerViewLJIILJJIL = postTabListScrollComponent2.LJIILJJIL();
            if (recyclerViewLJIILJJIL != null) {
                iComputeVerticalScrollOffset = recyclerViewLJIILJJIL.computeVerticalScrollOffset();
            } else {
                iComputeVerticalScrollOffset = 0;
            }
            postTabListScrollComponent2.h = iComputeVerticalScrollOffset;
        } else {
            ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).h += i2;
        }
        if (((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIILIIL() == null || (interfaceC2262901DavYb = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).yb()) == null) {
            return;
        }
        Fragment fragment = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).b;
        View view = null;
        if (fragment != null) {
            boolValueOf = Boolean.valueOf(fragment.getUserVisibleHint());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf) && interfaceC2262901DavYb.LIZIZ()) {
            int iFindLastVisibleItemPosition = interfaceC2262901DavYb.findLastVisibleItemPosition();
            C2262381Da5 c2262381Da5LJIIJ = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIIJ();
            if (c2262381Da5LJIIJ != null) {
                PostAwemeAdapter postAwemeAdapterLJIILIIL3 = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIILIIL();
                if (postAwemeAdapterLJIILIIL3 != null) {
                    iLLLZL = postAwemeAdapterLJIILIIL3.LLLZL();
                } else {
                    iLLLZL = 0;
                }
                int i3 = (iFindLastVisibleItemPosition - iLLLZL) + 1;
                c2262381Da5LJIIJ.LJJIIJZLJL = i3;
                c2262381Da5LJIIJ.LJJIIJZLJL = Math.min(i3, c2262381Da5LJIIJ.LJJIIZ);
            }
            if (!recyclerView.isInLayout()) {
                PostTabListScrollComponent postTabListScrollComponent3 = (PostTabListScrollComponent) aSListenerS34S0100000_48.l0;
                if (!postTabListScrollComponent3.j) {
                    postTabListScrollComponent3.V31(!OtherProfileScrollOptExperiment.isOptOpened);
                } else if (!postTabListScrollComponent3.LJIJJLI() && (postAwemeAdapterLJIILIIL2 = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIILIIL()) != null && (c10me = postAwemeAdapterLJIILIIL2.g2) != null && postAwemeAdapterLJIILIIL2.o3 == -1) {
                    C2261691DXo c2261691DXo = C2261691DXo.LIZ;
                    View view2 = c10me.itemView;
                    c2261691DXo.getClass();
                    if (C2261691DXo.LJIILIIL(view2)) {
                        InterfaceC1512505pI interfaceC1512505pI = postAwemeAdapterLJIILIIL2.o;
                        if (interfaceC1512505pI instanceof InterfaceC1334200kiN) {
                            Intrinsics.checkNotNull(interfaceC1512505pI, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.adapter.LoadMoreRecyclerViewAdapter.ILoadMoreWithSource");
                            ((InterfaceC1334200kiN) interfaceC1512505pI).ow(0);
                        }
                    }
                }
            }
            if (!((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).j && !recyclerView.canScrollVertically(-1)) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                    staggeredGridLayoutManager.invalidateSpanAssignments();
                }
            }
            ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJJII();
        }
        PostAwemeAdapter postAwemeAdapterLJIILIIL4 = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIILIIL();
        if (postAwemeAdapterLJIILIIL4 != null && postAwemeAdapterLJIILIIL4.LLZLLLL() > 0 && (interfaceC2262811DamQK0 = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).QK0()) != null && (postAwemeAdapterLJIILIIL = ((PostTabListScrollComponent) aSListenerS34S0100000_48.l0).LJIILIIL()) != null) {
            boolean zIsLoading = interfaceC2262811DamQK0.isLoading();
            C1334180kiL c1334180kiL = postAwemeAdapterLJIILIIL.n;
            if (c1334180kiL != null) {
                C2261691DXo c2261691DXo2 = C2261691DXo.LIZ;
                View view3 = c1334180kiL.itemView;
                c2261691DXo2.getClass();
                zLJIILIIL = C2261691DXo.LJIILIIL(view3);
            }
            if (postAwemeAdapterLJIILIIL.P3 != zLJIILIIL) {
                if (zLJIILIIL && zIsLoading) {
                    if (postAwemeAdapterLJIILIIL.C3 < 0) {
                        postAwemeAdapterLJIILIIL.C3 = System.currentTimeMillis();
                    }
                } else if (postAwemeAdapterLJIILIIL.C3 > 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - postAwemeAdapterLJIILIIL.C3;
                    if (jCurrentTimeMillis > 0) {
                        postAwemeAdapterLJIILIIL.C3 = -1L;
                        postAwemeAdapterLJIILIIL.b4 += jCurrentTimeMillis;
                        postAwemeAdapterLJIILIIL.g(jCurrentTimeMillis, "load_more");
                    }
                }
                postAwemeAdapterLJIILIIL.P3 = zLJIILIIL;
            }
            C2261691DXo c2261691DXo3 = C2261691DXo.LIZ;
            C10ME c10me2 = postAwemeAdapterLJIILIIL.g2;
            if (c10me2 != null) {
                view = c10me2.itemView;
            }
            c2261691DXo3.getClass();
            boolean zLJIILIIL2 = C2261691DXo.LJIILIIL(view);
            if (postAwemeAdapterLJIILIIL.V3 != zLJIILIIL2) {
                if (zLJIILIIL2 && zIsLoading) {
                    if (postAwemeAdapterLJIILIIL.G3 < 0) {
                        postAwemeAdapterLJIILIIL.G3 = System.currentTimeMillis();
                    }
                } else if (postAwemeAdapterLJIILIIL.G3 > 0) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - postAwemeAdapterLJIILIIL.G3;
                    if (jCurrentTimeMillis2 > 0) {
                        postAwemeAdapterLJIILIIL.G3 = -1L;
                        postAwemeAdapterLJIILIIL.k4 += jCurrentTimeMillis2;
                        postAwemeAdapterLJIILIIL.g(jCurrentTimeMillis2, "load_latest");
                    }
                }
                postAwemeAdapterLJIILIIL.V3 = zLJIILIIL2;
            }
        }
    }
}
