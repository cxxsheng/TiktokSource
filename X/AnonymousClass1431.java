package X;

import X.C19507411Dp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FollowSkyLightUnreadDotUnderTakeStyle;
import com.ss.android.ugc.aweme.feed.newfollow.p023const.ColorMode;
import com.ss.android.ugc.aweme.feed.settings.FollowSkylightAvatarSizeOptExp;
import com.ss.android.ugc.aweme.feed.skylight.container.CallBackLinearLayoutManager;
import com.ss.android.ugc.aweme.feed.skylight.container.FollowLiveSkyLightListView$createObserve$1;
import com.ss.android.ugc.aweme.feed.skylight.container.FooterListContainer;
import com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SkyLightRecyclerView;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.horizontal.DoubleBallHorizontalSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.horizontal.SkyLightManualRefreshGuideExperiment;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import t.TimonTransmit;

/* renamed from: X.1431, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1431 extends ConstraintLayout implements C141O {
    public SkyLightRecyclerView a;
    public DoubleBallHorizontalSwipeRefreshLayout b;
    public List<C141Y> c;
    public CallBackLinearLayoutManager d;
    public C202438142v e;
    public final Map<Integer, Object> f;
    public final Lazy g;
    public AnonymousClass1437 h;
    public boolean i;
    public final Lazy j;
    public ConstraintLayout k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f4131m;
    public C202399141i n;
    public FooterListContainer o;
    public View p;
    public AnonymousClass1433 q;
    public C143G r;
    public final C202386140v s;

    /* renamed from: t, reason: collision with root package name */
    public SkylightNegativeFeedbackHelper f4132t;

    @Override // X.C141O
    public int getListHeight() {
        return getHeight();
    }

    private final GestureDetector getGestureDetector() {
        return new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.143J
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return true;
            }
        });
    }

    private final CoroutineScope getMCoroutineScope() {
        return (CoroutineScope) this.g.getValue();
    }

    public final void E1() {
        DoubleBallHorizontalSwipeRefreshLayout doubleBallHorizontalSwipeRefreshLayout = this.b;
        if (doubleBallHorizontalSwipeRefreshLayout != null) {
            doubleBallHorizontalSwipeRefreshLayout.f = false;
            if (doubleBallHorizontalSwipeRefreshLayout.a != null) {
                doubleBallHorizontalSwipeRefreshLayout.LIZ();
            }
        }
    }

    public final void P1() {
        AnonymousClass1433 anonymousClass1433 = this.q;
        if (anonymousClass1433 != null) {
            anonymousClass1433.LIZLLL = new ArrayList();
            anonymousClass1433.LIZJ = null;
        }
    }

    public final C19304310Xm getTopUserGuideHelper() {
        return (C19304310Xm) this.j.getValue();
    }

    public final void D1() {
        this.i = false;
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        CallBackLinearLayoutManager callBackLinearLayoutManager = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
        if (callBackLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
        } else {
            callBackLinearLayoutManager = callBackLinearLayoutManager2;
        }
        int iFindFirstVisibleItemPosition = callBackLinearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = callBackLinearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            Object objFindViewHolderForAdapterPosition = skyLightRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (objFindViewHolderForAdapterPosition instanceof AnonymousClass1430) {
                ((AnonymousClass1430) objFindViewHolderForAdapterPosition).LJJJLIIL();
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    public final boolean I1() {
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        CallBackLinearLayoutManager callBackLinearLayoutManager = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
        if (callBackLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
        } else {
            callBackLinearLayoutManager = callBackLinearLayoutManager2;
        }
        int iFindFirstVisibleItemPosition = callBackLinearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = callBackLinearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return false;
        }
        while (true) {
            Object objFindViewHolderForAdapterPosition = skyLightRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if ((objFindViewHolderForAdapterPosition instanceof AnonymousClass1430) && ((AnonymousClass1430) objFindViewHolderForAdapterPosition).isAnimating()) {
                return true;
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return false;
            }
        }
    }

    public final void Q1() {
        AnonymousClass1433 anonymousClass1433 = this.q;
        if (anonymousClass1433 != null) {
            AnonymousClass1414.LIZ("onPause");
            C143A c143a = anonymousClass1433.LIZJ;
            if (c143a != null) {
                c143a.stopPlay();
            }
            Iterator<C143A> it = anonymousClass1433.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().stopPlay();
            }
        }
    }

    public final void d2() {
        this.i = false;
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        CallBackLinearLayoutManager callBackLinearLayoutManager = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
        if (callBackLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
        } else {
            callBackLinearLayoutManager = callBackLinearLayoutManager2;
        }
        int iFindFirstVisibleItemPosition = callBackLinearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = callBackLinearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            Object objFindViewHolderForAdapterPosition = skyLightRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (objFindViewHolderForAdapterPosition instanceof AnonymousClass1430) {
                ((AnonymousClass1430) objFindViewHolderForAdapterPosition).startAnimation();
            }
            if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                iFindFirstVisibleItemPosition++;
            } else {
                return;
            }
        }
    }

    @Override // X.C141O
    public C141Y getLastVisibleItem() {
        int iFindLastVisibleItemPosition;
        LinearLayoutManager linearLayoutManager;
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = skyLightRecyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = -1;
        }
        List<C141Y> list = this.c;
        if (list == null || iFindLastVisibleItemPosition < 0 || iFindLastVisibleItemPosition >= list.size()) {
            return null;
        }
        return list.get(iFindLastVisibleItemPosition);
    }

    public final void e2() {
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        SkyLightRecyclerView skyLightRecyclerView2 = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        if (skyLightRecyclerView.getScrollState() != 0) {
            return;
        }
        CallBackLinearLayoutManager callBackLinearLayoutManager = this.d;
        if (callBackLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            callBackLinearLayoutManager = null;
        }
        int iFindLastVisibleItemPosition = callBackLinearLayoutManager.findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition < 0) {
            return;
        }
        SkyLightRecyclerView skyLightRecyclerView3 = this.a;
        if (skyLightRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView3 = null;
        }
        if (!(skyLightRecyclerView3.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition) instanceof C142N)) {
            return;
        }
        CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
        if (callBackLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            callBackLinearLayoutManager2 = null;
        }
        View viewFindViewByPosition = callBackLinearLayoutManager2.findViewByPosition(iFindLastVisibleItemPosition);
        if (viewFindViewByPosition == null) {
            return;
        }
        Rect rect = new Rect();
        viewFindViewByPosition.getLocalVisibleRect(rect);
        SkyLightRecyclerView skyLightRecyclerView4 = this.a;
        if (skyLightRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            skyLightRecyclerView2 = skyLightRecyclerView4;
        }
        skyLightRecyclerView2.scrollBy(-rect.width(), 0);
    }

    public final void L1() {
        AbstractC202437142u abstractC202437142u;
        C141Y c141y;
        C939740aS9 c939740aS9;
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        Keva keva = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        if (skyLightRecyclerView.getScrollState() == 0) {
            CallBackLinearLayoutManager callBackLinearLayoutManager = this.d;
            if (callBackLinearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                callBackLinearLayoutManager = null;
            }
            int iFindFirstCompletelyVisibleItemPosition = callBackLinearLayoutManager.findFirstCompletelyVisibleItemPosition();
            CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
            if (callBackLinearLayoutManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                callBackLinearLayoutManager2 = null;
            }
            int iFindLastCompletelyVisibleItemPosition = callBackLinearLayoutManager2.findLastCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition > iFindLastCompletelyVisibleItemPosition) {
                return;
            }
            while (true) {
                SkyLightRecyclerView skyLightRecyclerView2 = this.a;
                if (skyLightRecyclerView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    skyLightRecyclerView2 = null;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = skyLightRecyclerView2.findViewHolderForAdapterPosition(iFindFirstCompletelyVisibleItemPosition);
                if (!C1115400f1T.LIZIZ() && (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC202437142u) && (c141y = (abstractC202437142u = (AbstractC202437142u) viewHolderFindViewHolderForAdapterPosition).c) != null && (c939740aS9 = c141y.LIZIZ) != null && c939740aS9.LJIIIZ()) {
                    Context context = abstractC202437142u.itemView.getContext();
                    if (abstractC202437142u.c != null && (context instanceof Activity)) {
                        AnonymousClass1435.LIZ.getClass();
                        Keva keva2 = AnonymousClass1435.LIZIZ;
                        if (keva2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mKeva");
                        } else {
                            keva = keva2;
                        }
                        if (!keva.getBoolean("edit_guide_has_shown", false)) {
                            final Activity activity = (Activity) context;
                            final View itemView = abstractC202437142u.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            C1517905qA.LIZ(itemView, new Runnable() { // from class: com.ss.android.ugc.aweme.feed.skylight.container.FollowLiveSkyLightListView$showTopGuide$1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (this.a.getTopUserGuideHelper() instanceof C19507411Dp) {
                                        this.a.getTopUserGuideHelper().LIZIZ(activity, itemView);
                                    } else {
                                        this.a.getTopUserGuideHelper().LIZJ(activity, itemView, new ALambdaS869S0100000_38(this.a, 273), AFLambdaS336S0000000_38.get$arr$(303));
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (iFindFirstCompletelyVisibleItemPosition == iFindLastCompletelyVisibleItemPosition) {
                    return;
                } else {
                    iFindFirstCompletelyVisibleItemPosition++;
                }
            }
        }
    }

    public final void a2() {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        LinearLayoutManager linearLayoutManager2;
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        SkyLightRecyclerView skyLightRecyclerView2 = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        TimonTransmit.android_view_View_postDelayed(skyLightRecyclerView, new Runnable() { // from class: X.143E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.L1();
            }
        }, 100L);
        SkyLightRecyclerView skyLightRecyclerView3 = this.a;
        if (skyLightRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView3 = null;
        }
        skyLightRecyclerView3.scrollToPosition(0);
        ArrayList arrayList = new ArrayList();
        SkyLightRecyclerView skyLightRecyclerView4 = this.a;
        if (skyLightRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView4 = null;
        }
        RecyclerView.LayoutManager layoutManager = skyLightRecyclerView4.getLayoutManager();
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int iFindLastVisibleItemPosition = -1;
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
        }
        SkyLightRecyclerView skyLightRecyclerView5 = this.a;
        if (skyLightRecyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView5 = null;
        }
        RecyclerView.LayoutManager layoutManager2 = skyLightRecyclerView5.getLayoutManager();
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
            iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
        }
        if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                SkyLightRecyclerView skyLightRecyclerView6 = this.a;
                if (skyLightRecyclerView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    skyLightRecyclerView6 = null;
                }
                int i = iFindFirstVisibleItemPosition + 1;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = skyLightRecyclerView6.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                }
                iFindFirstVisibleItemPosition = i;
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) it.next();
            C202438142v c202438142v = this.e;
            if (c202438142v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c202438142v = null;
            }
            c202438142v.LLLLZIL(viewHolder);
        }
        CallBackLinearLayoutManager callBackLinearLayoutManager = this.d;
        if (callBackLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            callBackLinearLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition2 = callBackLinearLayoutManager.findFirstVisibleItemPosition();
        CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
        if (callBackLinearLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            callBackLinearLayoutManager2 = null;
        }
        int iFindLastVisibleItemPosition2 = callBackLinearLayoutManager2.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition2 <= iFindLastVisibleItemPosition2) {
            while (true) {
                SkyLightRecyclerView skyLightRecyclerView7 = this.a;
                if (skyLightRecyclerView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    skyLightRecyclerView7 = null;
                }
                Object objFindViewHolderForAdapterPosition = skyLightRecyclerView7.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition2);
                if (objFindViewHolderForAdapterPosition instanceof AnonymousClass1430) {
                    AnonymousClass1430 anonymousClass1430 = (AnonymousClass1430) objFindViewHolderForAdapterPosition;
                    if (!anonymousClass1430.isAnimating()) {
                        anonymousClass1430.startAnimation();
                    }
                }
                if (iFindFirstVisibleItemPosition2 == iFindLastVisibleItemPosition2) {
                    break;
                } else {
                    iFindFirstVisibleItemPosition2++;
                }
            }
        }
        FooterListContainer footerListContainer = this.o;
        if (footerListContainer != null && footerListContainer.LIZLLL != null) {
            footerListContainer.LIZJ();
        }
        SkyLightRecyclerView skyLightRecyclerView8 = this.a;
        if (skyLightRecyclerView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            skyLightRecyclerView2 = skyLightRecyclerView8;
        }
        TimonTransmit.android_view_View_postDelayed(skyLightRecyclerView2, new Runnable() { // from class: X.143F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.T1("simpleShowSkyLight");
            }
        }, 100L);
    }

    public final void T1(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        AnonymousClass1414.LIZ(source);
        AnonymousClass1433 anonymousClass1433 = this.q;
        if (anonymousClass1433 != null) {
            AnonymousClass1414.LIZ("onResume");
            anonymousClass1433.LIZ();
        }
    }

    @Override // X.C141O
    public void setCanPlaySkyLightAnimation(boolean z) {
        if (!z) {
            if (I1()) {
                D1();
                this.i = true;
                return;
            }
            return;
        }
        if (!this.i) {
            return;
        }
        d2();
        this.i = false;
    }

    public void setSkyLightClickCallBack(AnonymousClass1437 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.h = callback;
        C202438142v c202438142v = this.e;
        if (c202438142v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v = null;
        }
        c202438142v.z = callback;
        FooterListContainer footerListContainer = this.o;
        if (footerListContainer != null) {
            footerListContainer.LIZJ = callback;
        }
    }

    public final void X1(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitOftenWatchPage pos = ");
        sb.append(-1);
        sb.append("  uid  = ");
        sb.append(uid);
        CrashlyticsWrapper.log(3, "OftenWatchList", StringBuilderCache.release(sb));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.FollowLiveSkyLightListView", "com_ss_android_ugc_aweme_feed_skylight_container_FollowLiveSkyLightListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final List H1(C202393141c secType) {
        Intrinsics.checkNotNullParameter(secType, "secType");
        ArrayList arrayList = new ArrayList();
        CallBackLinearLayoutManager callBackLinearLayoutManager = this.d;
        if (callBackLinearLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            callBackLinearLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition = callBackLinearLayoutManager.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = callBackLinearLayoutManager.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
            while (true) {
                SkyLightRecyclerView skyLightRecyclerView = this.a;
                if (skyLightRecyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    skyLightRecyclerView = null;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = skyLightRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractC202437142u) && Intrinsics.areEqual(((AbstractC202437142u) viewHolderFindViewHolderForAdapterPosition).a, secType)) {
                    arrayList.add(viewHolderFindViewHolderForAdapterPosition);
                }
                if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                    break;
                }
                iFindFirstVisibleItemPosition++;
            }
        }
        return arrayList;
    }

    public void setData(C141Z sortedRoomItemData) {
        Intrinsics.checkNotNullParameter(sortedRoomItemData, "sortedRoomItemData");
        ((LinkedHashMap) this.f).clear();
        this.c = sortedRoomItemData.LIZIZ;
        C202438142v c202438142v = this.e;
        SkyLightRecyclerView skyLightRecyclerView = null;
        if (c202438142v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v = null;
        }
        c202438142v.setData(sortedRoomItemData.LIZIZ);
        C202438142v c202438142v2 = this.e;
        if (c202438142v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v2 = null;
        }
        Map<SecType, C202406141p> map = sortedRoomItemData.LIZJ;
        c202438142v2.getClass();
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        c202438142v2.C = map;
        SkyLightRecyclerView skyLightRecyclerView2 = this.a;
        if (skyLightRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView2 = null;
        }
        skyLightRecyclerView2.scrollToPosition(0);
        SkyLightRecyclerView skyLightRecyclerView3 = this.a;
        if (skyLightRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView3 = null;
        }
        TimonTransmit.android_view_View_postDelayed(skyLightRecyclerView3, new Runnable() { // from class: X.143B
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.L1();
            }
        }, 100L);
        C202399141i c202399141i = this.n;
        if (c202399141i != null) {
            C202438142v c202438142v3 = this.e;
            if (c202438142v3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c202438142v3 = null;
            }
            c202399141i.LIZJ(c202438142v3, sortedRoomItemData.LIZIZ);
        }
        FooterListContainer footerListContainer = this.o;
        if (footerListContainer != null) {
            footerListContainer.LIZLLL(sortedRoomItemData.LIZIZ, false);
        }
        SkyLightRecyclerView skyLightRecyclerView4 = this.a;
        if (skyLightRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
        } else {
            skyLightRecyclerView = skyLightRecyclerView4;
        }
        TimonTransmit.android_view_View_postDelayed(skyLightRecyclerView, new Runnable() { // from class: X.143C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.T1("setData");
            }
        }, 100L);
        AnonymousClass1437 anonymousClass1437 = this.h;
        if (anonymousClass1437 != null) {
            anonymousClass1437.LIZIZ(this.c, getLastVisibleItem());
        }
    }

    public final void setDataWithDiffUtil(C141Z sortedRoomItemData) {
        Intrinsics.checkNotNullParameter(sortedRoomItemData, "sortedRoomItemData");
        ((LinkedHashMap) this.f).clear();
        this.c = sortedRoomItemData.LIZIZ;
        SkyLightRecyclerView skyLightRecyclerView = this.a;
        C202438142v c202438142v = null;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        TimonTransmit.android_view_View_postDelayed(skyLightRecyclerView, new Runnable() { // from class: X.143D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.L1();
            }
        }, 100L);
        C202438142v c202438142v2 = this.e;
        if (c202438142v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v2 = null;
        }
        final List listEmptyList = c202438142v2.mItems;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        final List<C141Y> list = sortedRoomItemData.LIZIZ;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(listEmptyList, list) { // from class: X.141d
            public final List<?> a;
            public final List<?> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(listEmptyList, "oldData");
                Intrinsics.checkNotNullParameter(list, "newData");
                this.a = listEmptyList;
                this.b = list;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                C202395141e c202395141e;
                Object obj = this.a.get(i);
                Object obj2 = this.b.get(i2);
                if (obj instanceof C141Y) {
                    C141Y c141y = (C141Y) obj;
                    if (c141y.LIZ == 15 && (obj2 instanceof C141Y)) {
                        C141Y c141y2 = (C141Y) obj2;
                        if (c141y2.LIZ == 15 && (c202395141e = c141y2.LIZLLL) != null && c202395141e.equals(c141y.LIZLLL)) {
                            return c141y2.LIZLLL;
                        }
                    }
                }
                return super.getChangePayload(i, i2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                Object obj = this.a.get(i);
                Object obj2 = this.b.get(i2);
                if ((obj instanceof C141Y) && (obj2 instanceof C141Y)) {
                    C141Y c141y = (C141Y) obj;
                    int i3 = c141y.LIZ;
                    C141Y c141y2 = (C141Y) obj2;
                    int i4 = c141y2.LIZ;
                    if (i3 == i4) {
                        if (i4 != 1) {
                            if (i4 != 12) {
                                if (i4 == 15) {
                                    return Intrinsics.areEqual(obj, obj2);
                                }
                            } else {
                                SkylightUnreadResp skylightUnreadResp = c141y.LIZJ;
                                if (skylightUnreadResp != null && skylightUnreadResp.LJJLIIIJLLLLLLLZ(c141y2.LIZJ)) {
                                    return true;
                                }
                                return false;
                            }
                        } else {
                            return Intrinsics.areEqual(c141y.LIZIZ, c141y2.LIZIZ);
                        }
                    }
                }
                return Intrinsics.areEqual(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                Long lValueOf;
                Room roomLIZJ;
                Room roomLIZJ2;
                String uid;
                User user;
                User user2;
                Object obj = this.a.get(i);
                Object obj2 = this.b.get(i2);
                if (Intrinsics.areEqual(obj, obj2)) {
                    return true;
                }
                if ((obj instanceof C141Y) && (obj2 instanceof C141Y)) {
                    C141Y c141y = (C141Y) obj;
                    int i3 = c141y.LIZ;
                    C141Y c141y2 = (C141Y) obj2;
                    int i4 = c141y2.LIZ;
                    if (i3 == i4) {
                        Object objValueOf = null;
                        if (i4 != 1) {
                            if (i4 == 12) {
                                return true;
                            }
                            if (i4 == 15) {
                                C202395141e c202395141e = c141y.LIZLLL;
                                if (c202395141e != null && (user2 = c202395141e.LIZ) != null) {
                                    uid = user2.getUid();
                                } else {
                                    uid = null;
                                }
                                C202395141e c202395141e2 = c141y2.LIZLLL;
                                if (c202395141e2 != null && (user = c202395141e2.LIZ) != null) {
                                    objValueOf = user.getUid();
                                }
                                return Objects.equals(uid, objValueOf);
                            }
                        } else {
                            C939740aS9 c939740aS9 = c141y.LIZIZ;
                            if (c939740aS9 != null && (roomLIZJ2 = c939740aS9.LIZJ()) != null) {
                                lValueOf = Long.valueOf(roomLIZJ2.getRoomId());
                            } else {
                                lValueOf = null;
                            }
                            C939740aS9 c939740aS92 = c141y2.LIZIZ;
                            if (c939740aS92 != null && (roomLIZJ = c939740aS92.LIZJ()) != null) {
                                objValueOf = Long.valueOf(roomLIZJ.getRoomId());
                            }
                            return Objects.equals(lValueOf, objValueOf);
                        }
                    }
                }
                return Objects.equals(obj, obj2);
            }
        }, false);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        C202438142v c202438142v3 = this.e;
        if (c202438142v3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v3 = null;
        }
        c202438142v3.mItems = sortedRoomItemData.LIZIZ;
        C202438142v c202438142v4 = this.e;
        if (c202438142v4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v4 = null;
        }
        Map<SecType, C202406141p> map = sortedRoomItemData.LIZJ;
        c202438142v4.getClass();
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        c202438142v4.C = map;
        C202438142v c202438142v5 = this.e;
        if (c202438142v5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c202438142v5 = null;
        }
        diffResultCalculateDiff.dispatchUpdatesTo(c202438142v5);
        C202399141i c202399141i = this.n;
        if (c202399141i != null) {
            C202438142v c202438142v6 = this.e;
            if (c202438142v6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c202438142v = c202438142v6;
            }
            c202399141i.LIZJ(c202438142v, sortedRoomItemData.LIZIZ);
        }
        FooterListContainer footerListContainer = this.o;
        if (footerListContainer != null) {
            footerListContainer.LIZLLL(sortedRoomItemData.LIZIZ, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v62, types: [X.143M] */
    /* JADX WARN: Type inference failed for: r0v83, types: [X.143H] */
    /* JADX WARN: Type inference failed for: r1v18, types: [X.143G, X.14LT] */
    public AnonymousClass1431(FragmentActivity context) throws Throwable {
        String str;
        Activity activity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        int iLIZ;
        View viewInflate;
        AnimatorSet animatorSet;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new LinkedHashMap();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(149));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(304));
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C202386140v c202386140vLIZ = C2255108lm.LIZ((FragmentActivity) context2);
        this.s = c202386140vLIZ;
        if (!isInEditMode()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ConstraintLayout.LayoutParams(-1, -2));
            if (C143X.LIZIZ(R.layout.__res_0x7f0d11ce)) {
                str = "nita_cache";
            } else {
                str = "nita";
            }
            Context context3 = getContext();
            if (context3 instanceof FragmentActivity) {
                activity = (Activity) context3;
            } else {
                activity = null;
            }
            View viewLIZ = C143X.LIZ(activity, R.layout.__res_0x7f0d11ce);
            if (viewLIZ == null) {
                viewLIZ = C2397141Ilx.LIZIZ.LJJLIIIJL(R.layout.__res_0x7f0d11ce);
                str = "follow_service";
            }
            if (viewLIZ == null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d11ce, this, true);
                str = "default";
            } else {
                addView(viewLIZ);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = this;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            C1233880i6Z.LIZ("sky_view_from", str);
            C1233880i6Z.LIZ("sky_view_cost", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
            if (SkyLightManualRefreshGuideExperiment.LIZIZ && !C143I.LIZ.getBoolean("manual_refresh_guide", false)) {
                this.k = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.content_layout);
                ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._45__res_0x7f0ac9c0);
                if (viewStub != null) {
                    viewInflate = viewStub.inflate();
                } else {
                    viewInflate = null;
                }
                this.l = viewInflate;
                ConstraintLayout constraintLayout = this.k;
                if (constraintLayout != null) {
                    float fApplyDimension = TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "translationX", 0.0f, fApplyDimension);
                    objectAnimatorOfFloat.setDuration(600L);
                    objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout, "translationX", fApplyDimension, 0.0f);
                    objectAnimatorOfFloat2.setDuration(600L);
                    objectAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                    animatorSet = new AnimatorSet();
                    animatorSet.play(objectAnimatorOfFloat2).after(1800L).after(objectAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1434
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            DoubleBallHorizontalSwipeRefreshLayout doubleBallHorizontalSwipeRefreshLayout = this.a.b;
                            if (doubleBallHorizontalSwipeRefreshLayout != null) {
                                doubleBallHorizontalSwipeRefreshLayout.setEnableNestScroll(false);
                            }
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            DoubleBallHorizontalSwipeRefreshLayout doubleBallHorizontalSwipeRefreshLayout = this.a.b;
                            if (doubleBallHorizontalSwipeRefreshLayout != null) {
                                doubleBallHorizontalSwipeRefreshLayout.setEnableNestScroll(true);
                            }
                            View view = this.a.l;
                            if (view != null) {
                                ViewExtensionsKt.makeGone(view);
                            }
                            AnonymousClass1431 anonymousClass1431 = this.a;
                            anonymousClass1431.l = null;
                            anonymousClass1431.f4131m = null;
                            Keva keva = C143I.LIZ;
                            C143I.LIZ.storeBoolean("manual_refresh_guide", true);
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("show", Boolean.TRUE);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_skylight_manual_refresh_guide", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.container.FollowLiveSkyLightListView", "com.ss.android.ugc.aweme.feed.skylight.container.FollowLiveSkyLightListView$createGuideAnimSet$1$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "0");
                        }
                    });
                } else {
                    animatorSet = null;
                }
                this.f4131m = animatorSet;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (SkyLightRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            DoubleBallHorizontalSwipeRefreshLayout doubleBallHorizontalSwipeRefreshLayout = (DoubleBallHorizontalSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zl1);
            if (doubleBallHorizontalSwipeRefreshLayout != null) {
                doubleBallHorizontalSwipeRefreshLayout.setRefreshCallBack(new ALambdaS871S0100000_40(this, 142));
            } else {
                doubleBallHorizontalSwipeRefreshLayout = null;
            }
            this.b = doubleBallHorizontalSwipeRefreshLayout;
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            boolean z = C202410141t.LIZ;
            this.d = new CallBackLinearLayoutManager(context4, z, new ALambdaS871S0100000_40(this, 143));
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            C2254508lg c2254508lg = new C2254508lg(context5, 0, new InterfaceC2254608lh() { // from class: X.141m
                @Override // X.InterfaceC2254608lh
                public final boolean LLIIIZ(int i) {
                    if (i >= 0) {
                        C202438142v c202438142v = this.a.e;
                        C202438142v c202438142v2 = null;
                        if (c202438142v == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            c202438142v = null;
                        }
                        if (i < c202438142v.mItems.size() - 1) {
                            C202438142v c202438142v3 = this.a.e;
                            if (c202438142v3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                c202438142v3 = null;
                            }
                            int i2 = i + 1;
                            C141Y c141y = (C141Y) c202438142v3.mItems.get(i2);
                            Lazy<List<SecType>> lazy = SecType.LIZLLL;
                            SecType secTypeLIZ = C202404141n.LIZ(c141y.LIZ, c141y);
                            C202438142v c202438142v4 = this.a.e;
                            if (c202438142v4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            } else {
                                c202438142v2 = c202438142v4;
                            }
                            C202406141p c202406141p = c202438142v2.C.get(secTypeLIZ);
                            if (c202406141p != null && c202406141p.LIZJ == i2) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
            });
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 27, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e));
            LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
            float f = 6;
            layerDrawable.setLayerInset(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (FollowSkylightAvatarSizeOptExp.LIZLLL / 2) + 56, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layerDrawable.setLayerGravity(0, 80);
            c2254508lg.setDrawable(layerDrawable);
            SkyLightRecyclerView skyLightRecyclerView = this.a;
            if (skyLightRecyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView = null;
            }
            skyLightRecyclerView.addItemDecoration(c2254508lg);
            SkyLightRecyclerView skyLightRecyclerView2 = this.a;
            if (skyLightRecyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView2 = null;
            }
            CallBackLinearLayoutManager callBackLinearLayoutManager = this.d;
            if (callBackLinearLayoutManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                callBackLinearLayoutManager = null;
            }
            skyLightRecyclerView2.setLayoutManager(callBackLinearLayoutManager);
            if (z) {
                SkyLightRecyclerView skyLightRecyclerView3 = this.a;
                if (skyLightRecyclerView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    skyLightRecyclerView3 = null;
                }
                skyLightRecyclerView3.setItemAnimator(new DefaultItemAnimator() { // from class: X.14AJ
                    @Override // androidx.recyclerview.widget.SimpleItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
                    public final boolean animateChange(RecyclerView.ViewHolder oldHolder, RecyclerView.ViewHolder newHolder, RecyclerView.ItemAnimator.ItemHolderInfo preInfo, RecyclerView.ItemAnimator.ItemHolderInfo postInfo) {
                        AbstractC202437142u abstractC202437142u;
                        Intrinsics.checkNotNullParameter(oldHolder, "oldHolder");
                        Intrinsics.checkNotNullParameter(newHolder, "newHolder");
                        Intrinsics.checkNotNullParameter(preInfo, "preInfo");
                        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
                        if (Intrinsics.areEqual(newHolder, oldHolder) && (newHolder instanceof AbstractC202437142u) && (abstractC202437142u = (AbstractC202437142u) newHolder) != null && abstractC202437142u.k) {
                            dispatchChangeFinished(oldHolder, false);
                            return false;
                        }
                        return super.animateChange(oldHolder, newHolder, preInfo, postInfo);
                    }
                });
            }
            SkyLightRecyclerView skyLightRecyclerView4 = this.a;
            if (skyLightRecyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView4 = null;
            }
            skyLightRecyclerView4.setClipChildren(false);
            SkyLightRecyclerView skyLightRecyclerView5 = this.a;
            if (skyLightRecyclerView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView5 = null;
            }
            skyLightRecyclerView5.setClipToPadding(false);
            C202438142v c202438142v = new C202438142v(new Object() { // from class: X.143M
            }, c202386140vLIZ);
            c202438142v.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.143Z
                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onChanged() {
                    ((LinkedHashMap) this.LIZ.f).clear();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeInserted(int i, int i2) {
                    super.onItemRangeInserted(i, i2);
                    ((LinkedHashMap) this.LIZ.f).clear();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeRemoved(int i, int i2) {
                    super.onItemRangeRemoved(i, i2);
                    ((LinkedHashMap) this.LIZ.f).clear();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2) {
                    super.onItemRangeChanged(i, i2);
                    ((LinkedHashMap) this.LIZ.f).clear();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeChanged(int i, int i2, Object obj) {
                    super.onItemRangeChanged(i, i2, obj);
                    ((LinkedHashMap) this.LIZ.f).clear();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                public final void onItemRangeMoved(int i, int i2, int i3) {
                    super.onItemRangeMoved(i, i2, i3);
                    ((LinkedHashMap) this.LIZ.f).clear();
                }
            });
            this.e = c202438142v;
            SkyLightRecyclerView skyLightRecyclerView6 = this.a;
            if (skyLightRecyclerView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView6 = null;
            }
            C202438142v c202438142v2 = this.e;
            if (c202438142v2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c202438142v2 = null;
            }
            skyLightRecyclerView6.setAdapter(c202438142v2);
            setClipChildren(false);
            SkyLightRecyclerView skyLightRecyclerView7 = this.a;
            if (skyLightRecyclerView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView7 = null;
            }
            skyLightRecyclerView7.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.1432
                public int a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    int i2;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("state = ");
                    sb.append(i);
                    Log.i("SkyLightListView", StringBuilderCache.release(sb));
                    if (i == 0) {
                        AnonymousClass1431 anonymousClass1431 = this.b;
                        int i3 = this.a;
                        CallBackLinearLayoutManager callBackLinearLayoutManager2 = anonymousClass1431.d;
                        SkyLightRecyclerView skyLightRecyclerView8 = null;
                        if (callBackLinearLayoutManager2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                            callBackLinearLayoutManager2 = null;
                        }
                        int iFindLastCompletelyVisibleItemPosition = callBackLinearLayoutManager2.findLastCompletelyVisibleItemPosition();
                        CallBackLinearLayoutManager callBackLinearLayoutManager3 = anonymousClass1431.d;
                        if (callBackLinearLayoutManager3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                            callBackLinearLayoutManager3 = null;
                        }
                        int iFindFirstCompletelyVisibleItemPosition = callBackLinearLayoutManager3.findFirstCompletelyVisibleItemPosition();
                        CallBackLinearLayoutManager callBackLinearLayoutManager4 = anonymousClass1431.d;
                        if (callBackLinearLayoutManager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                            callBackLinearLayoutManager4 = null;
                        }
                        if (iFindLastCompletelyVisibleItemPosition != callBackLinearLayoutManager4.getItemCount() - 1 && iFindFirstCompletelyVisibleItemPosition != 0) {
                            i2 = 0;
                        } else {
                            i2 = 1;
                        }
                        if (i3 > 0) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
                            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cover");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_skylight_draw", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightSlideRight", "()V", "0");
                            Log.i("SkyLightListView", "do log");
                            SkyLightLogger.LJ(i2, "right");
                        } else if (i3 < 0) {
                            SkyLightLogger.LJ(i2, "left");
                        }
                        this.a = 0;
                        this.b.L1();
                        AnonymousClass1431 anonymousClass14312 = this.b;
                        anonymousClass14312.getClass();
                        C141J.LIZ.getClass();
                        if (C141J.LIZ()) {
                            CallBackLinearLayoutManager callBackLinearLayoutManager5 = anonymousClass14312.d;
                            if (callBackLinearLayoutManager5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                                callBackLinearLayoutManager5 = null;
                            }
                            int iFindLastVisibleItemPosition = callBackLinearLayoutManager5.findLastVisibleItemPosition();
                            if (iFindLastVisibleItemPosition >= 0) {
                                SkyLightRecyclerView skyLightRecyclerView9 = anonymousClass14312.a;
                                if (skyLightRecyclerView9 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                                    skyLightRecyclerView9 = null;
                                }
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = skyLightRecyclerView9.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                                if (viewHolderFindViewHolderForAdapterPosition instanceof C142N) {
                                    CallBackLinearLayoutManager callBackLinearLayoutManager6 = anonymousClass14312.d;
                                    if (callBackLinearLayoutManager6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                                        callBackLinearLayoutManager6 = null;
                                    }
                                    int iFindLastCompletelyVisibleItemPosition2 = callBackLinearLayoutManager6.findLastCompletelyVisibleItemPosition();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("lastVisiblePos: ");
                                    sb2.append(iFindLastVisibleItemPosition);
                                    sb2.append(" ----- CompVisiblePos: ");
                                    sb2.append(iFindLastVisibleItemPosition);
                                    C141G.LIZ(StringBuilderCache.release(sb2));
                                    if (iFindLastCompletelyVisibleItemPosition2 == iFindLastVisibleItemPosition) {
                                        C142N c142n = (C142N) viewHolderFindViewHolderForAdapterPosition;
                                        DoubleColorBallAnimationView doubleColorBallAnimationView = c142n.a;
                                        if (doubleColorBallAnimationView != null && !doubleColorBallAnimationView.isAnimating()) {
                                            c142n.a.startAnimate();
                                        }
                                        AnonymousClass1437 anonymousClass1437 = anonymousClass14312.h;
                                        if (anonymousClass1437 != null) {
                                            anonymousClass1437.onLoadMore();
                                        }
                                    } else if (iFindLastVisibleItemPosition < 1) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("lastVisiblePos is ");
                                        sb3.append(iFindLastVisibleItemPosition);
                                        sb3.append(", illegal!");
                                        C141G.LIZ(StringBuilderCache.release(sb3));
                                    } else {
                                        CallBackLinearLayoutManager callBackLinearLayoutManager7 = anonymousClass14312.d;
                                        if (callBackLinearLayoutManager7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                                            callBackLinearLayoutManager7 = null;
                                        }
                                        View viewFindViewByPosition = callBackLinearLayoutManager7.findViewByPosition(iFindLastVisibleItemPosition);
                                        if (viewFindViewByPosition != null) {
                                            Rect rect = new Rect();
                                            viewFindViewByPosition.getLocalVisibleRect(rect);
                                            if ((rect.width() * 1.0d) / viewFindViewByPosition.getMeasuredWidth() < 0.5d) {
                                                SkyLightRecyclerView skyLightRecyclerView10 = anonymousClass14312.a;
                                                if (skyLightRecyclerView10 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                                                } else {
                                                    skyLightRecyclerView8 = skyLightRecyclerView10;
                                                }
                                                skyLightRecyclerView8.scrollBy(-rect.width(), 0);
                                            } else {
                                                SkyLightRecyclerView skyLightRecyclerView11 = anonymousClass14312.a;
                                                if (skyLightRecyclerView11 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                                                } else {
                                                    skyLightRecyclerView8 = skyLightRecyclerView11;
                                                }
                                                skyLightRecyclerView8.scrollToPosition(iFindLastVisibleItemPosition);
                                                AnonymousClass1437 anonymousClass14372 = anonymousClass14312.h;
                                                if (anonymousClass14372 != null) {
                                                    anonymousClass14372.onLoadMore();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        AnonymousClass1431 anonymousClass14313 = this.b;
                        AnonymousClass1437 anonymousClass14373 = anonymousClass14313.h;
                        if (anonymousClass14373 != null) {
                            anonymousClass14373.LIZ(anonymousClass14313.c, anonymousClass14313.getLastVisibleItem());
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onScrolled dx=");
                    sb.append(i);
                    Log.i("SkyLightListView", StringBuilderCache.release(sb));
                    this.a += i;
                }
            });
            if (this.d == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
            }
            C202399141i c202399141i = new C202399141i(this);
            this.n = c202399141i;
            c202399141i.LIZIZ();
            if (FollowSkyLightUnreadDotUnderTakeStyle.LIZIZ()) {
                this.o = new FooterListContainer(this, c202386140vLIZ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.otc);
            this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                Context context6 = getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                ColorMode colorMode = ColorMode.MODE_DARK;
                Intrinsics.checkNotNullParameter(colorMode, "colorMode");
                int i = C846470X2k.LIZ[colorMode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context6, R.color.BGInput);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        iLIZ = C847820X7p.LIZJ(R.color.BGInput, context6);
                    }
                } else {
                    iLIZ = C847820X7p.LIZ(R.color.BGInput, context6);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundColor(iLIZ);
            }
            if (this.r == null) {
                final SkyLightRecyclerView recyclerView = this.a;
                if (recyclerView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    recyclerView = null;
                }
                final C202438142v adapter = this.e;
                if (adapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    adapter = null;
                }
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                Intrinsics.checkNotNullParameter(adapter, "adapter");
                recyclerView.getRecycledViewPool().setMaxRecycledViews(1, 5);
                final ?? r0 = new C14LV() { // from class: X.143H
                    @Override // X.C14LV
                    public final void LIZIZ(RecyclerView.ViewHolder viewHolder) {
                        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                        recyclerView.getRecycledViewPool().putRecycledView(viewHolder);
                    }

                    @Override // X.C14LV
                    public final RecyclerView.ViewHolder LIZ(int i2) {
                        if (1 == i2) {
                            return adapter.createViewHolder(recyclerView, i2);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("failed to create type(");
                        sb.append(i2);
                        sb.append(") ViewHolder");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                };
                ?? r1 = new C14LT(r0) { // from class: X.143G
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(r0);
                        Intrinsics.checkNotNullParameter(r0, "preloadHelper");
                    }
                };
                r1.LJ(new C143W(1, 5));
                this.r = r1;
                C202438142v c202438142v3 = this.e;
                if (c202438142v3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c202438142v3 = null;
                }
                C143G preloadHelper = this.r;
                Intrinsics.checkNotNull(preloadHelper);
                c202438142v3.getClass();
                Intrinsics.checkNotNullParameter(preloadHelper, "preloadHelper");
                c202438142v3.D = preloadHelper;
            }
            C143G c143g = this.r;
            Intrinsics.checkNotNull(c143g);
            c143g.LIZLLL();
            if (AnonymousClass1438.LIZLLL) {
                SkyLightRecyclerView skyLightRecyclerView8 = this.a;
                if (skyLightRecyclerView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                    skyLightRecyclerView8 = null;
                }
                CallBackLinearLayoutManager callBackLinearLayoutManager2 = this.d;
                if (callBackLinearLayoutManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLinearLayoutManager");
                    callBackLinearLayoutManager2 = null;
                }
                this.q = new AnonymousClass1433(skyLightRecyclerView8, callBackLinearLayoutManager2);
            }
            SkyLightRecyclerView skyLightRecyclerView9 = this.a;
            if (skyLightRecyclerView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
                skyLightRecyclerView9 = null;
            }
            this.f4132t = new SkylightNegativeFeedbackHelper(skyLightRecyclerView9);
            C202438142v c202438142v4 = this.e;
            if (c202438142v4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c202438142v4 = null;
            }
            c202438142v4.E = this.f4132t;
        }
        BuildersKt__Builders_commonKt.launch$default(getMCoroutineScope(), null, null, new FollowLiveSkyLightListView$createObserve$1(this, null), 3, null);
    }

    public static void Z1(AnonymousClass1431 anonymousClass1431, int i) {
        SkyLightRecyclerView skyLightRecyclerView = anonymousClass1431.a;
        if (skyLightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRecyclerView");
            skyLightRecyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = skyLightRecyclerView.getLayoutManager();
        if (layoutManager != null && (layoutManager instanceof LinearLayoutManager)) {
            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(i, 0);
        }
    }

    public final void V1(boolean z, boolean z2) {
        AnimatorSet animatorSet;
        if (z) {
            if (!z2 || this.s.k) {
                return;
            }
            C202438142v c202438142v = this.e;
            if (c202438142v == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c202438142v = null;
            }
            Collection collection = c202438142v.mItems;
            if (collection != null && !collection.isEmpty() && (animatorSet = this.f4131m) != null) {
                animatorSet.start();
                return;
            }
            return;
        }
        SkylightNegativeFeedbackHelper skylightNegativeFeedbackHelper = this.f4132t;
        if (skylightNegativeFeedbackHelper != null) {
            skylightNegativeFeedbackHelper.LIZ(SkylightNegativeFeedbackHelper.UserAction.CLOSE, null, null);
        }
    }
}
