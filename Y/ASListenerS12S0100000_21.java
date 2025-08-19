package Y;

import X.C0MF9;
import X.C0ZCR;
import X.C0ZCT;
import X.C0ZFA;
import X.C1162760gFr;
import X.C882710YdG;
import X.C882800YdP;
import X.C883280YeB;
import X.C883730Yeu;
import X.C883750Yew;
import X.C885820YiH;
import X.C885890YiO;
import X.C896480YzT;
import X.C896500YzV;
import X.C900590ZEo;
import X.C900750ZFe;
import X.InterfaceC893120Yu3;
import android.animation.Animator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchClickRecomOptExp;
import com.ss.android.ugc.aweme.discover.commodity.SearchBaseCommodityFragment;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.RecomWordsViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.w;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.search.vision.result.v1.ext.ECSearchListExtAutoPlay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.android.cachalot.common.container.core.GeneralFeedContainerCore;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class ASListenerS12S0100000_21 extends RecyclerView.OnScrollListener {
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
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 8:
            case 9:
            case 12:
            case 13:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 6:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$7(this, recyclerView, i, i2);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ASListenerS12S0100000_21(Object obj, CompletionBlock<InterfaceC893120Yu3> completionBlock) {
        this.$t = completionBlock;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        C883730Yeu c883730Yeu = (C883730Yeu) aSListenerS12S0100000_21.l0;
        c883730Yeu.LIZJ = i;
        if (i == 0) {
            c883730Yeu.LIZIZ();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((SearchBaseCommodityFragment) aSListenerS12S0100000_21.l0).nW(recyclerView, i);
    }

    public static final void onScrollStateChanged$10(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((w) aSListenerS12S0100000_21.l0).LIZ(i);
    }

    public static final void onScrollStateChanged$11(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            ((C883280YeB) aSListenerS12S0100000_21.l0).S = -1;
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C900590ZEo) aSListenerS12S0100000_21.l0).onScrollStateChanged(i);
    }

    public static final void onScrollStateChanged$6(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((w) aSListenerS12S0100000_21.l0).LIZ(i);
    }

    public static final void onScrollStateChanged$12(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((ECSearchListExtAutoPlay) aSListenerS12S0100000_21.l0).getClass();
        if (i == 1) {
            C896480YzT.LIZ.LIZ();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aSListenerS12S0100000_21.l0, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC893120Yu3.class)), null, 2, null);
            recyclerView.removeOnScrollListener(aSListenerS12S0100000_21);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((SearchMixCommonVideoViewHolder) aSListenerS12S0100000_21.l0).startAnimation();
        } else {
            ((SearchMixCommonVideoViewHolder) aSListenerS12S0100000_21.l0).stopAnimation();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        SearchFragment searchFragment = (SearchFragment) aSListenerS12S0100000_21.l0;
        searchFragment.getClass();
        if (i == 0) {
            searchFragment.tW(recyclerView);
            C1162760gFr.LJIIJ();
        } else {
            C1162760gFr.LJIIIZ();
        }
    }

    public static final void onScrollStateChanged$14(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        Iterator<C0ZFA> it = ((GeneralFeedContainerCore) aSListenerS12S0100000_21.l0).u.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onScrollStateChanged(i);
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0 && ((C882710YdG) aSListenerS12S0100000_21.l0).LIZ) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                if (staggeredGridLayoutManager.getSpanCount() < 2) {
                    return;
                }
                int[] iArrFindFirstVisibleItemPositions = staggeredGridLayoutManager.findFirstVisibleItemPositions(null);
                int i2 = iArrFindFirstVisibleItemPositions[0];
                int i3 = iArrFindFirstVisibleItemPositions[1];
                if (i2 == i3 || (i2 <= 1 && i3 <= 1)) {
                    staggeredGridLayoutManager.requestLayout();
                    ((C882710YdG) aSListenerS12S0100000_21.l0).LIZ = false;
                }
            }
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        C883750Yew c883750Yew = (C883750Yew) aSListenerS12S0100000_21.l0;
        c883750Yew.LIZJ = i;
        if (i == 0) {
            if (c883750Yew.LIZLLL) {
                c883750Yew.LIZIZ();
            }
            ((C883750Yew) aSListenerS12S0100000_21.l0).LIZLLL = false;
        } else {
            if (i != 2) {
                return;
            }
            c883750Yew.LIZLLL = true;
        }
    }

    public static final void onScrollStateChanged$15(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        C896500YzV c896500YzV;
        C896500YzV c896500YzV2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                int childCount = ((C900750ZFe) aSListenerS12S0100000_21.l0).LIZ.getChildCount();
                while (i2 < childCount) {
                    RecyclerView.ViewHolder childViewHolder = ((C900750ZFe) aSListenerS12S0100000_21.l0).LIZ.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2));
                    if ((childViewHolder instanceof C896500YzV) && (c896500YzV2 = (C896500YzV) childViewHolder) != null) {
                        c896500YzV2.b.onListScrollStart();
                    }
                    i2++;
                }
                return;
            }
            return;
        }
        int childCount2 = ((C900750ZFe) aSListenerS12S0100000_21.l0).LIZ.getChildCount();
        while (i2 < childCount2) {
            RecyclerView.ViewHolder childViewHolder2 = ((C900750ZFe) aSListenerS12S0100000_21.l0).LIZ.getChildViewHolder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2));
            if ((childViewHolder2 instanceof C896500YzV) && (c896500YzV = (C896500YzV) childViewHolder2) != null) {
                c896500YzV.b.onListScrollStop();
            }
            i2++;
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C882800YdP c882800YdP = (C882800YdP) aSListenerS12S0100000_21.l0;
        c882800YdP.getClass();
        Integer num = C0MF9.LIZIZ(recyclerView).second;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer numValueOf = Integer.valueOf(iIntValue);
            int i2 = c882800YdP.LJFF;
            if (numValueOf != null && numValueOf.intValue() > i2) {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c882800YdP.LJFF, iIntValue);
                c882800YdP.LJFF = iCoerceAtLeast;
                int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(c882800YdP.LJ, iCoerceAtLeast);
                c882800YdP.LJ = iCoerceAtLeast2;
                if (i == 0) {
                    c882800YdP.LIZ(Integer.valueOf(iCoerceAtLeast2), true);
                } else {
                    c882800YdP.LIZ(Integer.valueOf(iCoerceAtLeast2), false);
                }
            }
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                C0ZCR c0zcr = (C0ZCR) aSListenerS12S0100000_21.l0;
                ViewPropertyAnimator viewPropertyAnimator = c0zcr.LJ;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                }
                c0zcr.LJ = null;
                return;
            }
            return;
        }
        final C0ZCR c0zcr2 = (C0ZCR) aSListenerS12S0100000_21.l0;
        View view = c0zcr2.LIZIZ;
        if (view == null || c0zcr2.LJ != null) {
            return;
        }
        if (Math.abs(view.getTranslationY()) > 0.0f && Math.abs(c0zcr2.LIZIZ.getTranslationY()) < c0zcr2.LIZIZ.getHeight() / 2) {
            ViewPropertyAnimator listener = c0zcr2.LIZIZ.animate().translationY(0.0f).setDuration(100L).setUpdateListener(new AUListenerS206S0100000_21(c0zcr2, 8)).setListener(new C0ZCT() { // from class: X.0ZCQ
                public DelegateAnimatorListener _d_p;

                @Override // X.C0ZCT, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c0zcr2.LJ = null;
                }

                @Override // X.C0ZCT, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c0zcr2.LJ = null;
                }
            });
            c0zcr2.LJ = listener;
            if (listener == null) {
                return;
            }
            listener.start();
            return;
        }
        if (Math.abs(c0zcr2.LIZIZ.getTranslationY()) >= c0zcr2.LIZIZ.getHeight() || Math.abs(c0zcr2.LIZIZ.getTranslationY()) < c0zcr2.LIZIZ.getHeight() / 2) {
            return;
        }
        ViewPropertyAnimator updateListener = c0zcr2.LIZIZ.animate().translationY(-c0zcr2.LIZIZ.getHeight()).setDuration(100L).setUpdateListener(new AUListenerS206S0100000_21(c0zcr2, 9));
        c0zcr2.LJ = updateListener;
        if (updateListener == null) {
            return;
        }
        updateListener.start();
    }

    public static final void onScrolled$2(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((w) aSListenerS12S0100000_21.l0).LIZIZ(i, i2);
    }

    public static final void onScrolled$4(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((w) aSListenerS12S0100000_21.l0).LIZIZ(i, i2);
    }

    public static final void onScrolled$5(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C900590ZEo) aSListenerS12S0100000_21.l0).LIZIZ(i, i2);
    }

    public static final void onScrolled$7(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$1(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        final LinearLayout linearLayout;
        final ImageView imageView;
        final RecyclerView recyclerView2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final C885890YiO c885890YiO = (C885890YiO) aSListenerS12S0100000_21.l0;
        c885890YiO.getClass();
        if (C885820YiH.LIZJ() && (linearLayout = c885890YiO.LJIIIIZZ) != null && (imageView = c885890YiO.LJIIIZ) != null && (recyclerView2 = c885890YiO.LJ) != null) {
            TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0YiQ
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v19, types: [T, android.view.View] */
                @Override // java.lang.Runnable
                public final void run() {
                    SearchTouchDelegate searchTouchDelegate;
                    RecomWordsViewHolder recomWordsViewHolder = c885890YiO.LJFF;
                    if (recomWordsViewHolder == null) {
                        return;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager = recomWordsViewHolder.LIZLLL;
                    int[] iArrFindLastVisibleItemPositions = staggeredGridLayoutManager.findLastVisibleItemPositions(null);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    RecyclerView recyclerView3 = recyclerView2;
                    Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                    int length = iArrFindLastVisibleItemPositions.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 < length) {
                            ?? FindViewByPosition = staggeredGridLayoutManager.findViewByPosition(iArrFindLastVisibleItemPositions[i3]);
                            if (FindViewByPosition != 0) {
                                objectRef.element = FindViewByPosition;
                                if (recyclerView3.getWidth() - FindViewByPosition.getRight() < recyclerView3.getPaddingRight() - C938603ev.LIZ(SearchClickRecomOptExp.LIZ().LIZ())) {
                                    break;
                                }
                            }
                            i3++;
                        } else {
                            Intrinsics.checkNotNull(iArrFindLastVisibleItemPositions);
                            for (int i4 : iArrFindLastVisibleItemPositions) {
                                if (staggeredGridLayoutManager.findViewByPosition(i4) != null) {
                                    View view = (View) objectRef.element;
                                    if (view != null) {
                                        ImageView imageView2 = imageView;
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xgx);
                                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                            LayoutParamsExtKt.LJ(Math.max((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() - imageView2.getLayoutParams().height) / 2, 0), imageView2);
                                        }
                                    }
                                    linearLayout.setVisibility(0);
                                    int iLIZ = (int) C938603ev.LIZ(20);
                                    C869760XxT c869760XxT = c885890YiO.LJIIJ;
                                    if (c869760XxT != null && (searchTouchDelegate = c869760XxT.LIZLLL) != null) {
                                        ImageView imageView3 = imageView;
                                        LinearLayout linearLayout2 = linearLayout;
                                        if (imageView3 != null && linearLayout2 != null) {
                                            TimonTransmit.android_view_View_post(imageView3, new RunnableC1228530hxw(searchTouchDelegate, imageView3, linearLayout2, iLIZ, iLIZ, "feedback"));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    linearLayout.setVisibility(8);
                }
            });
        }
    }

    public static final void onScrolled$6(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        Iterator<C0ZFA> it = ((GeneralFeedContainerCore) aSListenerS12S0100000_21.l0).u.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(i, i2);
        }
    }

    public static final void onScrolled$0(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        ((C883730Yeu) aSListenerS12S0100000_21.l0).LIZ();
        C883730Yeu c883730Yeu = (C883730Yeu) aSListenerS12S0100000_21.l0;
        if (!CollectionUtils.isEmpty(c883730Yeu.LIZIZ)) {
            for (ScrollStateObserver scrollStateObserver : c883730Yeu.LIZIZ) {
                Rect location = scrollStateObserver.getLocation();
                int i3 = (location.top + location.bottom) / 2;
                if (i3 >= c883730Yeu.LIZ.getTop() && i3 <= c883730Yeu.LIZ.getBottom()) {
                    if (!scrollStateObserver.g) {
                        scrollStateObserver.g = true;
                        scrollStateObserver.LJIJJ();
                    }
                } else if (scrollStateObserver.g) {
                    scrollStateObserver.g = false;
                    scrollStateObserver.LJIJI();
                }
            }
        }
    }

    public static final void onScrolled$3(ASListenerS12S0100000_21 aSListenerS12S0100000_21, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        ((C883750Yew) aSListenerS12S0100000_21.l0).LIZ();
        C883750Yew c883750Yew = (C883750Yew) aSListenerS12S0100000_21.l0;
        if (!CollectionUtils.isEmpty(c883750Yew.LIZIZ)) {
            for (ScrollStateObserver scrollStateObserver : c883750Yew.LIZIZ) {
                Rect location = scrollStateObserver.getLocation();
                int i3 = (location.top + location.bottom) / 2;
                if (i3 >= c883750Yew.LIZ.getTop() && i3 <= c883750Yew.LIZ.getBottom()) {
                    if (!scrollStateObserver.g) {
                        scrollStateObserver.g = true;
                        scrollStateObserver.LJIJJ();
                    }
                } else if (scrollStateObserver.g) {
                    scrollStateObserver.g = false;
                    scrollStateObserver.LJIJI();
                }
            }
        }
    }
}
